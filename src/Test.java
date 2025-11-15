class Animal {
    void sound() { System.out.println("Animal sound"); }
}
    class Dog extends Animal {
        void sound() { System.out.println("Dog barks"); }
    }
    public  class Test {
        public static void main(String[] args) {
            Animal a = new Dog(); // Upcasting
            a.sound(); // Outputs: Dog barks (runtime decision)
        }
    }



