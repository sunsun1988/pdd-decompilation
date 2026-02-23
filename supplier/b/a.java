package com.xunmeng.pinduoduo.supplier.b;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.android.efix.d;
import com.d.a.a.a;
import com.huawei.hms.ads.identifier.a_2;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.oaid.proxy.AppBuildInfo;
import com.xunmeng.pinduoduo.oaid.proxy.DeprecatedAb;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.oaid.proxy.ThreadPool;
import com.xunmeng.pinduoduo.supplier.b.a;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.supplier.b implements com.xunmeng.pinduoduo.supplier.c {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f22736a;
    private final InterfaceC0895a j;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.b.a$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements ServiceConnection {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f22737a;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
            if (d.c(new Object[]{componentName, iBinder}, this, f22737a, false, 23404).f1422a) {
                return;
            }
            Logger.i("Identifier", "hms channel service connected");
            ThreadPool.instance().computeTask("hw_oaid", new Runnable(this, iBinder) { // from class: com.xunmeng.pinduoduo.supplier.b.c

                /* renamed from: a  reason: collision with root package name */
                private final a.AnonymousClass1 f22739a;
                private final IBinder b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22739a.c(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22739a = this;
                    this.b = iBinder;
                }
            });
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            if (d.c(new Object[]{componentName}, this, f22737a, false, 23414).f1422a) {
                return;
            }
            Logger.i("Identifier", "hms channel service disconnected");
        }

        AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(IBinder iBinder) {
            a.this.c(iBinder);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.supplier.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes6.dex */
    public interface InterfaceC0895a {
        void c();
    }

    private void k(Context context) {
        if (d.c(new Object[]{context}, this, f22736a, false, 23412).f1422a) {
            return;
        }
        Intent intent = new Intent("com.uodis.opendevice.OPENIDS_SERVICE");
        intent.setPackage("com.huawei.hwid");
        try {
            com.xunmeng.pinduoduo.sa.aop.c.c(context, intent, new AnonymousClass1(), 1, "com.xunmeng.pinduoduo.supplier.b.a_2#b");
        } catch (Throwable th) {
            Logger.e("Identifier", th);
        }
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public void b(final Context context) {
        if (d.c(new Object[]{context}, this, f22736a, false, 23407).f1422a) {
            return;
        }
        boolean isFlowControl = DeprecatedAb.instance().isFlowControl("ab_hw_oaid_new_method_5150", true);
        if (!AppBuildInfo.instance().isDEBUG() && !isFlowControl) {
            k(context);
        } else {
            ThreadPool.instance().computeTask("hw_oaid", new Runnable(this, context) { // from class: com.xunmeng.pinduoduo.supplier.b.b

                /* renamed from: a  reason: collision with root package name */
                private final a f22738a;
                private final Context b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22738a.i(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22738a = this;
                    this.b = context;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public void i(Context context) {
        if (d.c(new Object[]{context}, this, f22736a, false, 23416).f1422a) {
            return;
        }
        try {
            this.e = a_2.a(context).getId();
            Logger.i("Identifier", "oaid is: %s", this.e);
            if (this.j == null) {
                g(this.e);
            }
        } catch (Throwable th) {
            Logger.e("Identifier", th);
        }
        this.f = true;
        InterfaceC0895a interfaceC0895a = this.j;
        if (interfaceC0895a != null) {
            interfaceC0895a.c();
        }
    }

    public void c(IBinder iBinder) {
        if (d.c(new Object[]{iBinder}, this, f22736a, false, 23413).f1422a) {
            return;
        }
        try {
            this.e = a.AbstractBinderC0108a.c(iBinder).a();
            Logger.i("Identifier", "oaid is: %s", this.e);
            if (this.j == null) {
                g(this.e);
            }
        } catch (Throwable th) {
            Logger.e("Identifier", l.r(th));
        }
        this.f = true;
        InterfaceC0895a interfaceC0895a = this.j;
        if (interfaceC0895a != null) {
            interfaceC0895a.c();
        }
    }

    public a(InterfaceC0895a interfaceC0895a) {
        this.j = interfaceC0895a;
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public String d() {
        return this.e;
    }
}
