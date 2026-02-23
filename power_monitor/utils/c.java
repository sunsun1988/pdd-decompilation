package com.xunmeng.pinduoduo.power_monitor.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.d;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.arch.vita.database.VitaDatabase;
import com.xunmeng.pinduoduo.basekit.commonutil.AppUtils;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.power_stats_sdk.network.NetInfoStats;
import com.xunmeng.pinduoduo.process_stats.PowerIpcManager;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c {
    private static final SimpleDateFormat r = new SimpleDateFormat("yyyyMMddHHmmss");
    private static final SimpleDateFormat s = new SimpleDateFormat("yyyyMMddHH");
    private static final DecimalFormat t = new DecimalFormat("#.######");
    private static long u = 0;

    public static boolean d(Context context) {
        try {
            Intent registerReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (registerReceiver == null) {
                return false;
            }
            int intExtra = registerReceiver.getIntExtra("status", -1);
            Logger.logD(com.pushsdk.a.d, "\u0005\u00074Aw\u0005\u0007%s", "0", Integer.valueOf(intExtra));
            if (intExtra != 2) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            Logger.e("PowerUtils", th);
            return false;
        }
    }

    public static String c() {
        try {
            return r.format(Long.valueOf(System.currentTimeMillis()));
        } catch (Exception unused) {
            return String.valueOf(System.currentTimeMillis() / 1000);
        }
    }

    public static Pair<Long, Long> f(Context context, String str) {
        long j;
        Network[] allNetworks;
        NetworkCapabilities networkCapabilities;
        long j2 = 0;
        if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
            ConnectivityManager connectivityManager = (ConnectivityManager) l.P(context, "connectivity");
            long j3 = 0;
            j = 0;
            for (Network network : connectivityManager.getAllNetworks()) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                if (networkInfo != null && ((networkInfo.isConnected() || networkInfo.isConnectedOrConnecting()) && l.S(networkInfo.getTypeName(), str) && (networkCapabilities = connectivityManager.getNetworkCapabilities(network)) != null)) {
                    j3 = networkCapabilities.getLinkDownstreamBandwidthKbps() * 1024;
                    j = 1024 * networkCapabilities.getLinkUpstreamBandwidthKbps();
                    if (j3 > 0 || j > 0) {
                        break;
                    }
                }
            }
            j2 = j3;
        } else {
            j = 0;
        }
        return new Pair<>(Long.valueOf(j2), Long.valueOf(j));
    }

    public static boolean g() {
        if (Build.VERSION.SDK_INT >= 29 && com.xunmeng.pinduoduo.power.base.a.b.j()) {
            return true;
        }
        return false;
    }

    public static String h(double d) {
        return t.format(d);
    }

    public static List<Map<String, Object>> k(String str) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray c = k.c(str);
        for (int i = 0; i < c.length(); i++) {
            JSONObject optJSONObject = c.optJSONObject(i);
            if (optJSONObject != null) {
                HashMap hashMap = new HashMap();
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    String optString = optJSONObject.optString(next);
                    if (optString != null) {
                        l.I(hashMap, next, optString);
                    }
                }
                arrayList.add(hashMap);
            }
        }
        return arrayList;
    }

    public static String l() {
        String str = "hctrue" + StringUtil.get32UUID();
        if (l.m(str) > 32) {
            return i.b(str, 0, 32);
        }
        return str;
    }

    public static long m() {
        Context applicationContext;
        if (u == 0 && (applicationContext = NewBaseApplication.c().getApplicationContext()) != null) {
            try {
                u = d.a(applicationContext.getPackageManager(), applicationContext.getPackageName(), 0).lastUpdateTime;
            } catch (Throwable th) {
                Logger.e("PowerUtils", th);
            }
        }
        return u;
    }

    public static long p() {
        if (Build.VERSION.SDK_INT < 16) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074AG", "0");
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) l.P(NewBaseApplication.getContext(), "activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.totalMem;
    }

    public static long q() {
        if (Build.VERSION.SDK_INT < 16) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074AH", "0");
            return 0L;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        ((ActivityManager) l.P(NewBaseApplication.getContext(), "activity")).getMemoryInfo(memoryInfo);
        return memoryInfo.availMem;
    }

    public static long a() {
        return SystemClock.elapsedRealtime() / 1000;
    }

    public static long b() {
        return SystemClock.elapsedRealtime();
    }

    public static boolean e() {
        return AppUtils.a(NewBaseApplication.getContext());
    }

    public static String i(int i) {
        return NetInfoStats.getNetType(i);
    }

    public static boolean j() {
        if (!PowerIpcManager.getInstance().isLiveFloatWindowInBackground() && !v()) {
            return false;
        }
        return true;
    }

    public static int n() {
        if (!com.xunmeng.pinduoduo.bridge.a.k()) {
            if (com.aimi.android.common.build.a.s) {
                return 59;
            }
            if (com.aimi.android.common.build.a.q) {
                return 33;
            }
            return 3;
        } else if (com.aimi.android.common.build.a.s) {
            return 44;
        } else {
            if (com.aimi.android.common.build.a.q) {
                return 20;
            }
            return 1;
        }
    }

    public static String o() {
        String str;
        try {
            str = com.xunmeng.pinduoduo.basekit.a.b.b().b();
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            str = com.pushsdk.a.d;
        }
        if (TextUtils.isEmpty(str)) {
            return "android/" + Build.MANUFACTURER + "/" + com.xunmeng.pinduoduo.apm.common.c.h().o().n() + "/" + Build.VERSION.RELEASE;
        }
        return str;
    }

    private static boolean v() {
        if (System.currentTimeMillis() - com.xunmeng.pinduoduo.power_monitor.e.a.a().p() <= VitaDatabase.VITA_DATA_BASE_LOCK_TIMEOUT) {
            return true;
        }
        return false;
    }
}
