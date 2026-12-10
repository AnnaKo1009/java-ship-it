package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox<T extends Parcel> {
    protected int maxWeight;
    protected int currentWeight;
    protected List<T> parcelsList = new ArrayList<>();

    public ParcelBox(int maxWeight) {
        this.maxWeight = maxWeight;
    }

    public void addParcel(T parcel) {
        if (currentWeight + parcel.weight > maxWeight) {
            System.out.println("Превышен максимальный вес посылок в коробке, посылка не добавлена.");
        } else {
            parcelsList.add(parcel);
            currentWeight = currentWeight + parcel.weight;
            System.out.println("Посылка добавлена в коробку");
        }
    }

    public void getAllParcels() {
        if (parcelsList.isEmpty()) {
            System.out.println("В коробке этого типа еще нет посылок");
        } else {
            System.out.println("В выбранном типе коробки содержатся следующие посылки:");
            for (T parcel : parcelsList) {
                System.out.println(parcel.description);
            }
        }
    }

    public int getCurrentWeight() {
        return currentWeight;
    }

    public int getParcelsCount() {
        return parcelsList.size();
    }
}
