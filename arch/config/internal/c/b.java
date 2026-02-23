package com.xunmeng.pinduoduo.arch.config.internal.c;

import android.app.PddActivityThread;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.arch.config.e.g;
import com.xunmeng.pinduoduo.arch.config.exception.ErrorCode;
import com.xunmeng.pinduoduo.arch.config.j;
import com.xunmeng.pinduoduo.arch.config.m;
import com.xunmeng.pinduoduo.arch.foundation.a.e;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.sensitive_api.storage.SceneType;
import com.xunmeng.pinduoduo.sensitive_api.storage.l;
import java.io.File;
import java.io.IOException;
import javax.crypto.spec.SecretKeySpec;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    private static final Object d = new Object();
    private static final e<j> e = m.d().s("base-support", true);

    public static String a(String str) {
        String f = e.get().f(str, com.pushsdk.a.d);
        if (f == null) {
            return null;
        }
        Logger.logI("PinRC.LocalInfoUtil", "getLocalFileName str is " + f, "0");
        a aVar = (a) com.xunmeng.pinduoduo.arch.config.internal.util.a.c(f, a.class);
        if (aVar == null) {
            return null;
        }
        return aVar.b;
    }

    public static void b() {
        synchronized (d) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nn", "0");
            File[] listFiles = l.a(PddActivityThread.getApplication(), SceneType.BASIC_SUPPORT).listFiles();
            if (listFiles != null && listFiles.length != 0) {
                char c = 1;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072nA\u0005\u0007%s", "0", Integer.valueOf(listFiles.length));
                String a2 = a("187EF4436122D1CC2F40DC2B92F0EBA0");
                String a3 = a("2245023265AE4CF87D02C8B6BA991139");
                String a4 = a("B0AB0254BD58EB87EAEE3172BA49FEFB");
                int length = listFiles.length;
                int i = 0;
                while (i < length) {
                    File file = listFiles[i];
                    if (file != null && file.getName() != null) {
                        String name = file.getName();
                        if (com.xunmeng.pinduoduo.aop_defensor.l.m(name) == 32) {
                            String b = i.b(name, 0, 25);
                            String a5 = i.a(name, 25);
                            Object[] objArr = new Object[2];
                            objArr[0] = b;
                            objArr[c] = a5;
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00072nT\u0005\u0007%s\u0005\u0007%s", "0", objArr);
                            if (com.xunmeng.pinduoduo.aop_defensor.l.R(i.b(MD5Utils.digest(b), 0, 7), a5) && ((a2 == null || !a2.contains(name)) && ((a3 == null || !a3.contains(name)) && (a4 == null || !a4.contains(name))))) {
                                int i2 = ErrorCode.FindUselessFiles.code;
                                com.xunmeng.pinduoduo.arch.config.i.c(i2, "find useless files: " + name);
                                if (g.i()) {
                                    l.d(file, "BS");
                                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072oa\u0005\u0007%s", "0", file.getName());
                                    i++;
                                    c = 1;
                                }
                            }
                        }
                    }
                    i++;
                    c = 1;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072ob", "0");
            }
        }
    }

    public static void c(String str, byte[] bArr, String str2) throws IOException {
        synchronized (d) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ox\u0005\u0007%s", "0", str);
            String J = com.xunmeng.pinduoduo.arch.config.e.a.J(16);
            byte[] p = com.xunmeng.pinduoduo.arch.config.e.a.p(bArr, new SecretKeySpec(J.getBytes(), "AES"));
            if (p != null && p.length > 0) {
                Logger.logI("PinRC.LocalInfoUtil", "encrypted length is " + p.length, "0");
                String absolutePath = l.a(PddActivityThread.getApplication(), SceneType.BASIC_SUPPORT).getAbsolutePath();
                String K = com.xunmeng.pinduoduo.arch.config.e.a.K();
                com.xunmeng.pinduoduo.arch.config.e.a.g(p, absolutePath, K);
                String a2 = a(str);
                e.get().e(str, com.xunmeng.pinduoduo.arch.config.internal.util.a.a(new a(str2, absolutePath + File.separator + K, J)));
                String a3 = a(str);
                if (a2 != null && !com.xunmeng.pinduoduo.aop_defensor.l.R(a2, a3)) {
                    l.d(new File(a2), "BS");
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072p6\u0005\u0007%s", "0", a2);
                }
                if (a3 != null) {
                    if (!com.xunmeng.pinduoduo.aop_defensor.l.R(a3, absolutePath + File.separator + K)) {
                        l.d(new File(absolutePath + File.separator + K), "BS");
                        com.xunmeng.pinduoduo.arch.config.i.d(ErrorCode.SaveInfoToMMKVFail.code, "save new file path fail", str);
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00072p7", "0");
                    }
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072pj\u0005\u0007%s", "0", str);
            } else {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00072oI", "0");
                com.xunmeng.pinduoduo.arch.config.i.d(ErrorCode.EncryptDataNUll.code, "encrypted data is null", str);
                throw new IOException("[saveData] Not allowed to write empty data to local file");
            }
        }
    }
}
