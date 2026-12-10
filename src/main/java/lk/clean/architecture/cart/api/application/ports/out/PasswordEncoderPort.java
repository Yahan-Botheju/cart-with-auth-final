package lk.clean.architecture.cart.api.application.ports.out;

public interface PasswordEncoderPort {
    String encode(String rawPassword);
}
