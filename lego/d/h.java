package com.xunmeng.pinduoduo.lego.d;

import android.content.Context;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.lego.d.f;
import com.xunmeng.pinduoduo.sensitive_api.StorageApi;
import java.io.File;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class h extends e {
    public static final Map<String, CountDownLatch> c = new ConcurrentHashMap();

    /* JADX INFO: Access modifiers changed from: package-private */
    public h(Context context) {
        super(context, null);
    }

    @Override // com.xunmeng.pinduoduo.lego.d.e
    public void b(final String str, final f.b bVar) {
        final String str2;
        String str3;
        File m = m(str);
        final long currentTimeMillis = System.currentTimeMillis();
        if (m != null) {
            str2 = m.getName();
        } else {
            str2 = str;
        }
        Map<String, CountDownLatch> map = c;
        CountDownLatch countDownLatch = (CountDownLatch) l.h(map, str2);
        if (countDownLatch != null) {
            if (v(countDownLatch)) {
                t(null, str, bVar, currentTimeMillis);
                u(map.remove(str2));
                return;
            } else if (m != null && l.G(m)) {
                t(q(m.getAbsolutePath()), str, bVar, currentTimeMillis);
                u(map.remove(str2));
                return;
            }
        } else {
            l.I(map, str2, new CountDownLatch(1));
        }
        if (m != null && l.G(m)) {
            StorageApi.a.a(m, "com.xunmeng.pinduoduo.lego.loader.g_4");
        }
        if (m != null) {
            File parentFile = m.getParentFile();
            if (!l.G(parentFile)) {
                com.xunmeng.pinduoduo.app_storage.monitor.a.a(parentFile, "com.xunmeng.pinduoduo.lego.loader.g_4#a");
            }
        }
        boolean c2 = com.xunmeng.pinduoduo.lego.v8.g.g.c(str);
        if (c2) {
            str3 = d(this.g) + "/" + str;
        } else {
            str3 = str;
        }
        com.xunmeng.pinduoduo.lego.dependency.a.g().ae(str3, "GET", new JSONObject(), Boolean.valueOf(!c2), com.pushsdk.a.d, false, false, -1L, null, null, new com.xunmeng.pinduoduo.lego.dependency.a.a<String>() { // from class: com.xunmeng.pinduoduo.lego.d.h.1
            @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
            public void f(int i, String str4, String str5) {
                f.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.g(str, h.this.a(), (int) (System.currentTimeMillis() - currentTimeMillis), new Exception("file download failed " + str + str4 + i));
                }
                h.this.u(h.c.remove(str2));
            }

            @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
            public void g(Exception exc) {
                String str4;
                if (exc != null) {
                    str4 = l.s(exc);
                } else {
                    str4 = "unknown";
                }
                f.b bVar2 = bVar;
                if (bVar2 != null) {
                    bVar2.g(str, h.this.a(), (int) (System.currentTimeMillis() - currentTimeMillis), new Exception("file download by api failed " + str + str4));
                }
                h.this.u(h.c.remove(str2));
            }

            @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
            /* renamed from: j */
            public void h(int i, String str4) {
                Object valueOf;
                if (h.this.l(str, str4)) {
                    l.I(e.e, str, 1);
                    StringBuilder sb = new StringBuilder();
                    sb.append("start writeBundleFile : ");
                    sb.append(str);
                    sb.append(" script.length=");
                    if (str4 == null) {
                        valueOf = "null";
                    } else {
                        valueOf = Integer.valueOf(l.m(str4));
                    }
                    sb.append(valueOf);
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.Loader", sb.toString());
                    h.this.o(str, str4);
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.Loader", "end writeBundleFile : " + str);
                    e.e.remove(str);
                    h.this.t(str4, str, bVar, currentTimeMillis);
                } else {
                    f.b bVar2 = bVar;
                    if (bVar2 != null) {
                        bVar2.g(str, h.this.a(), (int) (System.currentTimeMillis() - currentTimeMillis), new Exception("file by api下载成功但是md5校验 " + str));
                    }
                }
                h.this.u(h.c.remove(str2));
            }

            @Override // com.xunmeng.pinduoduo.lego.dependency.a.a
            public void i(int i, String str4, Map map2, Map map3) {
                com.xunmeng.pinduoduo.lego.dependency.a.b.a(this, i, str4, map2, map3);
            }
        });
    }

    String d(String str) {
        return r.a("https://lego" + str).getPath();
    }

    public void u(CountDownLatch countDownLatch) {
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    private boolean v(CountDownLatch countDownLatch) {
        try {
            countDownLatch.await();
            return false;
        } catch (InterruptedException e) {
            ThrowableExtension.printStackTrace(e);
            return true;
        }
    }

    public void t(String str, String str2, f.b bVar, long j) {
        int currentTimeMillis = (int) (System.currentTimeMillis() - j);
        if (k(str2, str) && bVar != null) {
            bVar.f(str, str2, a(), currentTimeMillis);
        } else if (bVar != null) {
            bVar.g(str2, a(), currentTimeMillis, new RuntimeException("read from file, script empty"));
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.d.e
    public int a() {
        return 3;
    }
}
