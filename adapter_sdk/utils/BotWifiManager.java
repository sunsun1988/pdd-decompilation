package com.xunmeng.pinduoduo.adapter_sdk.utils;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.xunmeng.pinduoduo.sensitive_api.j;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class BotWifiManager {
    public static WifiInfo getConnectionInfo(WifiManager wifiManager, String str) {
        return j.f(wifiManager, str);
    }

    public static List<ScanResult> getScanResults(WifiManager wifiManager, String str) {
        return j.h(wifiManager, str);
    }
}
