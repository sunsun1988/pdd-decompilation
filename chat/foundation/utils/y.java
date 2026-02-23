package com.xunmeng.pinduoduo.chat.foundation.utils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    public int f11387a = 0;
    private a c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void a(int i);

        void b(int i);

        void c(int i);
    }

    public void b(int i) {
        if (i == 1) {
            this.c.b(this.f11387a);
        } else if (i == 2) {
            this.c.a(this.f11387a);
        } else if (i == 3) {
            this.c.c(this.f11387a);
        }
        this.f11387a = i;
    }

    public y(a aVar) {
        this.c = aVar;
    }
}
