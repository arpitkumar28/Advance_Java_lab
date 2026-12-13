import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;
import java.time.LocalTime;

public class server_GUI extends JFrame {

    JTextArea chatArea;
    JTextField messageField;
    JButton sendButton;
    JLabel header;

    ServerSocket serverSocket;
    Socket socket;

    BufferedReader in;
    PrintWriter out;

    public server_GUI() {

        setTitle("💬 Server Chat");
        setSize(500,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Header
        header = new JLabel("🟢 SERVER", SwingConstants.CENTER);
        header.setOpaque(true);
        header.setBackground(new Color(0,120,215));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI", Font.BOLD,22));
        header.setPreferredSize(new Dimension(500,60));

        add(header, BorderLayout.NORTH);

        // Chat Area
        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setBackground(new Color(35,35,35));
        chatArea.setForeground(Color.WHITE);
        chatArea.setFont(new Font("Consolas", Font.PLAIN,15));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);
        chatArea.setMargin(new Insets(10,10,10,10));

        JScrollPane scroll = new JScrollPane(chatArea);
        scroll.setBorder(BorderFactory.createEmptyBorder());

     // Center Panel
        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(scroll, BorderLayout.CENTER);

        // Developer Label
        JLabel developer = new JLabel(
                "Developed By : Arpit Kumar (24EARIT011)",
                SwingConstants.CENTER);

        developer.setFont(new Font("Segoe UI", Font.BOLD, 13));
        developer.setForeground(new Color(0,120,215));
        developer.setBorder(BorderFactory.createEmptyBorder(8,0,8,0));

        centerPanel.add(developer, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);
        // Bottom Panel
        JPanel bottom = new JPanel(new BorderLayout(10,10));
        bottom.setBackground(new Color(25,25,25));
        bottom.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        messageField = new JTextField();
        messageField.setFont(new Font("Segoe UI", Font.PLAIN,16));
        messageField.setBackground(new Color(55,55,55));
        messageField.setForeground(Color.WHITE);
        messageField.setCaretColor(Color.WHITE);

        messageField.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(new Color(80,80,80)),
                        BorderFactory.createEmptyBorder(8,10,8,10)));

        sendButton = new JButton("Send");

        sendButton.setPreferredSize(new Dimension(110,45));
        sendButton.setFont(new Font("Segoe UI", Font.BOLD,16));

        // Let macOS paint the button normally
        sendButton.setForeground(Color.BLACK);

        sendButton.setFocusPainted(false);

        bottom.add(messageField, BorderLayout.CENTER);
        bottom.add(sendButton, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        sendButton.addActionListener(e -> sendMessage());
        messageField.addActionListener(e -> sendMessage());

        setVisible(true);

        new Thread(() -> startServer()).start();
    }
    void startServer() {

        try {

            serverSocket = new ServerSocket(5000);

            addMessage("System", "🕒 Waiting for Client...");

            socket = serverSocket.accept();

            addMessage("System", "✅ Client Connected!");

            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(socket.getOutputStream(), true);

            Thread receive = new Thread(() -> {

                try {

                    while (true) {

                        String msg = in.readLine();

                        if (msg == null)
                            break;

                        addMessage("Client", msg);

                    }

                } catch (Exception e) {

                    addMessage("System", "❌ Connection Closed");

                }

            });

            receive.start();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(this,
                    "Server Error : " + e.getMessage());

        }

    }
    void sendMessage() {

        if (out == null) {
            JOptionPane.showMessageDialog(this,
                    "Client is not connected!");
            return;
        }

        String msg = messageField.getText().trim();

        if (msg.isEmpty())
            return;

        out.println(msg);

        addMessage("Server", msg);

        messageField.setText("");
        messageField.requestFocus();
    }

    void addMessage(String sender, String msg) {

        SwingUtilities.invokeLater(() -> {

            chatArea.append(sender + " : " + msg + "\n\n");

            chatArea.setCaretPosition(
                    chatArea.getDocument().getLength());

        });

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new server_GUI());

    }
    }