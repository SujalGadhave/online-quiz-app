package online_quize_app;

import java.util.*;

public class OnlineQuizApp {

	// Simple class to hold question information
	static class Question {
		String questionText;
		String[] options;
		int correctOption;

		// Constructor - creates a new question
		public Question(String questionText, String[] options, int correctOption) {
			this.questionText = questionText;
			this.options = options;
			this.correctOption = correctOption;
		}
	}

	// Main quiz class that handles everything
	static class Quiz {
		List<Question> allQuestions; // List to store all questions
		int playerScore; // Keep track of user's score
		Scanner input; // For reading user input

		// Constructor - sets up the quiz
		public Quiz() {
			allQuestions = new ArrayList<>();
			playerScore = 0;
			input = new Scanner(System.in);
			createQuestions(); // Add all questions to the quiz
		}

		// Method to create all quiz questions - Fun & Practical Java Questions!
		private void createQuestions() {

			// Question 1: Fun with loops - Pizza delivery scenario
			allQuestions.add(new Question(
					"🍕 You're delivering pizzas to 5 houses. Which Java loop would you use to visit each house exactly once?",
					new String[] { "for (int house = 1; house <= 5; house++)", "while (pizza.isHot())",
							"do-while (customer.isHappy())", "Enhanced for-loop with GPS coordinates" },
					0 // First option is correct
			));

			// Question 2: Enhanced for-loop with shopping scenario
			allQuestions.add(new Question(
					"🛒 You have a shopping list: ['Milk', 'Eggs', 'Bread']. What's the BEST way to print each item?",
					new String[] { "Use a regular for loop with index numbers",
							"for (String item : shoppingList) { System.out.println(item); }",
							"Use while loop and manually track position", "Print the entire array at once" },
					1 // Enhanced for-loop is best for this
			));

			// Question 3: Scanner with gaming scenario
			allQuestions.add(new Question(
					"🎮 You're making a simple game that asks for player name, age, and level. Which is the RIGHT approach?",
					new String[] { "Use three separate Scanner objects",
							"Scanner input = new Scanner(System.in); then use input.next(), input.nextInt()",
							"Only use System.out.println() for everything", "Use Random class to generate inputs" },
					1 // Scanner with different methods
			));

			// Question 4: Switch vs if-else with menu scenario
			allQuestions.add(new Question(
					"🍔 Your restaurant app has a menu: 1=Burger, 2=Pizza, 3=Salad, 4=Fries. What's BETTER and WHY?",
					new String[] { "if-else because it's more flexible for ranges",
							"switch-case because it's cleaner and faster for exact matches",
							"Both are exactly the same in performance", "Use nested loops instead" },
					1 // Switch is better for discrete menu options
			));

			// Question 5: Collections with social media scenario
			allQuestions.add(new Question(
					"📱 You're building a social media app to store posts, likes, and comments. What are Java Collections?",
					new String[] { "Just another name for arrays",
							"A framework with List, Set, Map for storing and organizing data",
							"Only used for mathematical calculations", "Special classes for graphics and images" },
					1 // Collections framework
			));

			// Question 6: ArrayList with playlist scenario
			allQuestions.add(new Question(
					"🎵 You're creating a music playlist that can grow/shrink as users add/remove songs. Which is PERFECT?",
					new String[] { "Regular array int[] songs = new int[10]",
							"ArrayList<String> playlist = new ArrayList<>()", "HashMap for storing songs",
							"Just use variables: song1, song2, song3..." },
					1 // ArrayList is dynamic and perfect for playlists
			));

			// Question 7: Iterator with email scenario
			allQuestions.add(new Question(
					"📧 You have 1000 emails and want to delete spam while reading them. Safest way to loop through?",
					new String[] { "Regular for loop and delete items directly",
							"Iterator it = emails.iterator(); use it.hasNext() and it.next()",
							"Enhanced for-loop and modify the list", "Use while loop with get(index)" },
					1 // Iterator is safe for modification during iteration
			));

			// Question 8: Map with student grades scenario
			allQuestions.add(new Question(
					"🎓 You want to store student names with their grades: Alice=95, Bob=87, Carol=92. What's IDEAL?",
					new String[] { "Two separate ArrayLists for names and grades",
							"Map<String, Integer> grades = new HashMap<>()",
							"A really long array with names and grades mixed",
							"Use only variables: aliceGrade=95, bobGrade=87..." },
					1 // Map is perfect for key-value pairs
			));

			// Question 9: Sorting with leaderboard scenario
			allQuestions.add(new Question(
					"🏆 Your game needs to sort high scores: [250, 180, 320, 95]. How to sort this list easily?",
					new String[] { "Write your own bubble sort algorithm", "Collections.sort(scoreList)",
							"Use System.sort() method", "Manually rearrange using if-else statements" },
					1 // Collections.sort() is the easiest
			));

			// Question 10: Shuffling with card game scenario
			allQuestions.add(new Question(
					"🃏 You're making a card game and need to shuffle the deck randomly. What's the Java way?",
					new String[] { "Collections.shuffle(cardDeck)", "Arrays.shuffle(cardDeck)",
							"Random.shuffle(cardDeck)", "Write your own random swapping algorithm" },
					0));
		}

