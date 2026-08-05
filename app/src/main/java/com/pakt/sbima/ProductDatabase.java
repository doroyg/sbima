package com.pakt.sbima;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;

@Database(entities = {Product.class}, version = 1, exportSchema = false)
public abstract class ProductDatabase extends RoomDatabase {

    private static volatile ProductDatabase instance;

    public abstract ProductDataAccessObject productDataAccessObject();

    public static synchronized ProductDatabase getInstance(Context context) {
        if (instance == null) {
            instance = Room
                    .databaseBuilder(context.getApplicationContext(), ProductDatabase.class, "sbima")
                    .fallbackToDestructiveMigration()
                    .build();
        }
        return instance;
    }
}
