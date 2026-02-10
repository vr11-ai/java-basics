import java.util.Scanner;

interface Switchable {
    void turnOn();
    void turnOff();
}

interface Connectable {
    void connectToWiFi(String networkName);
}
class SmartLight implements Switchable, Connectable {
    private String deviceName;

    public SmartLight(String name) {
        this.deviceName = name;
    }

    public void turnOn() {
        System.out.println(deviceName + " is now glowing bright.");
    }

    
    public void turnOff() {
        System.out.println(deviceName + " is now off.");
    }

    
    public void connectToWiFi(String networkName) {
        System.out.println(deviceName + " successfully connected to: " + networkName);
    }
}
	
class SmartFan implements Switchable, Connectable {
    private String deviceName;

    public SmartFan(String name) {
        this.deviceName = name;
    }

    
    public void turnOn() {
        System.out.println(deviceName + " is spinning at speed 3.");
    }

    
    public void turnOff() {
        System.out.println(deviceName + " has stopped spinning.");
    }

    
    public void connectToWiFi(String networkName) {
        System.out.println(deviceName + " linked to smart home network: " + networkName);
    }
}


public class SmartHomeManager {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        SmartLight livingRoomLight = new SmartLight("Living Room Light");
        SmartFan bedroomFan = new SmartFan("Bedroom Fan");

        System.out.println("Welcome to the Smart Home Controller");
        
        boolean running = true;
        while (running) {
            System.out.println("\nSelect a device to control:");
            System.out.println("1. Light (" + livingRoomLight.getClass().getSimpleName() + ")");
            System.out.println("2. Fan (" + bedroomFan.getClass().getSimpleName() + ")");
            System.out.println("3. Exit");
            System.out.print("Choice: ");
            
            int deviceChoice = input.nextInt();
            input.nextLine();

            if (deviceChoice == 3) {
                running = false;
                System.out.println("Shutting down controller...");
                break;
            }
            Switchable device;
            Connectable wifiDevice;

            if (deviceChoice == 1) {
                device = livingRoomLight;
                wifiDevice = livingRoomLight;
            } else if (deviceChoice == 2) {
                device = bedroomFan;
                wifiDevice = bedroomFan;
            } else {
                System.out.println("Invalid device selection.");
                continue;
            }

            System.out.println("\nSelect Action:");
            System.out.println("1. Turn On\n2. Turn Off\n3. Connect to WiFi");
            System.out.print("Choice: ");
            int action = input.nextInt();
            input.nextLine(); 

            switch (action) {
                case 1:
                    device.turnOn();
                    break;
                case 2:
                    device.turnOff();
                    break;
                case 3:
                    System.out.print("Enter WiFi SSID: ");
                    String ssid = input.nextLine();
                    wifiDevice.connectToWiFi(ssid);
                    break;
                default:
                    System.out.println("Invalid action.");
            }
        }
        input.close();
    }
}