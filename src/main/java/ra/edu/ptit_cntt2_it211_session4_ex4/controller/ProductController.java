package ra.edu.ptit_cntt2_it211_session4_ex4.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.ptit_cntt2_it211_session4_ex4.model.dto.response.ApiDataResponse;
import ra.edu.ptit_cntt2_it211_session4_ex4.model.entity.Product;
import ra.edu.ptit_cntt2_it211_session4_ex4.service.ProductService;

import java.util.NoSuchElementException;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;

    @PutMapping("/{productId}")
    public ResponseEntity<ApiDataResponse<Product>> updateProduct(
            @PathVariable Long productId,
            @RequestBody Product product) {
        try {
            Product updatedProduct = productService.updateProduct(productId, product);
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Cập nhật thông tin sản phẩm thành công!",
                    updatedProduct,
                    HttpStatus.OK
            ), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiDataResponse<String>> deleteProduct(@PathVariable Long productId) {
        try {
            productService.deleteProduct(productId);
            return new ResponseEntity<>(new ApiDataResponse<>(
                    true,
                    "Sản phẩm có mã " + productId + " đã được xóa vĩnh viễn khỏi hệ thống kho!",
                    "XÓA THÀNH CÔNG",
                    HttpStatus.OK
            ), HttpStatus.OK);
        } catch (NoSuchElementException e) {
            return new ResponseEntity<>(new ApiDataResponse<>(
                    false,
                    e.getMessage(),
                    null,
                    HttpStatus.NOT_FOUND
            ), HttpStatus.NOT_FOUND);
        }
    }
}
