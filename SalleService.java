import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Scanner;


public class SalleService implements IDao {
    private List<Salle> salles;

    public SalleService() {
        salles = new LinkedList<Salle>();
    }

    public boolean create(Salle s) {
        return salles.add(s);
    }

    public boolean update(Salle s) {
        int position = salles.indexOf(s);
        String code;
        String libelle;
        Scanner saisie = new Scanner(System.in);
        
        if(position != -1)
        {
            System.out.println("Fournir le nouveau code : ");
            code = saisie.next();
            System.out.println("Fournir le nouveau libelle : ");
            libelle = saisie.next();
            Salle salle = new Salle(code, libelle);
            salles.set(position, salle);
            saisie.close();
            return true;
        }
        else
        {
            saisie.close();
            return false;
        }
    }
    public boolean delete(Salle s)
    {
       return salles.remove(s);
    }
    public Salle findById(int id)
    {
        Iterator <Salle> iter = salles.iterator();
        while (iter.hasNext()) {
            Salle s = iter.next();
            if(s.getId() == id) return s;
        }
        return null;
    }
    public List<Salle> findAll()
    {
        return salles;
    }


}
