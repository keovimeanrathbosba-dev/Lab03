package lab06;

abstract class Transport {
	double distance;
	Transport() {
		this.distance = 0;
	}
	Transport(double distance) {
		this.distance = distance;
	}
	abstract double calculate_fare();
		public void display_fare() {
			System.out.println(getClass().getSimpleName()
					+ "| Distance: " + distance + " km" + "| Fare: $" + calculate_fare());
		}
}
class BusTransport extends Transport {
	BusTransport(double distance) {
		super(distance);
	}
	public double calculate_fare() {
		return distance * 1.5;
	}
}
class MetroTransport extends Transport {
	MetroTransport(double distance) {
		super(distance);
	}
	public double calculate_fare() {
		return 10 + (distance * 2);
	}
}
class TaxiTransport extends Transport {
	TaxiTransport(double distance) {
		super(distance);
	}
	public double calculate_fare() {
		return 20 + (distance * 5);
	}
}
public class exercise9 {
	public static void main(String[] args) {
		BusTransport bt = new BusTransport(1.5);
		bt.display_fare();
		
		MetroTransport mt = new MetroTransport(5);
		mt.display_fare();
		
		TaxiTransport tt = new TaxiTransport(2.5);
		tt.display_fare();
	}
}