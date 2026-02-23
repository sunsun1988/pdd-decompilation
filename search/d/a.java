package com.xunmeng.pinduoduo.search.d;

import java.util.Observable;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends Observable {
    private boolean d;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.d.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    private static class C0822a {

        /* renamed from: a  reason: collision with root package name */
        public static final a f20112a = new a();
    }

    public void c(boolean z) {
        this.d = z;
        setChanged();
        notifyObservers(Boolean.valueOf(z));
    }

    private a() {
        this.d = true;
    }

    public static a a() {
        return C0822a.f20112a;
    }

    public boolean b() {
        return this.d;
    }
}
