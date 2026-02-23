package com.xunmeng.pinduoduo.app_bubble;

import com.xunmeng.pinduoduo.base.lifecycle.VisibleType;
import java.util.Observable;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public abstract class a implements n {

    /* renamed from: a  reason: collision with root package name */
    public o f7050a;

    @Override // com.xunmeng.pinduoduo.base.lifecycle.a
    public void S(boolean z, VisibleType visibleType) {
        o oVar = this.f7050a;
        if (oVar != null) {
            oVar.m(z, visibleType);
        }
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        o oVar = this.f7050a;
        if (oVar != null) {
            oVar.l();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_bubble.n
    public void b(o oVar) {
        this.f7050a = oVar;
    }
}
