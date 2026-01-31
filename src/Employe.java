import java.util.List;
import java.util.ArrayList;

class Employer {
    private String nom;
    private double Salaire;

    public Employer(String nom, double salaire) {
        this.nom = nom;
        this.Salaire = salaire;
    }
    
    public String getNom() {
    return nom;
    }

    public void setNom(String nom){
        this.nom = nom;
    }

    public double getSalaire() {
    return Salaire;
    }

    public String toString() {
        return "Employé : " + nom + ", Salaire : " + Salaire;
    }
}


class Manager extends Employer {
    private double prime;

    public Manager(String nom, double salaire, double prime) {
        super(nom, salaire);
        this.prime = prime;
    }

    public double getPrime() {
        return prime;
    }

    public double calculerSalaire() {
        return getSalaire() + prime;
    }
}

class Developpeur extends Employer {
    private int heurestravail;

    public Developpeur(String nom, double salaire, int heurestravail) {
        super(nom, salaire);
        this.heurestravail = heurestravail;
    }

    public int getHeuresTravail() {
        return heurestravail;
    }

    public double calculerSalaire() {
        return getSalaire() + heurestravail * 10;
    }
}

class Commercial extends Employer {
    private double commission;

    public Commercial(String nom, double salaire, double commission) {
        super(nom, salaire);
        this.commission = commission;
    }

    public double getCommission() {
        return commission;
    }

    public double calculerSalaire() {
        return getSalaire() + commission;
    }
}

class departement {
    private String nom;
    private Employer resp;
    private List<Employer> empl;

    public departement (String nom, Employer resp){
        this.nom = nom;
        this.resp = resp;
        this.empl = new ArrayList<>();
    }

    public String getNom(){
        return nom;
    }

    public Employer getResp(){
        return resp;
    }

    public List<Employer> getEmployers(){
        return empl;
    }

    public void ajouterEmploye(Employer employer){ 
        empl.add(employer);
    }

    public void supprimerEmploye(Employer employer){ 
        empl.remove(employer);
    }
    public Employer rechercherEmployeParNom(String nom) {
        for (Employer employer : empl) {
            if (employer.getNom().equals(nom)) {
                return employer;
            }
        }
        return null;
    }

    public double calculerMasseSalariale() {
        double masseSalariale = 0.0;
        for (Employer employer : empl) {
            masseSalariale += employer.getSalaire();
        }
        return masseSalariale;
    }
} 


public class Employe {
    public static void main(String[] args) throws Exception {
        Manager manager = new Manager("Pallavi B", 10000, 300000);
        Developpeur developpeur = new Developpeur("Casca", 1000, 46);
        Commercial commercial = new Commercial("Guts", 2000, 500);

        departement departement = new departement("Sacrifice", manager);
        departement.ajouterEmploye(developpeur);
        departement.ajouterEmploye(commercial);

        System.out.println("Département : " + departement.getNom());
        System.out.println("Responsable de département : " + departement.getResp().getNom());
        System.out.println("Employés dans le département :");

        for (Employer employer : departement.getEmployers()) {
            System.out.println(employer.toString());
        }
    }
}