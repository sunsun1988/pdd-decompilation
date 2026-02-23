package com.xunmeng.pinduoduo.adapter_sdk.utils;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotStorageUtil {
    private static final String TAG = "BotStorageUtil";

    @Deprecated
    public static boolean delete(File file) {
        return StorageApi.h(file, "com.xunmeng.pinduoduo.adapter_sdk.utils.BotStorageUtil");
    }

    @Deprecated
    public static void deleteDir(File file) {
        StorageApi.i(file, "com.xunmeng.pinduoduo.adapter_sdk.utils.BotStorageUtil");
    }

    public static long[] getSdCardMemory(String str) {
        Logger.logI(TAG, "getSdCardMemory=" + str, "0");
        return StorageApi.t();
    }

    public static boolean delete(File file, String str) {
        return StorageApi.h(file, str);
    }

    public static File getExternalCacheDir(Context context, String str) {
        return StorageApi.f(context, str);
    }

    public static File getExternalFilesDir(Context context, String str, String str2) {
        return StorageApi.e(context, str, str2);
    }

    public static File getExternalStorageDirectory(String str) {
        return StorageApi.c(str);
    }

    public static final boolean isExternalStorageExist() {
        return StorageApi.s();
    }

    public static void deleteDir(File file, String str) {
        StorageApi.i(file, str);
    }
}
