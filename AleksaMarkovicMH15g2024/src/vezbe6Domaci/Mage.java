package vezbe6Domaci;

public class Mage extends Character {

	

	public Mage(String name) {
		super(name,30,15);
		// TODO Auto-generated constructor stub
	}



	public void attack(Character defender) {
		int prom=(int)(Math.random()*100);
		if(prom>35) {
			System.out.println(name+" :Uspesan pokusaj napada");
			defender.takeDamage(baseDmg);
		}
		else {
			System.out.println(name+" :Neuspesan pokusaj napada");
		}
		if(defender.isAlive()) {
			defender.retaliate(this);
		}
	}
	
	public void retaliate(Character attacker) {
		int prom=(int)(Math.random()*100);
		if(prom>35) {
			System.out.println(toString()+"se uspesno osvetio");
			attacker.takeDamage(baseDmg);
		}
		else {
			System.out.println(name+" :Neuspesan pokusaj osvete");
		}
	}
	
}
