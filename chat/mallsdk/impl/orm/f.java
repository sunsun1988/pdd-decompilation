package com.xunmeng.pinduoduo.chat.mallsdk.impl.orm;

import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f implements DatabaseErrorHandler {

    /* renamed from: a  reason: collision with root package name */
    private DefaultDatabaseErrorHandler f11953a = new DefaultDatabaseErrorHandler();

    @Override // android.database.DatabaseErrorHandler
    public void onCorruption(SQLiteDatabase sQLiteDatabase) {
        com.xunmeng.pinduoduo.chat.mallsdk.b.a.a("MallSugarDatabaseErrorHandler", "onCorruption");
        this.f11953a.onCorruption(sQLiteDatabase);
        if (TextUtils.equals(new File(sQLiteDatabase.getPath()).getName(), com.xunmeng.pinduoduo.chat.mallsdk.b.b.c())) {
            com.xunmeng.pinduoduo.chat.base.db.a.a(new Exception("MallSugarDatabaseErrorHandler"), 15);
        }
    }
}
