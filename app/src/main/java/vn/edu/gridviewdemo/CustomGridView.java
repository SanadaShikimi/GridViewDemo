package vn.edu.gridviewdemo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.List;

public class CustomGridView extends ArrayAdapter<CakeProduct> {
    public CustomGridView(@NonNull Context context, List<CakeProduct> product) {
        super(context, 0, product);
    }

    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        CakeProduct product = getItem(position);
        if(convertView == null)
            convertView = LayoutInflater.from(getContext()).inflate(R.layout.custom_layout, parent, false);
        ImageView image = convertView.findViewById(R.id.imageview);
        TextView tv_name = convertView.findViewById(R.id.textview_name);
        TextView tv_price = convertView.findViewById(R.id.textview_price);
        image.setImageResource(product.getImage());
        tv_name.setText(product.getName()+"");
        tv_price.setText(product.getPrice()+" đồng");

        return convertView;
    }
}
