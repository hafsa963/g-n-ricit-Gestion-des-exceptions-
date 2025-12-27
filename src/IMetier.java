import java.util.List;

public interface IMetier <T>{

    public  void add(T produit);
    public List<T> getAll();
    public T findById(long id);
    public void delete(long id);
}
