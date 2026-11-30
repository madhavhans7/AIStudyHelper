package com.aistudyhelper.ai;

import java.util.List;

/**
 * Canned educational content used by the demo mode so the application runs
 * out of the box with no API keys. Covers a few common study topics and falls
 * back to a generic structured answer for anything else.
 */
final class DemoContent {

    record Topic(String title,
                 String explanation,
                 String example,
                 List<String> keyPoints,
                 List<Question> questions,
                 List<String> related) {
    }

    record Question(String question, String answer) {
    }

    private DemoContent() {
    }

    static Topic forTopic(String rawTopic) {
        Topic t = match(rawTopic);
        return t != null ? t : generic(rawTopic);
    }

    /** True when the text matches one of the built-in study topics. */
    static boolean isKnownTopic(String text) {
        return match(text) != null;
    }

    private static Topic match(String rawTopic) {
        String t = rawTopic.toLowerCase();
        if (t.contains("classical conditioning") || t.contains("pavlov")) {
            return new Topic("Classical Conditioning",
                    "Classical conditioning is a type of learning where a neutral stimulus becomes linked "
                            + "with a stimulus that already triggers a natural response. After repeated pairing, "
                            + "the neutral stimulus alone starts to trigger that same response. It was first "
                            + "described by Ivan Pavlov through his famous experiments with dogs.",
                    "Pavlov rang a bell just before feeding dogs. Soon the dogs began to salivate at the "
                            + "sound of the bell alone, because the bell had become associated with food.",
                    List.of("Learning by association between two stimuli",
                            "Neutral stimulus + natural trigger = learned response",
                            "Pavlov's dogs salivated at a bell after it was paired with food",
                            "Extinction happens when the pairing stops repeating"),
                    List.of(
                            new Question("In one sentence, what is classical conditioning?",
                                    "Learning where a neutral stimulus triggers a response after being repeatedly "
                                            + "paired with a stimulus that naturally triggers it."),
                            new Question("In Pavlov's experiment, what was the bell before conditioning?",
                                    "A neutral stimulus - it did not make the dogs salivate on its own."),
                            new Question("What happens during extinction?",
                                    "The learned response weakens and eventually disappears when the neutral "
                                            + "stimulus is repeatedly presented without the natural stimulus.")),
                    List.of("Operant conditioning", "Pavlov's experiment", "Extinction and spontaneous recovery"));
        }
        if (t.contains("sq3r")) {
            return new Topic("The SQ3R Study Method",
                    "SQ3R is a five-step reading method that helps you understand and remember textbook "
                            + "material. The steps are Survey, Question, Read, Recite, and Review. It turns "
                            + "passive reading into active studying.",
                    "Before reading a chapter on cell division, you first Survey the headings and diagrams, "
                            + "turn the headings into Questions, Read to find the answers, Recite the answers "
                            + "in your own words, and then Review the chapter a day later.",
                    List.of("Five steps: Survey, Question, Read, Recite, Review",
                            "Turn headings into questions before reading",
                            "Reciting in your own words checks real understanding",
                            "Reviewing later moves learning into long-term memory"),
                    List.of(
                            new Question("What do the letters SQ3R stand for?",
                                    "Survey, Question, Read, Recite, Review."),
                            new Question("Why do you turn headings into questions?",
                                    "So your reading has a purpose and your brain actively searches for answers."),
                            new Question("When should the Review step happen?",
                                    "Later - a day or more after reading - to strengthen long-term memory.")),
                    List.of("Active recall", "Spaced repetition", "Note-taking methods"));
        }
        if (t.contains("photosynthesis")) {
            return new Topic("Photosynthesis",
                    "Photosynthesis is the process plants use to turn sunlight, water, and carbon dioxide "
                            + "into glucose (their food) and oxygen. It happens in the chloroplasts, mainly in "
                            + "the leaves, using the green pigment chlorophyll.",
                    "A houseplant near a sunny window takes in carbon dioxide through its leaves and water "
                            + "through its roots; with sunlight, it produces sugar to grow and releases oxygen "
                            + "that we breathe.",
                    List.of("Inputs: sunlight, water, carbon dioxide",
                            "Outputs: glucose and oxygen",
                            "Happens in chloroplasts using chlorophyll",
                            "Plants are the base of almost every food chain"),
                    List.of(
                            new Question("What are the three inputs of photosynthesis?",
                                    "Sunlight, water, and carbon dioxide."),
                            new Question("Where in the plant cell does photosynthesis happen?",
                                    "In the chloroplasts, which contain chlorophyll."),
                            new Question("Which gas do plants release during photosynthesis?",
                                    "Oxygen.")),
                    List.of("Cellular respiration", "Plant cells", "The carbon cycle"));
        }
        if (t.contains("gravity")) {
            return new Topic("Gravity",
                    "Gravity is the force that pulls objects with mass toward each other. On Earth it pulls "
                            + "everything toward the planet's centre, which is why dropped objects fall and why "
                            + "we stay on the ground. Its strength depends on mass and distance.",
                    "When you jump, Earth's gravity pulls you straight back down. The Moon stays in orbit "
                            + "because Earth's gravity keeps pulling it toward the planet while its sideways "
                            + "motion keeps it moving forward.",
                    List.of("A pulling force between objects with mass",
                            "Stronger with more mass, weaker with distance",
                            "Keeps planets in orbit around the Sun",
                            "On Earth it accelerates objects at about 9.8 m/s\u00b2"),
                    List.of(
                            new Question("What two things determine the strength of gravity?",
                                    "The masses of the objects and the distance between them."),
                            new Question("Why does the Moon not fall into the Earth?",
                                    "Its sideways orbital motion balances the inward pull of gravity."),
                            new Question("What is the acceleration due to gravity near Earth's surface?",
                                    "About 9.8 m/s\u00b2.")),
                    List.of("Newton's laws of motion", "Orbits and satellites", "Escape velocity"));
        }
        if (t.contains("supply") || t.contains("demand") || t.contains("price")
                || t.contains("equilibrium") || t.contains("market")) {
            return new Topic("Supply and Demand",
                    "Supply and demand is an economic model that explains how prices are set in a market. "
                            + "Demand is how much buyers want at each price, and supply is how much sellers "
                            + "offer. When demand rises or supply falls, prices tend to go up; the opposite "
                            + "pushes prices down.",
                    "If a new gaming console is released in limited numbers while millions want it, the price "
                            + "stays high. When more units become available and demand cools, stores lower the "
                            + "price.",
                    List.of("Price moves toward where supply meets demand",
                            "Higher demand pushes prices up",
                            "Higher supply pushes prices down",
                            "The meeting point is the equilibrium price"),
                    List.of(
                            new Question("What happens to price when demand increases but supply stays the same?",
                                    "Price goes up."),
                            new Question("What is the equilibrium price?",
                                    "The price where the quantity buyers want equals the quantity sellers offer."),
                            new Question("Give an example of supply pushing a price down.",
                                    "A large harvest of tomatoes makes tomatoes cheaper in stores.")),
                    List.of("Market equilibrium", "Elasticity", "Monopoly vs competition"));
        }
        if (t.contains("binary search")) {
            return new Topic("Binary Search",
                    "Binary search is a fast way to find an item in a sorted list. It repeatedly checks the "
                            + "middle element and throws away the half that cannot contain the target, so each "
                            + "step cuts the search space in half.",
                    "To find 42 in a sorted list of 100 numbers, check the middle (50). 42 is smaller, so "
                            + "search the left half. The next middle is 25, so search its right half, and so on "
                            + "until 42 is found.",
                    List.of("Works only on sorted data",
                            "Cuts the search space in half each step",
                            "Runs in O(log n) time",
                            "Much faster than checking one by one on large lists"),
                    List.of(
                            new Question("What requirement must the data meet for binary search?",
                                    "It must be sorted."),
                            new Question("What is the time complexity of binary search?",
                                    "O(log n)."),
                            new Question("Why is it faster than linear search on large lists?",
                                    "Each comparison removes half of the remaining items, so far fewer checks "
                                            + "are needed.")),
                    List.of("Linear search", "Big O notation", "Sorting algorithms"));
        }
        return null;
    }

