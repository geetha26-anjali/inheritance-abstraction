class Animal {
    void eat() {
        System.out.println("the wild animals");
    }
}
class Dog extends Animal {
    void bark() {
        System.out.println("Dog barks");
    }
}
class Cat extends Animal {
    void meow() {
        System.out.println("Cat meows");
    }
}
class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.eat();   
        dog.bark();  
        System.out.println();
        Cat cat = new Cat();
        cat.eat();    
        cat.meow();   
    }
}
