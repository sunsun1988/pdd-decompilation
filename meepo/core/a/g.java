package com.xunmeng.pinduoduo.meepo.core.a;

import com.xunmeng.pinduoduo.meepo.annotation.ThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.k;
import com.xunmeng.pinduoduo.meepo.core.f.c;
import java.lang.reflect.Method;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g implements Comparable<g> {
    private static com.xunmeng.pinduoduo.meepo.core.f.e f = new com.xunmeng.pinduoduo.meepo.core.f.e();
    private static com.xunmeng.pinduoduo.meepo.core.f.d g = new com.xunmeng.pinduoduo.meepo.core.f.d();
    private static com.xunmeng.pinduoduo.meepo.core.f.a h = new com.xunmeng.pinduoduo.meepo.core.f.a();

    /* renamed from: a  reason: collision with root package name */
    k f18122a;
    Method b;
    com.xunmeng.pinduoduo.meepo.core.base.e c;

    @Override // java.lang.Comparable
    /* renamed from: e */
    public int compareTo(g gVar) {
        if (gVar == null) {
            return -1;
        }
        if (this == gVar) {
            return 0;
        }
        com.xunmeng.pinduoduo.meepo.core.base.e eVar = this.c;
        if (eVar == null) {
            return 1;
        }
        if (gVar.c == null) {
            return -1;
        }
        if (eVar.b() == gVar.c.b()) {
            k kVar = this.f18122a;
            k kVar2 = gVar.f18122a;
            if (kVar == kVar2) {
                return 0;
            }
            if (kVar == null) {
                return 1;
            }
            if (kVar2 == null) {
                return -1;
            }
            return gVar.f18122a.getClass().getSimpleName().compareTo(kVar.getClass().getSimpleName());
        }
        return gVar.c.b() - this.c.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.meepo.core.a.g$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f18123a;

        static {
            int[] iArr = new int[ThreadMode.values().length];
            f18123a = iArr;
            try {
                iArr[ThreadMode.MAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18123a[ThreadMode.SYNC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18123a[ThreadMode.BACKGROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private com.xunmeng.pinduoduo.meepo.core.f.c i(ThreadMode threadMode) {
        if (threadMode == null) {
            return f;
        }
        int i = AnonymousClass1.f18123a[threadMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return f;
                }
                return h;
            }
            return f;
        }
        return g;
    }

    public Object d(Object[] objArr, c.a aVar) {
        return i(this.c.c()).a(this.f18122a, this.b, objArr, aVar);
    }

    public g(k kVar, Method method, com.xunmeng.pinduoduo.meepo.core.base.e eVar) {
        this.f18122a = kVar;
        this.b = method;
        this.c = eVar;
    }
}
