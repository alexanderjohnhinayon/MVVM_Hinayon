package com.example.mvvm;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.mvvm.Product;

import android.content.res.Resources;
import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.List;

public class ProductRepository {

    private MutableLiveData<List<Product>> productLiveData = new MutableLiveData<>();

    public ProductRepository() {
        loadProducts();
    }

    private void loadProducts() {
        List<Product> list = new ArrayList<>();

        list.add(new Product("JBL Flip 6 Bluetooth Speaker", 5999, R.drawable.a));
        list.add(new Product("JBL Charge 5 Portable Speaker", 8999, R.drawable.b));
        list.add(new Product("JBL Go 3 Portable Speaker", 1999, R.drawable.c));
        list.add(new Product("JBL Xtreme 3 Bluetooth Speaker", 15999, R.drawable.d));
        list.add(new Product("JBL Tune 510BT Headphones", 2499, R.drawable.e));
        list.add(new Product("JBL Live 660NC Wireless Headphones", 8999, R.drawable.f));
        list.add(new Product("JBL Wave 200TWS Earbuds", 3499, R.drawable.g));

        productLiveData.setValue(list);
    }


    public LiveData<List<Product>> getProducts() {
        return productLiveData;
    }
}
