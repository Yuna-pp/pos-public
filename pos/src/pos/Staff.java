package pos;

public class Staff {
	private String name;
	private int ID;
	
	public Staff (String name, int ID) {
		this.name = name;
		this.ID = ID;
	}
	
	public void setName(String n) {
		this.name = n;
		
	}
	
	public void setID(int i) {
		this.ID = i;
	}
	
	public String getName() {
		return name;
	}
	
	public int getID() {
		return ID;
	}
}
