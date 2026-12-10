package lk.clean.architecture.cart.api.web.controllers;

import lk.clean.architecture.cart.api.application.records.product.commands.ChangeProductStatusCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.CreateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.FindProductCommand;
import lk.clean.architecture.cart.api.application.records.product.commands.UpdateProductCommand;
import lk.clean.architecture.cart.api.application.records.product.results.ChangeProductStatusResult;
import lk.clean.architecture.cart.api.application.records.product.results.CreateProductResult;
import lk.clean.architecture.cart.api.application.records.product.results.FindProductResult;
import lk.clean.architecture.cart.api.application.records.product.results.UpdateProductResult;
import lk.clean.architecture.cart.api.application.usecase.product.ChangeProductStatusUseCase;
import lk.clean.architecture.cart.api.application.usecase.product.CreateProductUseCase;
import lk.clean.architecture.cart.api.application.usecase.product.FindProductByIdUseCase;
import lk.clean.architecture.cart.api.application.usecase.product.UpdateProductUseCase;
import lk.clean.architecture.cart.api.web.DTOs.product.request.ChangeProductStatusRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.CreateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.UpdateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.separation_records.ProductMoneyRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.ChangeProductStatusResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.CreateProductResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.FindProductByIdResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.UpdateProductResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.separation_records.ProductMoneyResponseDTO;
import lk.clean.architecture.cart.api.web.webMappers.product.ProductWebMapper;
import org.junit.jupiter.api.MediaType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
public class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    //inject mock dependencies
    @MockitoBean
    private CreateProductUseCase createProductUseCase;
    @MockitoBean
    private UpdateProductUseCase updateProductUseCase;
    @MockitoBean
    private FindProductByIdUseCase findProductByIdUseCase;
    @MockitoBean
    private ChangeProductStatusUseCase changeProductStatusUseCase;
    @MockitoBean
    private ProductWebMapper productWebMapper;


    //test create-product
    @Test
    void shouldCreateProductSuccessfully() throws Exception {
        //mock inputs
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("2500.00");
        String currency = "LKR";

        ProductMoneyRequestDTO moneyRequestDTO = new ProductMoneyRequestDTO();
        moneyRequestDTO.setAmount(amount);
        moneyRequestDTO.setCurrency(currency);

        CreateProductRequestDTO requestDTO = new CreateProductRequestDTO();
        requestDTO.setProductName("Wireless Mouse");
        requestDTO.setProductDescription("Ergonomic wireless mouse");
        requestDTO.setProductPrice(moneyRequestDTO);

        CreateProductCommand mockCommand = mock(CreateProductCommand.class);
        CreateProductResult mockResult = mock(CreateProductResult.class);

        ProductMoneyResponseDTO moneyResponseDTO = new ProductMoneyResponseDTO();
        moneyResponseDTO.setAmount(amount);
        moneyResponseDTO.setCurrency(currency);

        CreateProductResponseDTO responseDTO = new CreateProductResponseDTO();
        responseDTO.setProductId(productId);
        responseDTO.setProductName("Wireless Mouse");
        responseDTO.setProductDescription("Ergonomic wireless mouse");
        responseDTO.setProductPrice(moneyResponseDTO);
        responseDTO.setProductAvailable(true);

        when(productWebMapper.toCreateProductCommand(any(CreateProductRequestDTO.class)))
                .thenReturn(mockCommand);
        when(createProductUseCase.createProduct(mockCommand))
                .thenReturn(mockResult);
        when(productWebMapper.toCreateProductResponseDTO(mockResult))
                .thenReturn(responseDTO);


        mockMvc.perform(post("/api/v1/products/create")
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                //expectations
                .andExpect(header().string("Location", "/api/v1/products/create"))
                .andExpect(jsonPath("$.productId").value(productId.toString()))
                .andExpect(jsonPath("$.productName").value("Wireless Mouse"))
                .andExpect(jsonPath("$.productDescription").value("Ergonomic wireless mouse"))
                .andExpect(jsonPath("$.productPrice.amount").value(2500.00))
                .andExpect(jsonPath("$.productPrice.currency").value("LKR"))
                .andExpect(jsonPath("$.productAvailable").value(true));

        verify(productWebMapper).toCreateProductCommand(any(CreateProductRequestDTO.class));
        verify(createProductUseCase).createProduct(mockCommand);
        verify(productWebMapper).toCreateProductResponseDTO(mockResult);
    }

    //test update-product
    @Test
    void shouldUpdateProductSuccessfully() throws Exception {
        //mock inputs
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("3500.00");
        String currency = "LKR";

        ProductMoneyRequestDTO moneyRequestDTO = new ProductMoneyRequestDTO();
        moneyRequestDTO.setAmount(amount);
        moneyRequestDTO.setCurrency(currency);

        UpdateProductRequestDTO requestDTO = new UpdateProductRequestDTO();
        requestDTO.setProductName("Updated Wireless Mouse");
        requestDTO.setProductDescription("Updated ergonomic description");
        requestDTO.setProductPrice(moneyRequestDTO);

        UpdateProductCommand mockCommand = mock(UpdateProductCommand.class);
        UpdateProductResult mockResult = mock(UpdateProductResult.class);

        ProductMoneyResponseDTO moneyResponseDTO = new ProductMoneyResponseDTO();
        moneyResponseDTO.setAmount(amount);
        moneyResponseDTO.setCurrency(currency);

        UpdateProductResponseDTO responseDTO = new UpdateProductResponseDTO();
        responseDTO.setProductId(productId);
        responseDTO.setProductName("Updated Wireless Mouse");
        responseDTO.setProductDescription("Updated ergonomic description");
        responseDTO.setProductPrice(moneyResponseDTO);
        responseDTO.setProductAvailable(true);

        //initiate mappers
        when(productWebMapper.toUpdateProductCommand(eq(productId), any(UpdateProductRequestDTO.class)))
                .thenReturn(mockCommand);
        when(updateProductUseCase.updateProduct(mockCommand))
                .thenReturn(mockResult);
        when(productWebMapper.toUpdateProductResponseDTO(mockResult))
                .thenReturn(responseDTO);

        mockMvc.perform(put("/api/v1/products/{productId}", productId)
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                //expectations
                .andExpect(jsonPath("$.productId").value(productId.toString()))
                .andExpect(jsonPath("$.productName").value("Updated Wireless Mouse"))
                .andExpect(jsonPath("$.productDescription").value("Updated ergonomic description"))
                .andExpect(jsonPath("$.productPrice.amount").value(3500.00))
                .andExpect(jsonPath("$.productPrice.currency").value("LKR"))
                .andExpect(jsonPath("$.productAvailable").value(true));

        verify(productWebMapper).toUpdateProductCommand(eq(productId), any(UpdateProductRequestDTO.class));
        verify(updateProductUseCase).updateProduct(mockCommand);
        verify(productWebMapper).toUpdateProductResponseDTO(mockResult);
    }

    //test find-product-by-id
    @Test
    void shouldFindProductByIdSuccessfully() throws Exception {
        //mock inputs
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("2500.00");
        String currency = "LKR";

        FindProductCommand mockCommand = mock(FindProductCommand.class);
        FindProductResult mockResult = mock(FindProductResult.class);

        ProductMoneyResponseDTO moneyResponseDTO = new ProductMoneyResponseDTO();
        moneyResponseDTO.setAmount(amount);
        moneyResponseDTO.setCurrency(currency);

        FindProductByIdResponseDTO responseDTO = new FindProductByIdResponseDTO();
        responseDTO.setProductId(productId);
        responseDTO.setProductName("Wireless Mouse");
        responseDTO.setProductDescription("Ergonomic wireless mouse");
        responseDTO.setProductPrice(moneyResponseDTO);
        responseDTO.setProductAvailable(true);

        //dependencies mocking
        when(productWebMapper.toFindProductCommand(eq(productId)))
                .thenReturn(mockCommand);
        when(findProductByIdUseCase.findProduct(mockCommand))
                .thenReturn(mockResult);
        when(productWebMapper.toFindProductResponseDTO(mockResult))
                .thenReturn(responseDTO);

        mockMvc.perform(get("/api/v1/products/{productId}", productId)
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON)))
                .andExpect(status().isFound())
                //expectations
                .andExpect(jsonPath("$.productId").value(productId.toString()))
                .andExpect(jsonPath("$.productName").value("Wireless Mouse"))
                .andExpect(jsonPath("$.productDescription").value("Ergonomic wireless mouse"))
                .andExpect(jsonPath("$.productPrice.amount").value(2500.00))
                .andExpect(jsonPath("$.productPrice.currency").value("LKR"))
                .andExpect(jsonPath("$.productAvailable").value(true));

        verify(productWebMapper).toFindProductCommand(eq(productId));
        verify(findProductByIdUseCase).findProduct(mockCommand);
        verify(productWebMapper).toFindProductResponseDTO(mockResult);
    }

    //test product-status-change
    @Test
    void shouldChangeProductStatusSuccessfully() throws Exception {
        //mock inputs
        UUID productId = UUID.randomUUID();
        BigDecimal amount = new BigDecimal("2500.00");
        String currency = "LKR";

        ChangeProductStatusRequestDTO requestDTO = new ChangeProductStatusRequestDTO();
        requestDTO.setProductStatus(false);

        ChangeProductStatusCommand mockCommand = mock(ChangeProductStatusCommand.class);
        ChangeProductStatusResult mockResult = mock(ChangeProductStatusResult.class);

        ProductMoneyResponseDTO moneyResponseDTO = new ProductMoneyResponseDTO();
        moneyResponseDTO.setAmount(amount);
        moneyResponseDTO.setCurrency(currency);

        ChangeProductStatusResponseDTO responseDTO = new ChangeProductStatusResponseDTO();
        responseDTO.setProductId(productId);
        responseDTO.setProductName("Wireless Mouse");
        responseDTO.setProductDescription("Ergonomic wireless mouse");
        responseDTO.setProductPrice(moneyResponseDTO);
        responseDTO.setProductAvailable(false);

        //initiate mock dependencies
        when(productWebMapper.toChangeProductStatusCommand(eq(productId), any(ChangeProductStatusRequestDTO.class)))
                .thenReturn(mockCommand);
        when(changeProductStatusUseCase.productStatus(mockCommand))
                .thenReturn(mockResult);
        when(productWebMapper.toChangeProductStatusResponseDTO(mockResult))
                .thenReturn(responseDTO);

        mockMvc.perform(post("/api/v1/products/{productId}/product-status", productId)
                        .contentType(String.valueOf(MediaType.APPLICATION_JSON))
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                //expectations
                .andExpect(jsonPath("$.productId").value(productId.toString()))
                .andExpect(jsonPath("$.productName").value("Wireless Mouse"))
                .andExpect(jsonPath("$.productDescription").value("Ergonomic wireless mouse"))
                .andExpect(jsonPath("$.productPrice.amount").value(2500.00))
                .andExpect(jsonPath("$.productPrice.currency").value("LKR"))
                .andExpect(jsonPath("$.productAvailable").value(false));

        verify(productWebMapper).toChangeProductStatusCommand(eq(productId), any(ChangeProductStatusRequestDTO.class));
        verify(changeProductStatusUseCase).productStatus(mockCommand);
        verify(productWebMapper).toChangeProductStatusResponseDTO(mockResult);
    }
}
