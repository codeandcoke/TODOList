package com.svalero.todolist.db;

import static com.svalero.todolist.util.Constants.DATABASE_NAME;

import android.content.Context;

import androidx.room.Room;

public class DatabaseUtil {

    public static AppDatabase getDb(Context context) {
        return Room.databaseBuilder(context, AppDatabase.class, DATABASE_NAME)
                .allowMainThreadQueries().build();
    }
}
