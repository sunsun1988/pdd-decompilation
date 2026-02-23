package com.xunmeng.pinduoduo.address.lbs.a;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PmmCheckPermission;
import com.xunmeng.pinduoduo.permission.PmmRequestPermission;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.service_hook.SystemServiceHooker;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b {
    private static final String[] S = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};

    /* renamed from: a  reason: collision with root package name */
    protected a f6085a;
    protected boolean c;
    protected String d;
    protected String e;
    protected String f;
    protected String g;
    protected String h;
    protected String i;
    protected String j;
    protected String k;
    protected boolean l;
    protected boolean b = true;
    protected int m = 1;
    protected int n = 1;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void e(boolean z, boolean z2, boolean z3, int i);

        void f();

        void g();

        void h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public /* synthetic */ void P(boolean z) {
        H(z, true, false, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Y */
    public /* synthetic */ void O(boolean z) {
        H(z, true, false, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public /* synthetic */ void M(boolean z, Activity activity, boolean z2) {
        if (!z2 && (!this.l || !z)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tn", "0");
            Activity G = G(activity);
            if (!x.a(G)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071TQ", "0");
                I();
                return;
            } else if (!android.support.v4.app.a.k(G, "android.permission.ACCESS_FINE_LOCATION")) {
                PermissionManager.trackPermissionResult(G, "android.permission.ACCESS_FINE_LOCATION", -2);
                int i = this.m;
                if (i == 2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071TS", "0");
                    I();
                    return;
                } else if (i == 1) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071TT", "0");
                    I();
                    return;
                } else if (i == 3) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071Uv", "0");
                    I();
                    return;
                } else {
                    H(false, false, false, 1);
                    return;
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071V1", "0");
                if (!com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, this.j)) {
                    String str = this.j;
                    if (str == null) {
                        str = ImString.get(R.string.permission_location_toast);
                    }
                    ToastUtil.showToast(G, str);
                }
                PermissionManager.trackPermissionResult(G, "android.permission.ACCESS_FINE_LOCATION", -1);
                if (this.c) {
                    J();
                    return;
                } else {
                    H(false, false, false, 1);
                    return;
                }
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Tm", "0");
        PermissionManager.trackPermissionResult(G(activity), "android.permission.ACCESS_FINE_LOCATION", 0);
        E(activity, true);
    }

    public void F(int i) {
        boolean needRequestPermissionPmm;
        if (i == com.xunmeng.pinduoduo.address.lbs.a.a.f6083a) {
            Activity g = com.xunmeng.pinduoduo.util.a.f().g();
            if (!x.a(g)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071RG", "0");
                this.f6085a.e(false, false, true, 6);
            } else if (!com.xunmeng.pinduoduo.address.lbs.d.b(g)) {
                this.f6085a.h();
            } else {
                H(true, true, false, 0);
            }
        } else if (i == com.xunmeng.pinduoduo.address.lbs.a.a.b) {
            Activity g2 = com.xunmeng.pinduoduo.util.a.f().g();
            if (com.xunmeng.pinduoduo.address.lbs.h.P()) {
                needRequestPermissionPmm = !com.xunmeng.pinduoduo.address.lbs.e.c(this.k, 3);
            } else {
                needRequestPermissionPmm = PmmCheckPermission.needRequestPermissionPmm(g2, "com.xunmeng.pinduoduo.address.lbs.a.b_1", "c", "android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION");
            }
            if (!x.a(g2)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071RG", "0");
                H(false, false, true, 6);
            } else if (needRequestPermissionPmm) {
                I();
            } else {
                U(g2, true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void H(boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        a aVar = this.f6085a;
        if (aVar != null) {
            if (!z2 && !p.d()) {
                z4 = false;
            } else {
                z4 = true;
            }
            aVar.e(z, z4, z3, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void I() {
        if (this.f6085a != null) {
            if (p.d()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071SL", "0");
                this.f6085a.e(true, true, false, 0);
                return;
            }
            this.f6085a.f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void J() {
        if (this.f6085a != null) {
            if (p.d()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071SL", "0");
                this.f6085a.e(true, true, false, 0);
                return;
            }
            this.f6085a.g();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void K() {
        if (this.f6085a != null) {
            if (p.d()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071SL", "0");
                this.f6085a.e(true, true, false, 0);
                return;
            }
            this.f6085a.h();
        }
    }

    private void T(final Activity activity) {
        final boolean z;
        if (p.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Nn", "0");
            j jVar = new j(this.c, this.m, this.n, this.f6085a);
            if (com.xunmeng.pinduoduo.address.lbs.h.V()) {
                jVar.p(this.b);
            }
            jVar.S(activity, this.k);
            return;
        }
        int i = 0;
        int a2 = com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a(this.k).b("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"));
        String[] strArr = {"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"};
        if (a2 == f.a.d && !com.xunmeng.pinduoduo.address.lbs.e.c(this.k, 1)) {
            z = true;
        } else {
            z = false;
        }
        Logger.logI("Pdd.Location.PermissionGranter", "requestPermissionV2.justHaveCoarsePermission = " + z + ",askFineLocation = " + this.l, "0");
        if (this.l && z && this.b) {
            a2 = f.a.c;
            strArr = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        }
        if (a2 == f.a.c) {
            Logger.logI("Pdd.Location.PermissionGranter", "requestPermissionV2.no location permission scene=" + this.k, "0");
            if (!this.b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071OM", "0");
                H(false, false, false, 4);
                return;
            }
            com.xunmeng.pinduoduo.permission.scene_manager.c cVar = new com.xunmeng.pinduoduo.permission.scene_manager.c(this, z, activity) { // from class: com.xunmeng.pinduoduo.address.lbs.a.c
                private final b c;
                private final boolean d;
                private final Activity e;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z2) {
                    this.c.M(this.d, this.e, z2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                    this.d = z;
                    this.e = activity;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z2, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z2, eVar);
                }
            };
            int i2 = this.m;
            if (i2 == 2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071ON", "0");
                i = j.a.b;
            } else if (i2 == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071OO", "0");
                i = j.a.c;
            } else if (i2 == 3) {
                i = j.a.f19061a;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071OP", "0");
                if (com.xunmeng.pinduoduo.address.lbs.h.X()) {
                    I();
                }
            }
            if (this.l && z) {
                i = j.a.f19061a;
            }
            com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().scene(this.k).permissions(strArr).refuseMode(i).settingContent(this.d).settingConfirm(this.f).settingCancel(this.h).callback(cVar));
        } else if (a2 == f.a.d) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071P1", "0");
            E(activity, false);
        } else if (a2 == f.a.b || a2 == f.a.f19056a) {
            Logger.logI("Pdd.Location.PermissionGranter", "requestPermissionV2. error= " + a2, "0");
            I();
        }
    }

    private void U(final Activity activity, final boolean z) {
        String str;
        String str2;
        String str3;
        if (!x.a(activity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qb", "0");
            H(z, false, true, 6);
        } else if (!com.xunmeng.pinduoduo.address.lbs.d.b(activity)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Px", "0");
            int i = this.n;
            if (i == 2) {
                try {
                    com.xunmeng.pinduoduo.sa.aop.b.a(activity, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), "com.xunmeng.pinduoduo.address.lbs.a.b_1#b");
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071PD", "0");
                    com.xunmeng.pinduoduo.address.lbs.a.a.f().g(this, com.xunmeng.pinduoduo.address.lbs.a.a.f6083a, this.k);
                } catch (Exception e) {
                    Logger.i("Pdd.Location.PermissionGranter", e);
                    K();
                }
            } else if (i == 1) {
                if (TextUtils.isEmpty(this.e)) {
                    str = ImString.getString((int) R.string.app_location_go_gps_permission);
                } else {
                    str = this.e;
                }
                if (TextUtils.isEmpty(this.g)) {
                    str2 = ImString.getString((int) R.string.app_location_go_gps_permission_btn_yes);
                } else {
                    str2 = this.g;
                }
                if (TextUtils.isEmpty(this.i)) {
                    str3 = ImString.getString((int) R.string.app_location_go_gps_permission_btn_no);
                } else {
                    str3 = this.i;
                }
                AlertDialogHelper.build(activity).title(str).cancel(str3).confirm(str2).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.address.lbs.a.b.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        b.this.K();
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071O1", "0");
                    }
                }).onConfirm(new View.OnClickListener(this, activity) { // from class: com.xunmeng.pinduoduo.address.lbs.a.g

                    /* renamed from: a  reason: collision with root package name */
                    private final b f6093a;
                    private final Activity b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f6093a.L(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6093a = this;
                        this.b = activity;
                    }
                }).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.address.lbs.a.h

                    /* renamed from: a  reason: collision with root package name */
                    private final b f6094a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f6094a.N(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6094a = this;
                    }
                }).cancelable(false).canceledOnTouchOutside(false).show();
            } else if (i == 3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qd", "0");
                K();
            } else {
                H(z, false, false, 1);
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qe", "0");
            if (Looper.myLooper() != Looper.getMainLooper()) {
                ThreadPool.getInstance().newMainHandler(ThreadBiz.HX).post("PermissionGranter#requestLocationService#serviceEnable#aty", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.address.lbs.a.i

                    /* renamed from: a  reason: collision with root package name */
                    private final b f6095a;
                    private final boolean b;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f6095a.P(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6095a = this;
                        this.b = z;
                    }
                });
            } else {
                H(z, true, false, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: W */
    public /* synthetic */ void N(View view) {
        K();
        Logger.logE(com.pushsdk.a.d, "\u0005\u00071O1", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: X */
    public /* synthetic */ void L(Activity activity, View view) {
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(G(activity), new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), "com.xunmeng.pinduoduo.address.lbs.a.b_1#a");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071SN", "0");
            com.xunmeng.pinduoduo.address.lbs.a.a.f().g(this, com.xunmeng.pinduoduo.address.lbs.a.a.f6083a, this.k);
        } catch (Exception e) {
            K();
            Logger.i("Pdd.Location.PermissionGranter", e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public /* synthetic */ void Q(View view) {
        K();
        Logger.logE(com.pushsdk.a.d, "\u0005\u00071O1", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public /* synthetic */ void R(Activity activity, View view) {
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(G(activity), new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), "com.xunmeng.pinduoduo.address.lbs.a.b_1#b");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071SN", "0");
            com.xunmeng.pinduoduo.address.lbs.a.a.f().g(this, com.xunmeng.pinduoduo.address.lbs.a.a.f6083a, this.k);
        } catch (Exception e) {
            K();
            Logger.i("Pdd.Location.PermissionGranter", e);
        }
    }

    public b B(boolean z) {
        boolean z2;
        if (com.xunmeng.pinduoduo.address.lbs.h.W() && z && Build.VERSION.SDK_INT > 30) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        return this;
    }

    public void C() {
        final Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        Context context = NewBaseApplication.getContext();
        if (this.b && com.xunmeng.pinduoduo.apollo.a.l().s("ab_check_location_close_hook_5420", true)) {
            SystemServiceHooker.setHookEnable(false);
        }
        if (com.xunmeng.pinduoduo.address.lbs.h.P()) {
            if (!com.xunmeng.pinduoduo.address.lbs.e.b(this.k)) {
                this.k = "common_h5";
            }
            T(g);
        } else if (p.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Nn", "0");
            new j(this.c, this.m, this.n, this.f6085a).S(g, this.k);
        } else if (PmmCheckPermission.needRequestPermissionPmm(context, "com.xunmeng.pinduoduo.address.lbs.a.b_1", "a", S)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071O2", "0");
            if (!this.b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071O3", "0");
                H(false, false, false, 4);
                return;
            }
            PermissionManager.CallBack callBack = new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.address.lbs.a.b.1
                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onFailedCallBack() {
                    String str;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071OU", "0");
                    Activity activity = g;
                    if (activity == null) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071OV", "0");
                        b.this.I();
                        return;
                    }
                    Activity G = b.this.G(activity);
                    if (!x.a(G)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071OW", "0");
                        b.this.I();
                    } else if (!android.support.v4.app.a.k(G, "android.permission.ACCESS_FINE_LOCATION")) {
                        PermissionManager.trackPermissionResult(G, "android.permission.ACCESS_FINE_LOCATION", -2);
                        if (b.this.m == 2) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00071OX", "0");
                            PermissionManager.goPermissionSettings(G, 6);
                            com.xunmeng.pinduoduo.address.lbs.a.a.f().g(b.this, com.xunmeng.pinduoduo.address.lbs.a.a.b, b.this.k);
                        } else if (b.this.m == 1) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00071PA", "0");
                            PermissionManager.settingPermission(G, "android.permission.ACCESS_FINE_LOCATION", b.this.d, b.this.f, b.this.h, new PermissionManager.b() { // from class: com.xunmeng.pinduoduo.address.lbs.a.b.1.1
                                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.b
                                public void b(boolean z) {
                                    if (z) {
                                        com.xunmeng.pinduoduo.address.lbs.a.a.f().g(b.this, com.xunmeng.pinduoduo.address.lbs.a.a.b, b.this.k);
                                    } else {
                                        b.this.I();
                                    }
                                }
                            });
                        } else if (b.this.m == 3) {
                            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qc", "0");
                            b.this.I();
                        } else {
                            b.this.H(false, false, false, 1);
                        }
                    } else {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00071QK", "0");
                        if (!com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, b.this.j)) {
                            if (b.this.j == null) {
                                str = ImString.get(R.string.permission_location_toast);
                            } else {
                                str = b.this.j;
                            }
                            ToastUtil.showToast(G, str);
                        }
                        PermissionManager.trackPermissionResult(G, "android.permission.ACCESS_FINE_LOCATION", -1);
                        if (b.this.c) {
                            b.this.J();
                        } else {
                            b.this.H(false, false, false, 1);
                        }
                    }
                }

                @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                public void onSuccessCallBack() {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071O5", "0");
                    Activity activity = g;
                    if (activity != null) {
                        PermissionManager.trackPermissionResult(b.this.G(activity), "android.permission.ACCESS_FINE_LOCATION", 0);
                    }
                    b.this.E(g, true);
                }
            };
            if (AbTest.instance().isFlowControl("ab_location_permission_6020", true)) {
                PmmRequestPermission.requestPermissionsWithScenePmm(callBack, null, 6, false, g, null, "com.xunmeng.pinduoduo.address.lbs.a.b_1", "a", "android.permission.ACCESS_FINE_LOCATION");
            } else {
                PmmRequestPermission.requestPermissionsPmm(callBack, 6, false, "com.xunmeng.pinduoduo.address.lbs.a.b_1", "a", "android.permission.ACCESS_FINE_LOCATION");
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071O7", "0");
            E(g, false);
        }
    }

    public void E(final Activity activity, final boolean z) {
        String str;
        String str2;
        String str3;
        Context context = NewBaseApplication.getContext();
        if (!com.xunmeng.pinduoduo.address.lbs.d.b(context)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Px", "0");
            int i = this.n;
            if (i == 2) {
                try {
                    com.xunmeng.pinduoduo.sa.aop.b.a(context, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), "com.xunmeng.pinduoduo.address.lbs.a.b_1#a");
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071PD", "0");
                    com.xunmeng.pinduoduo.address.lbs.a.a.f().g(this, com.xunmeng.pinduoduo.address.lbs.a.a.f6083a, this.k);
                    return;
                } catch (Exception e) {
                    Logger.i("Pdd.Location.PermissionGranter", e);
                    K();
                    return;
                }
            } else if (i == 1) {
                if (!x.a(activity)) {
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qb", "0");
                    H(z, false, true, 6);
                    return;
                }
                if (TextUtils.isEmpty(this.e)) {
                    str = ImString.getString((int) R.string.app_location_go_gps_permission);
                } else {
                    str = this.e;
                }
                if (TextUtils.isEmpty(this.g)) {
                    str2 = ImString.getString((int) R.string.app_location_go_gps_permission_btn_yes);
                } else {
                    str2 = this.g;
                }
                if (TextUtils.isEmpty(this.i)) {
                    str3 = ImString.getString((int) R.string.app_location_go_gps_permission_btn_no);
                } else {
                    str3 = this.i;
                }
                AlertDialogHelper.build(activity).title(str).cancel(str3).confirm(str2).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.address.lbs.a.b.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        b.this.K();
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071O1", "0");
                    }
                }).onConfirm(new View.OnClickListener(this, activity) { // from class: com.xunmeng.pinduoduo.address.lbs.a.d

                    /* renamed from: a  reason: collision with root package name */
                    private final b f6090a;
                    private final Activity b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f6090a.R(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6090a = this;
                        this.b = activity;
                    }
                }).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.address.lbs.a.e

                    /* renamed from: a  reason: collision with root package name */
                    private final b f6091a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f6091a.Q(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6091a = this;
                    }
                }).cancelable(false).canceledOnTouchOutside(false).show();
                return;
            } else if (i == 3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qd", "0");
                K();
                return;
            } else {
                H(z, false, false, 1);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Qe", "0");
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ThreadPool.getInstance().newMainHandler(ThreadBiz.HX).post("PermissionGranter#requestLocationService#serviceEnable#atyv2", new Runnable(this, z) { // from class: com.xunmeng.pinduoduo.address.lbs.a.f

                /* renamed from: a  reason: collision with root package name */
                private final b f6092a;
                private final boolean b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6092a.O(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6092a = this;
                    this.b = z;
                }
            });
        } else {
            H(z, true, false, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public Activity G(Activity activity) {
        Activity g;
        if (!x.a(activity) && (g = com.xunmeng.pinduoduo.util.a.f().g()) != null) {
            return g;
        }
        return activity;
    }

    public b A(a aVar) {
        this.f6085a = aVar;
        return this;
    }

    public void D(Activity activity) {
        C();
    }

    public b o(String str) {
        this.k = str;
        return this;
    }

    public b p(boolean z) {
        this.b = z;
        return this;
    }

    public b q(String str) {
        this.d = str;
        return this;
    }

    public b r(String str) {
        this.j = str;
        return this;
    }

    public b s(String str) {
        this.f = str;
        return this;
    }

    public b t(String str) {
        this.h = str;
        return this;
    }

    public b u(String str) {
        this.e = str;
        return this;
    }

    public b v(String str) {
        this.g = str;
        return this;
    }

    public b w(String str) {
        this.i = str;
        return this;
    }

    public b x(boolean z) {
        this.c = z;
        return this;
    }

    public b y(int i) {
        this.m = i;
        return this;
    }

    public b z(int i) {
        this.n = i;
        return this;
    }
}
