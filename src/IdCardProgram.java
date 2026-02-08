class IdDetails {
	private double salary;
	private String name;
	private int EmpId;
	
	public void setSalary(double amount) {
		if(amount > 0) {
			salary = amount;
		}
	}
	
	public double getSalary() {
		return salary;
	}
	
	public void setEmpId(int id) {
		if(id > 0) {
			EmpId = id;
		}
	}
	
	public int getId() {
		return EmpId;
	}
	
	public void setName(String name) {
		if(name.length() > 0) {
			name = name;
		}
	}
	
	public String getName() {
		return name;
	}
	
	
}






public class IdCardProgram {

	public static void main(String[] args) {
		IdDetails obj = new IdDetails();
		
		

	}

}
