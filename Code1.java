class Animal {
    void Sound() {
        System.out.println("Meow Meow");
        }
    }
    class Dog extends Animal{
        void Bark() {
            System.out.println("Bow Bow");
        
        }
    }
    class Main {
        public static void main(String[] args) {
            Dog dg=new Dog();
            dg.Bark();
            dg.Sound();
        }
    }
