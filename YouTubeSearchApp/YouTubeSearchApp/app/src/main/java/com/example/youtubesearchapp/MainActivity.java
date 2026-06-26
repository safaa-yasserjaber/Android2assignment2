package com.example.youtubesearchapp;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class MainActivity extends AppCompatActivity {

    private static final String API_KEY = "AIzaSyAEk7F_bbhTFUWxwJXDn5fzxviwCJYk7EY";

    EditText etSearch;
    Button btnSearch;
    RecyclerView recyclerView;
    ProgressBar progressBar;

    List<VideoItem> videoList;
    VideoAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etSearch = findViewById(R.id.etSearch);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerView = findViewById(R.id.recyclerView);
        progressBar = findViewById(R.id.progressBar);

        videoList = new ArrayList<>();

        adapter = new VideoAdapter(this, videoList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        btnSearch.setOnClickListener(v -> {
            String query = etSearch.getText().toString().trim();

            if (query.isEmpty()) {
                Toast.makeText(this, "اكتب كلمة بحث", Toast.LENGTH_SHORT).show();
                return;
            }

            searchVideos(query);
        });
    }

    private void searchVideos(String query) {

        progressBar.setVisibility(View.VISIBLE);

        YouTubeApi api = RetrofitClient.getClient().create(YouTubeApi.class);

        Call<YouTubeResponse> call = api.searchVideos(
                "snippet",
                "video",
                query,
                10,
                API_KEY
        );

        call.enqueue(new Callback<YouTubeResponse>() {
            @Override
            public void onResponse(Call<YouTubeResponse> call, Response<YouTubeResponse> response) {

                progressBar.setVisibility(View.GONE);
                videoList.clear();

                if (response.isSuccessful() && response.body() != null) {

                    for (Item item : response.body().items) {

                        String videoId = item.id != null ? item.id.videoId : "";

                        videoList.add(new VideoItem(
                                item.snippet.title,
                                item.snippet.description,
                                item.snippet.publishedAt,
                                item.snippet.channelTitle,
                                item.snippet.thumbnails.medium.url,
                                videoId
                        ));
                    }

                    adapter.notifyDataSetChanged();

                    if (videoList.isEmpty()) {
                        Toast.makeText(MainActivity.this, "لا توجد نتائج", Toast.LENGTH_SHORT).show();
                    }

                } else {
                    Toast.makeText(MainActivity.this,
                            "Error Code: " + response.code(),
                            Toast.LENGTH_LONG).show();                }
            }

            @Override
            public void onFailure(Call<YouTubeResponse> call, Throwable t) {
                progressBar.setVisibility(View.GONE);
                Toast.makeText(MainActivity.this,
                        t.getMessage(),
                        Toast.LENGTH_LONG).show();            }
        });
    }
}