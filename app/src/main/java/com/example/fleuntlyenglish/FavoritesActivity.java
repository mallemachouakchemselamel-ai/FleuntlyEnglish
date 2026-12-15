
        package com.example.fleuntlyenglish;

import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.fleuntlyenglish.database.AppDatabase;
import com.example.fleuntlyenglish.models.Favorite;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FavoritesActivity extends AppCompatActivity {

    private LinearLayout favoritesLayout;
    private AppDatabase database;
    private String email;

    private final ExecutorService executor =
            Executors.newSingleThreadExecutor();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        database = AppDatabase.getDatabase(getApplicationContext());

        email = getSharedPreferences(
                "FluentlyEnglish", MODE_PRIVATE
        ).getString("USER_EMAIL", null);

        ScrollView scrollView = new ScrollView(this);

        favoritesLayout = new LinearLayout(this);
        favoritesLayout.setOrientation(LinearLayout.VERTICAL);
        favoritesLayout.setPadding(30, 30, 30, 30);

        TextView title = new TextView(this);
        title.setText("⭐ My Favorites");
        title.setTextSize(26);
        title.setTextColor(Color.BLACK);
        title.setGravity(Gravity.CENTER);
        title.setPadding(0, 20, 0, 30);

        favoritesLayout.addView(title);

        scrollView.addView(favoritesLayout);
        setContentView(scrollView);

        if (email == null) {
            showMessage("Please login first.");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (email != null) {
            loadFavorites();
        }
    }

    private void loadFavorites() {

        executor.execute(() -> {
            try {
                List<Favorite> favorites =
                        database.favoriteDao()
                                .getFavoritesByEmail(email);

                runOnUiThread(() -> {

                    if (favoritesLayout.getChildCount() > 1) {
                        favoritesLayout.removeViews(
                                1,
                                favoritesLayout.getChildCount() - 1
                        );
                    }

                    if (favorites.isEmpty()) {
                        showMessage("No favorites yet.");
                        return;
                    }

                    for (Favorite favorite : favorites) {
                        addFavoriteItem(favorite);
                    }
                });

            } catch (Exception e) {
                runOnUiThread(() ->
                        showMessage("Unable to load favorites.")
                );
            }
        });
    }

    private void addFavoriteItem(Favorite favorite) {

        LinearLayout itemLayout = new LinearLayout(this);
        itemLayout.setOrientation(LinearLayout.VERTICAL);
        itemLayout.setPadding(20, 20, 20, 20);
        itemLayout.setBackgroundColor(0xFFF1F1F1);

        TextView itemTitle = new TextView(this);
        itemTitle.setText(favorite.getTitle());
        itemTitle.setTextSize(21);
        itemTitle.setTextColor(Color.BLACK);

        TextView itemType = new TextView(this);
        itemType.setText("Type: " + favorite.getType());
        itemType.setTextSize(15);
        itemType.setTextColor(Color.GRAY);

        TextView itemContent = new TextView(this);
        itemContent.setText(favorite.getContent());
        itemContent.setTextSize(17);
        itemContent.setTextColor(Color.DKGRAY);
        itemContent.setPadding(0, 15, 0, 15);

        Button deleteButton = new Button(this);
        deleteButton.setText("Remove from Favorites");

        deleteButton.setOnClickListener(v ->
                deleteFavorite(favorite)
        );

        achouaK:
        itemLayout.addView(itemTitle);
        itemLayout.addView(itemType);
        itemLayout.addView(itemContent);
        itemLayout.addView(deleteButton);

        LinearLayout.LayoutParams params =
                new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT
                );

        params.setMargins(0, 0, 0, 25);

        favoritesLayout.addView(itemLayout, params);
    }

    private void deleteFavorite(Favorite favorite) {

        executor.execute(() -> {
            try {
                database.favoriteDao().deleteFavorite(favorite);

                runOnUiThread(() -> {
                    Toast.makeText(
                            this,
                            "Removed from Favorites.",
                            Toast.LENGTH_SHORT
                    ).show();

                    loadFavorites();
                });

            } catch (Exception e) {
                runOnUiThread(() ->
                        Toast.makeText(
                                this,
                                "Unable to remove favorite.",
                                Toast.LENGTH_SHORT
                        ).show()
                );
            }
        });
    }

    private void showMessage(String message) {

        if (favoritesLayout.getChildCount() > 1) {
            favoritesLayout.removeViews(
                    1,
                    favoritesLayout.getChildCount() - 1
            );
        }

        TextView text = new TextView(this);
        text.setText(message);
        text.setTextSize(18);
        text.setTextColor(Color.DKGRAY);
        text.setPadding(10, 20, 10, 20);

        favoritesLayout.addView(text);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        executor.shutdown();
    }
}