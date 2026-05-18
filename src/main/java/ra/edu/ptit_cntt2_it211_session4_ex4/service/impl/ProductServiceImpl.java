package ra.edu.ptit_cntt2_it211_session4_ex4.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import ra.edu.ptit_cntt2_it211_session4_ex4.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session4_ex4.repository.ProductRepository;
import ra.edu.ptit_cntt2_it211_session4_ex4.service.ProductService;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    @Override
    public Product updateProduct(Long productId, Product product) {
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Cập nhật thất bại! Không tìm thấy sản phẩm mã: " + productId));

        existingProduct.setProductName(product.getProductName());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setQuantity(product.getQuantity());

        return productRepository.save(existingProduct);
    }

    @Override
    public void deleteProduct(Long productId) {
        Product existingProduct = productRepository.findById(productId)
                .orElseThrow(() -> new NoSuchElementException("Xoá thất bại! Không tìm thấy sản phẩm mã: " + productId));
        productRepository.deleteById(productId);
    }
}
