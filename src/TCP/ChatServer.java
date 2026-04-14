package TCP;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.*;
import java.net.*;

public class ChatServer extends Application {

    TextArea chatArea = new TextArea();
    TextField messageField = new TextField();
    Button sendButton = new Button("Send");

    PrintWriter output;
    BufferedReader input;

    @Override
    public void start(Stage stage) {

        chatArea.setEditable(false);

        VBox root = new VBox(10, chatArea, messageField, sendButton);

        sendButton.setOnAction(e -> sendMessage());

        new Thread(this::startServer).start();

        Scene scene = new Scene(root, 400, 300);
        stage.setTitle("Chat Server");
        stage.setScene(scene);
        stage.show();
    }

    private void startServer() {
        try {

            ServerSocket serverSocket = new ServerSocket(5000);
            chatArea.appendText("Waiting for client...\n");

            Socket socket = serverSocket.accept();
            chatArea.appendText("Client connected\n");

            input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream()));

            output = new PrintWriter(
                    socket.getOutputStream(), true);

            String msg;

            while ((msg = input.readLine()) != null) {
                chatArea.appendText("Client: " + msg + "\n");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void sendMessage() {
        String msg = messageField.getText();
        chatArea.appendText("Server: " + msg + "\n");
        output.println(msg);
        messageField.clear();
    }

    public static void main(String[] args) {
        launch(args);
    }
}