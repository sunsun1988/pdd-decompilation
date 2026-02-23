package com.xunmeng.pinduoduo.effect.e_component.thread;

import com.xunmeng.effect_core_api.a.a;
import com.xunmeng.pinduoduo.effect.e_component.c.b.b;
import com.xunmeng.pinduoduo.effect.e_component.c.b.c;
import com.xunmeng.pinduoduo.effect.e_component.c.b.d;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public enum THREAD_TYPE {
    IO,
    UI,
    COMPUTE,
    DEFAULT;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.effect.e_component.thread.THREAD_TYPE$1  reason: invalid class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f14421a;

        static {
            int[] iArr = new int[THREAD_TYPE.values().length];
            f14421a = iArr;
            try {
                iArr[THREAD_TYPE.IO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14421a[THREAD_TYPE.UI.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14421a[THREAD_TYPE.COMPUTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public a getExecutor() {
        int i = AnonymousClass1.f14421a[ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return new b();
                }
                return new com.xunmeng.pinduoduo.effect.e_component.c.b.a();
            }
            return new d();
        }
        return new c();
    }

    public boolean isUIThread() {
        if (this == UI) {
            return true;
        }
        return false;
    }
}
