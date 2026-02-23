package com.xunmeng.pinduoduo.xlog_upload;

import android.text.TextUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.xlog_upload.XlogUpload;

/* loaded from: classes6.dex */
public abstract /* synthetic */ class c {
    public static String a(b bVar, String str) {
        if (TextUtils.equals("main", str)) {
            return com.pushsdk.a.d;
        }
        return str;
    }

    public static void e(b bVar) {
        PLog.appenderFlush(!k.f());
    }

    public static boolean c(b bVar, XlogUpload.Scenes scenes) {
        return true;
    }

    public static String b(b bVar) {
        return com.pushsdk.a.d;
    }

    public static String d(b bVar) {
        return com.pushsdk.a.d;
    }

    public static void f() {
        b bVar = b.f26252a;
    }
}
