package ie.atu.oop.week1.catservice.repository;

import ie.atu.oop.week1.catservice.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
