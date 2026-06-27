import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class ChatBotGUI extends JFrame {

    JTextArea chatArea;
    JTextField messageField;
    JButton sendButton;

    public ChatBotGUI() {

        setTitle("AI ChatBot");
        setSize(500, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        messageField = new JTextField();

        sendButton = new JButton("Send");

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(messageField, BorderLayout.CENTER);
        panel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(panel, BorderLayout.SOUTH);

        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        messageField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        setVisible(true);

        chatArea.append("Bot: Hello! I am your College Assistant.\n");
    }

    private void sendMessage() {

        String userMessage = messageField.getText();

        if(userMessage.trim().isEmpty())
            return;

        chatArea.append("You: " + userMessage + "\n");

        String response = ChatBotLogic.getResponse(userMessage);

        chatArea.append("Bot: " + response + "\n\n");

        messageField.setText("");
    }

    public static void main(String[] args) {
        new ChatBotGUI();
    }
}