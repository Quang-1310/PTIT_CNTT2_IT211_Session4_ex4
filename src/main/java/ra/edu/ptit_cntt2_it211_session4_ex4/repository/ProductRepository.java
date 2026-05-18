package ra.edu.ptit_cntt2_it211_session4_ex4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ra.edu.ptit_cntt2_it211_session4_ex4.model.entity.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
}
