package com.xunmeng.pinduoduo.supplier.h;

import android.content.Context;
import android.database.Cursor;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.oaid.interfaces.IMarketPresentUtils;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.oaid.proxy.MarketPresentUtils;
import com.xunmeng.pinduoduo.oaid.proxy.ThreadPool;
import com.xunmeng.pinduoduo.supplier.c;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.supplier.b implements c {
    private volatile boolean c;
    private IMarketPresentUtils i = null;
    private Context j;

    private synchronized void k(Context context) {
        if (context != null) {
            if (!this.c) {
                Cursor a2 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.supplier.h.a_2"), r.a("content://com.vivo.vms.IdProvider/IdentifierId/OAID"), null, null, null, null, "com.xunmeng.pinduoduo.supplier.h.a_2");
                if (a2 != null) {
                    try {
                        if (a2.moveToNext()) {
                            this.e = a2.getString(a2.getColumnIndex("value"));
                            Logger.i("Identifier", "oaid is: %s", this.e);
                            g(this.e);
                            this.f = true;
                        }
                        a2.close();
                    } catch (Throwable th) {
                        if (a2 != null) {
                            try {
                                a2.close();
                            } catch (Throwable th2) {
                                ThrowableExtension.addSuppressed(th, th2);
                            }
                        }
                        throw th;
                    }
                }
                if (a2 != null) {
                    a2.close();
                }
                this.c = true;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a() {
        k(this.j);
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public void b(Context context) {
        this.j = context;
        IMarketPresentUtils instance = MarketPresentUtils.instance();
        this.i = instance;
        if (instance != null && instance.isEnable()) {
            k(context);
        }
        this.f = true;
    }

    @Override // com.xunmeng.pinduoduo.supplier.c
    public String d() {
        if (this.i == null) {
            Logger.i("Identifier", "common interface is null");
        } else if (!this.c && this.i.isEnable()) {
            ThreadPool.instance().computeTask("Identifier", new Runnable(this) { // from class: com.xunmeng.pinduoduo.supplier.h.b

                /* renamed from: a  reason: collision with root package name */
                private final a f22753a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22753a.a();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22753a = this;
                }
            });
        }
        return this.e;
    }
}
