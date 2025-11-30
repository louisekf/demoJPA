package sn.esmt.springjpa.demojpa.service;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import sn.esmt.springjpa.demojpa.entities.Product;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Long> {
    /*// JPQL (orienté objet)
    @Query("SELECT p FROM Product p WHERE p.price BETWEEN ?1 AND ?2")
    List<Product> findProductsInPriceRange(double min, double max);

    // SQL natif
    @Query(value = "SELECT * FROM products WHERE name LIKE %?1%",
            nativeQuery = true)
    List<Product> searchByName(String keyword);
    */
    // Méthodes héritées automatiquement :
    // - save(Product product)
    // - findById(Long id)
    // - findAll()
    // - deleteById(Long id)
    // - count()

    // Recherche par nom (insensible à la casse)
    List<Product> findByNameContainingIgnoreCase(String name);

    // Recherche par prix supérieur à une valeur
    List<Product> findByPriceGreaterThan(double price);

    // Recherche par prix entre deux valeurs
    List<Product> findByPriceBetween(double min, double max);

    // Recherche avec tri
    List<Product> findByPriceGreaterThanOrderByNameAsc(double price);
}
