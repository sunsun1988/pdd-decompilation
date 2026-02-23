package com.xunmeng.pinduoduo.secure;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.DhcpInfo;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h {
    private static List<String> f;
    private static HashMap<String, String> g;

    private static boolean G() {
        String[] strArr = {"/system/bin/", "/system/xbin/", "/system/sbin/", "/sbin/", "/vendor/bin/"};
        for (int i = 0; i < 5; i++) {
            String str = strArr[i];
            File file = new File(str + "su");
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file) && file.canExecute()) {
                return true;
            }
        }
        return false;
    }

    private static boolean s(boolean[] zArr, int i, int i2) {
        boolean z = false;
        while (i <= i2) {
            z |= zArr[i];
            i++;
        }
        return z;
    }

    private static int x() {
        File[] listFiles;
        try {
            File file = new File("/sys/devices/system/cpu/");
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles(new FilenameFilter() { // from class: com.xunmeng.pinduoduo.secure.h.1
                @Override // java.io.FilenameFilter
                public boolean accept(File file2, String str) {
                    return str.matches("cpu\\d+");
                }
            })) != null) {
                return listFiles.length;
            }
            return 0;
        } catch (Exception unused) {
            return 0;
        }
    }

    static {
        ArrayList arrayList = new ArrayList();
        f = arrayList;
        g = null;
        arrayList.add("biz.bokhorst.xprivacy");
        f.add("de.robv.android.xposed.installer");
        f.add("net.digitalfeed.pdroidalternative");
        f.add("com.soft.apk008v");
        f.add("net.anylocation");
        f.add("com.doubee.ig");
        f.add("com.shua.wool");
        f.add("com.txy.anywhere");
        f.add("com.virtualdroid.loc");
        f.add("com.fakegps.mock");
        f.add("com.xy.tools");
        f.add("com.shyl.artifact");
    }

    private static String A(int i) {
        String readLine;
        File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_min_freq");
        String str = "N/A";
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return "N/A";
        }
        try {
            FileReader fileReader = new FileReader(file);
            if (!TextUtils.isEmpty(new BufferedReader(fileReader).readLine())) {
                str = com.xunmeng.pinduoduo.aop_defensor.l.l(readLine) + "Hz";
            }
            fileReader.close();
        } catch (IOException unused) {
        }
        return str;
    }

    private static String B() {
        FileReader fileReader;
        String readLine;
        String str = "N/A";
        try {
            fileReader = new FileReader("/proc/stat");
            readLine = new BufferedReader(fileReader).readLine();
        } catch (IOException unused) {
        }
        if (TextUtils.isEmpty(readLine)) {
            return "N/A";
        }
        String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(readLine, "\\s+");
        long j = 0;
        for (int i = 1; i < k.length; i++) {
            try {
                j += Long.parseLong(k[i]);
            } catch (RuntimeException unused2) {
            }
        }
        double parseLong = j - Long.parseLong(k[4]);
        double d = j;
        Double.isNaN(d);
        Double.isNaN(parseLong);
        str = new DecimalFormat("#.##%").format(parseLong / (d + 0.0d));
        fileReader.close();
        return str;
    }

    private static String C(int i) {
        String str = "cpu" + i;
        String str2 = "N/A";
        try {
            FileReader fileReader = new FileReader("/proc/stat");
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String readLine = bufferedReader.readLine();
            while (true) {
                if (readLine == null) {
                    break;
                }
                String[] k = com.xunmeng.pinduoduo.aop_defensor.l.k(readLine, "\\s+");
                if (com.xunmeng.pinduoduo.aop_defensor.l.R(str, k[0])) {
                    long j = 0;
                    for (int i2 = 1; i2 < k.length; i2++) {
                        try {
                            j += Long.parseLong(k[i2]);
                        } catch (RuntimeException unused) {
                        }
                    }
                    double parseLong = j - Long.parseLong(k[4]);
                    double d = j;
                    Double.isNaN(d);
                    Double.isNaN(parseLong);
                    str2 = new DecimalFormat("#.##%").format(parseLong / (d + 0.0d));
                } else {
                    readLine = bufferedReader.readLine();
                }
            }
            fileReader.close();
        } catch (IOException unused2) {
        }
        return str2;
    }

    private static String D(String str) {
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            Object newInstance = cls.newInstance();
            Method method = cls.getMethod("get", String.class, String.class);
            Object invoke = method.invoke(newInstance, str + ".version.baseband", com.pushsdk.a.d);
            return invoke != null ? invoke.toString() : com.pushsdk.a.d;
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }

    private static Map<String, Object> E(Context context) {
        Intent a2 = com.xunmeng.pinduoduo.aop_defensor.n.a(context, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        int b = com.xunmeng.pinduoduo.aop_defensor.j.b(a2, "level", 0);
        int b2 = com.xunmeng.pinduoduo.aop_defensor.j.b(a2, "scale", 0);
        double d = 0.0d;
        if (b2 > 0) {
            double d2 = b * 100;
            double d3 = b2;
            Double.isNaN(d3);
            Double.isNaN(d2);
            d = d2 / (d3 + 0.0d);
        }
        int b3 = com.xunmeng.pinduoduo.aop_defensor.j.b(a2, "status", 1);
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "batteryStatus", Integer.valueOf(b3));
        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "batteryLevel", com.xunmeng.pinduoduo.aop_defensor.h.h("%.2f", Double.valueOf(d)) + "%");
        return hashMap;
    }

    private static boolean H() {
        String str = System.getenv("PATH");
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        List asList = Arrays.asList(com.xunmeng.pinduoduo.aop_defensor.l.k(str, ":"));
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(asList); i++) {
            File file = new File((String) com.xunmeng.pinduoduo.aop_defensor.l.y(asList, i), "su");
            if (com.xunmeng.pinduoduo.aop_defensor.l.G(file) && file.canExecute()) {
                return true;
            }
        }
        return false;
    }

    public static HashMap<String, Object> c(int[] iArr, Context context) {
        boolean z;
        if (iArr != null && iArr.length != 0) {
            Arrays.sort(iArr);
            if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) == -1) {
                z = true;
            } else {
                z = false;
            }
            boolean[] r = r(iArr, z);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074M3\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(z), i(r), h(iArr));
            HashMap<String, Object> hashMap = new HashMap<>();
            try {
                hashMap.putAll(j(context, r, z));
                hashMap.putAll(k(context, r, z));
                hashMap.putAll(l(context, r, z));
                hashMap.putAll(m(context, r, z));
                hashMap.putAll(n(context, r, z));
                hashMap.putAll(o(context, r, z));
                hashMap.putAll(p(context, r, z));
                hashMap.putAll(q(context, r, z));
            } catch (Throwable th) {
                g = j.a(th);
            }
            return hashMap;
        }
        return null;
    }

    public static HashMap<String, String> d() {
        HashMap<String, String> hashMap = g;
        g = null;
        return hashMap;
    }

    public static JSONObject e(Context context) {
        JSONObject jSONObject = new JSONObject();
        ConnectivityManager connectivityManager = (ConnectivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "connectivity");
        if (connectivityManager == null) {
            return jSONObject;
        }
        NetworkInfo h = com.xunmeng.pinduoduo.aop_defensor.d.h(connectivityManager);
        if (h != null && h.isConnected() && h.getType() == 1) {
            WifiManager wifiManager = (WifiManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context.getApplicationContext(), "wifi");
            if (wifiManager == null) {
                return jSONObject;
            }
            WifiInfo p = com.xunmeng.basiccomponent.connectivity.a.e.p();
            DhcpInfo dhcpInfo = wifiManager.getDhcpInfo();
            if (p != null) {
                try {
                    jSONObject.put("ssid", com.xunmeng.basiccomponent.connectivity.a.f.A(context, "com.xunmeng.pinduoduo.secure.DeviceInfo"));
                    jSONObject.put("mac", com.xunmeng.basiccomponent.connectivity.a.f.D(context, "com.xunmeng.pinduoduo.secure.DeviceInfo"));
                    jSONObject.put("rssi", com.xunmeng.basiccomponent.connectivity.a.f.F(context, "com.xunmeng.pinduoduo.secure.DeviceInfo"));
                    jSONObject.put("speed", p.getLinkSpeed());
                    String m = com.xunmeng.pinduoduo.secure.d.a.m(p.getIpAddress());
                    jSONObject.put("ip", m);
                    if (dhcpInfo != null) {
                        jSONObject.put("mask", com.xunmeng.pinduoduo.secure.d.a.l(dhcpInfo, m));
                    }
                } catch (JSONException unused) {
                }
            }
        }
        return jSONObject;
    }

    private static String h(int[] iArr) {
        if (iArr == null) {
            return "[]";
        }
        String str = "[";
        for (int i = 0; i < iArr.length; i++) {
            str = str + com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i) + ",";
        }
        return str + "]";
    }

    private static String i(boolean[] zArr) {
        if (zArr == null) {
            return "[]";
        }
        String str = "[";
        for (int i = 0; i < zArr.length; i++) {
            str = str + zArr[i] + ",";
        }
        return str + "]";
    }

    private static HashMap<String, Object> j(Context context, boolean[] zArr, boolean z) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!z && !s(zArr, 0, 11)) {
            return hashMap;
        }
        if (zArr[0]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "sn", Build.SERIAL);
        }
        if (zArr[1]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "brand", Build.BRAND);
        }
        if (zArr[2]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "device", Build.DEVICE);
        }
        if (zArr[3]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "model", Build.MODEL);
        }
        if (zArr[4]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "manufacturer", Build.MANUFACTURER);
        }
        if (zArr[5]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "board", Build.BOARD);
        }
        if (zArr[6]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "display", Build.DISPLAY);
        }
        if (zArr[7]) {
            File file = new File("/system/build.prop");
            long j = 0;
            try {
                if (com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
                    j = file.lastModified();
                }
            } catch (SecurityException unused) {
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "prop", Long.valueOf(j));
        }
        if (zArr[8]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "buildFingerprint", Build.FINGERPRINT);
        }
        if (zArr[9]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "osVersion", Build.VERSION.RELEASE);
        }
        if (zArr[10]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "sdkVersion", Integer.valueOf(Build.VERSION.SDK_INT));
        }
        if (zArr[11]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "buildTime", Long.valueOf(Build.TIME));
        }
        return hashMap;
    }

    private static HashMap<String, Object> k(Context context, boolean[] zArr, boolean z) {
        String str;
        String str2;
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!z && !s(zArr, 12, 30)) {
            return hashMap;
        }
        TelephonyManager telephonyManager = (TelephonyManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "phone");
        if (telephonyManager == null) {
            return hashMap;
        }
        if (zArr[17]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "simState", Integer.valueOf(telephonyManager.getSimState()));
        }
        boolean z2 = zArr[18];
        String str3 = com.pushsdk.a.d;
        if (z2) {
            String simOperatorName = telephonyManager.getSimOperatorName();
            if (simOperatorName == null) {
                simOperatorName = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "simOperatroName", simOperatorName);
        }
        if (zArr[19]) {
            String simCountryIso = telephonyManager.getSimCountryIso();
            if (simCountryIso == null) {
                simCountryIso = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "simCountryIso", simCountryIso);
        }
        if (zArr[24] || zArr[25]) {
            String n = com.xunmeng.pinduoduo.sensitive_api.j.c.n(context, "com.xunmeng.pinduoduo.secure.DeviceInfo");
            if (n == null) {
                n = com.pushsdk.a.d;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(n) > 3) {
                str = com.xunmeng.pinduoduo.aop_defensor.i.b(n, 0, 3);
            } else {
                str = n;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.m(n) > 3) {
                str2 = com.xunmeng.pinduoduo.aop_defensor.i.b(n, 3, com.xunmeng.pinduoduo.aop_defensor.l.m(n));
            } else {
                str2 = com.pushsdk.a.d;
            }
            if (zArr[24]) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mcc", str);
            }
            if (zArr[25]) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mnc", str2);
            }
        }
        if (zArr[26]) {
            String m = com.xunmeng.pinduoduo.sensitive_api.j.c.m(context, "com.xunmeng.pinduoduo.secure.DeviceInfo");
            if (m == null) {
                m = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "networkOperatorName", m);
        }
        if (zArr[27]) {
            String networkCountryIso = telephonyManager.getNetworkCountryIso();
            if (networkCountryIso != null) {
                str3 = networkCountryIso;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "networkCountryIso", str3);
        }
        if (zArr[28]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "dataActivity", Integer.valueOf(telephonyManager.getDataActivity()));
        }
        if (zArr[29]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "dataState", Integer.valueOf(telephonyManager.getDataState()));
        }
        return hashMap;
    }

    private static HashMap<String, Object> l(Context context, boolean[] zArr, boolean z) {
        return new HashMap<>();
    }

    private static HashMap<String, Object> m(Context context, boolean[] zArr, boolean z) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!z && !s(zArr, 34, 37)) {
            return hashMap;
        }
        if (zArr[34]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "mac", com.xunmeng.pinduoduo.sensitive_api.j.c.h(context, "com.xunmeng.pinduoduo.secure.DeviceInfo"));
        }
        boolean z2 = zArr[35];
        com.xunmeng.pinduoduo.permission.scene_manager.a b = com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("login").b("android.permission.ACCESS_FINE_LOCATION");
        if (zArr[36] && com.xunmeng.pinduoduo.permission.scene_manager.f.a(b) == f.a.d) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "wifi", e(context));
        }
        boolean z3 = zArr[37];
        return hashMap;
    }

    private static HashMap<String, Object> n(Context context, boolean[] zArr, boolean z) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!z && !s(zArr, 38, 42)) {
            return hashMap;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (zArr[38]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "bootTime", Long.valueOf(currentTimeMillis - elapsedRealtime));
        }
        if (zArr[39]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "currentTime", Long.valueOf(currentTimeMillis));
        }
        if (zArr[40]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "operateTime", Long.valueOf(elapsedRealtime));
        }
        if (zArr[41]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "standbyTime", 0);
        }
        if (zArr[42]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "installTime", Long.valueOf(t(context)));
        }
        return hashMap;
    }

    private static HashMap<String, Object> o(Context context, boolean[] zArr, boolean z) {
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!z && !s(zArr, 43, 46)) {
            return hashMap;
        }
        HashMap hashMap2 = new HashMap();
        int v = v(context, hashMap2);
        if (zArr[42]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "appDetect", com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap2, "appDetect"));
        }
        if (zArr[43]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "systemAppName", com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap2, "systemAppName"));
        }
        if (zArr[44]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "appName", com.xunmeng.pinduoduo.aop_defensor.l.L(hashMap2, "appName"));
        }
        if (zArr[45]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "appCnt", Integer.valueOf(v));
        }
        return hashMap;
    }

    private static HashMap<String, Object> p(Context context, boolean[] zArr, boolean z) {
        int i;
        DisplayMetrics displayMetrics;
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!z && !s(zArr, 47, 54)) {
            return hashMap;
        }
        if (zArr[47]) {
            WindowManager windowManager = (WindowManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "window");
            if (windowManager == null) {
                displayMetrics = context.getResources().getDisplayMetrics();
            } else {
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                if (Build.VERSION.SDK_INT >= 17) {
                    windowManager.getDefaultDisplay().getRealMetrics(displayMetrics2);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.d.e(windowManager.getDefaultDisplay(), displayMetrics2);
                }
                displayMetrics = displayMetrics2;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "sc", displayMetrics.widthPixels + "," + displayMetrics.heightPixels);
        }
        if (zArr[48]) {
            try {
                i = Settings.System.getInt(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.secure.b_2"), "screen_brightness");
            } catch (Settings.SettingNotFoundException unused) {
                i = 0;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "screenBrightness", Integer.valueOf(i));
        }
        if (zArr[49]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "densityDpi", Integer.valueOf(context.getResources().getDisplayMetrics().densityDpi));
        }
        if (zArr[50]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "cpuType", w());
        }
        int x = x();
        if (zArr[51]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "cpuCore", Integer.valueOf(x));
        }
        if (zArr[52]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "cpuUsage", B());
        }
        if (zArr[53]) {
            JSONArray jSONArray = new JSONArray();
            for (int i2 = 0; i2 < x; i2++) {
                jSONArray.put(C(i2));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "perCpuUsage", jSONArray);
        }
        if (zArr[54]) {
            JSONArray jSONArray2 = new JSONArray();
            for (int i3 = 0; i3 < x; i3++) {
                String z2 = z(i3);
                String A = A(i3);
                String y = y(i3);
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("maxFreq", z2);
                    jSONObject.put("minFreq", A);
                    jSONObject.put("curFreq", y);
                    jSONArray2.put(jSONObject);
                } catch (JSONException unused2) {
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "frequency", jSONArray2);
        }
        return hashMap;
    }

    private static HashMap<String, Object> q(Context context, boolean[] zArr, boolean z) {
        Sensor a2;
        Sensor a3;
        HashMap<String, Object> hashMap = new HashMap<>();
        if (!z && !s(zArr, 55, 74)) {
            return hashMap;
        }
        if (zArr[55] || zArr[56]) {
            Map<String, Object> E = E(context);
            if (zArr[55]) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "batteryStatus", com.xunmeng.pinduoduo.aop_defensor.l.h(E, "batteryStatus"));
            }
            if (zArr[56]) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "batteryLevel", com.xunmeng.pinduoduo.aop_defensor.l.h(E, "batteryLevel"));
            }
        }
        if (zArr[57] && !SecureNative.z()) {
            SensorManager sensorManager = (SensorManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "sensor");
            JSONObject jSONObject = new JSONObject();
            if (sensorManager != null && (a3 = com.xunmeng.pinduoduo.sensitive_api.p.a(sensorManager, 4, "com.xunmeng.pinduoduo.secure.b_2")) != null) {
                try {
                    jSONObject.put("name", a3.getName());
                    jSONObject.put("vendor", a3.getVendor());
                } catch (JSONException unused) {
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "gyroscopeSensor", jSONObject);
        }
        if (zArr[58] && !SecureNative.z()) {
            SensorManager sensorManager2 = (SensorManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "sensor");
            JSONObject jSONObject2 = new JSONObject();
            if (sensorManager2 != null && (a2 = com.xunmeng.pinduoduo.sensitive_api.p.a(sensorManager2, 5, "com.xunmeng.pinduoduo.secure.b_2")) != null) {
                try {
                    jSONObject2.put("name", a2.getName());
                    jSONObject2.put("vendor", a2.getVendor());
                    jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, new JSONArray());
                } catch (JSONException unused2) {
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "lightSensor", jSONObject2);
        }
        if (zArr[61] || zArr[62]) {
            long[] t = StorageApi.t();
            if (zArr[61]) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "availableCapacity", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.c(t, 1)));
            }
            if (zArr[62]) {
                com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "totalCapacity", Long.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.c(t, 0)));
            }
        }
        if (zArr[63]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "totalMemory", Long.valueOf(com.xunmeng.pinduoduo.secure.d.a.i()));
        }
        if (zArr[64]) {
            ActivityManager activityManager = (ActivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "activity");
            long j = -1;
            if (activityManager != null) {
                ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                activityManager.getMemoryInfo(memoryInfo);
                j = memoryInfo.availMem;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "availableMemory", Long.valueOf(j));
        }
        if (zArr[65]) {
            AudioManager audioManager = (AudioManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "audio");
            JSONObject jSONObject3 = new JSONObject();
            if (audioManager != null) {
                try {
                    jSONObject3.put("system", audioManager.getStreamVolume(1));
                    jSONObject3.put("voiceCall", audioManager.getStreamVolume(0));
                    jSONObject3.put("ring", audioManager.getStreamVolume(2));
                    jSONObject3.put("alarm", audioManager.getStreamVolume(4));
                    jSONObject3.put("music", audioManager.getStreamVolume(3));
                    jSONObject3.put("notification", audioManager.getStreamVolume(5));
                } catch (JSONException unused3) {
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "volume", jSONObject3);
        }
        if (zArr[66]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "root", Boolean.valueOf(F()));
        }
        if (zArr[67]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "basebandversion1", D("gsm"));
        }
        if (zArr[68]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "basebandversion2", D("cdma"));
        }
        if (zArr[69]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "kernelVersion", com.xunmeng.pinduoduo.secure.d.a.h());
        }
        if (zArr[70]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "connectType", com.xunmeng.pinduoduo.secure.d.a.g(context));
        }
        if (zArr[71]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "appVersion", u(context));
        }
        if (zArr[72]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "os", "Android");
        }
        if (zArr[73]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "id", com.xunmeng.pinduoduo.sensitive_api.j.c.p(NewBaseApplication.getContext(), "com.xunmeng.pinduoduo.secure.DeviceInfo"));
        }
        if (zArr[74]) {
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, "userPhoneName", com.xunmeng.pinduoduo.sensitive_api.m.v(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.secure.b_2"), "bluetooth_name", "com.xunmeng.pinduoduo.secure.b_2"));
        }
        return hashMap;
    }

    private static boolean[] r(int[] iArr, boolean z) {
        boolean[] zArr = new boolean[75];
        int i = 0;
        for (int i2 = 0; i2 < 75; i2++) {
            if (z) {
                zArr[i2] = true;
            } else {
                zArr[i2] = false;
                int i3 = i2 + 1;
                int i4 = i;
                while (true) {
                    if (i4 >= iArr.length) {
                        break;
                    } else if (i3 == com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i4)) {
                        zArr[i2] = true;
                        i = i4 + 1;
                        break;
                    } else if (i3 < com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i4)) {
                        zArr[i2] = false;
                        i = i4;
                        break;
                    } else {
                        i4++;
                    }
                }
            }
        }
        return zArr;
    }

    private static String w() {
        BufferedReader bufferedReader;
        String str = com.pushsdk.a.d;
        BufferedReader bufferedReader2 = null;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/cpuinfo"));
            } catch (IOException unused) {
            } catch (Throwable th) {
                th = th;
            }
            try {
                for (String readLine = bufferedReader.readLine(); readLine != null; readLine = bufferedReader.readLine()) {
                    if (readLine.contains("Hardware")) {
                        String[] j = com.xunmeng.pinduoduo.aop_defensor.l.j(readLine, ":\\s+", 2);
                        if (j.length >= 2) {
                            str = j[1];
                        }
                    }
                }
                bufferedReader.close();
            } catch (IOException unused2) {
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                return str;
            } catch (Throwable th2) {
                th = th2;
                bufferedReader2 = bufferedReader;
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
        } catch (IOException unused4) {
        }
        return str;
    }

    private static String y(int i) {
        String readLine;
        File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/scaling_cur_freq");
        String str = "N/A";
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return "N/A";
        }
        try {
            FileReader fileReader = new FileReader(file);
            if (!TextUtils.isEmpty(new BufferedReader(fileReader).readLine())) {
                str = com.xunmeng.pinduoduo.aop_defensor.l.l(readLine) + "Hz";
            }
            fileReader.close();
        } catch (IOException unused) {
        }
        return str;
    }

    private static String z(int i) {
        String readLine;
        File file = new File("/sys/devices/system/cpu/cpu" + i + "/cpufreq/cpuinfo_max_freq");
        String str = "N/A";
        if (!com.xunmeng.pinduoduo.aop_defensor.l.G(file)) {
            return "N/A";
        }
        try {
            FileReader fileReader = new FileReader(file);
            if (!TextUtils.isEmpty(new BufferedReader(fileReader).readLine())) {
                str = com.xunmeng.pinduoduo.aop_defensor.l.l(readLine) + "Hz";
            }
            fileReader.close();
        } catch (IOException unused) {
        }
        return str;
    }

    private static boolean F() {
        if (!G() && !H()) {
            return false;
        }
        return true;
    }

    private static long t(Context context) {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.d.a(context.getApplicationContext().getPackageManager(), com.xunmeng.pinduoduo.aop_defensor.l.F(context), 0).firstInstallTime;
        } catch (PackageManager.NameNotFoundException unused) {
            return 0L;
        }
    }

    private static String u(Context context) {
        try {
            return com.xunmeng.pinduoduo.aop_defensor.d.a(context.getApplicationContext().getPackageManager(), com.xunmeng.pinduoduo.aop_defensor.l.F(context), 0).versionName;
        } catch (PackageManager.NameNotFoundException unused) {
            return com.pushsdk.a.d;
        }
    }

    private static int v(Context context, Map<String, JSONArray> map) {
        boolean z;
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        int i = 0;
        List<ApplicationInfo> list = null;
        if (AbTest.isTrue("ab_secure_cia_pddid_6790", true)) {
            try {
                if (AbTest.isTrue("ab_riskcontrol_applist_6790", false) || TextUtils.isEmpty(com.xunmeng.pinduoduo.basekit.a.b.b().e())) {
                    list = com.xunmeng.pinduoduo.sensitive_api.d.b(packageManager, 0, "com.xunmeng.pinduoduo.secure.DeviceInfo");
                }
            } catch (Exception unused) {
            }
        }
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        JSONArray jSONArray3 = new JSONArray();
        if (list != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            int i2 = 0;
            while (V.hasNext()) {
                ApplicationInfo applicationInfo = (ApplicationInfo) V.next();
                if ((applicationInfo.flags & 1) != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    if (jSONArray2.length() < 20) {
                        jSONArray2.put(applicationInfo.packageName);
                    }
                } else if (jSONArray3.length() < 20) {
                    jSONArray3.put(applicationInfo.packageName);
                }
                if (f.contains(applicationInfo.packageName)) {
                    jSONArray.put(applicationInfo.packageName);
                }
                if ((applicationInfo.flags & 8388608) != 0) {
                    i2++;
                }
            }
            i = i2;
        }
        if (map != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "appDetect", jSONArray);
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "systemAppName", jSONArray2);
            com.xunmeng.pinduoduo.aop_defensor.l.I(map, "appName", jSONArray3);
        }
        return i;
    }

    public static void a(Context context) {
    }

    public static void b(Context context) {
    }
}
