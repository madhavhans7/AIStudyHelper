import { defineConfig } from 'vite'
import vue from '@vitejs/plugin-vue'

// Dev server on :5173; all /api calls are proxied to the Spring Boot
// backend on :8080 so no CORS configuration is needed during development.
export default defineConfig({
  plugins: [vue()],
  server: {
    port: 5173,
    proxy: {
      '/api': 'http://localhost:8080'
    }
  }
})
