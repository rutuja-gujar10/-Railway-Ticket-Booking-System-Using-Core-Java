package RailwayTicketBooking;

public class Train {
	private Passenger[] seats;

	public Train(int totalSeats) {
		seats = new Passenger[totalSeats];
	}

	// Show available seats
	public void showAvailableSeats() {
		System.out.println("Available Seats:");
		for (int i = 0; i < seats.length; i++) {
			if (seats[i] == null) {
				System.out.print((i + 1) + " ");
			}
		}
		System.out.println();
	}

	// Book seat
	public void bookSeat(String name, int age, int seatNumber) throws SeatNotAvailableException {
		if (seatNumber < 1 || seatNumber > seats.length) {
			throw new SeatNotAvailableException("Invalid seat number!");
		}
		if (seats[seatNumber - 1] != null) {
			throw new SeatNotAvailableException("Seat already booked!");
		}
		seats[seatNumber - 1] = new Passenger(name, age, seatNumber);
		System.out.println("Seat booked successfully!");
	}

	// Cancel seat
	public void cancelSeat(int seatNumber) throws SeatNotAvailableException {
		if (seatNumber < 1 || seatNumber > seats.length) {
			throw new SeatNotAvailableException("Invalid seat number!");
		}
		if (seats[seatNumber - 1] == null) {
			throw new SeatNotAvailableException("Seat not booked yet!");
		}
		seats[seatNumber - 1] = null;
		System.out.println("Seat cancelled successfully!");
	}

	// Display booked tickets
	public void displayBookedTickets() {
		System.out.println("Booked Tickets:");
		for (Passenger p : seats) {
			if (p != null) {
				System.out.println(p);
			}
		}
	}
}