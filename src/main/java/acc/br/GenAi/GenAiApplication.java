package acc.br.GenAi;

import javax.swing.JOptionPane;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.annotation.Bean;

import acc.br.GenAi.model.ChatMessage;
import acc.br.GenAi.repository.ChatMessageRepository;

@SpringBootApplication
public class GenAiApplication {

    public static void main(String[] args) {

        new SpringApplicationBuilder(GenAiApplication.class)
                .headless(false)
                .run(args);
    }

    @Bean
    CommandLineRunner run(ChatClient.Builder builder,
                          ChatMessageRepository repository) {

        return args -> {

            ChatClient chatClient = builder.build();

            String prompt = JOptionPane.showInputDialog(
                    null,
                    "Digite sua pergunta:",
                    "Gen AI Search",
                    JOptionPane.QUESTION_MESSAGE
            );

            if (prompt != null && !prompt.isEmpty()) {

                String response = chatClient.prompt()
                        .user(prompt)
                        .call()
                        .content();

                // SALVA NO H2
                ChatMessage message =
                        new ChatMessage(prompt, response);

                repository.save(message);

                System.out.println("SALVOU NO BANCO!");

                JOptionPane.showMessageDialog(
                        null,
                        response,
                        "Resposta do Gemini",
                        JOptionPane.INFORMATION_MESSAGE
                );
            }
        };
    }
}