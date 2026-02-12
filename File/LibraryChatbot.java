import java.util.Scanner; 
public class import java.util.Scanner; 
public class LibraryChatbot { 
public static String getResponse(String userInput) { 
String text = userInput.toLowerCase().trim(); 
// Exit 
if (text.equals("bye") || text.equals("exit") || 
text.equals("quit") || text.equals("goodbye")) { 
return "Thank you for using the Library 
Chatbot. Goodbye!"; 
} 
// Greetings if 
(text.matches(".*\\b(hi|hello|hey|good 
morning|good evening)\\b.*")) { return "Hello! 
How can I help you with library services 
today?"; 
} 
// Library timings if 
(text.matches(".*\\b(library 
timing|timings|hours|library open)\\b.*")) { 
return "The library is open from 9:00 AM to 
6:00 PM, Monday to Saturday."; 
} 
// Book availability if (text.matches(".*\\b(book 
availability|available 
book|find book)\\b.*")) { return "You can check book 
availability using 
the library catalog or at the help desk."; 
} 
// Issue books if 
(text.matches(".*\\b(issue book|borrow 
book|book issue)\\b.*")) { return "Students can issue 
up to 3 books for 
a period of 14 days."; 
} 
// Return books 
if (text.matches(".*\\b(return book|book 
return)\\b.*")) { 
return "Books must be returned within 14 
days to avoid late fines."; 
} 
// Late fine 
if (text.matches(".*\\b(fine|late 
fine|penalty)\\b.*")) { return "Late fine is ₹2 per 
day per book."; 
} 
// Library membership if 
(text.matches(".*\\b(membership|library 
card|register)\\b.*")) { return "Library membership 
is available for 
all students with a valid ID card."; 
} 
// Digital library if 
(text.matches(".*\\b(digital library|e- 
books|online books)\\b.*")) { return "The library 
provides access to e-books and online journals."; 
} 
// Default response return "Sorry, I didn't 
understand that. You can 
ask about library timings, book availability, issuing or 
returning books, fines, membership, or digital library."; 
} 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.println("LibraryBot: Welcome to the 
Rule-Based Library Chatbot"); 
System.out.println("LibraryBot: Type 'bye' to 
exit\n"); 
while (true) { 
System.out.print("You: "); 
String userInput = scanner.nextLine(); 
String response = getResponse(userInput); 
System.out.println("LibraryBot: " + response); 
if (userInput.equalsIgnoreCase("bye") || 
userInput.equalsIgnoreCase("exit") || 
userInput.equalsIgnoreCase("quit") || 
userInput.equalsIgnoreCase("goodbye")) { 
break; 
} 
} 
scanner.close(); 
} 
} 
return "Thank you for using the Library 
Chatbot. Goodbye!"; 
} 
// Greetings if 
(text.matches(".*\\b(hi|hello|hey|good 
morning|good evening)\\b.*")) { return "Hello! 
How can I help you with library services 
today?"; 
} 
// Library timings if 
(text.matches(".*\\b(library 
timing|timings|hours|library open)\\b.*")) { 
return "The library is open from 9:00 AM to 
6:00 PM, Monday to Saturday."; 
} 
// Book availability if (text.matches(".*\\b(book 
availability|available 
book|find book)\\b.*")) { return "You can check book 
availability using 
the library catalog or at the help desk."; 
} 
// Issue books if 
(text.matches(".*\\b(issue book|borrow 
book|book issue)\\b.*")) { return "Students can issue 
up to 3 books for 
a period of 14 days."; 
} 
// Return books 
if (text.matches(".*\\b(return book|book 
return)\\b.*")) { 
return "Books must be returned within 14 
days to avoid late fines."; 
} 
// Late fine 
if (text.matches(".*\\b(fine|late 
fine|penalty)\\b.*")) { return "Late fine is ₹2 per 
day per book."; 
} 
// Library membership if 
(text.matches(".*\\b(membership|library 
card|register)\\b.*")) { return "Library membership 
is available for 
all students with a valid ID card."; 
} 
// Digital library if 
(text.matches(".*\\b(digital library|e- 
books|online books)\\b.*")) { return "The library 
provides access to e-books and online journals."; 
} 
// Default response return "Sorry, I didn't 
understand that. You can 
ask about library timings, book availability, issuing or 
returning books, fines, membership, or digital library."; 
} 
public static void main(String[] args) { 
Scanner scanner = new Scanner(System.in); 
System.out.println("LibraryBot: Welcome to the 
Rule-Based Library Chatbot"); 
System.out.println("LibraryBot: Type 'bye' to 
exit\n"); 
while (true) { 
System.out.print("You: "); 
String userInput = scanner.nextLine(); 
String response = getResponse(userInput); 
System.out.println("LibraryBot: " + response); 
if (userInput.equalsIgnoreCase("bye") || 
userInput.equalsIgnoreCase("exit") || 
userInput.equalsIgnoreCase("quit") || 
userInput.equalsIgnoreCase("goodbye")) { 
break; 
} 
} 
scanner.close(); 
} 
} 
