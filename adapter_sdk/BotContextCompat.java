package com.xunmeng.pinduoduo.adapter_sdk;

import android.content.Context;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.content.ContextCompat;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotContextCompat {
    private static final String TAG = "BotContextCompat";

    public static boolean startActivities(Context context, Intent[] intentArr) {
        return com.xunmeng.pinduoduo.sa.aop.b.d(context, intentArr, "com.xunmeng.pinduoduo.adapter_sdk.BotContextCompat#startActivities");
    }

    public static boolean startActivities(Context context, Intent[] intentArr, Bundle bundle) {
        return com.xunmeng.pinduoduo.sa.aop.b.e(context, intentArr, bundle, "com.xunmeng.pinduoduo.adapter_sdk.BotContextCompat#startActivities");
    }

    public static void startActivity(Context context, Intent intent, Bundle bundle) {
        com.xunmeng.pinduoduo.sa.aop.b.f(context, intent, bundle, "com.xunmeng.pinduoduo.adapter_sdk.BotContextCompat#startActivity");
    }

    public static Context createDeviceProtectedStorageContext(Context context) {
        return ContextCompat.createDeviceProtectedStorageContext(context);
    }

    public static File getCodeCacheDir(Context context) {
        return ContextCompat.getCodeCacheDir(context);
    }

    public static int getColor(Context context, int i) {
        return ContextCompat.getColor(context, i);
    }

    public static ColorStateList getColorStateList(Context context, int i) {
        return ContextCompat.getColorStateList(context, i);
    }

    public static File getDataDir(Context context) {
        return ContextCompat.getDataDir(context);
    }

    public static Drawable getDrawable(Context context, int i) {
        return ContextCompat.getDrawable(context, i);
    }

    public static File[] getExternalCacheDirs(Context context) {
        return ContextCompat.getExternalCacheDirs(context);
    }

    public static File[] getExternalFilesDirs(Context context, String str) {
        return ContextCompat.getExternalFilesDirs(context, str);
    }

    public static File getNoBackupFilesDir(Context context) {
        return ContextCompat.getNoBackupFilesDir(context);
    }

    public static File[] getObbDirs(Context context) {
        return ContextCompat.getObbDirs(context);
    }

    public static String getSystemServiceName(Context context, Class<?> cls) {
        return ContextCompat.getSystemServiceName(context, cls);
    }

    public static boolean isDeviceProtectedStorage(Context context) {
        return ContextCompat.isDeviceProtectedStorage(context);
    }

    public static void startForegroundService(Context context, Intent intent) {
        ContextCompat.startForegroundService(context, intent);
    }
}
