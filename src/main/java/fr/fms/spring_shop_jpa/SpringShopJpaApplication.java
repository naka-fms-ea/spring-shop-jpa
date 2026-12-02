package fr.fms.spring_shop_jpa;

import fr.fms.spring_shop_jpa.dao.ArticleRepository;
import fr.fms.spring_shop_jpa.dao.CategoryRepository;
import fr.fms.spring_shop_jpa.entities.Article;
import fr.fms.spring_shop_jpa.entities.Category;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.domain.Sort;

import java.util.List;

@SpringBootApplication
public class SpringShopJpaApplication implements CommandLineRunner {

	private final ArticleRepository articleRepository;
	private final CategoryRepository categoryRepository;

	public SpringShopJpaApplication(ArticleRepository articleRepository, CategoryRepository categoryRepository) {
		this.articleRepository = articleRepository;
		this.categoryRepository = categoryRepository;
	}

	public static void main(String[] args) {
		SpringApplication.run(SpringShopJpaApplication.class, args);
	}

	@Override
	public void run(String... args) {
		Category smartphone = categoryRepository.save(new Category("Smartphone"));
		Category tablet = categoryRepository.save(new Category("Tablette"));
		Category PC = categoryRepository.save(new Category("PC"));

		articleRepository.save(new Article("GalaxyS42", "Description", "Samsung", 1000, smartphone));
		articleRepository.save(new Article("iPhone 28,5 Perfect Pro Max Super", "Description", "Apple", 1000, smartphone));
		articleRepository.save(new Article("SpaceTab", "Description", "Samsung", 100, tablet));
		articleRepository.save(new Article("ePad", "Description", "Apple", 99.99, tablet));
		articleRepository.save(new Article("S9", "Description", "Samsung", 250, smartphone));
		articleRepository.save(new Article("S8", "Description", "Samsung", 250, smartphone));
		articleRepository.save(new Article("GalaxyTab", "Description", "Samsung", 350, tablet));
		articleRepository.save(new Article("R510", "Description", "Asus", 2000, PC));
		articleRepository.save(new Article("F2200X", "Description", "MSI", 1000, PC));



		for (Article article : articleRepository.findByBrand("Samsung")) {
			System.out.println(article);
		}

		for (Article article : articleRepository.findByBrandContains("sung")) {
			System.out.println(article);
		}

		for (Article article : articleRepository.findByBrandAndPrice("Samsung", 250)) {
			System.out.println(article);
		}

		for (Article article : articleRepository.findByBrandAndPriceGreaterThan("Samsung", 300)) {
			System.out.println(article);
		}

		for (Article article : articleRepository.searchArticles("sung", 200)) {
			System.out.println(article);
		}

		for (Article article : articleRepository.findByBrandContainsAndPriceGreaterThan("sung", 200)) {
			System.out.println(article);
		}

		for (Article article : articleRepository.findByCategory_Id(3)) {
			System.out.println(article);
		}

		Article article = articleRepository.findById(1);
		System.out.println(article);

		for (Article article1 : articleRepository.searchArticleById(1)) {
			System.out.println(article1);
		}

		for (Article article2 : articleRepository.findAll()) {
			System.out.println(article2);
		}

		for (Article article3 : articleRepository.searchArticles()) {
			System.out.println(article3);
		}

		for (Category category : categoryRepository.findById(1)) {
			System.out.println(category);
		}

		for (Category category : categoryRepository.searchCategoryById(1)) {
			System.out.println(category);
		}

		for (Category category : categoryRepository.findAll()) {
			System.out.println(category);
		}

		for (Category category : categoryRepository.searchCategories()) {
			System.out.println(category);
		}

		for (Article article4 : articleRepository.findByDescriptionContainsIgnoreCaseAndBrandContainsIgnoreCase("Description", "Samsung")) {
			System.out.println(article4);
		}

		articleRepository.deleteById(1);

		// Étape 1 : Récupérer l'élément existant par son ID
		Article article5 = articleRepository.findById(2);

		// Étape 2 : Modifier le champ concerné
		article5.setDescription("Test");

		// Étape 3 : Appeler save() pour persister les modifications en base
		// Comme l'objet possède un ID existant, Spring génère une requête SQL UPDATE
		articleRepository.save(article5);

		List<Category> categories1 = categoryRepository.findAll(Sort.by(Sort.Direction.ASC, "name"));

		for (Category category1 : categories1) {
			System.out.println(category1);
		}

		List<Category> categories2 = categoryRepository.findAll(Sort.by(Sort.Direction.DESC, "name"));

		for (Category category2 : categories2) {
			System.out.println(category2);
		}

		for (Category category3 : categoryRepository.findAllSortedByName()) {
			System.out.println(category3);
		}


	}


}
