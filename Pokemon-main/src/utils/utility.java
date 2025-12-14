package utils;

public class utility {
	
	public static int randomNumber() {
	 double rand = Math.random()*100;
	 int n = (int) rand;
	 
	 return n;
	}
	
	public static int generateDamage(int min, int max) {
		int damage = min + (int) (Math.random() * (max - min + 1));
		return damage;
	}
	
	public static void randomInactivityLine (String nome) {
		int rand = 1+ (int) (Math.random()* (3));
		
	if (rand==1) {
		System.out.println(""+ nome+" non capisce quale attacco eseguire!");
	}
	if (rand ==2) {
		System.out.println(""+nome+" non reagisce!");
	}
	if (rand ==3) {
		System.out.println(""+nome+" è distratto!");
	}
	else {
		System.out.println(""+ nome+ " non fa nulla!");
	}
	}

}
