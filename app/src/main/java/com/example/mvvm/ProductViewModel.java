package com.example.mvvm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

import com.example.mvvm.Product;
import com.example.mvvm.ProductRepository;

import java.util.List;

public class ProductViewModel extends ViewModel {

    private ProductRepository repository;
    private LiveData<List<Product>> products;

    public ProductViewModel() {
        repository = new ProductRepository();
        products = repository.getProducts();
    }

    public LiveData<List<Product>> getProducts() {
        return products;
    }
}
