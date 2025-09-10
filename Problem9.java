public class Problem9 {
    static class Animal { void makeSound(){ System.out.println("Animal sound"); } }
    static class Dog extends Animal { void makeSound(){ System.out.println("Bark"); } }
    static class Cat extends Animal { void makeSound(){ System.out.println("Meow"); } }
    public static void main(String[] args) {
        new Dog().makeSound();
        new Cat().makeSound();
    }
}
