package com.xunmeng.pinduoduo.popup.y.a;

import android.view.MotionEvent;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a implements com.xunmeng.pinduoduo.popup.highlayer.b.c {
    private com.xunmeng.pinduoduo.popup.template.highlayer.a f;
    private b g;
    private c h;

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b.c
    public void a(MotionEvent motionEvent) {
        c cVar = this.h;
        if (cVar != null) {
            cVar.a(motionEvent);
        }
        b bVar = this.g;
        if (bVar != null) {
            bVar.i(motionEvent);
        }
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b.c
    public void b(com.xunmeng.pinduoduo.popup.highlayer.b.a aVar) {
        if (this.h != null) {
            c();
        }
        c cVar = new c();
        this.h = cVar;
        cVar.b(aVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b.c
    public void c() {
        c cVar = this.h;
        if (cVar != null) {
            cVar.c();
        }
        this.h = null;
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b.c
    public void d(com.xunmeng.pinduoduo.popup.highlayer.b.b bVar) {
        if (this.g != null) {
            c();
        }
        b bVar2 = new b(this.f);
        this.g = bVar2;
        bVar2.g(bVar);
    }

    @Override // com.xunmeng.pinduoduo.popup.highlayer.b.c
    public void e() {
        b bVar = this.g;
        if (bVar != null) {
            bVar.h();
        }
        this.g = null;
    }

    public a(com.xunmeng.pinduoduo.popup.template.highlayer.a aVar) {
        this.f = aVar;
    }
}
