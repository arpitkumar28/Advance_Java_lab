import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class client_GUI extends JFrame {

    JTextArea chatArea;
    JTextField messageField;
    JButton sendButton;
    JLabel header;

    Socket socket;
    BufferedReader in;
    PrintWriter out;

    public client_GUI() {

        setTitle("💬 Client Chat");
        setSize(550,650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

                header = new JLabel("🟢 CLIENT",SwingConstants.CENTER);
        header.setOpaque(true);
        header.setBackground(new Color(0,120,215));
        header.setForeground(Color.WHITE);
        header.setFont(new Font("Segoe UI",Font.BOLD,22));
        header.setPreferredSize(new Dimension(550,60));

        add(header,BorderLayout.NORTH);

        
        chatArea = new JTextArea();

        chatArea.setEditable(false);

        chatArea.setFont(new Font("Segoe UI",Font.PLAIN,16));

        chatArea.setBackground(Color.WHITE);

        chatArea.setForeground(Color.BLACK);

        chatArea.setCaretColor(Color.BLACK);

        chatArea.setLineWrap(true);

        chatArea.setWrapStyleWord(true);

        chatArea.setMargin(new Insets(10,10,10,10));

        JScrollPane scroll = new JScrollPane(chatArea);

        JPanel centerPanel = new JPanel(new BorderLayout());

        centerPanel.add(scroll, BorderLayout.CENTER);

                JLabel developer = new JLabel(
                "Developed By : Arpit Kumar (24EARIT011)",
                SwingConstants.CENTER);

        developer.setFont(new Font("Segoe UI", Font.BOLD, 13));
        developer.setForeground(new Color(0,120,215));
        developer.setBorder(BorderFactory.createEmptyBorder(8,0,8,0));

        centerPanel.add(developer, BorderLayout.SOUTH);

        add(centerPanel, BorderLayout.CENTER);

        
        JPanel bottom = new JPanel(new BorderLayout(10,10));

        bottom.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        messageField = new JTextField();

        messageField.setFont(new Font("Segoe UI",Font.PLAIN,16));

        messageField.setBackground(Color.WHITE);

        messageField.setForeground(Color.BLACK);

        messageField.setCaretColor(Color.BLACK);

        sendButton = new JButton("Send");

        sendButton.setPreferredSize(new Dimension(110,45));
        sendButton.setFont(new Font("Segoe UI", Font.BOLD,16));

                sendButton.setForeground(Color.BLACK);

        sendButton.setFocusPainted(false);

        bottom.add(messageField,BorderLayout.CENTER);

        bottom.add(sendButton,BorderLayout.EAST);

        add(bottom,BorderLayout.SOUTH);

        sendButton.addActionListener(e->sendMessage());

        messageField.addActionListener(e->sendMessage());

        setVisible(true);

        new Thread(()->connectServer()).start();

    }
    void connectServer() {

        try {

            socket = new Socket("localhost",5000);

            addMessage("System","✅ Connected to Server");

            in = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            out = new PrintWriter(
                    socket.getOutputStream(),true);

            Thread receive = new Thread(() -> {

                try {

                    while (true) {

                        String msg = in.readLine();

                        if(msg == null)
                            break;

                        addMessage("Server",msg);

                    }

                } catch (Exception e) {

                    addMessage("System","❌ Server Disconnected");

                }

            });

            receive.start();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    this,
                    "Unable to Connect Server!");

        }

    }
    void sendMessage() {

        if (out == null) {

            JOptionPane.showMessageDialog(
                    this,
                    "Server is not connected!");

            return;
        }

        String msg = messageField.getText().trim();

        if (msg.isEmpty())
            return;

        out.println(msg);

                addMessage("Client", msg);

        // Clear text field
        messageField.setText("");

        // Focus back to text field
        messageField.requestFocus();
    }


    void addMessage(String sender, String msg) {

        SwingUtilities.invokeLater(() -> {

            chatArea.append(sender + " : " + msg + "\n\n");
            chatArea.setCaretPosition(chatArea.getDocument().getLength());

        });

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> new client_GUI());

    }
    }