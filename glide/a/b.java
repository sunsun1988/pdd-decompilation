package com.xunmeng.pinduoduo.glide.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.config.model.GlideOptimizeParams;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b {
    private static b e;
    private static final List<String> f = new ArrayList();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        static b f15530a = new b();
    }

    public byte[] b(com.bumptech.glide.load.b.b bVar, long j) {
        byte[] bArr = null;
        if (bVar == null) {
            return null;
        }
        String str = bVar.A;
        long j2 = bVar.e;
        if (bVar.y) {
            Logger.logI("Image.ComponentParse", "originUrl empty, loadId:" + j2, "0");
            return null;
        } else if (bVar.k) {
            Logger.logI("Image.ComponentParse", "ignore, loadId:" + j2, "0");
            return null;
        } else {
            try {
                com.xunmeng.pinduoduo.glide.a.a c = c(j2, URI.create(str).getPath(), str);
                if (c != null && c.a() != null && c.a().length != 0) {
                    bVar.ab = "component";
                    bArr = c.a();
                }
            } catch (Exception e2) {
                Logger.e("Image.ComponentParse", e2);
            }
            long c2 = com.bumptech.glide.i.e.c(j);
            bVar.ax = c2;
            if (c2 > 50) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00073wW\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j2), Long.valueOf(c2));
            }
            return bArr;
        }
    }

    public static b a() {
        if (e == null) {
            e = a.f15530a;
        }
        return e;
    }

    public boolean d(com.xunmeng.pinduoduo.glide.a.a aVar) {
        if (aVar != null && aVar.a() != null && aVar.a().length != 0) {
            return false;
        }
        return true;
    }

    private b() {
        g();
    }

    private void g() {
        try {
            String[] split = GlideOptimizeParams.getInstance().getComponentResourceType().split(",");
            f.clear();
            for (String str : split) {
                if (!TextUtils.isEmpty(str)) {
                    f.add(str.toLowerCase());
                }
            }
        } catch (Exception e2) {
            Logger.e("Image.ComponentParse", "updateConfig occur e:", e2);
        }
    }

    private boolean h(String str) {
        String lowerCase;
        int o;
        if (TextUtils.isEmpty(str) || (o = l.o((lowerCase = str.toLowerCase()), ".")) == -1) {
            return false;
        }
        return f.contains(i.a(lowerCase, o + 1));
    }

    public com.xunmeng.pinduoduo.glide.a.a c(long j, String str, String str2) {
        if (h(str)) {
            String str3 = com.xunmeng.basiccomponent.cdn.j.f.c(str2) + str;
            if (com.xunmeng.pinduoduo.glide.e.a.j(str3)) {
                Logger.logI("Image.ComponentParse", "loadId:" + j + ", --->getResourceByteArray yes--->, domainAndPath:" + str3, "0");
                com.xunmeng.pinduoduo.glide.a.a k = com.xunmeng.pinduoduo.glide.e.a.k(str3);
                if (d(k)) {
                    Logger.logW("Image.ComponentParse", "loadId:" + j + ", component getResourceByteArray return null, domainAndPath:" + str3, "0");
                    return k;
                }
                return k;
            }
        }
        return null;
    }
}
