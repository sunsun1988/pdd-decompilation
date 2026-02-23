package com.xunmeng.pinduoduo.data_reporter.a;

import android.content.Context;
import android.database.DatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends SQLiteOpenHelper {
    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        try {
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS `data_list` (`log_id` TEXT NOT NULL, `url` TEXT, `priority` INTEGER NOT NULL, `event_string` TEXT, `time` INTEGER NOT NULL, PRIMARY KEY(`log_id`))");
            sQLiteDatabase.execSQL("CREATE  INDEX `index_data_list_url_priority` ON `data_list` (`url`, `priority`)");
            sQLiteDatabase.execSQL("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            sQLiteDatabase.execSQL("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, \"f611297f5472b4433df52891dc5d6705\")");
        } catch (Exception e) {
            Logger.e("DataReporter.DatabaseOpenHelper", e);
        }
    }

    public b(Context context, String str, SQLiteDatabase.CursorFactory cursorFactory, int i, DatabaseErrorHandler databaseErrorHandler) {
        super(context, str, cursorFactory, i, databaseErrorHandler);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
    }
}
