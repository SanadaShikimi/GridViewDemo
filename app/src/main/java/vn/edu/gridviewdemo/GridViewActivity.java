package vn.edu.gridviewdemo;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.GridView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class GridViewActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_grid_view);

        GridView gv_product = findViewById(R.id.gridview_cakelist);
        Button buttonexit = findViewById(R.id.btnexit);

        ArrayList<CakeProduct> list = new ArrayList<>();
        list.add(new CakeProduct(R.drawable.cake01,102000,"Cake 1","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake02,112000,"Cake 2", "Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake03,122000,"Cake 3", "Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake04,105000,"Cake 4", "Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake05,112000,"Cake 5","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake06,102000,"Cake 6","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake07,102000,"Cake 7","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake08,112000,"Cake 8","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake09,102000,"Cake 9","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake10,102000,"Cake 10","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake01,102000,"Cake 1","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake02,112000,"Cake 2", "Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake03,122000,"Cake 3", "Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake04,105000,"Cake 4", "Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake05,112000,"Cake 5","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake06,102000,"Cake 6","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake07,102000,"Cake 7","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake08,112000,"Cake 8","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake09,102000,"Cake 9","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        list.add(new CakeProduct(R.drawable.cake10,102000,"Cake 10","Nguyên liệu cơ bản (bắt buộc): bột, đường, trứng, bơ/dầu, chất lỏng, chất nở, muối."));
        CustomGridView custom = new CustomGridView(this, list);
        gv_product.setAdapter(custom);

        gv_product.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                Object obj = gv_product.getItemAtPosition(i);
                CakeProduct product = (CakeProduct) obj;
                Intent intent = new Intent(GridViewActivity.this,OrderActivity.class);
                intent.putExtra("prokey", product);
                startActivity(intent);
            }
        });
        buttonexit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(GridViewActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

    }

}