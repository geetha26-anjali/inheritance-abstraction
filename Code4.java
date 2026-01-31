class Animal {
    void Sound() {
        System.out.println("Hello");
        }
    }
    class Dog extends Animal{
        @Override
        void Sound() {
            System.out.println("Hi");
        
        }
    }
    class Main {
        public static void main(String[] args) {
            Dog dg=new Dog();
            dg.Sound();
        }
    }
