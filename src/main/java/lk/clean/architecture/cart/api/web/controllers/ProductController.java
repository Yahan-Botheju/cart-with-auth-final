package lk.clean.architecture.cart.api.web.controllers;

import jakarta.validation.Valid;
import lk.clean.architecture.cart.api.application.records.product.commands.ChangeProductStatusCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.CreateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.FindProductCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.UpdateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.ChangeProductStatusResult;
import lk.clean.architecture.cart.api.application.records.product.results.CreateProductResult;
import lk.clean.architecture.cart.api.application.records.product.results.FindProductResult;
import lk.clean.architecture.cart.api.application.records.product.results.UpdateProductResult;
import lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result.GetAllProductPageOutput;
import lk.clean.architecture.cart.api.application.records.product.results.product_pagination_result.GetAllProductResult;
import lk.clean.architecture.cart.api.application.usecase.product.*;
import lk.clean.architecture.cart.api.web.DTOs.product.request.ChangeProductStatusRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.CreateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.UpdateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.ChangeProductStatusResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.CreateProductResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.FindProductByIdResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.UpdateProductResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.product_pagination.GetAllProductsResponseDTO;
import lk.clean.architecture.cart.api.web.webMappers.product.ProductWebMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/products")
public class ProductController {

    //inject required dependencies
    private final CreateProductUseCase  createProductUseCase;
    private final UpdateProductUseCase updateProductUseCase;
    private final FindProductByIdUseCase findProductByIdUseCase;
    private final ChangeProductStatusUseCase changeProductStatusUseCase;
    private final GetAllProductsUseCase getAllProductsUseCase;
    private final ProductWebMapper productWebMapper;

    public ProductController(
            CreateProductUseCase createProductUseCase,
            UpdateProductUseCase updateProductUseCase,
            FindProductByIdUseCase findProductByIdUseCase,
            ChangeProductStatusUseCase changeProductStatusUseCase,
            GetAllProductsUseCase getAllProductsUseCase,
            ProductWebMapper productWebMapper
    ) {
        this.createProductUseCase = createProductUseCase;
        this.updateProductUseCase = updateProductUseCase;
        this.findProductByIdUseCase = findProductByIdUseCase;
        this.changeProductStatusUseCase = changeProductStatusUseCase;
        this.getAllProductsUseCase = getAllProductsUseCase;
        this.productWebMapper = productWebMapper;
    }

    //get-all-products (paginated)
    @GetMapping
    public ResponseEntity<GetAllProductsResponseDTO> getAllProducts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        GetAllProductPageOutput<GetAllProductResult> pageOutput = getAllProductsUseCase.execute(page, size);
        GetAllProductsResponseDTO responseDTO = productWebMapper.toGetAllProductsResponseDTO(pageOutput);

        return ResponseEntity.ok(responseDTO);
    }


    //create-new-product
    @PostMapping("/create")
    public ResponseEntity<CreateProductResponseDTO> createProduct(
            @Valid @RequestBody CreateProductRequestDTO createProductRequestDTO
    ){
        CreateProductCommand productCommand =  productWebMapper.toCreateProductCommand(createProductRequestDTO);
        CreateProductResult  createProductResult = createProductUseCase.createProduct(productCommand);
        CreateProductResponseDTO createProductResponseDTO = productWebMapper.toCreateProductResponseDTO(createProductResult);

        return ResponseEntity.created(URI.create("/api/v1/products/create")).body(createProductResponseDTO);
    }

    //update-product
    @PutMapping("/{productId}")
    public ResponseEntity<UpdateProductResponseDTO> updateProduct(
            @PathVariable UUID productId,
            @Valid @RequestBody UpdateProductRequestDTO updateProductRequestDTO
    ){
        UpdateProductCommand productCommand =  productWebMapper.toUpdateProductCommand(productId, updateProductRequestDTO);
        UpdateProductResult updateProductResult = updateProductUseCase.updateProduct(productCommand);
        UpdateProductResponseDTO updateProductResponseDTO = productWebMapper.toUpdateProductResponseDTO(updateProductResult);

        return ResponseEntity.status(HttpStatus.OK).body(updateProductResponseDTO);
    }

    //find-product-by-id
    @GetMapping("/{productId}")
    public ResponseEntity<FindProductByIdResponseDTO> findProductById(
            @PathVariable UUID productId
    ){
        FindProductCommand findProductCommand =  productWebMapper.toFindProductCommand(productId);
        FindProductResult findProductResult = findProductByIdUseCase.findProduct(findProductCommand);
        FindProductByIdResponseDTO findProductResponseDTO = productWebMapper.toFindProductResponseDTO(findProductResult);

        return ResponseEntity.status(HttpStatus.OK).body(findProductResponseDTO);
    }

    //change-product-status
    @PostMapping("/{productId}/product-status")
    public ResponseEntity<ChangeProductStatusResponseDTO> changeProductStatus(
            @PathVariable UUID productId,
            @Valid @RequestBody ChangeProductStatusRequestDTO changeProductStatusRequestDTO
    ){
        ChangeProductStatusCommand productStatusCommand =  productWebMapper.toChangeProductStatusCommand(productId, changeProductStatusRequestDTO);
        ChangeProductStatusResult productStatusResult = changeProductStatusUseCase.productStatus(productStatusCommand);
        ChangeProductStatusResponseDTO productStatusResponseDTO = productWebMapper.toChangeProductStatusResponseDTO(productStatusResult);

        return ResponseEntity.status(HttpStatus.OK).body(productStatusResponseDTO);
    }
}
