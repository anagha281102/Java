package Polymorphism;

public class Dog extends Animal{
	
	public static void main(String[] args) {

		public void sound() {
			
		
	}
	}

}


class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class CastingExample {
    public static void main(String[] args) {
        Dog myDog = new Dog();
        Animal myAnimal = myDog; // Upcasting: Dog object is treated as an Animal
        myAnimal.eat(); // Calls the eat() method from Animal
        // myAnimal.bark(); // This would cause a compile-time error as bark() is not in Animal
    }
}