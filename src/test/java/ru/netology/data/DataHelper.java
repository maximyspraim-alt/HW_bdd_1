package ru.netology.data;

import lombok.Value;

public class DataHelper {
    private DataHelper() {
    }

    @Value
    public static class AuthInfo {
        String login;
        String password;
    }

    public static AuthInfo getAuthInfo() {
        return new AuthInfo("vasya", "qwerty123");
    }

    @Value
    public static class VerificationCode {
        String code;
    }

    public static VerificationCode getVerificationCodeFor(AuthInfo authInfo) {
        return new VerificationCode("12345");
    }

    @Value
    public static class CardInfo {
        String number;
        String month;
        String year;
        String holder;
        String cvc;
    }

    public static CardInfo getFirstCard() {
        return new CardInfo("5559 0000 0000 0001", "12", "30", "IVAN IVANOV", "123");
    }

    public static CardInfo getSecondCard() {
        return new CardInfo("5559 0000 0000 0002", "12", "30", "IVAN IVANOV", "123");
    }
}