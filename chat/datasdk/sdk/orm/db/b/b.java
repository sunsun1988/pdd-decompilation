package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.b;

import android.util.Log;
import com.tencent.wcdb.DefaultDatabaseErrorHandler;
import com.tencent.wcdb.database.SQLiteDatabase;
import com.xunmeng.pinduoduo.aop_defensor.l;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b implements com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.c {
    private SQLiteDatabase g;

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.c
    public boolean a() {
        SQLiteDatabase sQLiteDatabase = this.g;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.isOpen();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.c
    public void b() {
        SQLiteDatabase sQLiteDatabase = this.g;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.beginTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.c
    public void c() {
        SQLiteDatabase sQLiteDatabase = this.g;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.setTransactionSuccessful();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.c
    public boolean d() {
        SQLiteDatabase sQLiteDatabase = this.g;
        if (sQLiteDatabase != null) {
            return sQLiteDatabase.inTransaction();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.c
    public void e() {
        SQLiteDatabase sQLiteDatabase = this.g;
        if (sQLiteDatabase != null) {
            sQLiteDatabase.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.a.c
    public void f() {
        if (this.g != null) {
            try {
                new DefaultDatabaseErrorHandler().onCorruption(this.g);
            } catch (Exception e) {
                com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("SQLiteDatabaseNew", Log.getStackTraceString(e));
            }
        }
    }

    public b(String str) {
        try {
            this.g = f.b(str).f10844a.a();
        } catch (Exception e) {
            com.xunmeng.pinduoduo.chat.datasdk.sdk.service.a.e.d("SQLiteDatabaseNew", "Exception  " + l.s(e));
            com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.a.f.a(e);
        }
    }
}
