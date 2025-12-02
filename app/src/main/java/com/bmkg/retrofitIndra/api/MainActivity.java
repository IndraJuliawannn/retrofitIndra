package com.bmkg.retrofitIndra.api;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import com.bmkg.retrofitIndra.api.adapter.LocationAdapter;
import com.bmkg.retrofitIndra.api.model.Location;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView rvLocations;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        TextView tvTitle = findViewById(R.id.tvTitle);
        tvTitle.setText("Pilih Kelurahan");

        rvLocations = findViewById(R.id.rvLocations);
        rvLocations.setLayoutManager(new LinearLayoutManager(this));

        List<Location> locations = getSragiVillages();

        LocationAdapter adapter = new LocationAdapter(locations, location -> {
            Intent intent = new Intent(MainActivity.this, WeatherActivity.class);
            intent.putExtra("location_code", location.getCode());
            intent.putExtra("location_name", location.getFullName());
            startActivity(intent);
        });

        rvLocations.setAdapter(adapter);
    }

    private List<Location> getSragiVillages() {
        List<Location> villages = new ArrayList<>();

        villages.add(new Location("1", "Jambu Timur", "33.29.09.2009",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("2", "Jambu Barat", "33.29.09.2008",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("3", "Suwawal", "33.29.09.2001",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("4", "Suwawal Timur", "33.29.09.2002",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("5", "Mlonggo", "33.29.09.2003",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("6", "Tengguli", "33.29.09.2004",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("7", "Karanganyar", "33.29.09.2005",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("8", "Karanggondang", "33.29.09.2006",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("9", "Banyuputih", "33.29.09.2007",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));
        villages.add(new Location("10", "Sinanggul", "33.29.09.2010",
                "Jawa Tengah", "Kabupaten Jepara", "Mlonggo"));

        return villages;
    }
}