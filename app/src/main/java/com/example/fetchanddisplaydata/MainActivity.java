package com.example.fetchanddisplaydata;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.WindowInsetsController;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.helloworld.R;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private ArticleAdapter adapter;
    private ProgressBar progressBar;
    private TextView tvArticleCount;
    private MaterialButton btnRefresh;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_fetch_display);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.fetchMain), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // White status bar icons (dark background)
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.R) {
            getWindow().getInsetsController().setSystemBarsAppearance(
                    0, WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(
                    getWindow().getDecorView().getSystemUiVisibility()
                            & ~View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        // ── Get UI references ──
        recyclerView    = findViewById(R.id.recyclerView);
        progressBar     = findViewById(R.id.progressBar);
        tvArticleCount  = findViewById(R.id.tvArticleCount);
        btnRefresh      = findViewById(R.id.btnRefresh);

        // ── Step 2: Set up RecyclerView with LinearLayoutManager ──
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // ── Step 1: Define the predefined data list ──
        List<Article> articles = buildArticleList();

        // ── Step 2: Attach adapter — data is now displayed dynamically ──
        adapter = new ArticleAdapter(articles);
        recyclerView.setAdapter(adapter);
        updateCount(articles.size());

        // ── Refresh button: simulates fetching new/shuffled data ──
        btnRefresh.setOnClickListener(v -> simulateFetch());
    }

    /**
     * Step 1: Defines a list/array with predefined article data.
     * In a real app, this data would come from a REST API or database.
     */
    private List<Article> buildArticleList() {
        List<Article> list = new ArrayList<>();

        list.add(new Article(
                "Getting Started with Android Development",
                "Learn the fundamentals of Android development using Java and Android Studio. We cover Activities, Intents, and basic layouts to help you build your first app.",
                "Android", "Ravi Kumar", "🧑‍💻", "5 min read"
        ));
        list.add(new Article(
                "RecyclerView vs ListView: Which to Use?",
                "An in-depth comparison of RecyclerView and ListView. Understand the ViewHolder pattern, performance differences, and when to choose one over the other.",
                "UI/UX", "Priya Sharma", "👩‍🎨", "4 min read"
        ));
        list.add(new Article(
                "Understanding the Android Activity Lifecycle",
                "Master the six lifecycle callbacks — onCreate, onStart, onResume, onPause, onStop, and onDestroy — with real-world examples and common pitfalls.",
                "Android", "Arjun Singh", "⚡", "7 min read"
        ));
        list.add(new Article(
                "Designing Beautiful Dark Mode UIs",
                "Dark mode is more than flipping a colour. Explore contrast ratios, elevation overlays, and colour token systems to craft stunning dark-theme interfaces.",
                "Design", "Meera Nair", "🎨", "6 min read"
        ));
        list.add(new Article(
                "Kotlin vs Java for Android: 2025 Perspective",
                "Both languages power millions of Android apps. This article compares syntax, null safety, coroutines, and productivity to help you pick the right tool.",
                "Dev Tools", "Siddharth Rao", "☕", "8 min read"
        ));
        list.add(new Article(
                "Working with REST APIs in Android",
                "Fetch remote data using OkHttp and Gson. Learn to parse JSON responses, handle errors gracefully, and display results in a RecyclerView.",
                "Networking", "Ananya Das", "🌐", "9 min read"
        ));
        list.add(new Article(
                "Material Design 3: Building Modern Apps",
                "Google's latest design system brings dynamic colour, updated components, and improved motion. Discover how to implement M3 in your Android projects.",
                "Design", "Rohan Mehta", "✨", "5 min read"
        ));
        list.add(new Article(
                "Room Database: Persistent Local Storage",
                "Room provides a robust abstraction layer over SQLite. Learn entities, DAOs, and the database class to store and query data efficiently offline.",
                "Database", "Kavya Iyer", "🗄️", "7 min read"
        ));
        list.add(new Article(
                "Building Smooth Animations in Android",
                "From property animators to motion layout, Android offers powerful tools for creating fluid, user-delighting animations that feel natural and responsive.",
                "UI/UX", "Vikram Joshi", "🎬", "6 min read"
        ));
        list.add(new Article(
                "Clean Architecture for Android Apps",
                "Structure your code with separation of concerns using Clean Architecture. Explore Presentation, Domain, and Data layers with practical code examples.",
                "Architecture", "Deepa Nambiar", "🏗️", "10 min read"
        ));

        return list;
    }

    /**
     * Simulates an async data fetch: shows spinner → shuffles list → hides spinner.
     * Demonstrates dynamic data display update (Step 2).
     */
    private void simulateFetch() {
        btnRefresh.setEnabled(false);
        progressBar.setVisibility(View.VISIBLE);
        recyclerView.setVisibility(View.INVISIBLE);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            // Shuffle the list to simulate fresh fetched data
            List<Article> freshData = buildArticleList();
            Collections.shuffle(freshData);

            // Step 2: Update the RecyclerView dynamically
            adapter.updateData(freshData);
            updateCount(freshData.size());

            progressBar.setVisibility(View.GONE);
            recyclerView.setVisibility(View.VISIBLE);
            recyclerView.scrollToPosition(0);
            btnRefresh.setEnabled(true);
        }, 1200); // 1.2s simulated network delay
    }

    private void updateCount(int count) {
        tvArticleCount.setText(count + " articles");
    }
}