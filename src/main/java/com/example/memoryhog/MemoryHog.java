package com.example.memoryhog;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.util.ArrayList;
import java.util.List;

@Component
public class MemoryHog implements CommandLineRunner {

    private final List<byte[]> memoryConsumers = new ArrayList<>();

    @Override
    public void run(String... args) throws Exception {
        new Thread(() -> {
            try {
                while (true) {
                    // Создаем большой массив байтов и добавляем в список для удержания
                    byte[] chunk = new byte[10 * 1024 * 1024]; // 10MB
                    memoryConsumers.add(chunk);
                    Thread.sleep(100); // пауза между выделениями
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }
}