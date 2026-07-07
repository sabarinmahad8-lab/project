import javax.swing.*;
import java.util.Scanner;

public class Evc_plusProject {


    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int pin = 2222;
        double balance = 100;

        System.out.print("Enter PIN: ");
        int password = input.nextInt();

        if (password == pin) {

            System.out.println("\nEVCPlus");
            System.out.println("1. Itus Haraaga");
            System.out.println("2. Kaarka Hadalka");
            System.out.println("3. Bixi Biilka");
            System.out.println("4. U Wareeji EVCPlus");
            System.out.println("5. Warbixin Kooban");
            System.out.println("6. Salaam Bank");
            System.out.println("7. Maareynta");
            System.out.println("0. Ka Bax");

            int choice = input.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("Haraagaagu waa $" + balance);
                    break;

                case 2:

                    System.out.println("\nKaarka Hadalka");
                    System.out.println("1. Ku Shubo Airtime");
                    System.out.println("2. Ugu Shub Airtime");
                    System.out.println("3. MIFI Packages");

                    int kaar = input.nextInt();

                    switch (kaar) {

                        case 1:

                            System.out.print("Geli lacagta: $");
                            double lacag = input.nextDouble();
                            System.out.print("Geli PIN-kaaga: ");
                            int pin0 = input.nextInt();

                            if (pin0 == pin) {
                                System.out.println("waxaad ku shubaty $5=10GB");
                            }else{
                                System.out.println("pin waa qalad");
                            }

                            if (lacag <= balance) {
                                balance -= lacag;
                                System.out.println("Waxaad ku shubatay $" + lacag);
                                System.out.println("Haraaga Cusub: $" + balance);
                            } else {
                                System.out.println("Haraaga kuma filna.");
                            }

                            break;

                        case 2:

                            System.out.print("Geli lambarka: ");
                            String lambar = input.next();

                            System.out.print("Geli lacagta: $");
                            double lacag2 = input.nextDouble();
                            System.out.print("Geli PIN-kaaga: ");
                            int pin1 = input.nextInt();

                            if (pin1 == pin) {
                                System.out.println("waxaad ku shubaty $5=10GB");
                            }else {
                                System.out.println("pin waa qalad");
                            }

                            if (lacag2 <= balance) {
                                balance -= lacag2;
                                System.out.println("Waxaad $" + lacag2 +
                                        " ugu shubtay " + lambar);
                                System.out.println("Haraaga Cusub: $" +  balance);
                            } else {
                                System.out.println("Haraaga kuma filna.");
                            }

                            break;

                        case 3:

                            System.out.println("\nMIFI Packages");
                            System.out.println("1. Weekly");
                            System.out.println("2. Daily");
                            System.out.println("3. Monthly");

                            int mifi = input.nextInt();

                            switch (mifi) {

                                case 1:
                                    System.out.println("$5 = 10GB");
                                    System.out.print("Geli PIN-kaaga: ");
                                    int pin2 = input.nextInt();

                                    if (pin2 == pin) {
                                        System.out.println("waxaad ku shubaty $5=10GB");
                                    }else{
                                        System.out.println("pin waa qalad");
                                    }

                                        break;

                                case 2:
                                    System.out.println("$1 = 2GB");
                                    System.out.print("Geli PIN-kaaga: ");
                                    int pin3 = input.nextInt();

                                    if (pin3 == pin) {
                                        System.out.println("waxaad ku shubaty $1 = 2GB");
                                    }else{
                                        System.out.println("pin waa qalad");
                                    }
                                    break;

                                case 3:
                                    System.out.println("$10 = 25GB");
                                    System.out.print("Geli PIN-kaaga: ");
                                    int pin4 = input.nextInt();

                                    if (pin4 == pin) {
                                        System.out.println("waxaad ku shubaty $10 = 25GB");
                                    }else{
                                        System.out.println("pin waa qalad");
                                    }
                                    break;

                                default:
                                    System.out.println("Doorasho khaldan.");
                            }

                            break;

                        default:
                            System.out.println("Doorasho khaldan.");
                    }

                    break;

                case 3:

                    System.out.println("Bixi Biilka");
                    System.out.println("1. Post Paid");
                    System.out.println("2. Ku Iibso");

                    int bill = input.nextInt();

                    if (bill == 1) {
                        System.out.println("Post Paid Servics");
                        System.out.println("1.Ogow Billka");
                        System.out.println("2. bixi biilka");
                        System.out.println("3.ka bixi biilka ");

                    } else if (bill == 2) {
                        System.out.print("Geli Aqoonsiga Ganacsiga: ");
                        String ganacsi = input.next();
                        System.out.println("Waad gelisay: " + ganacsi);
                    } else {
                        System.out.println("Doorasho khaldan.");
                    }

                    break;

                case 4:

                    System.out.print("Geli lambarka: ");
                    String number = input.next();

                    System.out.print("Geli lacagta: $");
                    double amount = input.nextDouble();

                    if (amount <= balance) {

                        System.out.print("Geli PIN-kaaga: ");
                        int pin2 = input.nextInt();

                        if (pin2 == pin) {

                            balance -= amount;

                            System.out.println("Waxaad $" + amount +
                                    " u wareejisay " + number);

                            System.out.println("Haraaga Cusub: $" + balance);

                        } else {
                            System.out.println("PIN khaldan.");
                        }

                    } else {
                        System.out.println("Haraaga kuma filna.");
                    }

                    break;

                case 5:

                    System.out.println("Warbixin Kooban");


                    break;

                case 6:

                    System.out.println("Salaam Bank");
                    System.out.println("lama sameyn.");

                    break;

                case 7:

                    System.out.println("Maareynta");
                    System.out.println("1. Bedel PIN");
                    System.out.println("2. Luqadda");

                    int manage = input.nextInt();

                    switch (manage) {

                        case 1:

                            System.out.print("Geli PIN-kii hore: ");
                            int oldPin = input.nextInt();

                            if (oldPin == pin) {

                                System.out.print("Geli PIN Cusub: ");
                                int newPin = input.nextInt();

                                pin = newPin;

                                System.out.println("PIN-ka waa la bedelay.");

                            } else {
                                System.out.println("PIN khaldan.");
                            }

                            break;

                        case 2:

                            System.out.println("1. Somali");
                            System.out.println("2. English");

                            int lang = input.nextInt();

                            if (lang == 1) {
                                System.out.println("Luqadda Somali waa la doortay.");
                            } else if (lang == 2) {
                                System.out.println("Luqadda English waa la doortay.");
                            }

                            break;

                        default:
                            System.out.println("Doorasho khaldan.");
                    }

                    break;

                case 0:

                    System.out.println("Waad ku mahadsan tahay isticmaalka EVCPlus.");
                    break;

                default:

                    System.out.println("Doorasho khaldan.");
            }

        } else {

            System.out.println("PIN khaldan!");
        }

        input.close();
    }


