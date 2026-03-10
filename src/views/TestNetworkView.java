package views;

import javax.swing.*;
import java.awt.*;
import java.io.*;
import java.net.*;

public class TestNetworkView extends JFrame {
    private JTextArea chatArea;
    private JTextField inputField;
    private JButton sendButton;
    private JButton hostButton, joinButton;

    private Socket socket;
    private BufferedReader in;
    private PrintWriter out;

    public TestNetworkView() {
        setTitle("Test Network UNO");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        add(new JScrollPane(chatArea), BorderLayout.CENTER);

        JPanel bottom = new JPanel(new BorderLayout());
        inputField = new JTextField();
        sendButton = new JButton("Send");
        bottom.add(inputField, BorderLayout.CENTER);
        bottom.add(sendButton, BorderLayout.EAST);
        add(bottom, BorderLayout.SOUTH);

        JPanel top = new JPanel();
        hostButton = new JButton("Host");
        joinButton = new JButton("Join");
        top.add(hostButton);
        top.add(joinButton);
        add(top, BorderLayout.NORTH);

        // Action listeners
        sendButton.addActionListener(e -> sendMessage());
        inputField.addActionListener(e -> sendMessage());

        hostButton.addActionListener(e -> startHost());
        joinButton.addActionListener(e -> startJoin());
    }

    private void sendMessage() {
        if (out != null) {
            String msg = inputField.getText();
            if (!msg.isEmpty()) {
                out.println(msg);
                chatArea.append("Me: " + msg + "\n");
                inputField.setText("");
            }
        }
    }

    private void startHost() {
        hostButton.setEnabled(false);
        joinButton.setEnabled(false);
        new Thread(() -> {
            try {
                ServerSocket server = new ServerSocket(5000);
                chatArea.append("Hosting game...\nYour IP: " + InetAddress.getLocalHost().getHostAddress() + "\nWaiting for player...\n");
                socket = server.accept();
                chatArea.append("Player joined!\n");
                setupStreams();
            } catch (Exception e) {
                chatArea.append("Error hosting: " + e.getMessage() + "\n");
            }
        }).start();
    }

    private void startJoin() {
        hostButton.setEnabled(false);
        joinButton.setEnabled(false);
        String ip = JOptionPane.showInputDialog(this, "Enter host IP:");
        if (ip == null || ip.isEmpty()) return;
        new Thread(() -> {
            try {
                socket = new Socket(ip, 5000);
                chatArea.append("Connected to host!\n");
                setupStreams();
            } catch (Exception e) {
                chatArea.append("Error connecting: " + e.getMessage() + "\n");
            }
        }).start();
    }

    private void setupStreams() throws IOException {
        in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        out = new PrintWriter(socket.getOutputStream(), true);

        // Thread pour lire les messages
        new Thread(() -> {
            String msg;
            try {
                while ((msg = in.readLine()) != null) {
                    chatArea.append("Other: " + msg + "\n");
                }
            } catch (IOException e) {
                chatArea.append("Connection closed.\n");
            }
        }).start();
    }
}