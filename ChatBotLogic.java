public class ChatBotLogic {

    public static String getResponse(String message) {

        message = message.toLowerCase();

        if (message.contains("hello") || message.contains("hi")) {
            return "Hello! How can I help you?";
        }

        else if (message.contains("admission")) {
            return "Admissions are open. Please visit the admission office.";
        }

        else if (message.contains("fee")) {
            return "The annual fee is approximately Rs. 1,80,000.";
        }

        else if (message.contains("hostel")) {
            return "Hostel facilities are available for students.";
        }

        else if (message.contains("placement")) {
            return "Our college provides placement assistance and training.";
        }

        else if (message.contains("course")) {
            return "We offer B.Tech, MBA, MCA and other programs.";
        }

        else if (message.contains("contact")) {
            return "Contact: +91-9876543210";
        }

        else if (message.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }

        return "Sorry, I don't understand your question.";
    }
}