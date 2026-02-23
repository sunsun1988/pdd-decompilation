package com.xunmeng.pinduoduo.apm.common.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.os.Process;
import android.system.Os;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.pdd_av_foundation.pdd_live_push.remoteVideoRecord.CommandConfig;
import com.xunmeng.pinduoduo.adapter_sdk.utils.BotDateUtil;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.reflect.Field;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static boolean k(Context context) {
        try {
            if (context.getApplicationInfo() != null) {
                return (context.getApplicationInfo().flags & 2) != 0;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public static void m(CharSequence charSequence, LinkedHashMap<String, String> linkedHashMap, String str) {
        n(charSequence, linkedHashMap, str, true);
    }

    public static String a() {
        return new SimpleDateFormat("yy/MM/dd", Locale.getDefault()).format(new Date(System.currentTimeMillis()));
    }

    public static String b(int i) {
        StringBuilder sb = new StringBuilder();
        u(sb, i, "main", CommandConfig.VIDEO_DUMP, 'D');
        u(sb, i, "system", 50, 'W');
        u(sb, i, "events", 50, 'I');
        sb.append("\n");
        return sb.toString();
    }

    public static String e(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(bytes);
            return String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    public static String g(long j) {
        if (j < 0) {
            return com.pushsdk.a.d;
        }
        try {
            return new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j));
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.CommonUtil", "format date error!", e);
            return com.pushsdk.a.d;
        }
    }

    public static boolean h(Context context) {
        ActivityManager activityManager = (ActivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "activity");
        if (activityManager == null) {
            return false;
        }
        List<ActivityManager.RunningAppProcessInfo> list = null;
        try {
            list = activityManager.getRunningAppProcesses();
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.CommonUtil", com.pushsdk.a.d, th);
        }
        if (list == null) {
            return false;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) V.next();
            if (runningAppProcessInfo != null && runningAppProcessInfo.processName != null && com.xunmeng.pinduoduo.aop_defensor.l.R(runningAppProcessInfo.processName, com.xunmeng.pinduoduo.aop_defensor.l.F(context))) {
                if (runningAppProcessInfo.importance != 200 && runningAppProcessInfo.importance != 100) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public static String i(Context context) {
        ApplicationInfo applicationInfo;
        try {
            applicationInfo = context.getPackageManager().getApplicationInfo(context.getPackageName(), TDnsSourceType.kDSourceSession);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.CommonUtil", com.pushsdk.a.d, th);
            applicationInfo = null;
        }
        if (applicationInfo == null) {
            return "1000000000000";
        }
        Bundle bundle = applicationInfo.metaData;
        if (bundle == null) {
            return "1000000000001";
        }
        String string = bundle.getString("volantis.internalNo");
        if (!TextUtils.isEmpty(string)) {
            string = string.replace("L", com.pushsdk.a.d);
        }
        if (TextUtils.isEmpty(string)) {
            return "1000000000002";
        }
        return string;
    }

    public static String l(long j) {
        boolean z;
        long j2;
        long j3;
        long j4;
        StringBuilder sb = new StringBuilder();
        boolean z2 = false;
        boolean z3 = true;
        if (j < 0) {
            sb.append("-(");
            j = -j;
            z = true;
        } else {
            z = false;
        }
        if (j < 1024) {
            j2 = 0;
            j4 = 0;
            j3 = 0;
        } else if (j < 1048576) {
            j4 = j / 1024;
            j %= 1024;
            j2 = 0;
            j3 = 0;
        } else if (j < 1073741824) {
            j3 = j / 1048576;
            j4 = (j - (1048576 * j3)) / 1024;
            j = 0;
            j2 = 0;
        } else {
            j2 = j / 1073741824;
            j3 = (j - (1073741824 * j2)) / 1048576;
            j = 0;
            j4 = 0;
        }
        if (j2 != 0) {
            sb.append(j2);
            sb.append("GB");
            z2 = true;
        }
        if (j3 != 0) {
            if (z2) {
                sb.append(",");
            }
            sb.append(j3);
            sb.append("MB");
            z2 = true;
        }
        if (j4 != 0) {
            if (z2) {
                sb.append(",");
            }
            sb.append(j4);
            sb.append("KB");
        } else {
            z3 = z2;
        }
        if (j != 0) {
            if (z3) {
                sb.append(",");
            }
            sb.append(j);
            sb.append("B");
        } else if (!z3) {
            sb.append("0");
        }
        if (z) {
            sb.append(")");
        }
        return sb.toString();
    }

    public static String p() {
        if (TextUtils.isEmpty(Build.BRAND)) {
            return com.pushsdk.a.d;
        }
        return Build.BRAND.toUpperCase();
    }

    public static JSONArray q() {
        int i;
        JSONArray jSONArray = new JSONArray();
        File[] listFiles = new File("/proc/self/task/").listFiles();
        if (listFiles != null) {
            i = listFiles.length;
        } else {
            i = 0;
        }
        if (i < 400) {
            return jSONArray;
        }
        ThreadGroup threadGroup = Looper.getMainLooper().getThread().getThreadGroup();
        if (threadGroup == null) {
            return jSONArray;
        }
        int activeCount = threadGroup.activeCount();
        Thread[] threadArr = new Thread[activeCount + (activeCount / 2)];
        int min = Math.min(threadGroup.enumerate(threadArr), 1000);
        for (int i2 = 0; i2 < min; i2++) {
            Thread thread = threadArr[i2];
            if (thread != null) {
                String name = thread.getName();
                if (!TextUtils.isEmpty(name)) {
                    name = name.replace("\u200b", com.pushsdk.a.d);
                }
                if (!TextUtils.isEmpty(name)) {
                    String b = com.xunmeng.pinduoduo.aop_defensor.i.b(name, 0, Math.min(com.xunmeng.pinduoduo.aop_defensor.l.m(name), 40));
                    int priority = thread.getPriority();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("threadName", b);
                        jSONObject.put("priority", priority);
                    } catch (Throwable th) {
                        com.xunmeng.pinduoduo.apm.common.b.j("Papm.CommonUtil", com.pushsdk.a.d, th);
                    }
                    jSONArray.put(jSONObject);
                }
            }
        }
        return jSONArray;
    }

    public static String r() {
        File[] listFiles;
        if (Build.VERSION.SDK_INT < 21 || (listFiles = new File("/proc/self/fd").listFiles()) == null) {
            return com.pushsdk.a.d;
        }
        int min = Math.min(listFiles.length, 2048);
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < min; i++) {
            try {
                String readlink = Os.readlink(listFiles[i].getAbsolutePath());
                if (!TextUtils.isEmpty(readlink)) {
                    String substring = readlink.substring(0, Math.min(readlink.length(), 100));
                    sb.append(substring + "\n");
                }
            } catch (Throwable th) {
                com.xunmeng.pinduoduo.apm.common.b.j("Papm.CommonUtil", "listFd error", th);
            }
        }
        return sb.toString();
    }

    public static String s(String str, String str2) {
        if (str == null) {
            return str2;
        }
        try {
            return (String) Class.forName("android.os.SystemProperties").getMethod("get", String.class, String.class).invoke(null, str, str2);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.b("Papm.CommonUtil", "getProp", th);
            return str2;
        }
    }

    public static String t() {
        try {
            return UUID.randomUUID().toString().replace("-", com.pushsdk.a.d);
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.b("Papm.CommonUtil", "getRandomUUID error:", th);
            return com.pushsdk.a.d;
        }
    }

    private static void u(StringBuilder sb, int i, String str, int i2, char c) {
        boolean z;
        int i3 = 0;
        if (Build.VERSION.SDK_INT >= 24) {
            z = true;
        } else {
            z = false;
        }
        String num = Integer.toString(i);
        String str2 = " " + num + " ";
        ArrayList arrayList = new ArrayList();
        arrayList.add("/system/bin/logcat");
        arrayList.add("-b");
        arrayList.add(str);
        arrayList.add("-d");
        arrayList.add("-v");
        arrayList.add("threadtime");
        arrayList.add("-t");
        if (!z) {
            double d = i2;
            Double.isNaN(d);
            i2 = (int) (d * 1.2d);
        }
        arrayList.add(Integer.toString(i2));
        if (z) {
            arrayList.add("--pid");
            arrayList.add(num);
        }
        arrayList.add("*:" + c);
        Object[] array = arrayList.toArray();
        sb.append("--------- tail end of log ");
        sb.append(str);
        sb.append(" (");
        sb.append(TextUtils.join(" ", array));
        sb.append(")\n");
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(com.xunmeng.pinduoduo.apm.common.c.h().o().J(arrayList, b.class.getName()).start().getInputStream()));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        } else if (z || readLine.contains(str2)) {
                            sb.append(readLine);
                            sb.append("\n");
                            i3++;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        try {
                            com.xunmeng.pinduoduo.apm.common.b.e("Papm.CommonUtil", "get logcat error.", th);
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return;
                        } catch (Throwable th2) {
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (Throwable th3) {
                                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.CommonUtil", "get logcat error.", th3);
                                }
                            }
                            throw th2;
                        }
                    }
                }
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.CommonUtil", "logcat line count is: " + i3);
                bufferedReader2.close();
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Throwable th5) {
            com.xunmeng.pinduoduo.apm.common.b.e("Papm.CommonUtil", "get logcat error.", th5);
        }
    }

    public static String c(Context context) {
        List<ActivityManager.RunningAppProcessInfo> i;
        String p = com.xunmeng.pinduoduo.apm.common.c.h().p();
        if (!TextUtils.isEmpty(p)) {
            return p;
        }
        int myPid = Process.myPid();
        ActivityManager activityManager = (ActivityManager) com.xunmeng.pinduoduo.aop_defensor.l.P(context, "activity");
        if (activityManager != null && (i = com.xunmeng.pinduoduo.aop_defensor.d.i(activityManager)) != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(i);
            while (V.hasNext()) {
                ActivityManager.RunningAppProcessInfo runningAppProcessInfo = (ActivityManager.RunningAppProcessInfo) V.next();
                if (runningAppProcessInfo.pid == myPid) {
                    return runningAppProcessInfo.processName;
                }
            }
            return p;
        }
        return p;
    }

    public static String d() {
        return com.xunmeng.pinduoduo.apm.common.c.h().q();
    }

    public static long f(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            String[] split = str.split("T");
            long time = new SimpleDateFormat(BotDateUtil.FORMAT_DATE, Locale.getDefault()).parse(split[0]).getTime();
            String[] split2 = split[1].split("\\+");
            return time + new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault()).parse(split2[0]).getTime() + (com.xunmeng.pinduoduo.apm.common.c.a.a(split2[1].replace("00", com.pushsdk.a.d)) * BotDateUtil.HOUR * 1000);
        } catch (Throwable th) {
            ThrowableExtension.printStackTrace(th);
            return 0L;
        }
    }

    public static boolean j(Context context) {
        String F = com.xunmeng.pinduoduo.aop_defensor.l.F(context);
        if (TextUtils.isEmpty(F)) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R(F, c(context));
    }

    public static void n(CharSequence charSequence, LinkedHashMap<String, String> linkedHashMap, String str, boolean z) {
        if (!v()) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.CommonUtil", "WarningDialog is temporarily blocked,return.");
            return;
        }
        Activity G = com.xunmeng.pinduoduo.apm.common.c.h().G();
        if (G != null && !G.isFinishing()) {
            final com.xunmeng.pinduoduo.apm.common.b.g o = com.xunmeng.pinduoduo.apm.common.c.h().o();
            ArrayList arrayList = new ArrayList();
            StringBuilder sb = new StringBuilder();
            for (String str2 : linkedHashMap.keySet()) {
                int length = sb.length();
                sb.append(str2);
                arrayList.add(new int[]{length, sb.length()});
                sb.append("\n");
                String str3 = linkedHashMap.get(str2);
                if (str3 == null) {
                    str3 = com.pushsdk.a.d;
                }
                sb.append(str3);
                if (!str3.endsWith("\n")) {
                    sb.append("\n");
                }
                sb.append("\n");
            }
            if (z) {
                int length2 = sb.length();
                sb.append("PddId : ");
                arrayList.add(new int[]{length2, sb.length()});
                sb.append(com.xunmeng.pinduoduo.apm.common.protocol.a.a().h());
                sb.append("\n");
                int length3 = sb.length();
                sb.append("UserId : ");
                arrayList.add(new int[]{length3, sb.length()});
                sb.append(o.k());
                sb.append("\n\n");
                int length4 = sb.length();
                sb.append("please see the detail on PMM(data may delay for a time)");
                arrayList.add(new int[]{length4, sb.length()});
            }
            final SpannableString spannableString = new SpannableString(sb.toString());
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
            while (V.hasNext()) {
                int[] iArr = (int[]) V.next();
                ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#CC9933"));
                AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(16, true);
                spannableString.setSpan(foregroundColorSpan, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1), 33);
                spannableString.setSpan(absoluteSizeSpan, com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0), com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 1), 33);
            }
            SpannableString spannableString2 = new SpannableString(charSequence);
            ForegroundColorSpan foregroundColorSpan2 = new ForegroundColorSpan(com.xunmeng.pinduoduo.aop_defensor.h.a("#FF0000"));
            AbsoluteSizeSpan absoluteSizeSpan2 = new AbsoluteSizeSpan(22, true);
            spannableString2.setSpan(foregroundColorSpan2, 0, spannableString2.length(), 33);
            spannableString2.setSpan(absoluteSizeSpan2, 0, spannableString2.length(), 33);
            AlertDialog show = new AlertDialog.Builder(G).setTitle(spannableString2).setMessage(spannableString).setCancelable(false).setNegativeButton("copy", (DialogInterface.OnClickListener) null).setPositiveButton("ok", (DialogInterface.OnClickListener) null).setNeutralButton("shield", new DialogInterface.OnClickListener() { // from class: com.xunmeng.pinduoduo.apm.common.utils.b.1
                @Override // android.content.DialogInterface.OnClickListener
                public void onClick(DialogInterface dialogInterface, int i) {
                    b.o();
                }
            }).show();
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.CommonUtil", "showWarningDialog dialog show.");
            try {
                Field declaredField = AlertDialog.class.getDeclaredField("mAlert");
                declaredField.setAccessible(true);
                Object obj = declaredField.get(show);
                Field declaredField2 = obj.getClass().getDeclaredField("mMessageView");
                declaredField2.setAccessible(true);
                ((TextView) declaredField2.get(obj)).setTextSize(1, 14.0f);
            } catch (Throwable th) {
                ThrowableExtension.printStackTrace(th);
            }
            Button button = show.getButton(-1);
            button.setTextColor(-6736897);
            button.setTextSize(1, 22.0f);
            button.setPadding(60, 0, 60, 0);
            Button button2 = show.getButton(-2);
            button2.setTextColor(-14774017);
            button2.setTextSize(1, 18.0f);
            button2.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.apm.common.utils.b.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        com.xunmeng.pinduoduo.apm.common.b.g.this.Z(spannableString);
                    } catch (Exception unused) {
                    }
                }
            });
            return;
        }
        com.xunmeng.pinduoduo.apm.common.b.d("Papm.CommonUtil", "showWarningDialog activity is unusable.");
    }

    public static void o() {
        com.xunmeng.pinduoduo.apm.common.c.h().x().edit().putLong("lastDetectTime", com.xunmeng.pinduoduo.apm.common.c.h().o().Y()).apply();
    }

    private static boolean v() {
        if (com.xunmeng.pinduoduo.apm.common.c.h().o().Y() - com.xunmeng.pinduoduo.apm.common.c.h().x().getLong("lastDetectTime", 0L) < 3600000 || !com.xunmeng.pinduoduo.apm.common.c.h().o().g() || !com.xunmeng.pinduoduo.apm.common.protocol.a.a().j()) {
            return false;
        }
        return true;
    }
}
