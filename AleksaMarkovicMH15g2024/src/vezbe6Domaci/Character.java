package vezbe6Domaci;


public abstract class Character {
	protected String name;
	protected int health;
	protected int baseDmg;
	
	
	
	public Character(String name,int health,int baseDmg) {
		super();
		this.name = name;
		this.health=health;
		this.baseDmg=baseDmg;
	}



	public void attack(Character defender) {
		int prom=(int)(Math.random()*100);
		if(prom>25) {
			System.out.println(name+" :Uspesan pokusaj napada");
			defender.takeDamage(baseDmg);
		}
		else {
			System.out.println(name+ " :Neuspesan pokusaj napada");
		}
		if(defender.isAlive()) {
			defender.retaliate(this);
		}
		
	}
	
	public void retaliate(Character attacker) {
		int prom=(int)(Math.random()*100);
		if(prom>40) {
		System.out.println(toString()+"se uspesno osvetio");
		attacker.takeDamage(baseDmg);
		}
		else {
			System.out.println(name+" Neuspesan pokusaj osvete");
		}
	}
	
	public boolean isAlive() {
		
		return (health>0); 
	}
			
		
	
	
	public void takeDamage(int baseDmg) {
		
		health-=baseDmg;
		if(!isAlive()) {
			System.out.printf("%s je ubijen\n",name);
		}
		else {
		System.out.println(toString()+"je stanje posle primljenog demaga");
		}
	}
	
	@Override
	public String toString() {
		
		return String.format("%s sa: %d healtha i base damageom: %d ",name,health,baseDmg);
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getHealth() {
		return health;
	}
	public void setHealth(int health) {
		this.health = health;
	}
	public int getBaseDmg() {
		return baseDmg;
	}
	public void setBaseDmg(int baseDmg) {
		this.baseDmg = baseDmg;
	}
	
	
	
	
	
}
