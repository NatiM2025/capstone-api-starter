package org.yearup.repository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.yearup.models.Product;
import org.yearup.service.ProductService;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class ProductServiceTest {
    @Mock
    private ProductRepository productRepository;

    @InjectMocks
    private ProductService productService;
    //search with no filters should return all products
    @Test
    void searchNoFilters(){
        Product featured = new Product();
        featured.setFeatured(true);
        Product notFeatured = new Product();
        notFeatured.setFeatured(false);
        when(productRepository.findAll()).thenReturn(List.of(featured, notFeatured));
        List<Product> result = productService.search(null,null,null,null);
        assertEquals(2,result.size());
    }

    @Test
    void updateSave(){
        Product oldProduct = new Product();
        oldProduct.setStock(20);
        Product newProduct = new Product();
        newProduct.setStock(100);
        when(productRepository.findById(1)).thenReturn(Optional.of(oldProduct));
        productService.update(1, newProduct);
        assertEquals(100, oldProduct.getStock());
    }
}