		public void runQuiz() {

			printWelcomeMessage();

			// Ask each question one by one using a simple for loop
			for (int i = 0; i < allQuestions.size(); i++) {
				Question currentQuestion = allQuestions.get(i);
				askQuestion(i + 1, currentQuestion);

				int userAnswer = getUserInput();
				boolean isCorrect = checkAnswer(userAnswer, currentQuestion.correctOption);

				if (isCorrect) {
					System.out.println("✅ Correct! Well done!");
					playerScore++;
				} else {
					System.out.println("❌ Wrong answer!");
					System.out.println("The correct answer was: " + (currentQuestion.correctOption + 1) + ". "
							+ currentQuestion.options[currentQuestion.correctOption]);
				}
				System.out.println(); // Empty line for spacing
			}

			// Show final results
			showResults();
		}

		// Print welcome message and instructions
		private void printWelcomeMessage() {
			System.out.println("************************************************");
			System.out.println("       WELCOME TO JAVA DEVELOPER QUIZ");
			System.out.println("************************************************");
			System.out.println("📋 Instructions:");
			System.out.println("   • Read each question carefully");
			System.out.println("   • Type 1, 2, 3, or 4 to select your answer");
			System.out.println("   • Total Questions: " + allQuestions.size());
			System.out.println("   • Each correct answer = 1 point");
			System.out.println("************************************************");
			System.out.println();
		}

		// Display a single question with its options
		private void askQuestion(int questionNumber, Question question) {
			System.out.println("Question " + questionNumber + ": " + question.questionText);
			System.out.println();

			// Show all options using a simple for loop
			for (int i = 0; i < question.options.length; i++) {
				System.out.println((i + 1) + ". " + question.options[i]);
			}
			System.out.println();
			System.out.print("Your answer (1-4): ");
		}

		// Get user input with simple validation
		private int getUserInput() {
			while (true) {
				if (input.hasNextInt()) {
					int answer = input.nextInt();
					if (answer >= 1 && answer <= 4) {
						return answer - 1; // Convert to 0-based index
					} else {
						System.out.print("Please enter 1, 2, 3, or 4: ");
					}
				} else {
					System.out.print("Please enter a number (1-4): ");
					input.next(); // Clear the invalid input
				}
			}
		}

		// Simple method to check if answer is correct
		private boolean checkAnswer(int userAnswer, int correctAnswer) {
			return userAnswer == correctAnswer;
		}

		// Display final results and score
		private void showResults() {
			System.out.println("************************************************");
			System.out.println("                QUIZ COMPLETED!");
			System.out.println("************************************************");

			System.out.println("Your Final Score: " + playerScore + " out of " + allQuestions.size());

			// Calculate percentage
			double percentage = (playerScore * 100.0) / allQuestions.size();
			System.out.println("Percentage: " + String.format("%.1f", percentage) + "%");

			// Give grade using if-else statements
			String grade = calculateGrade(percentage);
			System.out.println("Your Grade: " + grade);

			// Give encouragement message
			giveEncouragement(percentage);

			System.out.println("************************************************");
		}

