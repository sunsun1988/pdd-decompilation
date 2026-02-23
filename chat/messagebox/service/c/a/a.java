package com.xunmeng.pinduoduo.chat.messagebox.service.c.a;

import android.database.DatabaseErrorHandler;
import android.database.DefaultDatabaseErrorHandler;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements DatabaseErrorHandler {

    /* renamed from: a  reason: collision with root package name */
    DefaultDatabaseErrorHandler f11996a = new DefaultDatabaseErrorHandler();

    @Override // android.database.DatabaseErrorHandler
    public void onCorruption(SQLiteDatabase sQLiteDatabase) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000730s", "0");
        this.f11996a.onCorruption(sQLiteDatabase);
        if (TextUtils.equals(new File(sQLiteDatabase.getPath()).getName(), com.orm.a.a.b(NewBaseApplication.b))) {
            com.xunmeng.pinduoduo.chat.base.db.a.a(new Exception("MsgBoxSugarDbErrorHandler"), 19);
        }
    }
}
