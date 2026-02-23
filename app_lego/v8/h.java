package com.xunmeng.pinduoduo.app_lego.v8;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class h {
    private boolean d = false;
    private boolean e = false;
    private com.xunmeng.pinduoduo.lego.view.e f;
    private com.xunmeng.pinduoduo.lego.v8.core.c g;

    private void h() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        if (!this.e && (cVar = this.g) != null) {
            if (cVar.cl(6) != null) {
                this.d = true;
            }
            this.e = true;
        }
    }

    public h(com.xunmeng.pinduoduo.lego.view.e eVar) {
        this.f = eVar;
    }

    public boolean b() {
        com.xunmeng.pinduoduo.lego.v8.core.c cVar;
        h();
        if (this.d && (cVar = this.g) != null) {
            cVar.cv(6);
        }
        return false;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void c(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        this.g = cVar;
    }
}
