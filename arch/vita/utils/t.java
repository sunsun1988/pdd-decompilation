package com.xunmeng.pinduoduo.arch.vita.utils;

import android.app.PddActivityThread;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class t {
    public static boolean a() {
        try {
            return com.xunmeng.pinduoduo.arch.vita.b.a.b().f().getPackageName().equals(PddActivityThread.currentProcessName());
        } catch (Exception e) {
            Logger.e("Vita.ProcessUtils", "get isMainProcess exception", e);
            return false;
        }
    }

    public static boolean b() {
        String currentProcessName = PddActivityThread.currentProcessName();
        String currentPackageName = PddActivityThread.currentPackageName();
        return TextUtils.equals(currentProcessName, currentPackageName + ":titan");
    }
}
