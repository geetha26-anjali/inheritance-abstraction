class Animal {
    void Sound() {
        System.out.println("Meow Meow");
        }
    }
    class Mammal extends Animal{
        void Bark() {
            System.out.println("Bow Bow");
        
        }
    }
    class Human extends Mammal {
        void Gender() {
            System.out.println("Female");
        }
    }
    class Main {
        public static void main(String[] args) {
            Mammal ma=new Mammal();
            Human hu=new Human();
            hu.Bark();
            hu.Sound();
            hu.Gender();
        }
    }
