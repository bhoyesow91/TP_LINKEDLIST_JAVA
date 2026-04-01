import java.util.Iterator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        SalleService salle_service = new SalleService();
        Salle s1 = new Salle("S01", "Salle informatique");
        Salle s2 = new Salle("S02", "TP Machine");
        Salle s3 = new Salle("S03", "Centre informatique");
        Salle s4 = new Salle("S04", "Salle Bgras");
        Salle s5 = new Salle("S05", "AMPHI 15");
        salle_service.create(s1);
        salle_service.create(s2);
        salle_service.create(s3);
        salle_service.create(s4);
        salle_service.create(s5);
        System.out.println("--------------LISTES DES SALLES------------------------");
        List<Salle> list_salles = salle_service.findAll();
        Iterator<Salle> iter = list_salles.iterator();
        while (iter.hasNext()) {
            System.out.println(iter.next());
        }
        System.out.println("--------------Suppression de salle n°5 ------------------------");
        System.out.println(salle_service.delete(s5) ? "Suppression reussie" : "Echec de suppression");

        System.out.println("--------------LISTES DES SALLES------------------------");
        list_salles = salle_service.findAll();
        iter = list_salles.iterator();
        while (iter.hasNext()) {
            System.out.println(iter.next());
        }
        
        System.out.println("--------------Modification d'une salle n°1 ------------------------");
        System.out.println(salle_service.update(s1) ? "Modification reussie" : "Echec de modification");

        System.out.println("--------------LISTES DES SALLES------------------------");
        list_salles = salle_service.findAll();
        iter = list_salles.iterator();
        while (iter.hasNext()) {
            System.out.println(iter.next());
        }


    }
}
