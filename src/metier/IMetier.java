package metier;

import java.util.List;

public interface IMetier<T> {
    void add(T o);          // Ajouter un objet
    List<T> getAll();       // Récupérer tous les objets
    T findById(long id);    // Trouver par ID
    void delete(long id);   // Supprimer par ID
}
