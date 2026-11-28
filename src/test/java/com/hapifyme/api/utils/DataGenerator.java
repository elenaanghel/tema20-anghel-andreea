package com.hapifyme.api.utils;

import com.github.javafaker.Faker;

public class DataGenerator {

    private static final Faker faker = new Faker();

    public static String generateEmail() {
        return "test_user_"
                + System.currentTimeMillis()
                + "@example.com";
    }

    public static String generateUsername() {
        return "user_"
                + System.currentTimeMillis();
    }

    public static String generateName() {
        return faker.name().firstName();
    }

    public static String generatePassword() {
        return "Test123456!";
    }
}