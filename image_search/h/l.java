package com.xunmeng.pinduoduo.image_search.h;

import com.xunmeng.core.log.Logger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    private static String f = "PicBufferInfoEntityCacheUtils";
    private static final android.support.v4.util.m<String, com.xunmeng.pinduoduo.image_search.entity.f> g = new android.support.v4.util.m<>();

    public static void a(String str, com.xunmeng.pinduoduo.image_search.entity.f fVar) {
        g.put(str, fVar);
    }

    public static com.xunmeng.pinduoduo.image_search.entity.f b(String str) {
        com.xunmeng.pinduoduo.image_search.entity.f fVar = g.get(str);
        if (fVar == null) {
            Logger.logE(f, "\u0005\u00073Jk", "0");
        }
        return fVar;
    }

    public static void c(String str) {
        g.remove(str);
    }

    public static void d(String str) {
        if (!k.n()) {
            return;
        }
        android.support.v4.util.m<String, com.xunmeng.pinduoduo.image_search.entity.f> mVar = g;
        com.xunmeng.pinduoduo.image_search.entity.f fVar = mVar.get(str);
        mVar.clear();
        if (fVar != null) {
            mVar.put(str, fVar);
        }
    }

    public static void e() {
        if (!k.n()) {
            return;
        }
        g.clear();
    }
}
