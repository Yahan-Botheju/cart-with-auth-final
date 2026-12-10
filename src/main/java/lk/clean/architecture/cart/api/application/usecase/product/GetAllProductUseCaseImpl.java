package lk.clean.architecture.cart.api.application.usecase.product;

import lk.clean.architecture.cart.api._domain.models.Product;
import lk.clean.architecture.cart.api._domain.repositories.ProductRepository;
import lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result.GetAllProductPageOutput;
import lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result.GetAllProductResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional(readOnly = true)
public class GetAllProductUseCaseImpl implements GetAllProductsUseCase {

    //inject required dependencies
    private final ProductRepository productRepository;

    public GetAllProductUseCaseImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public GetAllProductPageOutput<GetAllProductResult> execute(int page, int size) {
        if (page < 0) {
            throw new IllegalArgumentException("Page number cannot be negative");
        }
        if (size < 1 || size > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }

        List<Product> domainProducts = productRepository.getAllProducts(page, size);
        long totalElements = productRepository.countProducts();

        List<GetAllProductResult> items = domainProducts.stream()
                .map(product -> new GetAllProductResult(
                        product.getProductId(),
                        product.getProductName(),
                        product.getProductDescription(),
                        new MoneyResult(
                                product.getProductPrice().amount(),
                                product.getProductPrice().currency()
                        ),
                        product.isProductAvailable()
                ))
                .toList();

        int totalPages = totalElements == 0 ? 0 : (int) Math.ceil((double) totalElements / size);
        boolean last = totalPages == 0 || page >= totalPages - 1;

        return new GetAllProductPageOutput<>(
                items,
                page,
                size,
                totalElements,
                totalPages,
                last
        );
    }
}