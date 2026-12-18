public class Interface {
    interface Human {
        public void humanSound();
    }

    class Epan implements Human{
        public void humanSound() {
            System.out.println("Halo");
        }

        public void sleep() {
            System.out.println("I sleep 2 hours a day");
        }
    }

    class Main {
        public static void main(String[] args) {
            Human Epan = new Human();
            Epan.humanSound();
            Epan.sleep();
        }
    }
}
