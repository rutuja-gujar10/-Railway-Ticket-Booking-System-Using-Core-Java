package RailwayTicketBooking;

public class Passenger {
	private String name;
	private int age;
	private int seatNumber;

	public Passenger(String name, int age, int seatNumber) {
		this.name = name;
		this.age = age;
		this.seatNumber = seatNumber;
	}

	public String getName() {
		return name;
	}

	public int getAge() {
		return age;
	}

	public int getSeatNumber() {
		return seatNumber;
	}

	@Override
	public String toString() {
		return "Passenger [Name=" + name + ", Age=" + age + ", Seat=" + seatNumber + "]";
	}

}
