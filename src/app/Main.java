// Community Eco Points Tracker Application

import java.util.Scanner;

public class Main{
    public static void main(String[] args){

        Scanner scanner = new Scanner(System.in);

        Household household = new Household("HH001", "Ahmed", "Hyderabad");

        while(true){

            System.out.println("Welcome to Community EcoPoints tracker!");
            System.out.print("Enter material : ");
            String material = scanner.nextLine();
            if(material.equalsIgnoreCase("exit")){
                System.out.println("Thank You :)");
                break;
            }
            System.out.print("Enter weight in kg: ");
            double weight = scanner.nextDouble();
            scanner.nextLine();
            RecyclingEvent event = new RecyclingEvent(material, weight);
            household.addRecyclingEvent(event);

            System.out.println("Thank you for your recycling effort, here's your activity summary: ");
            System.out.println("Material Type: "+ event.getMaterial());
            System.out.println("Weight: "+ event.getWeight());
            System.out.println("Points acquired: "+ event.ecoPoints(weight));

        }
        scanner.close();

    }
}