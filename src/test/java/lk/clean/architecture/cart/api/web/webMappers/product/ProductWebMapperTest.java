package lk.clean.architecture.cart.api.web.webMappers.product;

import lk.clean.architecture.cart.api.application.records.product.commands.ChangeProductStatusCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.CreateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.FindProductCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.UpdateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.ChangeProductStatusResult;
import lk.clean.architecture.cart.api.application.records.product.results.CreateProductResult;
import lk.clean.architecture.cart.api.application.records.product.results.FindProductResult;
import lk.clean.architecture.cart.api.application.records.product.results.UpdateProductResult;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.product.request.ChangeProductStatusRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.CreateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.UpdateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.separation_records.ProductMoneyRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.ChangeProductStatusResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.CreateProductResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.FindProductByIdResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.UpdateProductResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;
import org.springframework.test.util.ReflectionTestUtils;

import java.math.BigDecimal;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class ProductWebMapperTest {

    //inject required dependencies
    private ProductWebMapperImpl productWebMapper;
    private ProductMoneyMapper productMoneyMapper;

    @BeforeEach
    void setUp() {
        productMoneyMapper = Mappers.getMapper(ProductMoneyMapper.class);
        productWebMapper = (ProductWebMapperImpl) Mappers.getMapper(ProductWebMapper.class);

        ReflectionTestUtils.setField(productWebMapper, "productMoneyMapper", productMoneyMapper);
    }

    /* __CREATE_PRODUCT__ */

    //request to command
    @Test
    void shouldMapToCreateProductCommand() {
        //mock inputs
        BigDecimal amount = new BigDecimal("1500.00");
        String currency = "LKR";

        //set to money request object
        ProductMoneyRequestDTO moneyRequestDTO = new ProductMoneyRequestDTO();
        moneyRequestDTO.setAmount(amount);
        moneyRequestDTO.setCurrency(currency);

        //set to request object
        CreateProductRequestDTO requestDTO = new CreateProductRequestDTO();
        requestDTO.setProductName("Test-ProductName");
        requestDTO.setProductDescription("Test-ProductDescription");
        requestDTO.setProductPrice(moneyRequestDTO);

        //mappings
        CreateProductCommand command = productWebMapper.toCreateProductCommand(requestDTO);

        //expectations
        assertNotNull(command, "Mapped CreateProductCommand should not be null");
        assertEquals("Test-ProductName", command.productName(), "Product name should match");
        assertEquals("Test-ProductDescription", command.productDescription(), "Product description should match");
        assertNotNull(command.productPrice(), "Product price should not be null");
        assertEquals(amount, command.productPrice().amount(), "Price amount should match");
        assertEquals(currency, command.productPrice().currency(), "Price currency should match");
    }

    //test create product result to response
    @Test
    void shouldMapToCreateProductResponseDTO() {
        //mock inputs
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("1500.00");
        String currency = "LKR";

        //set to result
        CreateProductResult result = new CreateProductResult(
                productId,
                "Test-ProductName",
                "Test-ProductDescription",
                new MoneyResult(amount, currency),
                true
        );

        //mapping
        CreateProductResponseDTO responseDTO = productWebMapper.toCreateProductResponseDTO(result);

        //expectations
        assertNotNull(responseDTO, "Mapped CreateProductResponseDTO should not be null");
        assertEquals(productId, responseDTO.getProductId(), "Product ID should match");
        assertEquals("Test-ProductName", responseDTO.getProductName(), "Product name should match");
        assertEquals("Test-ProductDescription", responseDTO.getProductDescription(), "Product description should match");
        assertNotNull(responseDTO.getProductPrice(), "Product price should not be null");
        assertEquals(amount, responseDTO.getProductPrice().getAmount(), "Price amount should match");
        assertEquals(currency, responseDTO.getProductPrice().getCurrency(), "Price currency should match");
        assertTrue(responseDTO.isProductAvailable(), "Availability should be true");
    }

    /* __UPDATE_PRODUCT__ */


    //test update product request to command
    @Test
    void shouldMapToUpdateProductCommand() {
        //mock values
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("3500.00");
        String currency = "LKR";

        //set to money requestDTO obj
        ProductMoneyRequestDTO moneyRequestDTO = new ProductMoneyRequestDTO();
        moneyRequestDTO.setAmount(amount);
        moneyRequestDTO.setCurrency(currency);

        //to requestDTO obj
        UpdateProductRequestDTO requestDTO = new UpdateProductRequestDTO();
        requestDTO.setProductName("Test-ProductName");
        requestDTO.setProductDescription("Test-ProductDescription");
        requestDTO.setProductPrice(moneyRequestDTO);

        //mapping
        UpdateProductCommand command = productWebMapper.toUpdateProductCommand(productId, requestDTO);

        //expectations
        assertNotNull(command, "Mapped UpdateProductCommand should not be null");
        assertEquals(productId, command.productId(), "Product ID should match");
        assertEquals("Test-ProductName", command.productName(), "Product name should match");
        assertEquals("Test-ProductDescription", command.productDescription(), "Product description should match");
        assertNotNull(command.productPrice(), "Product price should not be null");
        assertEquals(amount, command.productPrice().amount(), "Price amount should match");
        assertEquals(currency, command.productPrice().currency(), "Price currency should match");
    }


    //test result to response
    @Test
    void shouldMapToUpdateProductResponseDTO() {
        //mock values
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("3500.00");
        String currency = "LKR";

        //set to result obj
        UpdateProductResult result = new UpdateProductResult(
                productId,
                "Test-ProductName",
                "Test-ProductDescription",
                new MoneyResult(amount, currency),
                true
        );

        //mapping
        UpdateProductResponseDTO responseDTO = productWebMapper.toUpdateProductResponseDTO(result);

        //expectations
        assertNotNull(responseDTO, "Mapped UpdateProductResponseDTO should not be null");
        assertEquals(productId, responseDTO.getProductId(), "Product ID should match");
        assertEquals("Test-ProductName", responseDTO.getProductName(), "Product name should match");
        assertEquals("Test-ProductDescription", responseDTO.getProductDescription(), "Product description should match");
        assertNotNull(responseDTO.getProductPrice(), "Product price should not be null");
        assertEquals(amount, responseDTO.getProductPrice().getAmount(), "Price amount should match");
        assertEquals(currency, responseDTO.getProductPrice().getCurrency(), "Price currency should match");
        assertTrue(responseDTO.isProductAvailable(), "Availability should be true");
    }

    /* __FIND_PRODUCT_BY_ID__ */


    //test find product by id to command
    @Test
    void shouldMapToFindProductCommand() {
        UUID productId = UUID.randomUUID();

        //mapping
        FindProductCommand command = productWebMapper.toFindProductCommand(productId);

        //expectations
        assertNotNull(command, "Mapped FindProductCommand should not be null");
        assertEquals(productId, command.productId(), "Product ID should match");
    }

    //test result to response
    @Test
    void shouldMapToFindProductByIdResponseDTO() {
        //mock values
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("2000.00");
        String currency = "LKR";

        //set values to result obj
        FindProductResult result = new FindProductResult(
                productId,
                "Test-ProductName",
                "Test-ProductDescription",
                new MoneyResult(amount, currency),
                true
        );

        //mapping
        FindProductByIdResponseDTO responseDTO = productWebMapper.toFindProductResponseDTO(result);

        //expectations
        assertNotNull(responseDTO, "Mapped FindProductByIdResponseDTO should not be null");
        assertEquals(productId, responseDTO.getProductId(), "Product ID should match");
        assertEquals("Test-ProductName", responseDTO.getProductName(), "Product name should match");
        assertEquals("Test-ProductDescription", responseDTO.getProductDescription(), "Product description should match");
        assertNotNull(responseDTO.getProductPrice(), "Product price should not be null");
        assertEquals(amount, responseDTO.getProductPrice().getAmount(), "Price amount should match");
        assertEquals(currency, responseDTO.getProductPrice().getCurrency(), "Price currency should match");
        assertTrue(responseDTO.isProductAvailable(), "Availability should be true");
    }

    /* __CHANGE_PRODUCT_STATUS__ */

    //test status change request to command
    @Test
    void shouldMapToChangeProductStatusCommand() {
        UUID productId = UUID.randomUUID();

        ChangeProductStatusRequestDTO requestDTO = new ChangeProductStatusRequestDTO();
        requestDTO.setProductStatus(false);

        //mapping
        ChangeProductStatusCommand command = productWebMapper.toChangeProductStatusCommand(productId, requestDTO);

        //expectations
        assertNotNull(command, "Mapped ChangeProductStatusCommand should not be null");
        assertEquals(productId, command.productId(), "Product ID should match");
        assertEquals(false, command.productStatus(), "Product status should be false");
    }

    //test status result to response
    @Test
    void shouldMapToChangeProductStatusResponseDTO() {
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("2000.00");
        String currency = "LKR";
        boolean productStatus = false;

        ChangeProductStatusResult result = new ChangeProductStatusResult(
                productId,
                "Test-ProductName",
                "Test-ProductDescription",
                new MoneyResult(amount, currency),
                productStatus
        );

        //mapping
        ChangeProductStatusResponseDTO responseDTO = productWebMapper.toChangeProductStatusResponseDTO(result);

        //expectations
        assertNotNull(responseDTO, "Mapped ChangeProductStatusResponseDTO should not be null");
        assertEquals(productId, responseDTO.getProductId(), "Product ID should match");
        assertEquals("Test-ProductName", responseDTO.getProductName(), "Product name should match");
        assertEquals("Test-ProductDescription", responseDTO.getProductDescription(), "Product description should match");
        assertNotNull(responseDTO.getProductPrice(), "Product price should not be null");
        assertEquals(amount, responseDTO.getProductPrice().getAmount(), "Price amount should match");
        assertEquals(currency, responseDTO.getProductPrice().getCurrency(), "Price currency should match");
        assertFalse(responseDTO.isProductAvailable(), "Availability should be false");
    }
}
