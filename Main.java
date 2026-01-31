package Main;

public class Main {

	public static void main(String[] args) {
		
		    Pet pet = new Pet("Oreo", "Dog", 3);
	        Pet pet2 = new Pet("Baka", "Cow", 2);

	        Veterinarian vet = new Veterinarian("Dr. Ana", "Small Animals", 8);
	        
	        Veterinarian vet2 = new Veterinarian(" Dr. Alexander", "Big Animals", 10);

	        System.out.println("Normal");
	        pet.printInfo();
	        
	        pet.play();
	        pet.play();
	        
	        pet.printInfo();
	        
	        vet.treatPet(pet);
	        
	        pet.printInfo();
	       
	       
	     
            System.out.println(" ");
	        System.out.println("Total Pets: " + Pet.getTotalPets());
	        System.out.println("Total Veterinarians: " + Veterinarian.getTotalVeterinarians());

	}

}
