package ru.yandex.practicum;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.FragileParcel;
import ru.yandex.practicum.delivery.PerishableParcel;
import ru.yandex.practicum.delivery.StandardParcel;

public class DeliveryCostTest {

    @Test
    public void shouldCountStandard() {
        StandardParcel standardParcel = new StandardParcel("посылка1", 50, "Москва", 1);
        assertEquals(100, standardParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCountPerishable() {
        PerishableParcel perishableParcel = new PerishableParcel("посылка2", 50, "Москва", 1, 10);
        assertEquals(150, perishableParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCountFragile() {
        FragileParcel fragileParcel = new FragileParcel("посылка3", 50, "Москва", 1);
        assertEquals(200, fragileParcel.calculateDeliveryCost());
    }

    @Test
    public void shouldCountForMinWeight() {
        StandardParcel standardParcelLight = new StandardParcel("посылка4", 1, "Москва", 1);
        assertEquals(2, standardParcelLight.calculateDeliveryCost());
    }
}
