package com.example.capturesapp;

import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvStatusValue;
    private CaptureAdapter adapter;
    private final List<CaptureItem> items = new ArrayList<>();
    private int counter = 1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvStatusValue = findViewById(R.id.tvStatusValue);
        MaterialButton btnActionOne = findViewById(R.id.btnActionOne);
        MaterialButton btnActionTwo = findViewById(R.id.btnActionTwo);
        MaterialButton btnActionThree = findViewById(R.id.btnActionThree);
        MaterialButton btnPrimaryBottom = findViewById(R.id.btnPrimaryBottom);
        RecyclerView rvCaptures = findViewById(R.id.rvCaptures);

        adapter = new CaptureAdapter(items, new CaptureAdapter.OnItemActionListener() {
            @Override
            public void onView(CaptureItem item, int position) {
                Toast.makeText(MainActivity.this, item.title + " - " + item.details, Toast.LENGTH_SHORT).show();
            }

            @Override
            public void onDelete(int position) {
                if (position >= 0 && position < items.size()) {
                    items.remove(position);
                    adapter.notifyItemRemoved(position);
                    tvStatusValue.setText("تم الحذف - العدد: " + items.size());
                }
            }
        });

        rvCaptures.setLayoutManager(new LinearLayoutManager(this));
        rvCaptures.setAdapter(adapter);

        btnActionOne.setOnClickListener(v -> tvStatusValue.setText("قيد التشغيل"));
        btnActionTwo.setOnClickListener(v -> tvStatusValue.setText("متوقف"));
        btnActionThree.setOnClickListener(v -> tvStatusValue.setText("تم التحديث - العدد: " + items.size()));
        btnPrimaryBottom.setOnClickListener(v -> {
            items.add(new CaptureItem("سجل #" + counter, "تم الحفظ بنجاح"));
            adapter.notifyItemInserted(items.size() - 1);
            counter++;
            tvStatusValue.setText("تم الحفظ - العدد: " + items.size());
        });
    }
}
