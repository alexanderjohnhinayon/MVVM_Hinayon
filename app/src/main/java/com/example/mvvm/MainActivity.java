package com.example.mvvm;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Use the new no-arg constructor
        ProductAdapter adapter = new ProductAdapter();
        recyclerView.setAdapter(adapter);

        ProductViewModel viewModel =
                new ViewModelProvider(this).get(ProductViewModel.class);

        // ListAdapter uses submitList instead of a custom setter
        viewModel.getProducts().observe(this, adapter::submitList);
    }
}
