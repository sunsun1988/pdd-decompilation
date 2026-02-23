package com.xunmeng.pinduoduo.dynamic_so;

import android.text.TextUtils;
import android.util.Pair;
import com.aimi.android.common.build.SoBuildInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlivescene.model.GestureAction;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.InputStream;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class ae {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f14345a;

    public static long b(long j, String str, SoBuildInfo soBuildInfo, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Long(j), str, soBuildInfo, str2}, null, f14345a, true, 5981);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        if (j != -1) {
            return j;
        }
        if (!com.aimi.android.common.util.so.d.g(str)) {
            return j;
        }
        if (!com.aimi.android.common.util.so.d.d()) {
            return j;
        }
        if (!TextUtils.isEmpty(str2)) {
            Logger.logI("MemSoUnpackManager", "MemSoUnpack " + str + " errMsg:" + str2, "0");
            if (str2.contains("Permission denied") || str2.contains("No space left on device")) {
                if (com.aimi.android.common.util.so.d.b(str) != null) {
                    Logger.logI("MemSoUnpackManager", "MemSoUnpack " + str + " success, already by recheck 1", "0");
                    return 0L;
                }
                ak.i(str, GestureAction.ACTION_START, str2, null);
                Pair<com.aimi.android.common.util.so.c, String> c2 = c(str, soBuildInfo);
                com.aimi.android.common.util.so.c cVar = (com.aimi.android.common.util.so.c) c2.first;
                if (cVar == null) {
                    ak.i(str, "fail", str2, (String) c2.second);
                    Logger.logW("MemSoUnpackManager", (String) c2.second, "0");
                    return -1L;
                }
                ak.i(str, "success", str2, null);
                Logger.logI("MemSoUnpackManager", (String) c2.second, "0");
                synchronized ((str + "_mem_so").intern()) {
                    if (com.aimi.android.common.util.so.d.b(str) != null) {
                        Logger.logI("MemSoUnpackManager", "MemSoUnpack " + str + " success, already by recheck 2", "0");
                        return 0L;
                    }
                    com.aimi.android.common.util.so.d.c(str, cVar);
                    return 0L;
                }
            }
        }
        return -1L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private static byte[] d(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        Closeable closeable = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{inputStream}, null, f14345a, true, 5991);
        try {
            if (c.f1422a) {
                return (byte[]) c.b;
            }
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
            } catch (Exception e) {
                e = e;
                byteArrayOutputStream = null;
            } catch (Throwable th) {
                th = th;
                com.aimi.android.common.util.g.d(inputStream);
                com.aimi.android.common.util.g.d(closeable);
                throw th;
            }
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int read = inputStream.read(bArr);
                    if (read > 0) {
                        byteArrayOutputStream.write(bArr, 0, read);
                    } else {
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        com.aimi.android.common.util.g.d(inputStream);
                        com.aimi.android.common.util.g.d(byteArrayOutputStream);
                        return byteArray;
                    }
                }
            } catch (Exception e2) {
                e = e2;
                Logger.e("MemSoUnpackManager", "copyStreamToByteArray err:", e);
                com.aimi.android.common.util.g.d(inputStream);
                com.aimi.android.common.util.g.d(byteArrayOutputStream);
                return null;
            }
        } catch (Throwable th2) {
            th = th2;
            closeable = c;
        }
    }

    private static Pair<com.aimi.android.common.util.so.c, String> c(String str, SoBuildInfo soBuildInfo) {
        xmg.mobilebase.sevenfaith.b bVar;
        String str2;
        String[] split;
        xmg.mobilebase.sevenfaith.b bVar2 = null;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, soBuildInfo}, null, f14345a, true, 5985);
        if (c.f1422a) {
            return (Pair) c.b;
        }
        String str3 = "MemSoUnpack " + str + " fail, ";
        try {
            boolean j = com.aimi.android.common.util.n.j();
            Logger.logI("MemSoUnpackManager", "MemSoUnpack " + str + " start to memory is64:" + j, "0");
            if (j) {
                str2 = "arm64-v8a";
            } else {
                str2 = "armeabi-v7a";
            }
            byte[] d = d(NewBaseApplication.getContext().getResources().getAssets().open("so_" + str2 + "/lib" + str + ".7z"));
            if (d != null && d.length != 0) {
                bVar = new xmg.mobilebase.sevenfaith.b(new ByteArrayInputStream(d));
                while (true) {
                    try {
                        try {
                            xmg.mobilebase.sevenfaith.c a2 = bVar.a();
                            if (a2 == null) {
                                break;
                            }
                            if (!a2.c() && !TextUtils.isEmpty(a2.b()) && a2.b().endsWith(".so")) {
                                String b = a2.b();
                                if (b.split("_|\\.").length >= 4) {
                                    if (!str.equals(b.substring(3, (((b.length() - split[split.length - 3].length()) - 2) - 32) - 3))) {
                                        Pair<com.aimi.android.common.util.so.c, String> pair = new Pair<>(null, str3 + "name not equals");
                                        com.aimi.android.common.util.g.d(bVar);
                                        return pair;
                                    }
                                    String substring = b.substring(0, b.length() - 3);
                                    if (!substring.contains(soBuildInfo.virtualVersion)) {
                                        Pair<com.aimi.android.common.util.so.c, String> pair2 = new Pair<>(null, str3 + "virtual not equals");
                                        com.aimi.android.common.util.g.d(bVar);
                                        return pair2;
                                    }
                                    byte[] d2 = d(bVar);
                                    if (d2 != null && d2.length != 0) {
                                        Pair<com.aimi.android.common.util.so.c, String> pair3 = new Pair<>(new com.aimi.android.common.util.so.c(d2, soBuildInfo.version, substring), "MemSoUnpack " + str + " success");
                                        com.aimi.android.common.util.g.d(bVar);
                                        return pair3;
                                    }
                                    Pair<com.aimi.android.common.util.so.c, String> pair4 = new Pair<>(null, str3 + "unpack 7z fail");
                                    com.aimi.android.common.util.g.d(bVar);
                                    return pair4;
                                }
                                Logger.logE("MemSoUnpackManager", "MemSoUnpack invalid entryName:" + b, "0");
                            }
                            Logger.logI("MemSoUnpackManager", "MemSoUnpack ignore entry:" + a2.b(), "0");
                        } catch (Throwable th) {
                            th = th;
                            bVar2 = bVar;
                            com.aimi.android.common.util.g.d(bVar2);
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        Logger.e("MemSoUnpackManager", "MemSoUnpack err:", e);
                        str3 = str3 + com.xunmeng.pinduoduo.aop_defensor.l.s(e);
                        com.aimi.android.common.util.g.d(bVar);
                        return new Pair<>(null, str3);
                    }
                }
            }
            Pair<com.aimi.android.common.util.so.c, String> pair5 = new Pair<>(null, str3 + "copy 7z fail");
            com.aimi.android.common.util.g.d(null);
            return pair5;
        } catch (Exception e2) {
            e = e2;
            bVar = null;
        } catch (Throwable th2) {
            th = th2;
        }
    }
}
