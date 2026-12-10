package lk.clean.architecture.cart.api.web.webMappers.product;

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
import lk.clean.architecture.cart.api.web.DTOs.product.request.ChangeProductStatusRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.CreateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.request.UpdateProductRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.ChangeProductStatusResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.CreateProductResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.FindProductByIdResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.UpdateProductResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.product_pagination.GetAllProductsResponseDTO;
import lk.clean.architecture.cart.api.web.DTOs.product.response.product_pagination.ProductSummaryDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.UUID;

@Mapper(componentModel = "spring", uses = ProductMoneyMapper.class)
public interface ProductWebMapper {

    /* __CREATE_PRODUCT__ */

    //to command
    CreateProductCommand toCreateProductCommand(CreateProductRequestDTO createProductRequestDTO);

    //to response
    CreateProductResponseDTO toCreateProductResponseDTO(CreateProductResult createProductResult);


    /* __UPDATE_PRODUCT__ */

    //to command
    UpdateProductCommand toUpdateProductCommand(UUID productId, UpdateProductRequestDTO updateProductRequestDTO);

    //to response
    UpdateProductResponseDTO toUpdateProductResponseDTO(UpdateProductResult updateProductResult);


    /* __FIND_PRODUCT_BY_ID__ */

    //to command
    FindProductCommand toFindProductCommand(UUID productId);

    //to response
    FindProductByIdResponseDTO toFindProductResponseDTO(FindProductResult findProductResult);


    /* __CHANGE_PRODUCT_STATUS__ */

    //to command
    ChangeProductStatusCommand toChangeProductStatusCommand(UUID productId, ChangeProductStatusRequestDTO changeProductStatusRequestDTO);

    //to response
    ChangeProductStatusResponseDTO  toChangeProductStatusResponseDTO(ChangeProductStatusResult changeProductStatusResult);

   /* __GET_ALL_PRODUCTS__ */

    //to response
    ProductSummaryDTO toProductSummaryDTO(GetAllProductResult result);

    @Mapping(source = "content", target = "products")
    GetAllProductsResponseDTO toGetAllProductsResponseDTO(GetAllProductPageOutput<GetAllProductResult> pageOutput);
}
