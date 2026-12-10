package lk.clean.architecture.cart.api.web.webMappers.product;

import lk.clean.architecture.cart.api.application.records.separation_commands.MoneyCommand;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.product.request.separation_records.ProductMoneyRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.separation_records.ProductMoneyResponseDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mapstruct.factory.Mappers;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class ProductMoneyMapperTest {

    //inject required dependencies
    private ProductMoneyMapper productMoneyMapper;

    @BeforeEach
    void setUp() {
        productMoneyMapper = Mappers.getMapper(ProductMoneyMapper.class);
    }

    //test request to command money
    @Test
    void shouldMapProductMoneyRequestDTOToMoneyCommand() {
        //mock inputs
        BigDecimal amount = new BigDecimal("1500.00");
        String currency = "LKR";

        //set values
        ProductMoneyRequestDTO productMoneyReqDTO = new ProductMoneyRequestDTO();
        productMoneyReqDTO.setAmount(amount);
        productMoneyReqDTO.setCurrency(currency);

        //mappings
        MoneyCommand command = productMoneyMapper.toMoneyCommand(productMoneyReqDTO);

        //expectations
        assertNotNull(command, "Mapped MoneyCommand should not be null");
        assertEquals(amount, command.amount(), "Amount should match");
        assertEquals(currency, command.currency(), "Currency should match");
    }

    //test result to response
    @Test
    void shouldMapMoneyResultToProductMoneyResponseDTO() {
        BigDecimal amount = new BigDecimal("2500.00");
        String currency = "LKR";

        MoneyResult moneyResult = new MoneyResult(amount, currency);

        //mappings
        ProductMoneyResponseDTO responseDTO = productMoneyMapper.toUpdateProductMoneyResponseDTO(moneyResult);

        //expectations
        assertNotNull(responseDTO, "Mapped ProductMoneyResponseDTO should not be null");
        assertEquals(amount, responseDTO.getAmount(), "Amount should match");
        assertEquals(currency, responseDTO.getCurrency(), "Currency should match");
    }
}
