import java.util.List;

interface IDao {
    boolean create(Salle s);
    boolean update(Salle s);
    boolean delete(Salle s);
    Salle findById(int id);
    List<Salle> findAll();

}