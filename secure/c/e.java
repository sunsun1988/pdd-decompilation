package com.xunmeng.pinduoduo.secure.c;

import android.app.ActivityThread;
import android.app.WallpaperManager;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.media.Ringtone;
import android.media.RingtoneManager;
import android.net.DhcpInfo;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiEnterpriseConfig;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.view.InputDevice;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.secure.ab;
import com.xunmeng.pinduoduo.sensitive_api.j;
import com.xunmeng.pinduoduo.sensitive_api.m;
import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileReader;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20544a;
    private static List<String> f = new ArrayList();
    private static String g = null;
    private static boolean h = false;
    private static String i = com.pushsdk.a.d;
    private static byte[] j = {47, 112, 114, 111, 99, 47, 110, 101, 116, 47, 97, 114, 112};

    private static String A(boolean z) {
        String str;
        String str2;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, null, f20544a, true, 11963);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (z) {
            str = "/sys/block/mmcblk0/device/";
            str2 = "MMC";
        } else {
            str = "/sys/block/mmcblk1/device/";
            str2 = "SD";
        }
        try {
            try {
                BufferedReader bufferedReader3 = new BufferedReader(new FileReader(str + "type"));
                try {
                    String readLine = bufferedReader3.readLine();
                    if (readLine != null && readLine.toUpperCase().equals(str2)) {
                        bufferedReader = new BufferedReader(new FileReader(str + "cid"));
                        try {
                            String readLine2 = bufferedReader.readLine();
                            if (readLine2 != null) {
                                String d = com.xunmeng.pinduoduo.secure.d.a.d(readLine2.trim());
                                com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader3);
                                com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader);
                                return d;
                            }
                            bufferedReader2 = bufferedReader;
                        } catch (Exception unused) {
                            bufferedReader2 = bufferedReader3;
                            com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader2);
                            com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader);
                            return com.pushsdk.a.d;
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader2 = bufferedReader3;
                            com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader2);
                            com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader);
                            throw th;
                        }
                    }
                    com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader3);
                    com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader2);
                    return com.pushsdk.a.d;
                } catch (Exception unused2) {
                    bufferedReader = null;
                } catch (Throwable th2) {
                    th = th2;
                    bufferedReader = null;
                }
            } catch (Exception unused3) {
                bufferedReader = null;
            } catch (Throwable th3) {
                th = th3;
                bufferedReader = null;
            }
        } catch (Exception unused4) {
            return com.pushsdk.a.d;
        }
    }

    private static String E() {
        String str;
        RandomAccessFile randomAccessFile = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20544a, true, 11973);
        if (c.f1422a) {
            return (String) c.b;
        }
        byte[] bArr = new byte[20];
        try {
            File file = new File(Environment.getRootDirectory(), "lib/libc.so");
            if (!file.canRead()) {
                file = new File(Environment.getRootDirectory(), "lib/libandroid.so");
            }
            if (!file.canRead()) {
                com.xunmeng.pinduoduo.secure.d.c.a(null);
                return "ReadFault";
            }
            RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
            try {
                randomAccessFile2.readFully(bArr, 0, 20);
                if (Byte.MAX_VALUE == bArr[0] && 69 == bArr[1] && 76 == bArr[2] && 70 == bArr[3]) {
                    byte b = bArr[5];
                    if (b != 1 && b != 2) {
                        com.xunmeng.pinduoduo.secure.d.c.a(randomAccessFile2);
                        return "BadEncoding";
                    }
                    int i2 = (bArr[18] << 8) + (bArr[19] << 0);
                    if (b == 1) {
                        i2 = (short) ((i2 << 8) | ((i2 >>> 8) & 255));
                    }
                    if (i2 < 0) {
                        i2 += TDnsSourceType.kDSourceProxy;
                    }
                    if (i2 != 3) {
                        if (i2 != 8) {
                            if (i2 != 40) {
                                if (i2 != 183) {
                                    str = "Others";
                                } else {
                                    str = "ARM64";
                                }
                            } else {
                                str = "ARM";
                            }
                        } else {
                            str = "MIPS";
                        }
                    } else {
                        str = "x86";
                    }
                    com.xunmeng.pinduoduo.secure.d.c.a(randomAccessFile2);
                    return str;
                }
                com.xunmeng.pinduoduo.secure.d.c.a(randomAccessFile2);
                return "BadMagic";
            } catch (Exception unused) {
                randomAccessFile = randomAccessFile2;
                com.xunmeng.pinduoduo.secure.d.c.a(randomAccessFile);
                return com.pushsdk.a.d;
            } catch (Throwable th) {
                th = th;
                randomAccessFile = randomAccessFile2;
                com.xunmeng.pinduoduo.secure.d.c.a(randomAccessFile);
                throw th;
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    private static String F() {
        String[] split;
        BufferedReader bufferedReader = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20544a, true, 11975);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = com.pushsdk.a.d;
        try {
            BufferedReader bufferedReader2 = new BufferedReader(new FileReader(new String(j)));
            while (true) {
                try {
                    String readLine = bufferedReader2.readLine();
                    if (readLine == null) {
                        break;
                    } else if (!readLine.toLowerCase().contains("address")) {
                        for (String str2 : readLine.split(" ")) {
                            if (str2.length() > 0) {
                                str = str + str2 + "|";
                            }
                        }
                        str = str + ";";
                    }
                } catch (Exception unused) {
                    bufferedReader = bufferedReader2;
                    com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader);
                    return com.xunmeng.pinduoduo.secure.d.a.d(str);
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader);
                    throw th;
                }
            }
            com.xunmeng.pinduoduo.secure.d.c.a(bufferedReader2);
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
        return com.xunmeng.pinduoduo.secure.d.a.d(str);
    }

    public static boolean c(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f20544a, true, 11928);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return f.contains(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x05a8  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x05d7  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0311 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x02ea  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x02f1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x033a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x033f  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x035b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String d(android.content.Context r13, java.lang.String r14, java.util.Map<java.lang.String, java.lang.String> r15) {
        /*
            Method dump skipped, instructions count: 1512
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.secure.c.e.d(android.content.Context, java.lang.String, java.util.Map):java.lang.String");
    }

    private static boolean k(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f20544a, true, 11935);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (c(str)) {
            com.xunmeng.pinduoduo.secure.d.e.c("Pdd.ICO", "collect skip:%s", str);
            return false;
        }
        return true;
    }

    private static String l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20544a, true, 11936);
        if (c.f1422a) {
            return (String) c.b;
        }
        String b = com.xunmeng.pinduoduo.secure.d.d.b("pref_key_uuid", com.pushsdk.a.d);
        if (!TextUtils.isEmpty(b)) {
            return b;
        }
        String uuid = UUID.randomUUID().toString();
        com.xunmeng.pinduoduo.secure.d.d.c("pref_key_uuid", uuid);
        return uuid;
    }

    private static String m(Context context) {
        boolean z;
        String format;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11937);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (k("wallpaper_md5") && Build.VERSION.SDK_INT <= 32) {
            if (!l.S("huawei", Build.MANUFACTURER) && !l.S("honor", Build.MANUFACTURER) && !l.S("xiaomi", Build.MANUFACTURER) && !l.S("redmi", Build.MANUFACTURER)) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                return "wallpaper_md5=";
            }
            if (Build.VERSION.SDK_INT > 26 && com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("meta").b("android.permission.READ_EXTERNAL_STORAGE")) != f.a.d) {
                com.xunmeng.pinduoduo.secure.d.e.h("Pdd.ICO", "getWallpaper has no permission(READ_EXTERNAL_STORAGE) & sdk:%s", Integer.valueOf(Build.VERSION.SDK_INT));
                return "wallpaper_md5=";
            }
            try {
                WallpaperManager wallpaperManager = WallpaperManager.getInstance(context);
                if (wallpaperManager == null) {
                    return null;
                }
                Bitmap bitmap = ((BitmapDrawable) com.xunmeng.pinduoduo.sensitive_api.storage.a.c(wallpaperManager, "meta")).getBitmap();
                if (bitmap == null) {
                    format = "bmp is null";
                } else {
                    format = String.format("wallpaper bmp:%s,%s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()));
                }
                String str = com.pushsdk.a.d;
                if (bitmap != null) {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.JPEG, 100, byteArrayOutputStream);
                    str = n(byteArrayOutputStream.toByteArray());
                    format = format + " md51=" + str;
                    if (ab.f20514a.c("ab_wallpaper_forgetLoaded_5490", true)) {
                        wallpaperManager.forgetLoadedWallpaper();
                    }
                }
                com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "getWallpaper:" + format);
                return String.format("wallpaper_md5=%s", str);
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.secure.d.e.h("Pdd.ICO", "getWallpaper Exception %s", th.toString());
            }
        }
        return "wallpaper_md5=";
    }

    private static String p() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20544a, true, 11942);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str2 = com.pushsdk.a.d;
        try {
            JSONObject jSONObject = new JSONObject(com.xunmeng.pinduoduo.secure.d.d.b("p29_cache", com.pushsdk.a.d));
            str = com.xunmeng.pinduoduo.secure.d.a.e(jSONObject.optString("p29"));
            try {
                str2 = com.xunmeng.pinduoduo.secure.d.a.e(jSONObject.optString("p30"));
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str = com.pushsdk.a.d;
        }
        return h.h("p29=%s&p30=%s&p72=1", str, str2);
    }

    private static String t(Context context, int i2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context, new Integer(i2)}, null, f20544a, true, 11950);
        if (c.f1422a) {
            return (String) c.b;
        }
        Ringtone ringtone = RingtoneManager.getRingtone(context, RingtoneManager.getActualDefaultRingtoneUri(context, i2));
        if (ringtone == null) {
            return com.pushsdk.a.d;
        }
        return com.xunmeng.pinduoduo.sensitive_api.b.a.a(ringtone, context, "com.xunmeng.pinduoduo.secure.old.d_1");
    }

    private static String u() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20544a, true, 11951);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            ActivityThread a2 = android.app.a.a();
            if (a2 != null) {
                return String.format("instrumentation=%s", a2.getInstrumentation().getClass().getName());
            }
            return "instrumentation=";
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.secure.d.e.h("Pdd.ICO", "getInstrumentation %s", th);
            return "instrumentation=";
        }
    }

    private static String x() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20544a, true, 11956);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.secure.d.d.b("media_drm_cache", "def");
    }

    private static void y(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11957).f1422a) {
            return;
        }
        if (!AbTest.instance().isFlowControl("ab_mediadrm_async_5970", true)) {
            com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "updateMediaDrm ab close");
            return;
        }
        if (!com.xunmeng.pinduoduo.secure.d.a.n()) {
            com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "updateMediaDrm androidId change");
            com.xunmeng.pinduoduo.secure.d.d.d("media_drm_cache");
        }
        ThreadPool.getInstance().getSubBizSingleExecutor(SubThreadBiz.MediaDrm).scheduleTask(ThreadBiz.SECURE, "IfcltO#udMD", f.f20545a, 0L, TimeUnit.SECONDS);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String z() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.secure.c.e.z():java.lang.String");
    }

    private static String B() {
        int[] deviceIds;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f20544a, true, 11965);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        try {
            if (Build.VERSION.SDK_INT >= 16 && (deviceIds = InputDevice.getDeviceIds()) != null) {
                for (int i2 = 0; i2 < deviceIds.length; i2++) {
                    InputDevice device = InputDevice.getDevice(l.b(deviceIds, i2));
                    if ((device.getSources() & 4098) == 4098 || (device.getSources() & 8194) == 8194) {
                        sb.append(device.getId());
                        sb.append("|");
                        sb.append(device.getName());
                        sb.append("|");
                        sb.append(device.getDescriptor());
                        sb.append("|");
                        sb.append(device.getSources());
                        sb.append(";");
                    }
                }
            }
        } catch (Exception e) {
            com.xunmeng.pinduoduo.secure.d.e.h("Pdd.ICO", "getInputDevice e:%s", e.toString());
        }
        String sb2 = sb.toString();
        com.xunmeng.pinduoduo.secure.d.e.e("Pdd.ICO", "getInputDevice :%s", sb2);
        return com.xunmeng.pinduoduo.secure.d.a.d(sb2);
    }

    private static String C(Context context) {
        com.xunmeng.pinduoduo.permission.scene_manager.a b;
        WifiManager wifiManager;
        List<WifiConfiguration> j2;
        String str;
        String str2;
        String str3;
        String str4;
        int i2 = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11967);
        if (c.f1422a) {
            return (String) c.b;
        }
        int i3 = Build.VERSION.SDK_INT;
        String str5 = com.pushsdk.a.d;
        if (i3 < 21 || !ab.f20514a.d()) {
            return com.pushsdk.a.d;
        }
        try {
            b = com.xunmeng.pinduoduo.permission.scene_manager.a.f().a("meta").b("android.permission.ACCESS_FINE_LOCATION");
        } catch (Exception e) {
            e = e;
        }
        if ((Build.VERSION.SDK_INT >= 23 && com.xunmeng.pinduoduo.permission.scene_manager.f.a(b) != f.a.d) || (wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi")) == null || (j2 = j.j(wifiManager, "com.xunmeng.pinduoduo.secure.old.InfoCollectOld")) == null) {
            return com.pushsdk.a.d;
        }
        Field declaredField = WifiConfiguration.class.getDeclaredField("enterpriseConfig");
        Method method = WifiEnterpriseConfig.class.getMethod("getIdentity", new Class[0]);
        String str6 = com.pushsdk.a.d;
        for (WifiConfiguration wifiConfiguration : j2) {
            try {
                String str7 = (String) method.invoke((WifiEnterpriseConfig) declaredField.get(wifiConfiguration), new Object[i2]);
                if (wifiConfiguration.SSID != null) {
                    str = wifiConfiguration.SSID;
                } else {
                    str = com.pushsdk.a.d;
                }
                if (wifiConfiguration.BSSID != null) {
                    str2 = wifiConfiguration.BSSID;
                } else {
                    str2 = com.pushsdk.a.d;
                }
                if (wifiConfiguration.FQDN != null) {
                    str3 = wifiConfiguration.FQDN;
                } else {
                    str3 = com.pushsdk.a.d;
                }
                boolean z = wifiConfiguration.hiddenSSID;
                if (Build.VERSION.SDK_INT >= 23 && wifiConfiguration.providerFriendlyName != null) {
                    str4 = wifiConfiguration.providerFriendlyName;
                } else {
                    str4 = com.pushsdk.a.d;
                }
                str6 = str6 + com.xunmeng.pinduoduo.secure.d.a.d(str) + "|" + com.xunmeng.pinduoduo.secure.d.a.d(str2) + "|" + com.xunmeng.pinduoduo.secure.d.a.d(str7) + "|" + com.xunmeng.pinduoduo.secure.d.a.d(str3) + '|' + com.xunmeng.pinduoduo.secure.d.a.d(str4) + '|' + com.xunmeng.pinduoduo.secure.d.a.d(Boolean.valueOf(z)) + ";";
                i2 = 0;
            } catch (Exception e2) {
                e = e2;
                str5 = str6;
                i2 = 0;
                com.xunmeng.pinduoduo.secure.d.e.h("Pdd.ICO", "getWifiConfiguration e:%s", e.toString());
                str6 = str5;
                Object[] objArr = new Object[1];
                objArr[i2] = str6;
                com.xunmeng.pinduoduo.secure.d.e.e("Pdd.ICO", "getWifiConfiguration :%s", objArr);
                return str6;
            }
        }
        Object[] objArr2 = new Object[1];
        objArr2[i2] = str6;
        com.xunmeng.pinduoduo.secure.d.e.e("Pdd.ICO", "getWifiConfiguration :%s", objArr2);
        return str6;
    }

    private static String D(Context context) {
        DhcpInfo dhcpInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11971);
        if (c.f1422a) {
            return (String) c.b;
        }
        String str = "connected_wifi=&wifi=";
        try {
            WifiInfo p = com.xunmeng.basiccomponent.connectivity.a.e.p();
            if (p == null) {
                return "connected_wifi=&wifi=";
            }
            String d = com.xunmeng.pinduoduo.secure.d.a.d(j.k(p, "com.xunmeng.pinduoduo.secure.old.InfoCollectOld"));
            String d2 = com.xunmeng.pinduoduo.secure.d.a.d(j.l(p, "com.xunmeng.pinduoduo.secure.old.InfoCollectOld"));
            int m = j.m(p, "com.xunmeng.pinduoduo.secure.old.InfoCollectOld");
            int linkSpeed = p.getLinkSpeed();
            String m2 = com.xunmeng.pinduoduo.secure.d.a.m(j.n(p, "com.xunmeng.pinduoduo.secure.old.InfoCollectOld"));
            WifiManager wifiManager = (WifiManager) context.getApplicationContext().getSystemService("wifi");
            String str2 = com.pushsdk.a.d;
            if (wifiManager != null && (dhcpInfo = wifiManager.getDhcpInfo()) != null) {
                str2 = com.xunmeng.pinduoduo.secure.d.a.l(dhcpInfo, m2);
            }
            str = String.format("connected_wifi=%s|%s|%s&wifi=%s,%s,%s,%s,%s,%s", d, d2, Integer.valueOf(m), d, d2, Integer.valueOf(m), Integer.valueOf(linkSpeed), m2, str2);
            com.xunmeng.pinduoduo.secure.d.e.e("Pdd.ICO", "getConnectWifiInfo:%s", str);
            return str;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "getConnectWifiInfo error:" + e.toString());
            return str;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e() {
        com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "updateMediaDrm before");
        com.xunmeng.pinduoduo.secure.d.d.c("media_drm_cache", z());
        com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "updateMediaDrm after");
    }

    private static String n(byte[] bArr) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{bArr}, null, f20544a, true, 11939);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(bArr);
            String str = com.pushsdk.a.d;
            for (byte b : digest) {
                String hexString = Integer.toHexString(b & 255);
                if (l.m(hexString) == 1) {
                    hexString = "0" + hexString;
                }
                str = str + hexString;
            }
            return str;
        } catch (NoSuchAlgorithmException unused) {
            return com.pushsdk.a.d;
        }
    }

    private static String o(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11941);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            String j2 = com.xunmeng.pinduoduo.secure.d.a.j(context, "ro.serialno");
            String k = com.xunmeng.pinduoduo.secure.d.a.k(context, "ro.serialno");
            String k2 = com.xunmeng.pinduoduo.sensitive_api.j.c.k("com.xunmeng.pinduoduo.secure.InfoCollect");
            Boolean bool = (Boolean) ab.f20514a.b("isMiUI12");
            if (h) {
                k2 = g;
            }
            String format = String.format("sn_1=%s&sn_2=%s&sn_3=%s", com.xunmeng.pinduoduo.secure.d.a.d(j2), com.xunmeng.pinduoduo.secure.d.a.d(k), com.xunmeng.pinduoduo.secure.d.a.d(k2));
            com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", String.format("getSN result:%s", format));
            return format;
        } catch (Exception e) {
            com.xunmeng.pinduoduo.secure.d.e.g("Pdd.ICO", "getSN exception:" + e.toString());
            return null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(6:9|(5:15|(1:17)(1:(3:61|(1:69)(1:67)|68))|18|19|(2:21|22)(7:23|24|25|26|(1:55)(7:30|31|(1:33)(1:52)|34|(3:36|37|38)(1:51)|39|40)|41|42))|70|18|19|(0)(0)) */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0088 A[Catch: Exception -> 0x00ac, TRY_ENTER, TryCatch #0 {Exception -> 0x00ac, blocks: (B:33:0x0088, B:35:0x0092), top: B:67:0x0086 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0092 A[Catch: Exception -> 0x00ac, TRY_LEAVE, TryCatch #0 {Exception -> 0x00ac, blocks: (B:33:0x0088, B:35:0x0092), top: B:67:0x0086 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String q(android.content.Context r17, java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.secure.c.e.q(android.content.Context, java.lang.String):java.lang.String");
    }

    private static String r(Context context) {
        String[] split;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11946);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!k("input_mathod")) {
            return "input_mathod=";
        }
        try {
            String v = m.v(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.secure.old.d_1"), "default_input_method", "com.xunmeng.pinduoduo.secure.old.d_1");
            com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "mDefaultInputMethodCls=" + v);
            if (TextUtils.isEmpty(v) || (split = v.split("/")) == null || split.length <= 0) {
                return null;
            }
            String str = split[0];
            com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", "getDefaultInputMethodPkgName mDefaultInputMethodPkg=" + str);
            return String.format("input_mathod=%s", com.xunmeng.pinduoduo.secure.d.a.d(str));
        } catch (Exception e) {
            com.xunmeng.pinduoduo.secure.d.e.h("Pdd.ICO", "getDefaultInputMethodPkgName Exception %s", e.toString());
            return null;
        }
    }

    private static String s(Context context) {
        boolean z;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11948);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (k("ringtone") && Build.VERSION.SDK_INT <= 32) {
            try {
                if (!"oppo".equalsIgnoreCase(Build.MANUFACTURER) && !"realme".equalsIgnoreCase(Build.MANUFACTURER)) {
                    z = false;
                    if (!z && Build.VERSION.SDK_INT < 29) {
                        return "ringtone=&alarm=&notification=";
                    }
                    if (!"honor".equalsIgnoreCase(Build.MANUFACTURER) && Build.VERSION.SDK_INT > 30) {
                        return "ringtone=&alarm=&notification=";
                    }
                    String format = String.format("ringtone=%s&alarm=%s&notification=%s", com.xunmeng.pinduoduo.secure.d.a.d(t(context, 1)), com.xunmeng.pinduoduo.secure.d.a.d(t(context, 4)), com.xunmeng.pinduoduo.secure.d.a.d(t(context, 2)));
                    com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", String.format("getRingtone result:%s", format));
                    return format;
                }
                z = true;
                if (!z) {
                }
                if (!"honor".equalsIgnoreCase(Build.MANUFACTURER)) {
                }
                String format2 = String.format("ringtone=%s&alarm=%s&notification=%s", com.xunmeng.pinduoduo.secure.d.a.d(t(context, 1)), com.xunmeng.pinduoduo.secure.d.a.d(t(context, 4)), com.xunmeng.pinduoduo.secure.d.a.d(t(context, 2)));
                com.xunmeng.pinduoduo.secure.d.e.d("Pdd.ICO", String.format("getRingtone result:%s", format2));
                return format2;
            } catch (Exception e) {
                com.xunmeng.pinduoduo.secure.d.e.h("Pdd.ICO", "getRingtone Exception %s", e.toString());
            }
        }
        return "ringtone=&alarm=&notification=";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030 A[Catch: Exception -> 0x006a, TryCatch #1 {Exception -> 0x006a, blocks: (B:12:0x002a, B:14:0x0030, B:15:0x003c, B:17:0x0042, B:19:0x004e, B:22:0x0055), top: B:33:0x002a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String v() {
        /*
            java.lang.String r0 = "Pdd.ICO"
            java.lang.String r1 = ""
            r2 = 0
            java.lang.Object[] r3 = new java.lang.Object[r2]
            com.android.efix.a r4 = com.xunmeng.pinduoduo.secure.c.e.f20544a
            r5 = 0
            r6 = 1
            r7 = 11953(0x2eb1, float:1.675E-41)
            com.android.efix.e r3 = com.android.efix.d.c(r3, r5, r4, r6, r7)
            boolean r4 = r3.f1422a
            if (r4 == 0) goto L1a
            java.lang.Object r0 = r3.b
            java.lang.String r0 = (java.lang.String) r0
            return r0
        L1a:
            java.lang.String r3 = "ip_list"
            boolean r3 = k(r3)
            if (r3 != 0) goto L25
            java.lang.String r0 = "ip_list="
            return r0
        L25:
            java.util.Enumeration r3 = java.net.NetworkInterface.getNetworkInterfaces()     // Catch: java.lang.Exception -> L6c
            r4 = r1
        L2a:
            boolean r5 = r3.hasMoreElements()     // Catch: java.lang.Exception -> L6a
            if (r5 == 0) goto L7c
            java.lang.Object r5 = r3.nextElement()     // Catch: java.lang.Exception -> L6a
            java.net.NetworkInterface r5 = (java.net.NetworkInterface) r5     // Catch: java.lang.Exception -> L6a
            java.lang.String r7 = "com.xunmeng.pinduoduo.secure.old.d_1"
            java.util.Enumeration r5 = com.xunmeng.pinduoduo.sensitive_api.m.s(r5, r7)     // Catch: java.lang.Exception -> L6a
        L3c:
            boolean r7 = r5.hasMoreElements()     // Catch: java.lang.Exception -> L6a
            if (r7 == 0) goto L2a
            java.lang.Object r7 = r5.nextElement()     // Catch: java.lang.Exception -> L6a
            java.net.InetAddress r7 = (java.net.InetAddress) r7     // Catch: java.lang.Exception -> L6a
            boolean r8 = r7.isLoopbackAddress()     // Catch: java.lang.Exception -> L6a
            if (r8 != 0) goto L3c
            java.lang.String r7 = r7.getHostAddress()     // Catch: java.lang.Exception -> L6a
            if (r7 != 0) goto L55
            r7 = r1
        L55:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L6a
            r8.<init>()     // Catch: java.lang.Exception -> L6a
            r8.append(r4)     // Catch: java.lang.Exception -> L6a
            r8.append(r7)     // Catch: java.lang.Exception -> L6a
            java.lang.String r7 = ";"
            r8.append(r7)     // Catch: java.lang.Exception -> L6a
            java.lang.String r4 = r8.toString()     // Catch: java.lang.Exception -> L6a
            goto L3c
        L6a:
            r1 = move-exception
            goto L6f
        L6c:
            r3 = move-exception
            r4 = r1
            r1 = r3
        L6f:
            java.lang.Object[] r3 = new java.lang.Object[r6]
            java.lang.String r1 = r1.toString()
            r3[r2] = r1
            java.lang.String r1 = "getLocalIPList exception:%s"
            com.xunmeng.pinduoduo.secure.d.e.h(r0, r1, r3)
        L7c:
            java.lang.Object[] r1 = new java.lang.Object[r6]
            r1[r2] = r4
            java.lang.String r3 = "getLocalIPList: %s"
            com.xunmeng.pinduoduo.secure.d.e.e(r0, r3, r1)
            java.lang.Object[] r0 = new java.lang.Object[r6]
            java.lang.String r1 = com.xunmeng.pinduoduo.secure.d.a.d(r4)
            r0[r2] = r1
            java.lang.String r1 = "ip_list=%s"
            java.lang.String r0 = com.xunmeng.pinduoduo.aop_defensor.h.h(r1, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.secure.c.e.v():java.lang.String");
    }

    private static String w(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, null, f20544a, true, 11955);
        if (c.f1422a) {
            return (String) c.b;
        }
        try {
            return m.v(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.secure.old.d_1"), "bluetooth_name", "com.xunmeng.pinduoduo.secure.old.d_1");
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }

    public static void b(List<String> list) {
        f = list;
    }
}
