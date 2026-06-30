import java.util.ArrayList;
import java.io.*;
public class ProductService {

    private ArrayList<Product> productList = new ArrayList<>();
public ProductService() {

    loadProducts();

}
public void loadProducts() {

    try {

        BufferedReader br = new BufferedReader(
                new FileReader("data/products.txt"));

        String line;

        while ((line = br.readLine()) != null) {

            String data[] = line.split(",");

            Product product = new Product(
                    Integer.parseInt(data[0]),
                    data[1],
                    Double.parseDouble(data[2]),
                    Integer.parseInt(data[3]));

            productList.add(product);
        }

        br.close();

    } catch (IOException e) {

        System.out.println("Products File Not Found");

    }

}
public void saveProduct(Product product) {

    try {

        FileWriter fw =
                new FileWriter("data/products.txt", true);

        fw.write(product.getProductId() + "," +
                product.getProductName() + "," +
                product.getPrice() + "," +
                product.getStock() + "\n");

        fw.close();

    } catch (IOException e) {

        System.out.println("Error Saving Product");

    }

}
    // Constructor with default products
   

    // View Products
    public void viewProducts() {

        if (productList.isEmpty()) {

            System.out.println("No Products Available");
            return;
        }

        System.out.println("\n========== PRODUCT LIST ==========");

        for (Product product : productList) {

            product.displayProduct();

        }

    }

    // Add Product
    public void addProduct(Product product) {

        productList.add(product);
saveProduct(product);
        System.out.println("Product Added Successfully.");

    }

    // Search Product
    public Product searchProduct(int productId) {

        for (Product product : productList) {

            if (product.getProductId() == productId) {

                return product;

            }

        }

        return null;

    }

    // Update Stock
    public boolean updateStock(int productId, int newStock) {

        Product product = searchProduct(productId);

        if (product != null) {

            product.setStock(newStock);

            System.out.println("Stock Updated Successfully.");

            return true;

        }

        System.out.println("Product Not Found.");

        return false;

    }

    // Check Stock Availability
    public boolean checkStock(int productId, int quantity) {

        Product product = searchProduct(productId);

        if (product == null) {

            return false;

        }

        return product.getStock() >= quantity;

    }

    // Reduce Stock after Order
    public void reduceStock(int productId, int quantity) {

        Product product = searchProduct(productId);

        if (product != null) {

            product.setStock(product.getStock() - quantity);

        }

    }

}