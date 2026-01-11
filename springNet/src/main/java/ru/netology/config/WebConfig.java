package ru.netology.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import ru.netology.controller.PostController;
import ru.netology.repository.PostRepository;
import ru.netology.repository.PostRepositoryImpl;
import ru.netology.service.PostService;

@EnableWebMvc
@Configuration
public class WebConfig {

  @Bean
  public PostRepository postRepository() {
    return new PostRepositoryImpl();
  }

  @Bean
  public PostService postService(PostRepository repository) {
    return new PostService(repository);
  }

  @Bean
  public PostController postController(PostService service) {
    return new PostController(service);
  }
}
