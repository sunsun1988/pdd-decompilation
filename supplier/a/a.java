package com.xunmeng.pinduoduo.supplier.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import com.a.a.a.a;
import com.a.a.a.b;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.oaid.proxy.ThreadPool;
import com.xunmeng.pinduoduo.sensitive_api.m;
import com.xunmeng.pinduoduo.supplier.a.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22728a;
    protected String b;
    protected boolean c;
    private final InterfaceC0894a h;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.a.a$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22730a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            if (com.android.efix.d.c(new Object[]{componentName, iBinder}, this, f22730a, false, 23401).f1422a) {
                return;
            }
            Logger.i("Pdd.HonorSupplier", "onServiceConnected");
            ThreadPool.instance().computeTask("honor_oaid", new Runnable(this, iBinder) { // from class: com.xunmeng.pinduoduo.supplier.a.c

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f22732a;
                private final IBinder b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22732a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22732a = this;
                    this.b = iBinder;
                }
            });
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (com.android.efix.d.c(new Object[]{componentName}, this, f22730a, false, 23405).f1422a) {
                return;
            }
            Logger.i("Pdd.HonorSupplier", "onServiceDisconnected");
        }

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(IBinder iBinder) {
            a.this.e(iBinder);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.a.a$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 extends a.AbstractBinderC0062a {
        public static com.android.efix.a f;

        @Override // com.a.a.a.a
        public void b(int i, final Bundle bundle) throws RemoteException {
            if (com.android.efix.d.c(new Object[]{new Integer(i), bundle}, this, f, false, 23399).f1422a) {
                return;
            }
            ThreadPool.instance().computeTask("honor_oaid", new Runnable(this, bundle) { // from class: com.xunmeng.pinduoduo.supplier.a.d

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass2 f22733a;
                private final Bundle b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22733a.h(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22733a = this;
                    this.b = bundle;
                }
            });
        }

        AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(Bundle bundle) {
            a.this.f(bundle);
        }

        @Override // com.a.a.a.a
        public void a(int i, long j, boolean z, float f2, double d, String str) throws RemoteException {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0894a {
        void a();
    }

    public void d(final Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f22728a, false, 23406).f1422a) {
            return;
        }
        ThreadPool.instance().computeTask("honor_oaid", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.supplier.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f22731a;
            private final Context b;

            @Override // java.lang.Runnable
            public void run() {
                this.f22731a.g(this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22731a = this;
                this.b = context;
            }
        });
    }

    public void e(IBinder iBinder) {
        if (com.android.efix.d.c(new Object[]{iBinder}, this, f22728a, false, 23410).f1422a) {
            return;
        }
        try {
            com.a.a.a.b e = b.a.e(iBinder);
            if (e != null) {
                e.b(new AnonymousClass2());
            }
        } catch (Throwable th) {
            Logger.e("Pdd.HonorSupplier", "getOAID err:" + th);
        }
    }

    public void f(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f22728a, false, 23417).f1422a) {
            return;
        }
        Logger.i("Pdd.HonorSupplier", "getOAID.handleResult " + bundle);
        if (bundle != null) {
            this.b = bundle.getString("oa_id_flag");
            this.c = true;
            this.h.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: i */
    public void g(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f22728a, false, 23408).f1422a) {
            return;
        }
        try {
            if (Build.VERSION.SDK_INT >= 17) {
                this.b = m.b.a(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.supplier.a.a_2"), "oaid", "com.xunmeng.pinduoduo.supplier.a.a_2");
            }
            if (!TextUtils.isEmpty(this.b)) {
                Logger.i("Pdd.HonorSupplier", "Global getString:" + this.b);
                this.c = true;
                this.h.a();
                return;
            }
        } catch (Throwable th) {
            Logger.e("Pdd.HonorSupplier", "init error=" + th);
        }
        if (!j(context)) {
            this.c = true;
            this.h.a();
            return;
        }
        try {
            Logger.i("Pdd.HonorSupplier", "bindService start");
            Intent intent = new Intent();
            intent.setAction("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            com.xunmeng.pinduoduo.sa.aop.c.c(context, intent, new AnonymousClass1(), 1, "com.xunmeng.pinduoduo.supplier.a.a_2#b");
        } catch (Throwable th2) {
            Logger.e("Pdd.HonorSupplier", "bindService err:" + th2);
        }
    }

    private boolean j(Context context) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{context}, this, f22728a, false, 23418);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            com.xunmeng.pinduoduo.aop_defensor.d.a(packageManager, "com.hihonor.id", 0);
            Intent intent = new Intent("com.hihonor.id.HnOaIdService");
            intent.setPackage("com.hihonor.id");
            return !packageManager.queryIntentServices(intent, 0).isEmpty();
        } catch (Throwable unused) {
            return false;
        }
    }

    public a(InterfaceC0894a interfaceC0894a) {
        this.h = interfaceC0894a;
    }
}
