package com.xunmeng.pinduoduo.basekit.http.dns;

import android.text.TextUtils;
import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j {
    private static ArrayList<String> c;

    private static synchronized List<String> d() {
        ArrayList<String> arrayList;
        String arrayList2;
        synchronized (j.class) {
            if (c == null) {
                try {
                    c = (ArrayList) new Gson().fromJson(Configuration.getInstance().getConfiguration("Network.aliyun_ips", "[\n    \"218.11.1.159\",\n    \"180.97.162.22\",\n    \"120.55.238.169\"\n]"), new TypeToken<ArrayList<String>>() { // from class: com.xunmeng.pinduoduo.basekit.http.dns.a_0$1
                    }.getType());
                } catch (Exception e) {
                    Logger.logI("HttpDNSMonitor", "exception happened when parsing aliyunIpList:" + e.getMessage(), "0");
                    ITracker.error().c(NewBaseApplication.getContext()).e(30021).d(11).f(Log.getStackTraceString(e)).l();
                }
                Object[] objArr = new Object[1];
                ArrayList<String> arrayList3 = c;
                if (arrayList3 == null) {
                    arrayList2 = "null";
                } else {
                    arrayList2 = arrayList3.toString();
                }
                objArr[0] = arrayList2;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072L8\u0005\u0007%s", "0", objArr);
            }
            arrayList = c;
        }
        return arrayList;
    }

    public static void a(String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Kr", "0");
        } else if (TextUtils.isEmpty(str2)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ks", "0");
        } else if (TextUtils.isEmpty(str4)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072KG", "0");
        } else {
            List<String> d = d();
            if (d != null && !d.isEmpty() && e(str4, d)) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00072KH\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, str4, d.toString());
                HashMap hashMap = new HashMap();
                hashMap.put("host", str);
                hashMap.put("httpdnsResultIp", str4);
                hashMap.put("configInvalidIp", d.toString());
                hashMap.put("rawJsonResult", str2);
                hashMap.put("rawHeaderString", str3);
                ITracker.error().e(30021).c(NewBaseApplication.getContext()).a(str).d(10).g(hashMap).l();
            }
        }
    }

    public static boolean b(List<String> list) {
        for (String str : list) {
            if (e(str, d())) {
                return true;
            }
        }
        return false;
    }

    private static boolean e(String str, List<String> list) {
        for (String str2 : list) {
            if (str.contains(str2)) {
                return true;
            }
        }
        return false;
    }
}
