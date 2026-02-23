package com.xunmeng.pinduoduo.arch.quickcall.a;

import com.xunmeng.pinduoduo.net_base.hera.model.d;
import okhttp3.af;
import okhttp3.f;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class b {
    public static d a(f fVar) {
        if (fVar != null && fVar.request() != null) {
            return (d) fVar.request().r(d.class);
        }
        return null;
    }

    public static d b(af afVar) {
        if (afVar != null) {
            return (d) afVar.r(d.class);
        }
        return null;
    }

    public static d.a c(f fVar) {
        d dVar;
        if (fVar != null && fVar.request() != null && (dVar = (d) fVar.request().r(d.class)) != null) {
            return dVar.bt();
        }
        return null;
    }
}
