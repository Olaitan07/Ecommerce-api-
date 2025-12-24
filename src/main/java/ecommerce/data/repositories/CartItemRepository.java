package ecommerce.data.repositories;

import ecommerce.data.models.CartItem;
import ecommerce.data.models.Product;
import ecommerce.data.models.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {


    //Optional<CartItem> findByCartAndProduct(User user, Product product);

    CartItem findByUserAndProduct(User user, Product product);
    List<CartItem> findByUser(User user);
}
