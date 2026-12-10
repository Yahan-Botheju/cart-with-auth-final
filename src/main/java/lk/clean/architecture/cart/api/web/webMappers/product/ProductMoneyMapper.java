package lk.clean.architecture.cart.api.web.webMappers.product;

import lk.clean.architecture.cart.api.application.records.separation_commands.MoneyCommand;
import lk.clean.architecture.cart.api.application.records.separation_results.MoneyResult;
import lk.clean.architecture.cart.api.web.DTOs.product.request.separation_records.ProductMoneyRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.separation_records.ProductMoneyResponseDTO;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMoneyMapper {

   /* __UPDATE_PRODUCT__*/

   //map money request
   MoneyCommand toMoneyCommand(ProductMoneyRequestDTO productMoneyRequestDTO);
   //map money response
   ProductMoneyResponseDTO toUpdateProductMoneyResponseDTO(MoneyResult moneyResult);
}
