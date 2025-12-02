package com.bmkg.retrofitIndra.api.adapter;

import android.content.Context;
import android.graphics.drawable.PictureDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bmkg.retrofitIndra.api.R;
import com.bmkg.retrofitIndra.api.model.CuacaItem;
import com.bumptech.glide.Glide;

import java.util.List;

/**
 * Gunakan CuacaItem sebagai tipe data nyata, bukan generic T.
 */
public class WeatherHourAdapter extends RecyclerView.Adapter<WeatherHourAdapter.ViewHolder> {

    private final List<CuacaItem> hourlyData;
    private final Context context;

    public WeatherHourAdapter(List<CuacaItem> hourlyData, Context context) {
        this.hourlyData = hourlyData;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context)
                .inflate(R.layout.item_weather_hour, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        CuacaItem weather = hourlyData.get(position);

        holder.tvTime.setText(weather.getHour());
        holder.tvTemp.setText(weather.t + "°");
        holder.tvDesc.setText(weather.weather_desc);

        String iconUrl = weather.image.replace(" ", "%20");

        Glide.with(context)
                .as(PictureDrawable.class)
                .load(iconUrl)
                .into(holder.ivIcon);
    }

    @Override
    public int getItemCount() {
        return hourlyData.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTime, tvTemp, tvDesc;
        ImageView ivIcon;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTime = itemView.findViewById(R.id.tvTime);
            tvTemp = itemView.findViewById(R.id.tvTemp);
            tvDesc = itemView.findViewById(R.id.tvDesc);
            ivIcon = itemView.findViewById(R.id.ivIcon);
        }
    }
}
