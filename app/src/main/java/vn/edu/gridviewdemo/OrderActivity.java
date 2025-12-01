package vn.edu.gridviewdemo;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class OrderActivity extends AppCompatActivity {

    private Button btn_chonngaygiao;
    private EditText edt_chonngaygiao;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order);

        ImageView image = findViewById(R.id.imageview);
        TextView tv_thanhphan = findViewById(R.id.textview_thanhphan);
        edt_chonngaygiao =findViewById(R.id.edtchonngaygiao);
        btn_chonngaygiao =findViewById(R.id.btnchonngaygiao);
        Button btn_dathang = findViewById(R.id.button_dathang);
        Button btn_quaylai = findViewById(R.id.button_quaylai);

        CakeProduct product = (CakeProduct) getIntent().getSerializableExtra("prokey");
        image.setImageResource(product.getImage());
        tv_thanhphan.setText(product.getThanhphan());

        btn_dathang.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(OrderActivity.this, OrderListActivity.class);

                startActivity(intent);
            }
        });
        btn_quaylai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
        btn_chonngaygiao.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showDatePickerDialog();
            }
        });
    }
    private void showDatePickerDialog(){
        final Calendar calendar = Calendar.getInstance();
        int year = calendar.get(Calendar.YEAR);
        int month =calendar.get(Calendar.MONTH);
        int day =calendar.get(Calendar.DAY_OF_MONTH);

        DatePickerDialog datePickerDialog = new DatePickerDialog(
                this,
                new DatePickerDialog.OnDateSetListener() {
                    @Override
                    public void onDateSet(DatePicker view, int selectedYear, int selectedMonth, int selectedDay) {
                        Calendar selectedDate = Calendar.getInstance();
                        selectedDate.set(selectedYear, selectedMonth, selectedDay);

                        SimpleDateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
                        String formattedDate = dateFormat.format(selectedDate.getTime());

                        edt_chonngaygiao.setText(formattedDate);
                    }
                },
                year,
                month,
                day
        );
        datePickerDialog.show();
    }
}