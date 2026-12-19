package NetwrokPacketQueue;

public class main {
    public static void main(String[] args) {
        CircularQueue element = new CircularQueue();

        System.out.println("STEP 1: Empty Queue");

            System.out.println("Size: " + element.size());
            System.out.println("Empty: " + element.isEmpty());

            element.dequeue();

            //  Enqueue P101-P104

            System.out.println("\nSTEP 2: Enqueue Packets");

        element.enqueue("192.168.1.10",
                "192.168.1.20", "TCP");

        element.enqueue("192.168.1.11",
                    "192.168.1.21", "UDP");

        element.enqueue("192.168.1.12",
                    "192.168.1.22", "ICMP");

        element.enqueue("192.168.1.13",
                    "192.168.1.23", "TCP");

            System.out.println("Size: " + element.size());
            System.out.println("Full: " + element.isFull());


            //  Dequeue Twice

            System.out.println("\nSTEP 3: Dequeue Twice");

        element.dequeue();
        element.dequeue();

            System.out.println("Size: " + element.size());


            //  Enqueue P105 and P106

            System.out.println("\nSTEP 4: Enqueue P105 and P106");

        element.enqueue("192.168.1.14",
                    "192.168.1.24", "UDP");

        element.enqueue("192.168.1.15",
                    "192.168.1.25", "TCP");

            System.out.println("Front: 2");
            System.out.println("Rear: " + element.getRearIndex());
            System.out.println("Size: " + element.size());


            //  Enqueue P107

            System.out.println("\nSTEP 5: Enqueue P107");

        element.enqueue("192.168.1.16",
                    "192.168.1.26", "ICMP");

            System.out.println("Size: " + element.size());
            System.out.println("Capacity: " + element.getCapacity());


            // Display All Packets

            System.out.println("\nSTEP 6: Display All Packets");

        element.displayAll();

            System.out.println("\nDequeue All Packets:");

            while (!element.isEmpty()) {
                element.dequeue();
            }

            System.out.println("Size: " + element.size());
            System.out.println("Empty: " + element.isEmpty());


            //  Separate Expansion Test

            System.out.println("\nSTEP 7: Expansion Test");

        CircularQueue element2 =
                    new CircularQueue();

        element2.enqueue("192.168.1.10",
                    "192.168.1.20", "TCP");

        element2.enqueue("192.168.1.11",
                    "192.168.1.21", "UDP");

            System.out.println("\nBefore Expansion:");

            System.out.println("Size: " + element2.size());
            System.out.println("Capacity: " + element2.getCapacity());

        element2.expandCapacity();

            System.out.println("\nAfter Expansion:");

            System.out.println("Size: " + element2.size());
            System.out.println("Capacity: " + element2.getCapacity());

        element2.displayAll();
        }
    }

