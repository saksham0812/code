class Generate extends Thread {
    int num;

    public void run() {
        for(int i = 1; i <= 10; i++) {
            num = (int)(Math.random() * 100);
            System.out.println("Generated: " + num);

            if(num % 2 == 0)
                new Square(num).start();
            else
                new Cube(num).start();

            try { Thread.sleep(1000); } catch(Exception e) {}
        }
    }
}

class Square extends Thread {
    int n;
    Square(int n) { this.n = n; }

    public void run() {
        System.out.println("Square: " + (n * n));
    }
}

class Cube extends Thread {
    int n;
    Cube(int n) { this.n = n; }

    public void run() {
        System.out.println("Cube: " + (n * n * n));
    }
}

public class TextThread {
    public static void main(String[] args) {
        new Generate().start();
    }
}

