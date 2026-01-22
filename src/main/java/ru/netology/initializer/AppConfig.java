package ru.netology.initializer; // Убедитесь в правильности пакета!

import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc
@ComponentScan("ru.netology.controllers") // Укажите пакет с контроллерами
public class AppConfig {
    // Дополнительные настройки (если нужны)
}
