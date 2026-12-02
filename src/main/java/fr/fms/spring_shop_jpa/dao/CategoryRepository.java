package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Collection;
import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {

    public List<Category> findById(long Id);

    @Query("select C from Category C where C.id = :x")
    public List<Category> searchCategoryById(@Param("x") Integer kw);

    // La méthode findAll() est héritée automatiquement

    @Query("select C from Category C")
    public List<Category> searchCategories();

    @Query("select C from Category C ORDER BY C.name ASC")
    public List<Category> findAllSortedByName();

}
