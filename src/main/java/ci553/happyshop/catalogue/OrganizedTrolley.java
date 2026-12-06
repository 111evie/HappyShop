package ci553.happyshop.catalogue;

import java.util.Comparator;

public class OrganizedTrolley extends Trolley {

    @Override
    public void addProduct(Product product) {
        // makes sure product id is in warehouse database
        if (product == null) {
            return;
        }
        // Check if a product is already in trolley
        boolean merged = false;
        for (Product existing : getProducts()) {
            if (existing.getProductId().equals(product.getProductId())) {
                // Merge quantities
                existing.setOrderedQuantity(existing.getOrderedQuantity() + product.getOrderedQuantity());
                merged = true;
                break;
            }
        }
        // if product not found a new one is created
        if (!merged) {
            Product copy = new Product(
                    product.getProductId(),
                    product.getProductDescription(),
                    product.getProductImageName(),
                    product.getUnitPrice(),
                    product.getOrderedQuantity(),
                    product.getStockQuantity()
            );
            super.addProduct(copy);
        }
        //better sorting by just calling a method reference
        //if wanting to sort by ID instead of price, comment out the sortByPrice method !
        sortById();
        sortByPrice();
    }
    // sorts by id using new comparator method
    public void sortById() {
        getProducts().sort(Comparator.comparing(Product::getProductId));
    }
    // can also sort by price too for better customer experience
    public void sortByPrice() {
        getProducts().sort(Comparator.comparing(Product::getUnitPrice));
    }
}

