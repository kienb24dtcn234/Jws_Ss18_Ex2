package re.jws_ss18_ex02.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss18_ex02.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {
}
