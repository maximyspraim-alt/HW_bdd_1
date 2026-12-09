package ru.netology.test;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.netology.data.DataHelper;
import ru.netology.page.DashboardPage;
import ru.netology.page.LoginPage;
import ru.netology.page.TransferPage;
import ru.netology.page.VerificationPage;

import static com.codeborne.selenide.Selenide.open;
import static org.junit.jupiter.api.Assertions.assertEquals;

class TransferTest {

    private DashboardPage dashboardPage;

    @BeforeEach
    void setUp() {
        open("http://localhost:9999");
        LoginPage loginPage = new LoginPage();
        DataHelper.AuthInfo authInfo = DataHelper.getAuthInfo();
        VerificationPage verificationPage = loginPage.login(authInfo.getLogin(), authInfo.getPassword());
        DataHelper.VerificationCode code = DataHelper.getVerificationCodeFor(authInfo);
        verificationPage.verify(code.getCode());
        dashboardPage = new DashboardPage();
        dashboardPage.waitForDashboard();
    }

    @Test
    void shouldTransferBetweenCards() {
        DataHelper.CardInfo card1 = DataHelper.getFirstCard();
        DataHelper.CardInfo card2 = DataHelper.getSecondCard();

        int balance1Before = dashboardPage.getBalance(card1.getNumber());
        int balance2Before = dashboardPage.getBalance(card2.getNumber());

        dashboardPage.clickDeposit(card1.getNumber());
        TransferPage transferPage = new TransferPage();
        transferPage.transfer(card2.getNumber(), 5000);

        dashboardPage.waitForDashboard();

        int balance1After = dashboardPage.getBalance(card1.getNumber());
        int balance2After = dashboardPage.getBalance(card2.getNumber());

        assertEquals(balance1Before + 5000, balance1After,
                "Баланс карты 0001 должен увеличиться на 5000");
        assertEquals(balance2Before - 5000, balance2After,
                "Баланс карты 0002 должен уменьшиться на 5000");
    }
}