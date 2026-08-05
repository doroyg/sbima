package com.pakt.sbima;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class MainActivity extends AppCompatActivity {

    private ProductViewModel productViewModel;
    private int dummyCounter = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Set up RecyclerView
        RecyclerView recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setHasFixedSize(true);

        // Attach the adapter
        ProductItemAdapter productItemAdapter = new ProductItemAdapter();
        recyclerView.setAdapter(productItemAdapter);

        // Set up the ViewModel and the Observer
        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        // observe() triggers every time the database changes
        productViewModel.getAllProducts().observe(this, productItemAdapter::setProducts);

        // Set up Add Button
        FloatingActionButton buttonAddProduct = findViewById(R.id.buttonAddProduct);
        buttonAddProduct.setOnClickListener(view -> {
            Product newProduct = new Product("Test Item " + dummyCounter, 10.50 + dummyCounter, 5 * dummyCounter);
            productViewModel.insert(newProduct);
            dummyCounter++;
        });
    }
}