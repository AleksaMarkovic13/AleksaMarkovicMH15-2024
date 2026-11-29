package vezbe6Domaci;

public class Warrior extends Character {



	public Warrior(String name) {
		super(name,50,8);
		// TODO Auto-generated constructor stub
	}

	public void attack(Character defender) {
		int prom=(int)(Math.random()*100);
		if(prom>15) {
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
	
public void takeDamage(int baseDmg) {
		
		health-=(baseDmg*0.8);
		if(!isAlive()) {
			System.out.println(name+" je ubijen\n");
		}
		else {
			System.out.println(toString()+"deo damagea je blokiurano stitom, stanje posle primljenog demaga");
		}
		
	}
	
}
