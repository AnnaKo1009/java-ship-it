package ru.yandex.practicum;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.ParcelBox;
import ru.yandex.practicum.delivery.StandardParcel;

import static org.junit.jupiter.api.Assertions.*;

public class AddParcelToBoxTest {
    private final int MAX_WEIGHT = 100;
    private ParcelBox<StandardParcel> parcelBox;

    @BeforeEach
     void beforeEach() {
        parcelBox = new ParcelBox<>(MAX_WEIGHT);
    }

    @Test
    public void shouldAddParcelWhenWeightIsLess() {
        StandardParcel lightParcel = new StandardParcel("посылка1", 30, "Москва", 1);
        parcelBox.addParcel(lightParcel);
        assertEquals(1, parcelBox.getParcelsCount());
        assertEquals(30, parcelBox.getCurrentWeight());
    }

    @Test
    public void shouldNotAddParcelWhenWeightIsMore() {
        StandardParcel heavyParcel = new StandardParcel("посылка2", 150, "Москва", 1);
        parcelBox.addParcel(heavyParcel);
        assertEquals(0, parcelBox.getParcelsCount());
        assertEquals(0, parcelBox.getCurrentWeight());

    }

    @Test
    public void shouldAddParcelWhenWeightEqualsMax() {
        StandardParcel borderWeightParcel = new StandardParcel("посылка3", 100, "Москва", 1);
        parcelBox.addParcel(borderWeightParcel);
        assertEquals(1, parcelBox.getParcelsCount());
        assertEquals(100, parcelBox.getCurrentWeight());
    }

}
