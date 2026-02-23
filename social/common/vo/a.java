package com.xunmeng.pinduoduo.social.common.vo;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a<T> {

    /* renamed from: a  reason: collision with root package name */
    public boolean f22250a;
    private final T c;

    public final T b() {
        if (this.f22250a) {
            return null;
        }
        this.f22250a = true;
        return this.c;
    }

    public String toString() {
        return "Event{hasBeenHandled=" + this.f22250a + ", content=" + this.c + '}';
    }

    public a(T t) {
        this.c = t;
    }
}
