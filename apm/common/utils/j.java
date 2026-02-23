package com.xunmeng.pinduoduo.apm.common.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Debug;
import android.text.TextUtils;
import android.util.Log;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.annotations.SerializedName;
import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class j {

    /* compiled from: Pdd */
    /* loaded from: classes.dex */
    public static class a {
        @SerializedName("runtimeMaxMemory")

        /* renamed from: a  reason: collision with root package name */
        public long f6564a;
        @SerializedName("runtimeTotalMemory")
        public long b;
        @SerializedName("runtimeFreeMemory")
        public long c;

        public String toString() {
            return "runtimeMaxMemory:" + this.f6564a + "\nruntimeTotalMemory:" + this.b + "\nruntimeFreeMemory:" + this.c + "\n";
        }

        public a(long j, long j2, long j3) {
            this.f6564a = j;
            this.b = j2;
            this.c = j3;
        }
    }

    public static String e(double d) {
        if (d > 1048576.0d) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%.2f GB", Float.valueOf(((int) (d / 1024.0d)) / 1024.0f));
        }
        Object[] objArr = new Object[1];
        if (d > 1024.0d) {
            objArr[0] = Double.valueOf(d / 1024.0d);
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%.2f MB", objArr);
        }
        objArr[0] = Integer.valueOf((int) d);
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%d KB", objArr);
    }

    public static String b(Context context) {
        String str;
        Map<String, String> memoryStats;
        if (Build.VERSION.SDK_INT < 16) {
            return com.pushsdk.a.d;
        }
        StringBuilder sb = new StringBuilder(512);
        try {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            ((ActivityManager) context.getSystemService("activity")).getMemoryInfo(memoryInfo);
            sb.append("\ntotalMem：");
            sb.append(d(memoryInfo.totalMem));
            sb.append("\navailMem：");
            sb.append(d(memoryInfo.availMem));
            sb.append("\nthreshold：");
            sb.append(d(memoryInfo.threshold));
            sb.append("\nlowMemory：");
            if (memoryInfo.lowMemory) {
                str = "yes";
            } else {
                str = "no";
            }
            sb.append(str);
            Debug.MemoryInfo memoryInfo2 = new Debug.MemoryInfo();
            Debug.getMemoryInfo(memoryInfo2);
            sb.append("\nDebug MemoryInfo:");
            sb.append("\nTotalPss：");
            sb.append(e(memoryInfo2.getTotalPss()));
            sb.append("\ndalvikPss：");
            sb.append(e(memoryInfo2.dalvikPss));
            sb.append("\nnativePss：");
            sb.append(e(memoryInfo2.nativePss));
            sb.append("\notherPss：");
            sb.append(e(memoryInfo2.otherPss));
            sb.append("\ndalvikPrivateDirty：");
            sb.append(e(memoryInfo2.dalvikPrivateDirty));
            sb.append("\ndalvikSharedDirty：");
            sb.append(e(memoryInfo2.dalvikSharedDirty));
            sb.append("\nnativePrivateDirty：");
            sb.append(e(memoryInfo2.nativePrivateDirty));
            sb.append("\nnativeSharedDirty：");
            sb.append(e(memoryInfo2.nativeSharedDirty));
            sb.append("\notherPrivateDirty：");
            sb.append(e(memoryInfo2.otherPrivateDirty));
            sb.append("\notherSharedDirty：");
            sb.append(e(memoryInfo2.otherSharedDirty));
            sb.append("\nNativeHeapAllocatedSize：");
            sb.append(d(Debug.getNativeHeapAllocatedSize()));
            sb.append("\nNativeHeapSize：");
            sb.append(d(Debug.getNativeHeapSize()));
            sb.append("\nNativeHeapFreeSize：");
            sb.append(d(Debug.getNativeHeapFreeSize()));
            sb.append("\nRuntime.maxMemory：");
            sb.append(d(Runtime.getRuntime().maxMemory()));
            sb.append("\nRuntime.totalMemory：");
            sb.append(d(Runtime.getRuntime().totalMemory()));
            sb.append("\nRuntime.freeMemory：");
            sb.append(d(Runtime.getRuntime().freeMemory()));
            if (Build.VERSION.SDK_INT >= 23 && (memoryStats = memoryInfo2.getMemoryStats()) != null && !memoryStats.isEmpty()) {
                for (String str2 : memoryStats.keySet()) {
                    sb.append("\n");
                    sb.append(str2);
                    sb.append("：");
                    sb.append(e(Double.parseDouble((String) com.xunmeng.pinduoduo.aop_defensor.l.h(memoryStats, str2))));
                }
            }
            for (String str3 : f("/proc/self/status", new String[]{"VmSize", "VmPeak", "FDSize", "Threads"})) {
                sb.append("\n");
                sb.append(str3);
            }
            for (String str4 : f("/proc/self/limits", new String[]{"Max open files"})) {
                sb.append("\n");
                sb.append(str4);
            }
        } catch (Throwable th) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.MemoryUtil", Log.getStackTraceString(th));
        }
        return sb.toString();
    }

    public static String d(double d) {
        if (d > 1.073741824E9d) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%.2f GB", Float.valueOf(((int) (d / 1048576.0d)) / 1024.0f));
        }
        if (d > 1048576.0d) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%.2f MB", Float.valueOf(((int) (d / 1024.0d)) / 1024.0f));
        }
        if (d > 1024.0d) {
            return com.xunmeng.pinduoduo.aop_defensor.h.h("%.2f KB", Double.valueOf(d / 1024.0d));
        }
        return com.xunmeng.pinduoduo.aop_defensor.h.h("%d bytes", Integer.valueOf((int) d));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v9 */
    public static List<String> f(String str, String[] strArr) {
        ArrayList arrayList = new ArrayList();
        BufferedReader bufferedReader = 0;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(str), 2048);
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine == null) {
                            break;
                        }
                        bufferedReader = TextUtils.isEmpty(readLine);
                        if (bufferedReader == 0) {
                            String trim = readLine.trim();
                            bufferedReader = strArr.length;
                            int i = 0;
                            while (true) {
                                if (i >= bufferedReader) {
                                    break;
                                } else if (trim.startsWith(strArr[i])) {
                                    arrayList.add(trim);
                                    break;
                                } else {
                                    i++;
                                }
                            }
                        }
                    } catch (Exception e) {
                        e = e;
                        bufferedReader = bufferedReader2;
                        ThrowableExtension.printStackTrace(e);
                        if (bufferedReader != null) {
                            bufferedReader.close();
                        }
                        return arrayList;
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (Exception unused) {
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
            } catch (Exception e2) {
                e = e2;
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static a a() {
        try {
            return new a(Runtime.getRuntime().maxMemory(), Runtime.getRuntime().totalMemory(), Runtime.getRuntime().freeMemory());
        } catch (Exception e) {
            com.xunmeng.pinduoduo.apm.common.b.h("Papm.MemoryUtil", "getRuntimeMemoryInfo error!", e);
            return null;
        }
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return com.pushsdk.a.d;
        }
        return d(com.xunmeng.pinduoduo.apm.common.c.b.a(str));
    }
}
