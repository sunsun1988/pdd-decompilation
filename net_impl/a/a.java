package com.xunmeng.pinduoduo.net_impl.a;

import android.util.Log;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.config.d;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.http.dns.HttpDns;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static CopyOnWriteArrayList<String> f18295a;
    private static volatile boolean e;

    private static boolean f(List<String> list) {
        if (list != null && f18295a != null && !list.isEmpty() && !f18295a.isEmpty()) {
            Iterator V = l.V(list);
            while (V.hasNext()) {
                String str = (String) V.next();
                Iterator<String> it = f18295a.iterator();
                while (it.hasNext()) {
                    if (l.S(str, it.next())) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void b() {
        String copyOnWriteArrayList;
        if (e) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00074aD", "0");
            return;
        }
        try {
            CopyOnWriteArrayList<String> copyOnWriteArrayList2 = (CopyOnWriteArrayList) new Gson().fromJson(Configuration.getInstance().getConfiguration("Network.aliyun_ips", "[\n    \"218.11.1.159\",\n    \"180.97.162.22\",\n    \"120.55.238.169\"\n]"), new TypeToken<CopyOnWriteArrayList<String>>() { // from class: com.xunmeng.pinduoduo.net_impl.a.a_4$1
            }.getType());
            f18295a = copyOnWriteArrayList2;
            Object[] objArr = new Object[1];
            if (copyOnWriteArrayList2 == null) {
                copyOnWriteArrayList = "null";
            } else {
                copyOnWriteArrayList = copyOnWriteArrayList2.toString();
            }
            objArr[0] = copyOnWriteArrayList;
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074aR\u0005\u0007%s", "0", objArr);
            Configuration.getInstance().registerListener("Network.aliyun_ips", new d() { // from class: com.xunmeng.pinduoduo.net_impl.a.a.1
                @Override // com.xunmeng.core.config.d
                public void onConfigChanged(String str, String str2, String str3) {
                    String copyOnWriteArrayList3;
                    try {
                        if ("Network.aliyun_ips".equalsIgnoreCase(str)) {
                            a.f18295a = (CopyOnWriteArrayList) new Gson().fromJson(str3, new TypeToken<CopyOnWriteArrayList<String>>() { // from class: com.xunmeng.pinduoduo.net_impl.a.a_4$2$1
                            }.getType());
                            Object[] objArr2 = new Object[2];
                            if (a.f18295a == null) {
                                copyOnWriteArrayList3 = "null";
                            } else {
                                copyOnWriteArrayList3 = a.f18295a.toString();
                            }
                            objArr2[0] = copyOnWriteArrayList3;
                            objArr2[1] = str3;
                            PLog.logI(com.pushsdk.a.d, "\u0005\u00074aC\u0005\u0007%s\u0005\u0007%s", "0", objArr2);
                        }
                    } catch (Exception e2) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00074aS\u0005\u0007%s", "0", Log.getStackTraceString(e2));
                    }
                }
            });
            e = true;
        } catch (Exception e2) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074b1\u0005\u0007%s", "0", Log.getStackTraceString(e2));
        }
    }

    private static boolean g() {
        if (!e) {
            b();
        }
        return e;
    }

    public static List<String> c(HttpDns.HostIPMapType hostIPMapType, String str, List<String> list) {
        if (!g()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074b2", "0");
            return list;
        } else if (list != null && f18295a != null && !list.isEmpty() && !f18295a.isEmpty()) {
            CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
            copyOnWriteArrayList.addAll(list);
            Iterator it = copyOnWriteArrayList.iterator();
            boolean z = false;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                Iterator<String> it2 = f18295a.iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    if (l.S(str2, next)) {
                        PLog.logE(com.pushsdk.a.d, "\u0005\u00074bj\u0005\u0007%s\u0005\u0007%s", "0", hostIPMapType, next);
                        copyOnWriteArrayList.remove(str2);
                        z = true;
                    }
                }
            }
            if (z) {
                HashMap hashMap = new HashMap();
                l.I(hashMap, "ipType", com.pushsdk.a.d + hostIPMapType);
                l.I(hashMap, "host", str);
                l.I(hashMap, "ips", list.toString());
                l.I(hashMap, "filteredIps", copyOnWriteArrayList.toString());
                l.I(hashMap, "configAliIps", f18295a.toString());
                ITracker.error().e(30021).c(NewBaseApplication.getContext()).d(2).a(str).g(hashMap).l();
            }
            return copyOnWriteArrayList;
        } else {
            return list;
        }
    }

    public static void d(HttpDns.HostIPMapType hostIPMapType, String str, List<String> list) {
        if (!g()) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074bv", "0");
        } else if (f(list)) {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00074bw\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", com.pushsdk.a.d + hostIPMapType, str, list.toString(), f18295a.toString());
            HashMap hashMap = new HashMap();
            l.I(hashMap, "ipType", com.pushsdk.a.d + hostIPMapType);
            l.I(hashMap, "host", str);
            l.I(hashMap, "ips", list.toString());
            l.I(hashMap, "configAliIps", f18295a.toString());
            ITracker.error().e(30021).c(NewBaseApplication.getContext()).d(1).a(str).g(hashMap).l();
        }
    }
}
