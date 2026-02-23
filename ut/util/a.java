package com.xunmeng.pinduoduo.ut.util;

import android.os.Build;
import android.os.PddSystemProperties;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.lang.reflect.InvocationTargetException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {
    private static volatile long e = -1;

    public static String a() {
        if (e <= 0) {
            return null;
        }
        return String.valueOf(e);
    }

    public static String c() {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, Utils.i("cm8ucHJlY2hhbm5lbC5wZGQ="));
        } catch (ClassNotFoundException e2) {
            Logger.logE("PcManager", "get hw data meets ClassNotFoundException" + e2.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hw data is: " + str, "0");
            return str;
        } catch (IllegalAccessException e3) {
            Logger.logE("PcManager", "get hw data meets IllegalAccessException" + e3.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hw data is: " + str, "0");
            return str;
        } catch (NoSuchMethodException e4) {
            Logger.logE("PcManager", "get hw data meets NoSuchMethodException" + e4.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hw data is: " + str, "0");
            return str;
        } catch (InvocationTargetException e5) {
            Logger.logE("PcManager", "get hw data meets InvocationTargetException" + e5.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hw data is: " + str, "0");
            return str;
        } catch (Exception e6) {
            Logger.logE("PcManager", "get hw data meets Exception" + l.s(e6), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hw data is: " + str, "0");
            return str;
        }
        Logger.logI("PcManager", "get hw data is: " + str, "0");
        return str;
    }

    public static String d(String str) {
        try {
            return (String) Class.forName("miui.os.MiuiInit").getMethod(Utils.i("Z2V0TWl1aUNoYW5uZWxQYXRo"), String.class).invoke(null, str);
        } catch (Exception unused) {
            return com.pushsdk.a.d;
        }
    }

    private static boolean f() {
        String str = PddSystemProperties.get("ro.build.version.emui", com.pushsdk.a.d);
        String str2 = PddSystemProperties.get("hw_sc.build.platform.version", com.pushsdk.a.d);
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return false;
        }
        return true;
    }

    private static String g() {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getDeclaredMethod("get", String.class).invoke(cls, Utils.i("cm8uY2hhbm5lbC5wZGQ="));
        } catch (ClassNotFoundException e2) {
            Logger.logE("PcManager", "get hr data meets ClassNotFoundException" + e2.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hr data is: " + str, "0");
            return str;
        } catch (IllegalAccessException e3) {
            Logger.logE("PcManager", "get hr data meets IllegalAccessException" + e3.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hr data is: " + str, "0");
            return str;
        } catch (NoSuchMethodException e4) {
            Logger.logE("PcManager", "get hr data meets NoSuchMethodException" + e4.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hr data is: " + str, "0");
            return str;
        } catch (InvocationTargetException e5) {
            Logger.logE("PcManager", "get hr data meets InvocationTargetException" + e5.getMessage(), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hr data is: " + str, "0");
            return str;
        } catch (Exception e6) {
            Logger.logE("PcManager", "get hr data meets Exception" + l.s(e6), "0");
            str = com.pushsdk.a.d;
            Logger.logI("PcManager", "get hr data is: " + str, "0");
            return str;
        }
        Logger.logI("PcManager", "get hr data is: " + str, "0");
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.io.Reader, java.io.InputStreamReader] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v9 */
    private static String h(String str) {
        Closeable closeable;
        Closeable closeable2;
        FileInputStream fileInputStream;
        BufferedReader bufferedReader;
        Exception e2;
        FileNotFoundException e3;
        StringBuilder sb = new StringBuilder();
        FileInputStream fileInputStream2 = null;
        try {
            try {
                fileInputStream = new FileInputStream((String) str);
            } catch (FileNotFoundException e4) {
                e = e4;
                fileInputStream = null;
                bufferedReader = null;
            } catch (Exception e5) {
                e = e5;
                fileInputStream = null;
                bufferedReader = null;
            } catch (Throwable th) {
                th = th;
                closeable = null;
                closeable2 = null;
                com.aimi.android.common.util.g.d(fileInputStream2);
                com.aimi.android.common.util.g.d(closeable);
                com.aimi.android.common.util.g.d(closeable2);
                throw th;
            }
            try {
                str = new InputStreamReader(fileInputStream);
            } catch (FileNotFoundException e6) {
                e = e6;
                bufferedReader = null;
                e3 = e;
                str = bufferedReader;
                Logger.e("PcManager", e3);
                com.aimi.android.common.util.g.d(fileInputStream);
                com.aimi.android.common.util.g.d(str);
                com.aimi.android.common.util.g.d(bufferedReader);
                return sb.toString();
            } catch (Exception e7) {
                e = e7;
                bufferedReader = null;
                e2 = e;
                str = bufferedReader;
                Logger.e("PcManager", e2);
                com.aimi.android.common.util.g.d(fileInputStream);
                com.aimi.android.common.util.g.d(str);
                com.aimi.android.common.util.g.d(bufferedReader);
                return sb.toString();
            } catch (Throwable th2) {
                th = th2;
                str = 0;
                closeable2 = null;
            }
            try {
                bufferedReader = new BufferedReader(str);
                while (true) {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine == null) {
                            break;
                        }
                        sb.append(readLine);
                    } catch (FileNotFoundException e8) {
                        e3 = e8;
                        Logger.e("PcManager", e3);
                        com.aimi.android.common.util.g.d(fileInputStream);
                        com.aimi.android.common.util.g.d(str);
                        com.aimi.android.common.util.g.d(bufferedReader);
                        return sb.toString();
                    } catch (Exception e9) {
                        e2 = e9;
                        Logger.e("PcManager", e2);
                        com.aimi.android.common.util.g.d(fileInputStream);
                        com.aimi.android.common.util.g.d(str);
                        com.aimi.android.common.util.g.d(bufferedReader);
                        return sb.toString();
                    }
                }
            } catch (FileNotFoundException e10) {
                bufferedReader = null;
                e3 = e10;
            } catch (Exception e11) {
                bufferedReader = null;
                e2 = e11;
            } catch (Throwable th3) {
                th = th3;
                closeable2 = null;
                fileInputStream2 = fileInputStream;
                closeable = str;
                com.aimi.android.common.util.g.d(fileInputStream2);
                com.aimi.android.common.util.g.d(closeable);
                com.aimi.android.common.util.g.d(closeable2);
                throw th;
            }
            com.aimi.android.common.util.g.d(fileInputStream);
            com.aimi.android.common.util.g.d(str);
            com.aimi.android.common.util.g.d(bufferedReader);
            return sb.toString();
        } catch (Throwable th4) {
            th = th4;
        }
    }

    public static String b(boolean z) {
        boolean z2;
        String j = b.j();
        if (!z) {
            return j;
        }
        if (TextUtils.isEmpty(j) || e < 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075ve", "0");
            String str = null;
            if (RomOsUtil.m() || l.S("oneplus", Build.MANUFACTURER)) {
                str = Utils.i("L2RhdGEvZXRjL2FwcGNoYW5uZWwvcGRkcHJlaW5mby5kYXQ=");
                j = h(str);
                if (TextUtils.isEmpty(j)) {
                    str = Utils.i("L3N5c3RlbS9ldGMvYXBwY2hhbm5lbC9wZGRwcmVpbmZvLmRhdA==");
                    j = h(str);
                }
            }
            if (l.S("vivo", Build.MANUFACTURER)) {
                str = g.a(Utils.i("cm8ucHJlaW5zdGFsbC5wYXRo"), com.pushsdk.a.d) + Utils.i("dml2b19wZGRwcmVpbmZvLnR4dA==");
                j = h(str);
                if (TextUtils.isEmpty(j)) {
                    str = Utils.i("L2RhdGEveXpmc3dqL2Fub3RoZXIvdml2b19wZGRwcmVpbmZvLnR4dA==");
                    j = h(str);
                    if (TextUtils.isEmpty(j)) {
                        str = Utils.i("L3N5c3RlbS9ldGMvdml2b19wZGRwcmVpbmZvLnR4dA==");
                        j = h(str);
                    }
                }
                z2 = true;
            } else {
                z2 = false;
            }
            if (RomOsUtil.o()) {
                j = c();
                if (TextUtils.isEmpty(j)) {
                    j = g();
                }
                z2 = true;
            }
            if (!z2 && TextUtils.isEmpty(j)) {
                if (RomOsUtil.r()) {
                    str = d(l.F(NewBaseApplication.getContext()));
                    z2 = true;
                } else {
                    str = Utils.i("L3N5c3RlbS9ldGMvcHJlX3BkZF9jaGFubmVsLnR4dA==");
                }
                if (l.G(new File(str))) {
                    j = h(str);
                }
            }
            if (!z2 && TextUtils.isEmpty(j) && f()) {
                Logger.logI("PcManager", "getPcData.some other manufacturer use huawei check function:" + Build.MANUFACTURER, "0");
                j = c();
            }
            if (!TextUtils.isEmpty(j)) {
                b.i(j);
            }
            if (str != null) {
                e = new File(str).lastModified();
            } else {
                e = 0L;
            }
            if (com.aimi.android.common.build.a.r && TextUtils.isEmpty(j) && i()) {
                com.xunmeng.pinduoduo.apm.crash.core.a.l().D(new Throwable("read market channel file empty"));
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075vy\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", str, j, String.valueOf(e));
        }
        return j;
    }

    private static boolean i() {
        if (AbTest.instance().isFlowControl(Utils.i("YWJfcmVwb3J0X3ByZV9jaGFubmVsX2ZpbGVfbm9fcGVyX2FjY2Vzc182MTgwMA=="), false)) {
            long e2 = b.f25183a.e("read_pre_file_empty_report");
            if (e2 == 0 || !DateUtil.isSameDay(TimeStamp.getRealLocalTimeV2(), e2)) {
                b.f25183a.putLong("read_pre_file_empty_report", TimeStamp.getRealLocalTimeV2());
                return true;
            }
        }
        return false;
    }
}
