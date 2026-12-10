package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();
    private static List<Trackable> trackableParcels = new ArrayList<>();

    private static final int STANDARD_BOX_MAX_WEIGHT = 5000;
    private static final int FRAGILE_BOX_MAX_WEIGHT = 2000;
    private static final int PERISHABLE_BOX_MAX_WEIGHT = 3500;

    private static ParcelBox<StandardParcel> standardParcelBox = new ParcelBox<>(STANDARD_BOX_MAX_WEIGHT);
    private static ParcelBox<FragileParcel> fragileParcelBox = new ParcelBox<>(FRAGILE_BOX_MAX_WEIGHT);
    private static ParcelBox<PerishableParcel> perishableParcelBox = new ParcelBox<>(PERISHABLE_BOX_MAX_WEIGHT);

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 4:
                    System.out.println("Введите новое местоположение");
                    String newLocation = scanner.nextLine();
                    reportStatus(newLocation);
                    break;
                case 5:
                    showBoxContent();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("4 — Отследить посылки");
        System.out.println("5 — Показать содержимое коробки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        // Подсказка: спросите тип посылки и необходимые поля, создайте объект и добавьте в allParcels
        System.out.println("Укажите тип посылки: 1 - стандартная, 2 - хрупкая, 3 - скоропортящаяся");
        int parcelType = Integer.parseInt(scanner.nextLine());

        System.out.println("Укажите описание посылки");
        String description = scanner.nextLine();
        System.out.println("Укажите вес посылки");
        int weight = Integer.parseInt(scanner.nextLine());
        System.out.println("Укажите адрес отправления посылки");
        String address = scanner.nextLine();
        System.out.println("Укажите день отправки посылки");
        int sendDay = Integer.parseInt(scanner.nextLine());

        switch (parcelType) {
            case 1:
                StandardParcel standardParcel = new StandardParcel(description, weight, address, sendDay);
                allParcels.add(standardParcel);
                standardParcelBox.addParcel(standardParcel);
                break;
            case 2:
                FragileParcel fragileParcel = new FragileParcel(description, weight, address, sendDay);
                allParcels.add(fragileParcel);
                trackableParcels.add(fragileParcel);
                fragileParcelBox.addParcel(fragileParcel);
                break;
            case 3:
                System.out.println("Укажите срок хранения посылки");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                PerishableParcel perishableParcel = new PerishableParcel(description, weight, address, sendDay,
                        timeToLive);
                allParcels.add(perishableParcel);
                perishableParcelBox.addParcel(perishableParcel);
                break;
            default:
                System.out.println("Неверный тип посылки. Посылка не добавлена.");
        }
    }

    private static void sendParcels() {
        // Пройти по allParcels, вызвать packageItem() и deliver()
        for (Parcel parcel : allParcels) {
            parcel.packageItem();
            parcel.deliver();
        }
    }

    private static void calculateCosts() {
        // Посчитать общую стоимость всех доставок и вывести на экран
        int sum = 0;
        for (Parcel parcel : allParcels) {
            sum = sum + parcel.calculateDeliveryCost();
        }

        System.out.println("Стоимость всех доставок: " + sum);
    }

    private static void reportStatus(String newLocation) {
        for (Trackable parcel : trackableParcels) {
            parcel.reportStatus(newLocation);
        }
    }

    private static void showBoxContent() {
        System.out.println("Введите тип коробки для просмотра ее содержимого:");
        System.out.println("1 - коробка для стандартных посылок, 2 - для хрупких, 3 - для скоропортящихся");
        int boxNumber = Integer.parseInt(scanner.nextLine());

        switch(boxNumber) {
            case 1:
                standardParcelBox.getAllParcels();
                break;
            case 2:
                fragileParcelBox.getAllParcels();
                break;
            case 3:
                perishableParcelBox.getAllParcels();
                break;
            default:
                System.out.println("Неверный номер");
        }
    }

}

