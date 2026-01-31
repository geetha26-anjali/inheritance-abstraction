class Animal {
   void run() {
        System.out.println("Hello");
        }
    }
    class Dog extends Animal{
        Dog() {
            super.run();
        }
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
