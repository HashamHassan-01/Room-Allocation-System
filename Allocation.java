import java.util.Scanner;

class Room {
    private String room_owner;
    private int room_No;

    public Room(String room_owner, int room_No) {
        this.room_owner = room_owner;
        this.room_No = room_No;
    }

    public void setRoomOwn(String room_owner) {
        this.room_owner = room_owner;
    }

    public String getRoomOwn() {
        return room_owner;
    }

    public void setRoom_No(int room_No) {
        this.room_No = room_No;
    }

    public int getRoom_No() {
        return room_No;
    }

    public void displayRoom() {
        System.out.println("Room Owner: " + room_owner);
        System.out.println("Room Number: " + room_No);
    }
}

class House {
    private String house_No;
    private Room[] rooms;
    private int room_Count;

    public House(String house_No, int size) {
        this.house_No = house_No;
        this.rooms = new Room[size];
        this.room_Count = 0;
    }

    public void addRoom(Room room) {
        if (room_Count < rooms.length) {
            rooms[room_Count] = room;
            room_Count++;
            System.out.println("Room added successfully!");
        } else {
            System.out.println("No more space for rooms.");
        }
    }

    public void displayInfo() {
        System.out.println("\nHouse Number: " + house_No);
        System.out.println("Rooms in this house:");
        if (room_Count == 0) {
            System.out.println("No rooms added yet.");
            return;
        }
        for (int i = 0; i < room_Count; i++) {
            rooms[i].displayRoom();
        }
    }
}

public class Allocation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter House Number: ");
        String house_No = sc.nextLine();

        System.out.print("Enter maximum number of rooms in the house: ");
        int size = sc.nextInt();
        sc.nextLine();

        House h1 = new House(house_No, size);

        while (true) {
            System.out.println("\n1. Add Room");
            System.out.println("2. Display Rooms");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter Room Owner Name: ");
                    String room_owner = sc.nextLine();
                    System.out.print("Enter Room Number: ");
                    int room_No = sc.nextInt();

                    Room room = new Room(room_owner, room_No);
                    h1.addRoom(room);
                    break;

                case 2:
                    h1.displayInfo();
                    break;

                case 3:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }
}
