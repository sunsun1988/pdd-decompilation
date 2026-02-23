package com.xunmeng.pinduoduo.force_permission;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class l {
    private static boolean l;
    private final Activity i;
    private final b j;
    private final k k;
    private com.xunmeng.pinduoduo.force_permission.a.a m;
    private com.xunmeng.pinduoduo.force_permission.a.c n;
    private com.xunmeng.pinduoduo.force_permission.a.b o;

    private boolean p() {
        com.xunmeng.pinduoduo.force_permission.a.a aVar = this.m;
        if (aVar != null && aVar.isShowing()) {
            return true;
        }
        return false;
    }

    private void q() {
        com.xunmeng.pinduoduo.force_permission.a.a aVar = this.m;
        if (aVar != null && aVar.isShowing()) {
            try {
                this.m.dismiss();
            } catch (Exception e) {
                Logger.i("Pdd.ForcePermissionHelper", e);
            }
        }
    }

    private boolean r() {
        com.xunmeng.pinduoduo.force_permission.a.c cVar = this.n;
        if (cVar != null && cVar.isShowing()) {
            return true;
        }
        return false;
    }

    private void s() {
        com.xunmeng.pinduoduo.force_permission.a.c cVar = this.n;
        if (cVar != null && cVar.isShowing()) {
            try {
                this.n.dismiss();
            } catch (Exception e) {
                Logger.i("Pdd.ForcePermissionHelper", e);
            }
        }
    }

    private void t(final int i, final boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073vm", "0");
        s();
        com.xunmeng.pinduoduo.force_permission.a.c cVar = new com.xunmeng.pinduoduo.force_permission.a.c(this.i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.force_permission.a.c_1");
        this.n = cVar;
        cVar.a(new View.OnClickListener(this, i, z) { // from class: com.xunmeng.pinduoduo.force_permission.o

            /* renamed from: a  reason: collision with root package name */
            private final l f15284a;
            private final int b;
            private final boolean c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15284a.f(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15284a = this;
                this.b = i;
                this.c = z;
            }
        });
        this.n.b(new View.OnClickListener(this, i, z) { // from class: com.xunmeng.pinduoduo.force_permission.p

            /* renamed from: a  reason: collision with root package name */
            private final l f15285a;
            private final int b;
            private final boolean c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15285a.e(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15285a = this;
                this.b = i;
                this.c = z;
            }
        });
        try {
            this.n.show();
            b bVar = this.j;
            if (bVar != null) {
                bVar.e();
            }
        } catch (Exception e) {
            Logger.i("Pdd.ForcePermissionHelper", e);
            ToastUtil.showToast(this.i, ImString.get(R.string.splash_show_privacy_policy_dialog_exception));
            this.i.finish();
        }
    }

    private boolean u() {
        com.xunmeng.pinduoduo.force_permission.a.b bVar = this.o;
        if (bVar != null && bVar.isShowing()) {
            return true;
        }
        return false;
    }

    private void v() {
        com.xunmeng.pinduoduo.force_permission.a.b bVar = this.o;
        if (bVar != null && bVar.isShowing()) {
            try {
                this.o.dismiss();
            } catch (Exception e) {
                Logger.i("Pdd.ForcePermissionHelper", e);
            }
        }
    }

    private void w(final int i, final boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073vD", "0");
        v();
        com.xunmeng.pinduoduo.force_permission.a.b bVar = new com.xunmeng.pinduoduo.force_permission.a.b(this.i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.force_permission.a.b_1");
        this.o = bVar;
        bVar.a(new View.OnClickListener(this, i, z) { // from class: com.xunmeng.pinduoduo.force_permission.q

            /* renamed from: a  reason: collision with root package name */
            private final l f15286a;
            private final int b;
            private final boolean c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15286a.d(this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15286a = this;
                this.b = i;
                this.c = z;
            }
        });
        this.o.b(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.force_permission.r

            /* renamed from: a  reason: collision with root package name */
            private final l f15287a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15287a.c(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15287a = this;
            }
        });
        try {
            this.o.show();
            b bVar2 = this.j;
            if (bVar2 != null) {
                bVar2.h();
            }
        } catch (Exception e) {
            PLog.i("Pdd.ForcePermissionHelper", e);
            ToastUtil.showToast(this.i, ImString.get(R.string.splash_show_privacy_policy_dialog_exception));
            this.i.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void b(boolean z, final int i, final boolean z2) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073v0", "0");
        q();
        c.q();
        com.xunmeng.pinduoduo.force_permission.a.a aVar = new com.xunmeng.pinduoduo.force_permission.a.a(this.i, z, i);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.force_permission.a.a_1");
        this.m = aVar;
        aVar.a(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.force_permission.m

            /* renamed from: a  reason: collision with root package name */
            private final l f15282a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15282a.h(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15282a = this;
                this.b = i;
            }
        });
        if (z) {
            this.m.b(new View.OnClickListener(this, i, z2) { // from class: com.xunmeng.pinduoduo.force_permission.n

                /* renamed from: a  reason: collision with root package name */
                private final l f15283a;
                private final int b;
                private final boolean c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f15283a.g(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15283a = this;
                    this.b = i;
                    this.c = z2;
                }
            });
        }
        try {
            this.m.show();
            b bVar = this.j;
            if (bVar != null) {
                bVar.b(i);
            }
        } catch (Exception e) {
            Logger.i("Pdd.ForcePermissionHelper", e);
            ToastUtil.showToast(this.i, ImString.get(R.string.splash_show_privacy_policy_dialog_exception));
            this.i.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073vS", "0");
        v();
        b bVar = this.j;
        if (bVar != null) {
            bVar.j();
        }
        this.i.finish();
        l = true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(int i, boolean z, View view) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073w8", "0");
        b bVar = this.j;
        if (bVar != null) {
            bVar.i();
        }
        b(true, i, z);
        v();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(int i, boolean z, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073w9", "0");
        b bVar = this.j;
        if (bVar != null) {
            bVar.g();
        }
        w(i, z);
        s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(int i, boolean z, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073wa", "0");
        b bVar = this.j;
        if (bVar != null) {
            bVar.f();
        }
        b(true, i, z);
        s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(int i, boolean z, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073wp", "0");
        b bVar = this.j;
        if (bVar != null) {
            bVar.d(i);
        }
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073wq", "0");
            ForwardProps forwardProps = new ForwardProps("/mobilenpersonal_preview_mode.html?_pdd_fs=1");
            forwardProps.setType("web");
            forwardProps.setProps("{  \"url\": \"/mobilenpersonal_preview_mode.html?_pdd_fs=1\",  \"activity_style_\": 3}");
            Bundle bundle = new Bundle();
            bundle.putBoolean("from_privacy_policy", true);
            bundle.putInt("p_direct_return", 2);
            bundle.putBoolean("not_support_slide", true);
            com.xunmeng.pinduoduo.router.e.b(this.i, forwardProps, null, bundle);
            this.i.finish();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073wI", "0");
        t(i, z);
        q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(int i, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073wJ", "0");
        c.m();
        c.l();
        q();
        c.p();
        b bVar = this.j;
        if (bVar != null) {
            bVar.c(i);
        }
        this.k.j();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Activity activity, b bVar, k kVar) {
        this.i = activity;
        this.j = bVar;
        this.k = kVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a() {
        if (!p() && !r() && !u()) {
            return false;
        }
        return true;
    }
}
