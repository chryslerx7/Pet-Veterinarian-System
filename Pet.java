package Main;

public class Pet {
	
	private static int totalPets = 0;
	
	    private String name;
	    private String species;
	    private int age;
	    private int healthLevel;
	    private int hungerLevel;
	    private int treatmentCount;
	    private Veterinarian veterinarian;
	    
    public Pet(String name, String species, int age) {
    	 this.name = name;
         this.species = species;
         this.age = age;
         this.healthLevel = 70;
         this.hungerLevel = 40;
         this.treatmentCount = 0;
         this.veterinarian = null;
         totalPets++;
    }
    
    public void play() {
    	hungerLevel += 10;
    	healthLevel -= 5;
    }
    
    public void getSick() {
    	healthLevel -= 20;
    	treatmentCount++;
    }
    
    public void assignVeterinarian(Veterinarian vet) {
    	this.veterinarian = vet;
    }
    
    public int getHealthLevel() {
    	return healthLevel;
    }
    
    public void setHealthLevel(int healthLevel) {
    	if(healthLevel > 100) {
    		this.healthLevel = 100;
    	} else {
    		this.healthLevel = healthLevel;
    	}
    }
    
    public int getHungerLevel() {
    	return hungerLevel;
    }
    
    public void setHungerLevel(int hungerLevel) {
    	this.hungerLevel = hungerLevel;
    }
    
    public static int getTotalPets() {
    	return totalPets;
    }
    
        void printInfo() {
        String vetName = (veterinarian != null) ? veterinarian.getName() : "None";
        
               System.out.println("PET INFORMATION");  	
               System.out.println("Name           : " + name);
               System.out.println("Species        : " + species);
               System.out.println("Age            : " + age);
               System.out.println("Health Level   : " + healthLevel);
               System.out.println("Hunger Level   : " + hungerLevel);
               System.out.println("Treatment Count: " + treatmentCount);
               System.out.println("Veterinarian   : " + vetName);

     }
    
}
