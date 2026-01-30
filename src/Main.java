import dateBase.DateBase;
import dateBase.GenerateID;
import enums.DeliveryStatus;
import enums.PackageType;
import models.Courier;
import models.Delivery;
import models.Package;
import service.CourierService;
import service.DeliveryService;
import service.PackageService;
import serviceImpl.CourierServiceImpl;
import serviceImpl.DeliveryServiceImpl;
import serviceImpl.PackageServiceImpl;


import java.time.LocalDate;
import java.util.Arrays;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        DeliveryService deliveryService = new DeliveryServiceImpl();
        CourierService courierService = new CourierServiceImpl();
        PackageService packageService = new PackageServiceImpl();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit){
            System.out.println("""
                    1.Delivery menu
                    2.Courier menu
                    3.Package menu
                    4.Exit
                    """);
            int choice = scanner.nextInt();
            scanner.nextLine();

            boolean back = false;
            while (!back){
            switch (choice){
                case 1->{
                    System.out.println("""
                            1.Add delivery
                            2.Delete delivery
                            3.Get delivery by status
                            4.Get delivery by courier
                            5.Update delivery status
                            6.Back
                            """);
                    int choice1 = scanner.nextInt();
                    scanner.nextLine();
                    switch (choice1) {
                        case 1 -> {
                            Delivery delivery = new Delivery();
                            System.out.print("Enter address: ");
                            String address = scanner.nextLine();
                            System.out.print("Enter delivery date (yyyy-mm-dd): ");
                            try {
                                LocalDate deliveryDate = LocalDate.parse(scanner.nextLine());
                                delivery.setDeliveryDate(deliveryDate);
                            }catch (Exception e){
                                System.out.println("Not correct date format!");
                                break;
                            }

                            System.out.print("Enter price: ");
                            Double price = scanner.nextDouble();
                            scanner.nextLine();
                            System.out.print("Enter delivery status " + Arrays.toString(DeliveryStatus.values()));
                            try {
                                DeliveryStatus deliveryStatus = DeliveryStatus.valueOf(scanner.nextLine().toUpperCase());
                                delivery.setDeliveryStatus(deliveryStatus);
                            }catch (IllegalArgumentException e){
                                System.out.println("Nor correct status!");
                                break;
                            }

                            delivery.setId(GenerateID.getDeliveryId());
                            delivery.setAddress(address);

                            delivery.setPrice(price);

                            try {
                                delivery.setCourier(DateBase.couriers.get(0));
                                delivery.setaPackage(DateBase.packages.get(0));
                                System.out.println(deliveryService.addDelivery(delivery));
                            }catch (IndexOutOfBoundsException e){
                                System.out.println("First add courier and package!");
                            }

                        }
                        case 2 -> {
                            System.out.print("Enter delivery id: ");
                            Long id = scanner.nextLong();
                            scanner.nextLine();
                            deliveryService.deleteDelivery(id);
                        }
                        case 3 -> {
                            System.out.print("Enter delivery status " + Arrays.toString(DeliveryStatus.values()));
                            DeliveryStatus deliveryStatus = DeliveryStatus.valueOf(scanner.nextLine().toUpperCase());
                            System.out.println(deliveryService.getDeliveryByStatus(deliveryStatus));
                        }
                        case 4->{
                            System.out.print("Enter courier id:  ");
                            Long courierId = scanner.nextLong();
                            scanner.nextLine();
                            System.out.println(deliveryService.getDeliveryByCourier(courierId));
                        }
                        case 5->{
                            System.out.print("Enter delivery id: ");
                            Long deliveryId = scanner.nextLong();
                            scanner.nextLine();
                            System.out.print("Enter new delivery status "+ Arrays.toString(DeliveryStatus.values()));
                            DeliveryStatus deliveryStatus = DeliveryStatus.valueOf(scanner.nextLine().toUpperCase());
                            System.out.println(deliveryService.updateDeliveryStatus(deliveryId,deliveryStatus));
                        }
                        case 6->back=true;
                    }
                    }
                    case 2->{
                    boolean back2 = false;
                    while (!back2){
                        System.out.println("""
                                1.Add courier
                                2.Get available courier
                                3.Get available couriers
                                4.Get all couriers
                                5.Get courier by rating
                                6.Update courier status
                                7.Set courier rating
                                8.Back
                                """);
                        int choice3 = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice3){
                            case 1->{
                                Courier courier = new Courier();
                                System.out.print("Enter full name: ");
                                String fillName = scanner.nextLine();
                                System.out.print("Enter courier rating: ");
                                Double rating = scanner.nextDouble();
                                scanner.nextLine();
                                System.out.print("Courier is available(true/false):");
                                try {
                                    boolean isAvailable = scanner.nextBoolean();
                                    scanner.nextLine();
                                    courier.setAvailable(isAvailable);
                                }catch (Exception e){
                                    System.out.println("Not correct format!");
                                    break;
                                }

                                courier.setId(GenerateID.getCourierId());
                                courier.setFullName(fillName);
                                courier.setRating(rating);

                                System.out.println(courierService.addCourier(courier));
                            }
                            case 2->{
                                System.out.println("Enter is available courier(true/false): ");

                                boolean isA = scanner.nextBoolean();
                                scanner.nextLine();
                                System.out.println(courierService.getAvailableCourier(isA));
                            }
                            case 3->{
                                System.out.println(courierService.getAvailableCouriers());
                            }
                            case 4->
                                System.out.println(courierService.getAllCouriers());
                            case 5->{
                                System.out.print("Enter courier rating: ");
                                double rating = scanner.nextDouble();
                                scanner.nextLine();
                                System.out.println(courierService.getCouriersByRating(rating));
                            }
                            case 6->{
                                System.out.print("Enter courier id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                System.out.print("Is available (true/false): ");
                                boolean isA = scanner.nextBoolean();
                                scanner.nextLine();
                                System.out.println(courierService.upDateCourierStatus(id,isA));
                            }
                            case 7->{
                                System.out.print("Enter courier id: ");
                                Long id = scanner.nextLong();
                                scanner.nextLine();
                                System.out.print("Enter new rating: ");
                                double newRating = scanner.nextDouble();
                                scanner.nextLine();
                                courierService.setCourierRating(id, newRating);
                                System.out.println("Courier rating updated!");
                            }
                            case 8->{
                                back2=true;
                                back=true;
                            }
                        }
                    }

                    }
                    case 3->{
                    boolean back3 = false;
                    while (!back3){
                        System.out.println("""
                                1.Create package
                                2.Sort package by type
                                3.Sort package by weight
                                4.Back
                                """);
                        int choice3 = scanner.nextInt();
                        scanner.nextLine();
                        switch (choice3){
                            case 1->{
                                Package p = new Package();
                                System.out.print("Enter package weight: ");
                                double weight = scanner.nextDouble();
                                scanner.nextLine();
                                System.out.print("Enter package type "+ Arrays.toString(PackageType.values()));
                                PackageType packageType = PackageType.valueOf(scanner.nextLine().toUpperCase());
                                p.setId(GenerateID.getPackageId());
                                p.setWeight(weight);
                                p.setPackageType(packageType);
                                System.out.println(packageService.createPackage(p));
                            }
                            case 2->{
                                System.out.println(packageService.sortPackageByType());
                            }
                            case 3->{
                                System.out.println(packageService.sortPackageByWeight());
                            }
                            case 4->{
                                back3=true;
                                back=true;
                            }
                        }
                    }
                    }
                }
            }
        }
    }
}