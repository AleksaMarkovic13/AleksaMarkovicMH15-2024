package vezbe7;

public class Zadatak2 {
	public static void main(String[]args) {
		
		int[] niz=new int[10];
		
		for (int i=0;i<10;i++) {
			
			niz[i]=i+1;
		}
		
		for(int j=0;j<10;j++) {
			niz[j]=niz[j]*5;
			System.out.println(niz[j]);
		}
	}
}