		// Calculate grade using if-else logic (easier to understand than switch)
		private String calculateGrade(double percentage) {
			if (percentage >= 90) {
				return "A+ (Excellent!)";
			} else if (percentage >= 80) {
				return "A (Very Good!)";
			} else if (percentage >= 70) {
				return "B+ (Good!)";
			} else if (percentage >= 60) {
				return "B (Above Average)";
			} else if (percentage >= 50) {
				return "C (Average)";
			} else {
				return "D (Needs Improvement)";
			}
		}

		// Give encouragement based on performance
		private void giveEncouragement(double percentage) {
			if (percentage >= 90) {
				System.out.println("🎉 Amazing! You're a Java expert!");
			} else if (percentage >= 80) {
				System.out.println("👍 Great job! You know Java well!");
			} else if (percentage >= 70) {
				System.out.println("👌 Good work! Keep practicing!");
			} else if (percentage >= 60) {
				System.out.println("📚 Not bad! Study a bit more and try again!");
			} else {
				System.out.println("💪 Don't worry! Practice makes perfect!");
			}
		}

		// Bonus: Show how collections work (ArrayList, sorting, etc.)
		public void showCollectionsDemo() {
			System.out.println("\n========================================");
			System.out.println("        COLLECTIONS DEMO");
			System.out.println("========================================");

			// Create an ArrayList (dynamic array)
			List<String> javaTopics = new ArrayList<>();

			// Add items to the list
			javaTopics.add("Variables");
			javaTopics.add("Loops");
			javaTopics.add("Collections");
			javaTopics.add("Methods");
			javaTopics.add("Classes");

			System.out.println("📝 Original list of Java topics:");
			printList(javaTopics);

			// Sort the list alphabetically
			Collections.sort(javaTopics);
			System.out.println("\n📝 After sorting alphabetically:");
			printList(javaTopics);

			// Shuffle the list randomly
			Collections.shuffle(javaTopics);
			System.out.println("\n📝 After shuffling randomly:");
			printList(javaTopics);

			// Show Map example (key-value pairs)
			Map<String, String> javaDefinitions = new HashMap<>();
			javaDefinitions.put("ArrayList", "A resizable array");
			javaDefinitions.put("HashMap", "Stores key-value pairs");
			javaDefinitions.put("Iterator", "Used to loop through collections");

			System.out.println("\n📖 Java definitions (using Map):");
			for (String term : javaDefinitions.keySet()) {
				System.out.println("   " + term + " = " + javaDefinitions.get(term));
			}

			System.out.println("========================================");
		}

		// Helper method to print a list nicely
		private void printList(List<String> list) {
			for (int i = 0; i < list.size(); i++) {
				System.out.println("   " + (i + 1) + ". " + list.get(i));
			}
		}
	}

	// Main method - this is where the program starts
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// Simple menu loop using while loop
		while (true) {
			System.out.println("\n========================================");
			System.out.println("     JAVA QUIZ APPLICATION");
			System.out.println("========================================");
			System.out.println("What would you like to do?");
			System.out.println("1. Take the Quiz");
			System.out.println("2. See Collections Demo");
			System.out.println("3. Exit Program");
			System.out.print("Enter your choice (1, 2, or 3): ");

			// Get user choice using simple if-else
			if (scanner.hasNextInt()) {
				int choice = scanner.nextInt();

				if (choice == 1) {
					// Start the quiz
					Quiz myQuiz = new Quiz();
					myQuiz.runQuiz();

				} else if (choice == 2) {
					// Show collections demo
					Quiz demo = new Quiz();
					demo.showCollectionsDemo();

				} else if (choice == 3) {
					// Exit the program
					System.out.println("\n👋 Thanks for using the Java Quiz App!");
					System.out.println("Keep learning Java! 🚀");
					break; // Exit the while loop

				} else {
					System.out.println("❌ Invalid choice! Please enter 1, 2, or 3.");
				}
			} else {
				System.out.println("❌ Please enter a number!");
				scanner.next(); // Clear the invalid input
			}
		}

		scanner.close(); // Close the scanner when done
	}
}