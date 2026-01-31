package Main;

import java.util.ArrayList;
import java.util.List;

public class Veterinarian {
	
    private static int totalVeterinarians = 0;

    private String name;
    private String specialization;
    private int yearsOfExperience;
    private int stressLevel;
    private List<Pet> pets;

    public Veterinarian(String name, String specialization, int yearsOfExperience) {
        this.name = name;
        this.specialization = specialization;
        this.yearsOfExperience = yearsOfExperience;
        this.stressLevel = 50;
        this.pets = new ArrayList<>();
        totalVeterinarians++;
    }

    public void treatPet(Pet pet) {

        pet.assignVeterinarian(this);
        if (!pets.contains(pet)) {
            pets.add(pet);
        }

        pet.setHealthLevel(pet.getHealthLevel() + 25);
        pet.setHungerLevel(pet.getHungerLevel() - 10);

        if (pet.getHealthLevel() == 100) {
            stressLevel -= 10;
        }
    }

    public String getName() {
        return name;
    }

    public static int getTotalVeterinarians() {
        return totalVeterinarians;
    }

    
        void printInfo() {
        	
               System.out.println("VETERINARIAN INFORMATION");
               System.out.println("Name                : " + name);
               System.out.println("Specialization      : " + specialization);
               System.out.println("Years of Experience : " + yearsOfExperience);
               System.out.println("Stress Level        : " + stressLevel);
               System.out.println("Pets Assigned       : " + pets.size());
    }
}


