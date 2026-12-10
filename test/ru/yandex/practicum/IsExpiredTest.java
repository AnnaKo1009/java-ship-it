package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.PerishableParcel;

public class IsExpiredTest {

   private static PerishableParcel perishableParcel;

    @BeforeAll
    static void beforeAll() {
        perishableParcel = new PerishableParcel("посылка1", 50, "Москва", 1, 10);
    }

    @Test
    public void shouldBeTrue() {
        assertTrue(perishableParcel.isExpired(16));
    }

    @Test
    public void shouldBeFalse() {
       assertFalse(perishableParcel.isExpired(3));
    }

    @Test
    public void shouldBeFalseOnBorder() {
        assertFalse(perishableParcel.isExpired(11));
    }

}
