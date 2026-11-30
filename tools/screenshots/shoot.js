import puppeteer from 'puppeteer'
import { mkdirSync } from 'fs'

const BASE = 'http://localhost:8080'
const OUT = new URL('../..', import.meta.url).pathname + '/screenshots'
mkdirSync(OUT, { recursive: true })

const sleep = (ms) => new Promise((r) => setTimeout(r, ms))

async function clickByText(page, selector, text) {
  const clicked = await page.evaluate((sel, txt) => {
    const el = [...document.querySelectorAll(sel)].find((b) => b.textContent.includes(txt))
    if (!el) return false
    el.click()
    return true
  }, selector, text)
  if (!clicked) throw new Error(`Could not find ${selector} containing "${text}"`)
}

async function shot(page, name, { full = false, scrollTo = null } = {}) {
  if (scrollTo) {
    await page.evaluate((sel) => {
      document.querySelector(sel)?.scrollIntoView({ block: 'center' })
    }, scrollTo)
    await sleep(350)
  }
  await page.screenshot({ path: `${OUT}/${name}.png`, fullPage: full })
  console.log('shot:', name)
}

const browser = await puppeteer.launch({
  executablePath: '/Applications/Google Chrome.app/Contents/MacOS/Google Chrome',
  args: ['--no-sandbox', '--disable-dev-shm-usage']
})

// ---------------- desktop flow ----------------
const page = await browser.newPage()
await page.setViewport({ width: 1280, height: 900 })

// 1. home
await page.goto(BASE, { waitUntil: 'networkidle0' })
await sleep(700)
await shot(page, '01-home', { full: true })

// 2. search a topic
await page.type('textarea', 'supply and demand')
await page.click('button.btn-primary')
await page.waitForSelector('.summary-card', { timeout: 15000 })
await sleep(500)
await page.evaluate(() => window.scrollTo(0, 0))
await sleep(250)
await shot(page, '02-results-summary', {})

// 3. model cards
await shot(page, '03-model-cards', { scrollTo: '.model-grid' })

// 4. comparison
await shot(page, '04-comparison', { scrollTo: '.compare-row' })

// 5. practice questions (one revealed)
await page.evaluate(() => {
  document.querySelector('.qa button')?.click()
})
await sleep(300)
await shot(page, '05-practice-questions', { scrollTo: '.qa' })

// 6. flashcards
await clickByText(page, '.mode-tabs button', 'Flashcards')
await sleep(400)
await shot(page, '06-flashcards', { scrollTo: '.flashcard' })
await page.click('.flashcard')
await sleep(600)
await shot(page, '07-flashcards-flipped', { scrollTo: '.flashcard' })

// 7. quiz
await clickByText(page, '.mode-tabs button', 'Quiz')
await sleep(300)
await clickByText(page, 'button', 'Reveal answer')
await sleep(300)
await shot(page, '08-quiz-reveal', { scrollTo: '.qa' })
for (let i = 0; i < 3; i++) {
  await clickByText(page, 'button', 'I knew it')
  await sleep(250)
  if (i < 2) {
    await clickByText(page, 'button', 'Reveal answer')
    await sleep(250)
  }
}
await sleep(300)
await shot(page, '09-quiz-score', { scrollTo: '.score-circle' })
await clickByText(page, 'button', 'Back to results')
await sleep(400)

// 8. follow-up chat
await page.evaluate(() => document.querySelector('.chat-input input')?.scrollIntoView({ block: 'center' }))
await page.type('.chat-input input', 'What happens to price if supply falls?')
await page.click('.chat-input button')
await page.waitForSelector('.chat-msg.assistant', { timeout: 15000 })
await sleep(400)
await shot(page, '10-followup-chat', { scrollTo: '.chat-box' })

// 9. home with stats
await clickByText(page, 'nav button', 'New search')
await sleep(400)
await shot(page, '11-home-with-stats', { full: true })

// 10. second search + history
await page.type('textarea', 'binary search')
await page.click('button.btn-primary')
await page.waitForSelector('.summary-card', { timeout: 15000 })
await sleep(400)
await clickByText(page, 'nav button', 'History')
await sleep(500)
await shot(page, '12-history', { full: true })

// 11. dark mode
await clickByText(page, 'nav button', 'New search')
await sleep(300)
await page.type('textarea', 'gravity')
await page.click('button.btn-primary')
await page.waitForSelector('.summary-card', { timeout: 15000 })
await sleep(400)
await page.click('.dark-toggle')
await sleep(500)
await page.evaluate(() => window.scrollTo(0, 0))
await sleep(300)
await shot(page, '13-dark-mode', {})
await page.click('.dark-toggle')
await sleep(200)

// ---------------- mobile flow ----------------
const mobile = await browser.newPage()
await mobile.setViewport({ width: 390, height: 844, deviceScaleFactor: 2 })
await mobile.goto(BASE, { waitUntil: 'networkidle0' })
await sleep(700)
await mobile.evaluate(() => window.scrollTo(0, 0))
await shot(mobile, '14-mobile-home', {})
await mobile.type('textarea', 'photosynthesis')
await mobile.click('button.btn-primary')
await mobile.waitForSelector('.summary-card', { timeout: 15000 })
await sleep(500)
await mobile.evaluate(() => window.scrollTo(0, 0))
await sleep(200)
await shot(mobile, '15a-mobile-results-top', {})
await mobile.evaluate(() => document.querySelector('.compare-row')?.scrollIntoView({ block: 'center' }))
await sleep(300)
await shot(mobile, '15b-mobile-results-comparison', {})
await mobile.evaluate(() => window.scrollTo(0, document.body.scrollHeight))
await sleep(300)
await shot(mobile, '15c-mobile-results-bottom', {})

// ---------------- GitHub repo ----------------
const gh = await browser.newPage()
await gh.setViewport({ width: 1440, height: 950 })
await gh.goto('https://github.com/madhavhans7/AIStudyHelper', { waitUntil: 'networkidle0' })
await sleep(1200)
await gh.evaluate(() => window.scrollTo(0, 0))
await sleep(300)
await shot(gh, '16a-github-repo-top', {})
await gh.evaluate(() => window.scrollTo(0, 900))
await sleep(600)
await shot(gh, '16b-github-repo-readme', {})
await gh.evaluate(() => window.scrollTo(0, document.body.scrollHeight))
await sleep(800)
await shot(gh, '17-github-readme', {})

await browser.close()
console.log('ALL DONE')
