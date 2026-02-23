package com.xunmeng.pinduoduo.operation;

import android.content.Context;
import com.xunmeng.pinduoduo.operation.b;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b {

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.operation.b$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.aa.b {
        private final com.xunmeng.pinduoduo.arch.config.b k = c.b;

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void d() {
            if (com.xunmeng.pinduoduo.shake.a.b.a() && com.xunmeng.pinduoduo.aa.a.a().d()) {
                com.xunmeng.pinduoduo.shake.a.b().c();
            }
            if (!com.xunmeng.pinduoduo.shake.a.b.a()) {
                com.xunmeng.pinduoduo.shake.a.b().d();
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i() {
            com.xunmeng.pinduoduo.shake.a.b().d();
            com.xunmeng.pinduoduo.apollo.a.l().B(this.k);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void j() {
            if (com.xunmeng.pinduoduo.shake.a.b.a()) {
                com.xunmeng.pinduoduo.shake.a.b().c();
            }
            com.xunmeng.pinduoduo.apollo.a.l().A(this.k);
        }

        @Override // com.xunmeng.pinduoduo.aa.b
        public void m_() {
            super.m_();
            com.xunmeng.pinduoduo.operation.a.b.b().post("OperationInitiator#onApplicationForeground", new Runnable(this) { // from class: com.xunmeng.pinduoduo.operation.d

                /* renamed from: a  reason: collision with root package name */
                private final b.AnonymousClass1 f18622a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f18622a.j();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18622a = this;
                }
            });
        }

        @Override // com.xunmeng.pinduoduo.aa.b
        public void n_() {
            super.n_();
            com.xunmeng.pinduoduo.operation.a.b.b().post("OperationInitiator#onApplicationBackground", new Runnable(this) { // from class: com.xunmeng.pinduoduo.operation.e

                /* renamed from: a  reason: collision with root package name */
                private final b.AnonymousClass1 f18623a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f18623a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18623a = this;
                }
            });
        }
    }

    public static void b(Context context) {
        com.xunmeng.pinduoduo.aa.a.a().f(new AnonymousClass1());
    }

    public static void a(Context context) {
        b(context);
    }
}
