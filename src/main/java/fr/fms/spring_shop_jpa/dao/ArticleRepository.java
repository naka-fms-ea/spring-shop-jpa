package fr.fms.spring_shop_jpa.dao;

import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ArticleRepository extends JpaRepository<Article, Long> {
    String name(String name);

    public List<Article> findByBrand(String brand);

    public List<Article> findByBrandContains(String brand);

    public List<Article> findByBrandAndPrice(String brand, double price);

    public List<Article> findByBrandAndPriceGreaterThan(String brand, double price);

    @Query("select A from Article A where A.brand like %:x% and A.price > :y")
    public List<Article> searchArticles(@Param("x") String kw, @Param("y") double price);

    public List<Article> findByBrandContainsAndPriceGreaterThan(String brand, double price);

    public List<Article> findByCategory_Id(long Id);

    public Article findById(long Id);

    @Query("select A from Article A where A.id = :x")
    public List<Article> searchArticleById(@Param("x") Integer kw);

    // La méthode findAll() est héritée automatiquement

    @Query("select A from Article A")
    public List<Article> searchArticles();

    public List<Article> findByDescriptionContainsIgnoreCaseAndBrandContainsIgnoreCase(String description, String brand);

    public void deleteById(long id);

}
