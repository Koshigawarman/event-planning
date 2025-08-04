package model;

public class Staff {
	
	private int staffId;
    private String staffName;
    private String staffRole;
    private String staffEmail;
    private String staffPhone;
    
	public int getStaffId() {
		return staffId;
	}
	public void setStaffId(int staffId) {
		this.staffId = staffId;
	}
	
	public String getStaffName() {
		return staffName;
	}
	public void setStaffName(String staffName) {
		this.staffName = staffName;
	}
	
	public String getStaffRole() {
		return staffRole;
	}
	public void setStaffRole(String staffRole) {
		this.staffRole = staffRole;
	}
	
	public String getStaffEmail() {
		return staffEmail;
	}
	public void setStaffEmail(String contactEmail) {
		this.staffEmail = contactEmail;
	}
	
	public String getStaffPhone() {
		return staffPhone;
	}
	public void setStaffPhone(String staffPhone) {
		this.staffPhone = staffPhone;
	}
	
	public Staff(String staffName, String staffRole, String staffEmail, String staffPhone) {
		super();
		this.staffName = staffName;
		this.staffRole = staffRole;
		this.staffEmail = staffEmail;
		this.staffPhone = staffPhone;
	}
	public Staff() {
		
	}


}
