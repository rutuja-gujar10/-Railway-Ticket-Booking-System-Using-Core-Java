package RailwayTicketBooking;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Train train = new Train(20); // 20 seats

		while (true) {
			System.out.println("\n--- Railway Ticket Booking System ---");
			System.out.println("1. Check Available Seats");
			System.out.println("2. Book Seat");
			System.out.println("3. Cancel Seat");
			System.out.println("4. Display Booked Tickets");
			System.out.println("5. Exit");
			System.out.print("Enter choice: ");

			int choice = sc.nextInt();
			try {
				switch (choice) {
				case 1:
					train.showAvailableSeats();
					break;
				case 2:
					System.out.print("Enter Name: ");
					String name = sc.next();
					System.out.print("Enter Age: ");
					int age = sc.nextInt();
					System.out.print("Enter Seat Number: ");
					int seatNumber = sc.nextInt();
					train.bookSeat(name, age, seatNumber);
					break;
				case 3:
					System.out.print("Enter Seat Number to Cancel: ");
					int cancelSeat = sc.nextInt();
					train.cancelSeat(cancelSeat);
					break;
				case 4:
					train.displayBookedTickets();
					break;
				case 5:
					System.out.println("Exiting... Thank you!");
					sc.close();
					return;
				default:
					System.out.println("Invalid choice!");
				}
			} catch (SeatNotAvailableException e) {
				System.out.println(" Error: " + e.getMessage());
			}
		}
	}
}