package com.xunmeng.pinduoduo.wallet;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class s {
    public String b;

    /* renamed from: a  reason: collision with root package name */
    public boolean f25908a = true;
    public int c = 0;

    public void d(com.xunmeng.pinduoduo.wallet.a.c cVar) {
        boolean z;
        this.b = cVar.g;
        int i = 0;
        if (cVar.b > 0) {
            z = true;
        } else {
            z = false;
        }
        this.f25908a = z;
        if (cVar.f25290a != null) {
            i = com.xunmeng.pinduoduo.aop_defensor.l.u(cVar.f25290a);
        }
        this.c = i;
    }
}
