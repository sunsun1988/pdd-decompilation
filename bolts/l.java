package com.xunmeng.pinduoduo.bolts;

import com.xunmeng.pinduoduo.bolts.h;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class l {
    private h<?> b;

    public void a() {
        this.b = null;
    }

    protected void finalize() throws Throwable {
        h.a aVar;
        try {
            h<?> hVar = this.b;
            if (hVar != null && (aVar = h.c) != null) {
                aVar.a(hVar, new UnobservedTaskException(hVar.i()));
            }
        } finally {
            super.finalize();
        }
    }

    public l(h<?> hVar) {
        this.b = hVar;
    }
}
