package miniProject;
import java.util.ArrayList;

public class ProductTest {

    ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product p) throws InvalidProductException {

        boolean exists = products.stream()
                .anyMatch(product -> product.getId() == p.getId());

        if (exists) {
            throw new InvalidProductException("ID đã tồn tại!");
        }

        products.add(p);
    }


}