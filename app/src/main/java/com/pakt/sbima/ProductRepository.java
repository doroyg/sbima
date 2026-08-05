package com.pakt.sbima;

import android.app.Application;

import androidx.lifecycle.LiveData;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProductRepository {

    private final ProductDataAccessObject productDataAccessObject;
    private final LiveData<List<Product>> allProducts;
    private final ExecutorService executorService = Executors.newFixedThreadPool(2);

    public ProductRepository(Application application) {
        var productDatabase = ProductDatabase.getInstance(application);
        productDataAccessObject = productDatabase.productDataAccessObject();
        allProducts = productDataAccessObject.getAllProducts();
    }

    public void insert(Product product) {
        executorService.execute(() -> productDataAccessObject.insert(product));
    }

    public LiveData<List<Product>> getAllProducts() {
        return allProducts;
    }
}
