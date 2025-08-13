package exemple;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class A1Test {
    private MainPage mainPage;

    @BeforeEach
    public void testSetUp() {
        mainPage = new MainPage();
    }

    @ParameterizedTest
    @MethodSource("provideTestData")
    public void thirdTest(String email, String expectedMessage) {
        mainPage.open();
        mainPage.clickAcceptCookies();
        mainPage.scrollToEmailInput();
        mainPage.typeToEmailInput(email);
        mainPage.clickEmailConfirmButton();
        assertEquals(expectedMessage, mainPage.getSubscriptionStatusText(), "Сообщение о подписке не соответствует ожидаемому");
    }

    private static Stream<Arguments> provideTestData() {
        return Stream.of(
                Arguments.of("kjhk@tut.by", "Вы подписались\nВы успешно подписались на нашу новостную рассылку."),
                Arguments.of("kjhk", "Ошибка заполнения\nПроверьте указанный email.")
        );
    }

    @AfterEach
    public void tearDown() {
        DriverSingleton.closeDriver();
    }
}
