package opps_concepts;


class Admin {

	

	String Admin(String readpermission, String writepermission, String executepermission) {
		String rolls = readpermission + writepermission + executepermission;
		return rolls;
	}
        
	int Admin(int readmode, int writemode) {
		int rolls = readmode + writemode;
		return rolls;
	}
	  
	int Admin(int readmode) {
		int rolls = readmode;
		return rolls;
	

}
	
}




public class OverloadingDemo {

	public static void main(String[] args) {
		Admin admin = new Admin();
		int result = admin.Admin(1);
		System.out.println("admin mode"+result);
		int temp = admin.Admin(0, 1);
		System.out.println("admin "+temp);//+ = concatination
		String values =	admin.Admin("read\t", "write\t", "execute\t");
		System.out.println("admin "+values);
			
		
	}

}