    private static Topic generic(String rawTopic) {
        return new Topic(rawTopic,
                "Here is a beginner-friendly explanation of \u201c" + rawTopic + "\u201d: start with the main "
                        + "idea in one sentence, then build on it with a familiar comparison, and finish with "
                        + "why it matters. The three cards on this page come from three different AI models so "
                        + "you can compare their perspectives. (This is a demo response - connect real AI model "
                        + "keys to get live answers.)",
                "A good real-life example of \u201c" + rawTopic + "\u201d would connect the abstract idea to "
                        + "something you already do or see every day, which makes the concept easier to "
                        + "remember.",
                List.of("Main idea of \u201c" + rawTopic + "\u201d in one sentence",
                        "A familiar comparison that makes it click",
                        "One common misunderstanding to avoid",
                        "How this connects to other topics you study"),
                List.of(
                        new Question("In your own words, what is \u201c" + rawTopic + "\u201d?",
                                "Explain it in one or two sentences the way you would to a friend."),
                        new Question("What example would you use to explain \u201c" + rawTopic + "\u201d to a beginner?",
                                "Pick a real-life situation and connect it to the main idea."),
                        new Question("What part of \u201c" + rawTopic + "\u201d is still unclear to you?",
                                "Write it down and ask your instructor or check your textbook - this is the "
                                        + "step that turns reading into learning.")),
                List.of());
    }
}
