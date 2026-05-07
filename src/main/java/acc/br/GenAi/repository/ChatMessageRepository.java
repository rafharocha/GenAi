package acc.br.GenAi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import acc.br.GenAi.model.ChatMessage;

public interface ChatMessageRepository
        extends JpaRepository<ChatMessage, Long> {
}