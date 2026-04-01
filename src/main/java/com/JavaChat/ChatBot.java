package com.JavaChat;

import java.awt.Container;
import java.awt.Dimension;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;

import javax.swing.*;

import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.model.ollama.OllamaChatModel;
import net.miginfocom.swing.MigLayout;

@SuppressWarnings("serial")
public class ChatBot extends JFrame {

    private JTextArea promptTextArea;
    private JTextArea responseTextArea;

    // Local Llama model
    private final ChatLanguageModel model = OllamaChatModel.builder()
            .baseUrl("http://localhost:11434")
            .modelName("llama3.2")
            .build();

    public ChatBot() {
        setTitle("Local Llama ChatBot");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        initLayout();
        pack();

        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int x = (int) ((dimension.getWidth() - getWidth()) / 2);
        int y = (int) ((dimension.getHeight() - getHeight()) / 2);
        setLocation(x, y);
    }

    private void initLayout() {
        Container container = getContentPane();
        container.setLayout(new MigLayout());

        container.add(new JLabel("Prompt"), "wrap");

        promptTextArea = new JTextArea(5, 50);
        promptTextArea.setFont(promptTextArea.getFont().deriveFont(18f));
        container.add(promptTextArea, "wrap");

        container.add(createConfirmButton(), "wrap");

        container.add(new JLabel("Response"), "wrap");

        responseTextArea = new JTextArea(15, 50);
        responseTextArea.setFont(responseTextArea.getFont().deriveFont(18f));
        responseTextArea.setLineWrap(true);
        responseTextArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(responseTextArea,
                JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        container.add(scrollPane, "wrap");
    }

    private JButton createConfirmButton() {
        JButton confirmButton = new JButton("Confirm");

        confirmButton.addActionListener((ActionEvent e) -> {
            String prompt = promptTextArea.getText();
            String response = getResponseFromPrompt(prompt);

            responseTextArea.setText(response);
            promptTextArea.setText("");
            promptTextArea.grabFocus();
        });

        return confirmButton;
    }

    private String getResponseFromPrompt(String prompt) {
        return model.generate(prompt);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            ChatBot chatBot = new ChatBot();
            chatBot.setVisible(true);
        });
    }
}