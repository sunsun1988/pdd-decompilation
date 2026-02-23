package com.xunmeng.pinduoduo.personal_center.entity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class k {

    /* renamed from: a  reason: collision with root package name */
    public MonthCardInfo f19191a;
    public IntroInfo b;
    public boolean c;
    private boolean f;

    public void d() {
        this.f19191a = null;
        this.b = null;
        this.f = false;
    }

    public void e(boolean z) {
        if (!this.f) {
            this.c = true;
        } else {
            this.c = z;
        }
        this.f = true;
    }
}
