
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.*;

class ChatbotEngine {

    private HashMap<String, String> knowledgeBase;
    private HashMap<String, String[]> keywords;

    ChatbotEngine() {
        knowledgeBase = new HashMap<>();
        keywords = new HashMap<>();

        
        addIntent("greeting",
                new String[]{"hello", "hi", "hey", "good morning", "good evening"},
                "Hello! Welcome to AI Chatbot. How can I help you?");

        addIntent("name",
                new String[]{"your name", "who are you", "name"},
                "I am Java AI Chatbot, your virtual assistant.");

        addIntent("purpose",
                new String[]{"what can you do", "help", "features", "purpose"},
                "I can answer frequently asked questions and have basic conversations.");

        addIntent("java",
                new String[]{"java", "programming language", "java language"},
                "Java is an object-oriented, platform-independent programming language.");

        addIntent("ai",
                new String[]{"artificial intelligence", "what is ai", "ai"},
                "Artificial Intelligence enables machines to perform tasks that normally require human intelligence.");

        addIntent("nlp",
                new String[]{"nlp", "natural language processing"},
                "NLP is a branch of AI that helps computers understand and process human language.");

        addIntent("college",
                new String[]{"college", "university", "education"},
                "Education helps us develop knowledge, skills and practical experience.");

        addIntent("time",
                new String[]{"time", "current time"},
                "You can check the current time using your computer's clock.");

        addIntent("thanks",
                new String[]{"thank you", "thanks", "thank"},
                "You're welcome! I am always happy to help.");

        addIntent("goodbye",
                new String[]{"bye", "goodbye", "see you"},
                "Goodbye! Have a wonderful day!");

        addIntent("creator",
                new String[]{"who created you", "developer", "creator"},
                "I was developed using Java programming and NLP techniques.");
    }

   
    private void addIntent(String intent, String[] words, String response) {
        keywords.put(intent, words);
        knowledgeBase.put(intent, response);
    }

    
    private String[] preprocess(String message) {

        message = message.toLowerCase();
        message = message.replaceAll("[^a-z0-9 ]", " ");

        String[] words = message.trim().split("\\s+");

        Set<String> stopWords = new HashSet<>(
            Arrays.asList("is", "the", "a", "an", "am", "are",
                    "what", "who", "how", "can", "you", "i",
                    "your", "me", "please", "tell", "about")
        );

        ArrayList<String> result = new ArrayList<>();

        for (String word : words) {
            if (!word.isEmpty() && !stopWords.contains(word)) {
                result.add(word);
            }
        }

        return result.toArray(new String[0]);
    }

  
    public String getResponse(String message) {

        if (message.trim().isEmpty()) {
            return "Please enter a message.";
        }

        String[] userWords = preprocess(message);

        String bestIntent = null;
        double highestScore = 0;

        for (String intent : keywords.keySet()) {

            double score = 0;

            for (String keyword : keywords.get(intent)) {

                String[] keywordWords = preprocess(keyword);

                
                if (message.toLowerCase().contains(keyword.toLowerCase())) {
                    score += 3;
                }

                
                for (String userWord : userWords) {
                    for (String keywordWord : keywordWords) {

                        if (userWord.equals(keywordWord)) {
                            score += 1;
                        }
                    }
                }
            }

            if (score > highestScore) {
                highestScore = score;
                bestIntent = intent;
            }
        }

        if (bestIntent != null && highestScore >= 1) {
            return knowledgeBase.get(bestIntent);
        }

        return "Sorry, I don't understand that question. " +
               "Could you please ask something else?";
    }
}

public class AIChatbot extends JFrame {

    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;

    private ChatbotEngine bot;

    AIChatbot() {

        bot = new ChatbotEngine();

        setTitle("Java AI Chatbot");
        setSize(600, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

       
        JPanel mainPanel = new JPanel(new BorderLayout(10, 10));
        mainPanel.setBackground(new Color(240, 245, 250));
        mainPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

     
        JLabel heading = new JLabel("AI CHATBOT", JLabel.CENTER);
        heading.setFont(new Font("Arial", Font.BOLD, 25));
        heading.setForeground(new Color(30, 70, 130));

        mainPanel.add(heading, BorderLayout.NORTH);

       
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 15));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setBackground(Color.WHITE);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        mainPanel.add(scrollPane, BorderLayout.CENTER);

        
        JPanel inputPanel = new JPanel(new BorderLayout(10, 10));

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 15));

        sendButton = new JButton("Send");
        sendButton.setBackground(new Color(30, 100, 200));
        sendButton.setForeground(Color.WHITE);

        inputPanel.add(inputField, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        mainPanel.add(inputPanel, BorderLayout.SOUTH);

        add(mainPanel);

        
        chatArea.append("Chatbot: Hello! Welcome to Java AI Chatbot.\n");
        chatArea.append("Chatbot: Ask me anything about Java, AI or NLP.\n\n");

       
        sendButton.addActionListener(e -> sendMessage());

        
        inputField.addActionListener(e -> sendMessage());

        setVisible(true);
    }

    
    private void sendMessage() {

        String message = inputField.getText().trim();

        if (message.isEmpty()) {
            return;
        }

        chatArea.append("You: " + message + "\n");

        String response = bot.getResponse(message);

        chatArea.append("Chatbot: " + response + "\n\n");

        inputField.setText("");

        
        chatArea.setCaretPosition(chatArea.getDocument().getLength());
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new AIChatbot();
        });
    }
}
