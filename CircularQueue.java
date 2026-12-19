package NetwrokPacketQueue;

public class CircularQueue {

    private packet[] queue;
    private int front;
    private int count;
    private int packetNumber;

    // Constructor
    CircularQueue() {
        queue = new packet[4];
        front = 0;
        count = 0;
        packetNumber = 101;
    }

    // Validate IPv4 address
    private boolean isValidIP(String ip) {

        String[] parts = ip.split("\\.", -1);

        if (parts.length != 4) {
            return false;
        }

        for (String part : parts) {

            if (part.isEmpty()) {
                return false;
            }

            for (int i = 0; i < part.length(); i++) {
                if (!Character.isDigit(part.charAt(i))) {
                    return false;
                }
            }

            try {
                int number = Integer.parseInt(part);

                if (number < 0 || number > 255) {
                    return false;
                }

            } catch (NumberFormatException e) {
                return false;
            }
        }

        return true;
    }

    // Check if queue is empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Check if queue is full
    public boolean isFull() {
        return count == queue.length;
    }

    // Return queue size
    public int size() {
        return count;
    }

    // Return capacity
    public int getCapacity() {
        return queue.length;
    }

    // Return rear index
    public int getRearIndex() {
        if (isEmpty()) {
            return -1;
        }

        return (front + count - 1) % queue.length;
    }

    // Expand capacity
    public void expandCapacity() {

        packet[] newQueue = new packet[queue.length * 2];

        for (int i = 0; i < count; i++) {
            newQueue[i] = queue[(front + i) % queue.length];
        }

        queue = newQueue;
        front = 0;

        System.out.println("Capacity expanded to: "
                + queue.length);
    }

    // Add new packet
    public void enqueue(String sourceIP,
                        String destinationIP,
                        String protocol) {

        if (!isValidIP(sourceIP)
                || !isValidIP(destinationIP)) {
            System.out.println("Invalid IP address!");
            return;
        }

        protocol = protocol.toUpperCase();

        if (!protocol.equals("TCP")
                && !protocol.equals("UDP")
                && !protocol.equals("ICMP")) {
            System.out.println("Invalid protocol!");
            return;
        }

        if (isFull()) {
            expandCapacity();
        }

        String id = "P" + packetNumber++;

        packet newPacket = new packet(
                id, sourceIP, destinationIP, protocol);

        int rear = (front + count) % queue.length;

        queue[rear] = newPacket;
        count++;

        System.out.println("Added: " + id);
    }
    //Remove oldest packet
    public packet dequeue() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return null;
        }

        packet removed = queue[front];

        queue[front] = null;

        front = (front + 1) % queue.length;

        count--;

        System.out.println("Removed: " + removed.packetID);

        return removed;
    }

    // Display all packets in FIFO order
    public void displayAll() {

        if (isEmpty()) {
            System.out.println("Queue is empty!");
            return;
        }

        System.out.println("Waiting packets:");

        for (int i = 0; i < count; i++) {

            int index = (front + i) % queue.length;

            System.out.println(queue[index]);
        }
    }
}
