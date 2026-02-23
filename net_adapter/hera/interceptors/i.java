package com.xunmeng.pinduoduo.net_adapter.hera.interceptors;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.net_base.hera.model.d;
import java.io.IOException;
import okhttp3.OkHttpClient;
import okhttp3.af;
import okhttp3.ag;
import okhttp3.ah;
import okhttp3.z;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i implements z {
    private void a(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        d.a bt;
        if (dVar != null && (bt = dVar.bt()) != null) {
            bt.e = SystemClock.elapsedRealtime();
        }
    }

    private void c(com.xunmeng.pinduoduo.net_base.hera.model.d dVar) {
        d.a bt;
        if (dVar != null && (bt = dVar.bt()) != null) {
            bt.d = SystemClock.elapsedRealtime();
        }
    }

    @Override // okhttp3.z
    public ah b(z.a aVar) throws IOException {
        d.a aVar2;
        String str;
        long j;
        long j2;
        int i;
        long j3;
        ag p;
        af a2 = aVar.a();
        com.xunmeng.pinduoduo.net_base.hera.model.c cVar = (com.xunmeng.pinduoduo.net_base.hera.model.c) a2.r(com.xunmeng.pinduoduo.net_base.hera.model.c.class);
        com.xunmeng.pinduoduo.net_base.hera.model.d a3 = com.xunmeng.pinduoduo.arch.quickcall.a.b.a(aVar.d());
        if (a3 != null) {
            aVar2 = a3.bt();
        } else {
            aVar2 = null;
        }
        d.a aVar3 = aVar2;
        String httpUrl = a2.j().toString();
        long uptimeMillis = SystemClock.uptimeMillis();
        try {
            if (l.S("POST", a2.l()) && cVar != null && cVar.b && (p = a2.p()) != null && a3 != null) {
                okio.c cVar2 = new okio.c();
                p.c(cVar2);
                if (aVar3 != null) {
                    aVar3.B = cVar2.c();
                }
                cVar2.close();
            }
            c(a3);
            ah b = aVar.b(a2);
            if (b.t("yak-timeinfo") != null) {
                String[] split = TextUtils.split(b.t("yak-timeinfo"), "\\|");
                if (split != null && split.length >= 2) {
                    j3 = Long.parseLong(split[1]);
                } else {
                    j3 = 0;
                }
                j2 = j3;
            } else {
                j2 = 0;
            }
            try {
                long uptimeMillis2 = SystemClock.uptimeMillis() - uptimeMillis;
                if (a3 != null) {
                    if (aVar3 != null) {
                        aVar3.F = httpUrl;
                        aVar3.G = b.p();
                        aVar3.E = j2;
                        str = httpUrl;
                        j = uptimeMillis;
                        try {
                            aVar3.D = uptimeMillis2 - j2;
                        } catch (IOException e) {
                            e = e;
                            long uptimeMillis3 = SystemClock.uptimeMillis() - j;
                            a(a3);
                            okhttp3.f d = aVar.d();
                            if (d != null && d.isCanceled()) {
                                if (a3 != null && aVar3 != null) {
                                    aVar3.F = str;
                                    aVar3.G = -40501;
                                    aVar3.E = j2;
                                    aVar3.D = uptimeMillis3 - aVar3.E;
                                }
                                Logger.logW(com.pushsdk.a.d, "\u0005\u000748X\u0005\u0007%s", "0", str);
                            } else {
                                long currentTimeMillis = System.currentTimeMillis();
                                int a4 = com.xunmeng.pinduoduo.net_adapter.hera.b.a.a(e);
                                if (aVar3 != null) {
                                    aVar3.F = str;
                                    aVar3.G = a4;
                                    aVar3.E = j2;
                                    aVar3.D = uptimeMillis3 - aVar3.E;
                                }
                                Logger.logI(com.pushsdk.a.d, "\u0005\u000748Y\u0005\u0007%s\u0005\u0007%d", "0", str, Long.valueOf(System.currentTimeMillis() - currentTimeMillis));
                            }
                            throw e;
                        }
                    } else {
                        str = httpUrl;
                        j = uptimeMillis;
                    }
                    String protocol = b.o().toString();
                    l.I(a3.bg, "af_SL_app_proto", protocol);
                    String str2 = com.pushsdk.a.d + OkHttpClient.d + "," + OkHttpClient.f;
                    l.I(a3.bg, "af_SL_sslsocket_fix_magic", str2);
                    Logger.logV(com.pushsdk.a.d, "\u0005\u000748y\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", a2.j(), str2, protocol);
                }
                if (cVar != null && cVar.b) {
                    try {
                        byte[] j4 = b.w(Long.MAX_VALUE).j();
                        if (j4 != null) {
                            i = j4.length;
                        } else {
                            i = 0;
                        }
                        long j5 = i;
                        if (aVar3 != null) {
                            aVar3.C = j5;
                        }
                    } catch (Exception e2) {
                        Logger.logE(com.pushsdk.a.d, "\u0005\u0007494\u0005\u0007%s", "0", Log.getStackTraceString(e2));
                    }
                }
                a(a3);
                return b;
            } catch (IOException e3) {
                e = e3;
                str = httpUrl;
                j = uptimeMillis;
            }
        } catch (IOException e4) {
            e = e4;
            str = httpUrl;
            j = uptimeMillis;
            j2 = 0;
        }
    }
}
