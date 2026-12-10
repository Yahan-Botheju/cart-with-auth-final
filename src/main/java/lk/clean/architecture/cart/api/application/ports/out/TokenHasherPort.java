package lk.clean.architecture.cart.api.application.ports.out;

public interface TokenHasherPort {
    String hash(String rawToken);
}