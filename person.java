package has_relationship;

public class person {
	String f_name;
	String l_name;
	String dob;
	adhar a=new adhar(727245474738l,"chennai");
	person(String f_name,String l_name,String dob){
		
		
			this.f_name=f_name;
			this.l_name=l_name;
			this.dob=dob;
		}
		void display() {
			System.out.println("First name:"+f_name);
			System.out.println("Last name:"+l_name);
			System.out.println("dob:"+dob);
			System.out.println(a.adhar);
		}
	}


