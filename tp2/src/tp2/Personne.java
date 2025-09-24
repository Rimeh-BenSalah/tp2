package tp2;

class Personne {
	private String nom;
	private String prenom;
	private int age;
	private String sexe;
	
	public Personne() {
		nom="Med Ben ALI";
		age=30;
	}
	public Personne(String nom,String prenom,int age ,String sexe) {
		this.nom=nom;
		this.prenom=prenom;
		this.age=age;
		this.sexe=sexe;
	}
	public String getNom() {
		return nom;
	}
	public String getPrenom() {
		return prenom;
	}
	public int getAge() {
		return age;
	}
	public String getSexe() {
		return sexe;
	}
	public void Affiche() {
		System.out.println("le nom :"+this.nom+":"+","+"le prenom :"+this.prenom+":"+","+"l'age :"+this.age+":"+","+"le sexe :"+this.sexe);
	}
	public  boolean sameLastName(Personne p) {
		return this.nom==p.nom;
	}

}
