package com.example.fleuntlyenglish.database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.example.fleuntlyenglish.dao.LearnerDao;
import com.example.fleuntlyenglish.dao.QuizResultDao;
import com.example.fleuntlyenglish.models.Learner;
import com.example.fleuntlyenglish.models.QuizResult;
import com.example.fleuntlyenglish.dao.FavoriteDao;
import com.example.fleuntlyenglish.models.Favorite;

@Database(
        entities = {Learner.class, QuizResult.class, Favorite.class},
        version = 3,
        exportSchema = false
)
public abstract class AppDatabase extends RoomDatabase {

    private static volatile AppDatabase INSTANCE;

    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS quiz_results (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "learnerEmail TEXT, " +
                            "level TEXT, " +
                            "score INTEGER NOT NULL, " +
                            "totalQuestions INTEGER NOT NULL, " +
                            "completedAt INTEGER NOT NULL)"
            );
        }
    };
    static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL(
                    "CREATE TABLE IF NOT EXISTS favorites (" +
                            "id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, " +
                            "learnerEmail TEXT, " +
                            "title TEXT, " +
                            "content TEXT, " +
                            "type TEXT, " +
                            "addedAt INTEGER NOT NULL)"
            );
        }
    };

    public abstract LearnerDao learnerDao();

    public abstract QuizResultDao quizResultDao();

    public abstract FavoriteDao favoriteDao();
    public static AppDatabase getDatabase(Context context) {

        if (INSTANCE == null) {
            synchronized (AppDatabase.class) {
                if (INSTANCE == null) {
                    INSTANCE = Room.databaseBuilder(
                                    context.getApplicationContext(),
                                    AppDatabase.class,
                                    "fluently_english_database"
                            )
                            .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                            .build();
                }
            }
        }

        return INSTANCE;
    }
}