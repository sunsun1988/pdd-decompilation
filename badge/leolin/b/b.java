package com.xunmeng.pinduoduo.badge.leolin.b;

import android.database.Cursor;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    public static void a(Cursor cursor) {
        if (cursor != null && !cursor.isClosed()) {
            cursor.close();
        }
    }
}
