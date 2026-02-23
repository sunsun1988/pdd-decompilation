package com.xunmeng.pinduoduo.adapter_sdk.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.telephony.TelephonyManager;
import com.xunmeng.pinduoduo.sensitive_api.m;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotPhoneApi {
    public static String getDeviceId(Context context, String str) {
        return m.f(context, str);
    }

    public static String getDeviceId(TelephonyManager telephonyManager, int i, String str) {
        return m.e(telephonyManager, i, str);
    }

    public static String getDeviceId(TelephonyManager telephonyManager, String str) {
        return m.d(telephonyManager, str);
    }

    public static String getGlobalString(ContentResolver contentResolver, String str, String str2) {
        return m.b.a(contentResolver, str, str2);
    }

    public static String getString(ContentResolver contentResolver, String str, String str2) {
        return m.v(contentResolver, str, str2);
    }

    public static String getSubscriberId(TelephonyManager telephonyManager, String str) {
        return m.k(telephonyManager, str);
    }

    public static String getSystemString(ContentResolver contentResolver, String str, String str2) {
        return m.a.a(contentResolver, str, str2);
    }
}
