package com.xunmeng.pinduoduo.sensitive_api_impl.a;

import android.content.Context;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.album.plugin.support.base.EBizType;
import com.xunmeng.pinduoduo.sensitive_api.k.d;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static TelephonyManager a(Context context) {
        if (context == null) {
            return null;
        }
        try {
            return (TelephonyManager) context.getSystemService("phone");
        } catch (SecurityException e) {
            Logger.logE("Pdd.PhoneInfo", e.getMessage(), "0");
            return null;
        } catch (Exception e2) {
            Logger.logE("Pdd.PhoneInfo", e2.getMessage(), "0");
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String b(Context context) {
        String str;
        if (Build.VERSION.SDK_INT >= 23) {
            return d.a();
        }
        WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
        if (wifiManager != null) {
            WifiInfo connectionInfo = wifiManager.getConnectionInfo();
            if (connectionInfo != null) {
                str = connectionInfo.getMacAddress();
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                return str.toUpperCase();
            }
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String c(Context context) {
        String str;
        try {
            str = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Exception e) {
            Logger.e("Pdd.PhoneInfo", e);
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                return Settings.Secure.getString(context.getContentResolver(), "android_id");
            } catch (Exception e2) {
                Logger.e("Pdd.PhoneInfo", e2);
                return str;
            }
        }
        return str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String d(Context context) {
        int i;
        try {
            TelephonyManager telephonyManager = (TelephonyManager) context.getSystemService("phone");
            if (telephonyManager != null) {
                i = telephonyManager.getPhoneType();
            } else {
                i = 0;
            }
            if (i != 1) {
                if (i != 2) {
                    return EBizType.UNKNOWN_BIZCODE;
                }
                return "CDMA";
            }
            return "GSM";
        } catch (SecurityException e) {
            Logger.e("Pdd.PhoneInfo", e);
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static String e(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            return Build.SERIAL;
        }
        return "unknown";
    }
}
