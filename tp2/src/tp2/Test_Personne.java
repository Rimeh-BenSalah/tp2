package tp2;

public class Test_Personne {

	public static void main(String[] args) {
		Personne p1=new Personne();
		/*String nom=p1.getNom();
		int age=p1.getAge();
		System.out.println(" le nom du p1: " + nom);
		System.out.println(" l'age du p1 : " + age);*/
		Personne p2=new Personne("rim","salah",25,"feminin");
		p1.Affiche();
		p2.Affiche();
		if(p1.sameLastName(p2)) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
		if(p1.getAge()>p2.getAge()) { 
			System.out.println(p1.getNom());
		}
		else {
			System.out.println(p2.getNom());
		}
		
	}

}
