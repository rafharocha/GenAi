package acc.br.GenAi.controller;

import java.util.List;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.web.bind.annotation.*;

import acc.br.GenAi.model.ChatMessage;
import acc.br.GenAi.repository.ChatMessageRepository;

@RestController
@RequestMapping("/chat")
public class ChatController {

    private final ChatClient chatClient;
    private final ChatMessageRepository repository;

    public ChatController(ChatClient.Builder builder,
                          ChatMessageRepository repository) {

        this.chatClient = builder.build();
        this.repository = repository;
    }

    // perguntar para IA
    @GetMapping
    public String ask(@RequestParam String prompt) {

        String response = chatClient.prompt()
                .user(prompt)
                .call()
                .content();

        // salva no banco
        ChatMessage message = new ChatMessage(prompt, response);
        repository.save(message);

        System.out.println("SALVOU NO BANCO!");

        return response;
    }

    // listar histórico
    @GetMapping("/history")
    public List<ChatMessage> history() {
        return repository.findAll();
    }
}