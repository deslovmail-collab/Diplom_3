package com.stellar.burgers.utils;

import java.util.Random;
import java.util.UUID;

public class TestDataGenerator {
    private static final Random random = new Random();
    private static final String[] NAMES = {
            "Алексей", "Мария", "Дмитрий", "Анна", "Иван", "Елена",
            "Сергей", "Ольга", "Андрей", "Наталья", "Михаил", "Татьяна"
    };

    public static String generateName() {
        return NAMES[random.nextInt(NAMES.length)];
    }

    public static String generateEmail() {
        return "testuser_" + UUID.randomUUID().toString().substring(0, 8) + "@example.com";
    }

    public static String generatePassword(int length) {
        if (length < 6) {
            return generateRandomString(5);
        }
        return generateRandomString(length);
    }

    public static String generateInvalidPassword() {
        return generateRandomString(random.nextInt(5) + 1);
    }

    private static String generateRandomString(int length) {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < length; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }
}