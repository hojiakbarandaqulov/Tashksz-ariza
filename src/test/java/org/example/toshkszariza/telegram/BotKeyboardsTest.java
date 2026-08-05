package org.example.toshkszariza.telegram;

import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class BotKeyboardsTest {

    @Test
    void adminMenuDoesNotContainPendingApplicationsButton() {
        String menu = BotKeyboards.mainMenu(true, true).toString();

        assertThat(menu)
                .doesNotContain("Kutilayotgan arizalar")
                .contains("Xabar yuborish", "7 kunlik hisobot", "Hududimni o'zgartirish");
        assertThat(BotKeyboards.mainMenu(false).toString()).doesNotContain("Hududimni o'zgartirish");
    }

    @Test
    void draftMenuDoesNotAskForPhone() {
        String menu = BotKeyboards.draftConfirmation().toString();

        assertThat(menu)
                .doesNotContain("Telefon")
                .contains("Ariza", "Hudud", "Yuborish");
    }
}
