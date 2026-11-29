package vezbe6Domaci;

public class Archer extends Character {

	
	public Archer(String name) {
		super(name,40,10);
		// TODO Auto-generated constructor stub
	}



	public void retaliate(Character attacker) {
		int prom=(int)(Math.random()*100);
		if(prom>30) {
			System.out.println(name+" :Uspesan pokusaj osvete");
			attacker.takeDamage(baseDmg);
		}
		else {
			System.out.println(name+" :Neuspesan pokusaj osvete");
		}
	}
	
}
