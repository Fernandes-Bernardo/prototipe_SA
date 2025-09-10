package entities;

public class Sala {
	private int number;
	private boolean reserved;
	public Sala(int number, boolean reserved) {
		super();
		this.number = number;
		this.reserved = reserved;
	}
	
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public boolean isReserved() {
		return reserved;
	}
	public void setReserved(boolean reserved) {
		this.reserved = reserved;
	}
	
	@Override
	public String toString() {
		
		if(reserved == false) {
		return "Sala [numero " + number + ", nao reservada"  + "]";
		} else {
			return "Sala [numero " + number + ", reservada"  + "]";
		}
	}
}
