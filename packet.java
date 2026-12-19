package NetwrokPacketQueue;

public class packet {


        String packetID;
        String sourceIP;
        String destinationIP;
        String protocol;

        public packet(String packetID, String sourceIP,
                      String destinationIP, String protocol) {

            this.packetID = packetID;
            this.sourceIP = sourceIP;
            this.destinationIP = destinationIP;
            this.protocol = protocol;
        }

        @Override
        public String toString() {

            return packetID
                    + " | Source: " + sourceIP
                    + " | Destination: " + destinationIP
                    + " | Protocol: " + protocol;
        }
    }

