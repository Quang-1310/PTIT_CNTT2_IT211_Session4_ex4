package ra.edu.ptit_cntt2_it211_session4_ex4.service;

import ra.edu.ptit_cntt2_it211_session4_ex4.model.entity.Product;

public interface ProductService {
    Product updateProduct(Long productId, Product product);
    void deleteProduct(Long productId);
}
