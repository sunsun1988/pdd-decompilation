package com.xunmeng.pinduoduo.arch.vita;

import android.app.Application;
import com.xunmeng.pinduoduo.arch.vita.client.VitaClient;
import com.xunmeng.pinduoduo.arch.vita.k;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public interface h {
    Map<String, String> a();

    com.xunmeng.pinduoduo.arch.vita.p.a b(String str, boolean z, String str2);

    k c(h hVar);

    boolean d();

    VitaClient.Env e();

    Application f();

    e g();

    b h();

    k.a i();

    com.xunmeng.pinduoduo.arch.vita.n.a j();

    com.xunmeng.pinduoduo.arch.vita.n.b k();

    j l();

    com.xunmeng.pinduoduo.arch.vita.o.a m();

    long n();

    String o();

    String p();

    String q();

    void r(k kVar);

    boolean s();

    boolean t();

    boolean u();

    boolean v();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.arch.vita.h$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {

        /* renamed from: a  reason: collision with root package name */
        static final /* synthetic */ int[] f8502a;

        static {
            int[] iArr = new int[VitaClient.Env.values().length];
            f8502a = iArr;
            try {
                iArr[VitaClient.Env.HTJ_PROD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f8502a[VitaClient.Env.HTJ_TEST.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }
}
