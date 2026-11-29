package vezbe6Domaci;

public class Testing {
	
	
	
	public static void main(String[]args) {
		
		Character p1=new Warrior("ratnik");
		Character p2=new Archer("strelac");
		int brojac=0;
		while(p1.isAlive()&&p2.isAlive()) {
			if(brojac%2==0)p1.attack(p2);
			else {p2.attack(p1);}
			brojac++;
		}
		
		if(p1.isAlive()) {
			
			System.out.println(p1.toString()+" je zvanicni pobednik!!!");
		}
		else {
			System.out.println(p2.toString()+" je zvanicni pobednik!!!");
		}
	}
	
}
