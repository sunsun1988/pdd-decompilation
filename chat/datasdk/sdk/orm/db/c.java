package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.Build;
import android.util.Log;
import com.orm.a.i;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.service.ISDKOpenPoint;
import com.xunmeng.router.Router;
import java.lang.reflect.Field;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends SQLiteOpenHelper {
    private final d b;
    private SQLiteDatabase c;
    private String d;

    public synchronized SQLiteDatabase a() {
        SQLiteDatabase sQLiteDatabase = this.c;
        if (sQLiteDatabase == null || !sQLiteDatabase.isOpen()) {
            e();
            SQLiteDatabase writableDatabase = getWritableDatabase();
            this.c = writableDatabase;
            writableDatabase.enableWriteAheadLogging();
        }
        return this.c;
    }

    public c(Context context, String str, String str2) {
        super(context, str, new i(com.orm.a.a.c(context)), 1, new a());
        this.d = str2;
        this.b = new d(context, str2);
    }

    private void e() {
        if (Build.VERSION.SDK_INT >= 27) {
            try {
                Field declaredField = SQLiteOpenHelper.class.getDeclaredField("mOpenParamsBuilder");
                declaredField.setAccessible(true);
                SQLiteDatabase.OpenParams.Builder builder = (SQLiteDatabase.OpenParams.Builder) declaredField.get(this);
                builder.addOpenFlags(16);
                declaredField.set(this, builder);
            } catch (IllegalAccessException e) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("MsgSQLiteOpenHelper_AOSP", Log.getStackTraceString(e));
            } catch (NoSuchFieldException e2) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("MsgSQLiteOpenHelper_AOSP", Log.getStackTraceString(e2));
            } catch (Exception e3) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("MsgSQLiteOpenHelper_AOSP", Log.getStackTraceString(e3));
            }
        }
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("MsgSQLiteOpenHelper_AOSP", "onCreate");
        this.b.a(sQLiteDatabase);
        ((ISDKOpenPoint) Router.build("chat_sdk_open_point_service").getModuleService(ISDKOpenPoint.class)).onDbCreate(this.d);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        this.b.c(this.c, i, i2);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.a("MsgSQLiteOpenHelper_AOSP", "onUpgrade");
        long currentTimeMillis = System.currentTimeMillis();
        this.b.b(sQLiteDatabase, i, i2);
        f.a(System.currentTimeMillis() - currentTimeMillis);
    }
}
