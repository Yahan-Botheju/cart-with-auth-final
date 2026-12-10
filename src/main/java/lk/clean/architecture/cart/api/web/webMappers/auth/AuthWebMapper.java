package lk.clean.architecture.cart.api.web.webMappers.auth;

import lk.clean.architecture.cart.api.application.records.auth.commands.LoginCommand;
import lk.clean.architecture.cart.api.application.records.auth.commands.RefreshTokenCommand;
import lk.clean.architecture.cart.api.application.records.auth.commands.RegisterUserCommand;
import lk.clean.architecture.cart.api.application.records.auth.results.RegisterUserResult;
import lk.clean.architecture.cart.api.web.DTOs.auth.request.LoginRequest;
import lk.clean.architecture.cart.api.web.DTOs.auth.request.RegisterUserRequestDTO;
import lk.clean.architecture.cart.api.web.DTOs.auth.response.RegisterUserResponseDTO;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface AuthWebMapper {

    // DTO -> Command (DTO field "password" -> Command field "rawPassword")
    @Mapping(source = "password", target = "rawPassword")
    RegisterUserCommand toRegisterUserCommand(RegisterUserRequestDTO requestDTO);

    // Result -> DTO
    RegisterUserResponseDTO toRegisterUserResponseDTO(RegisterUserResult result);

    // LoginRequest -> LoginCommand (record field "password" -> "rawPassword")
    @Mapping(source = "password", target = "rawPassword")
    LoginCommand toLoginCommand(LoginRequest request);

    // String -> RefreshTokenCommand
    default RefreshTokenCommand toRefreshTokenCommand(String rawRefreshToken) {
        return new RefreshTokenCommand(rawRefreshToken);
    }
}