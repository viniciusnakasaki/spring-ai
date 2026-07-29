package com.bookstore.ai.controllers;

import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.prompt.PromptTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/bookstore")
public class BookstoreAssistantController {

    private final ChatClient chatClient;

    // Injeta o construtor do ChatClient (o Spring Boot já faz o autoconfigure)
    public BookstoreAssistantController(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    @GetMapping("/informations")
    public String bookstoreChat(@RequestParam(value = "message",
            defaultValue = "Quais são os livros best sellers dos ultimos anos?") String message){
        return this.chatClient.prompt()
                .user(message)
                .call()
                .content();
    }

//    Exemplo com ChatResponse comentado caso precise da resposta completa no futuro:
//    @GetMapping("/informations/response")
//    public org.springframework.ai.chat.model.ChatResponse bookstoreChatEx2(@RequestParam(value = "message",
//            defaultValue = "Quais são os livros best sellers dos ultimos anos?") String message){
//        return this.chatClient.prompt()
//                .user(message)
//                .call()
//                .chatResponse();
//    }

    @GetMapping("/reviews")
    public String bookstoreReview(@RequestParam(value = "book", defaultValue = "Dom Quixote") String book) {
        PromptTemplate promptTemplate = new PromptTemplate("""
                Por favor, me forneça
                um breve resumo do livro {book}
                e também a biografia de seu autor.
                """);

        promptTemplate.add("book", book);

        return this.chatClient.prompt(promptTemplate.create())
                .call()
                .content();
    }

    @GetMapping("/stream/informations")
    public Flux<String> bookstoreChatStream(@RequestParam(value = "message",
            defaultValue = "Quais são os livros best sellers dos ultimos anos?") String message){
        return this.chatClient.prompt()
                .user(message)
                .stream()
                .content();
    }

//    Exemplo de stream retornando o ChatResponse completo:
//    @GetMapping("/stream/response")
//    public Flux<org.springframework.ai.chat.model.ChatResponse> bookstoreChatStreamEx2(@RequestParam(value = "message",
//            defaultValue = "Quais são os livros best sellers dos ultimos anos?") String message){
//        return this.chatClient.prompt()
//                .user(message)
//                .stream()
//                .chatResponse();
//    }
}