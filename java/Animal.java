
    class Animal{
        void eat(){
            System.out.println("eating...");
        }

    }
    class Dog extends Animal{
        void bark(){
            System.out.println("barking...");
        }
    }
    // Single Inheritance
    class SingleInheritence{
        public static void main(String[] args){
            Dog d = new Dog();
            d.bark();
            d.eat();
        }
    }
    // Multilevel Inheritance
    class BabyDog extends Dog{
        void weep(){
            System.out.println("Weeping");
        }
    }
    class MInheritance{
        public static void main(String[] args){

            BabyDog d = new BabyDog();
            d.weep();
            d.bark();
            d.eat();
        }
    }

    // Hierarchical Inheritance
    class Cat extends Animal{
        void meow(){
        System.out.println("Meowing");
        }
    }
    class HInheritance{
        public static void main(String[] args){
            Cat c = new Cat();
            c.meow();
            c.eat();
            }
    }
