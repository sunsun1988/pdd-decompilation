package com.xunmeng.pinduoduo.address.lbs.a;

import android.app.Activity;
import android.content.Intent;
import android.os.Looper;
import android.view.View;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.address.lbs.a.b;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.scene_manager.PermissionRequestBuilder;
import com.xunmeng.pinduoduo.permission.scene_manager.f;
import com.xunmeng.pinduoduo.permission.scene_manager.j;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class j extends b {
    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ac */
    public /* synthetic */ void X() {
        H(false, true, false, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Z */
    public void U() {
        Runnable runnable = new Runnable(this) { // from class: com.xunmeng.pinduoduo.address.lbs.a.m

            /* renamed from: a  reason: collision with root package name */
            private final j f6099a;

            @Override // java.lang.Runnable
            public void run() {
                this.f6099a.X();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6099a = this;
            }
        };
        if (Looper.myLooper() != Looper.getMainLooper()) {
            ThreadPool.getInstance().newMainHandler(ThreadBiz.HX).post("PermissionGranterSpecial#permissionOK", runnable);
        } else {
            runnable.run();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ad */
    public /* synthetic */ void V(Activity activity, Runnable runnable, boolean z) {
        String str;
        if (z) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071RL", "0");
            PermissionManager.trackPermissionResult(G(activity), "android.permission.ACCESS_FINE_LOCATION", 0);
            runnable.run();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071S4", "0");
        Activity G = G(activity);
        if (!x.a(G)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071S5", "0");
            I();
        } else if (!android.support.v4.app.a.k(G, "android.permission.ACCESS_FINE_LOCATION")) {
            PermissionManager.trackPermissionResult(G, "android.permission.ACCESS_FINE_LOCATION", -2);
            if (this.m == 2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sb", "0");
                I();
            } else if (this.m == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Su", "0");
                I();
            } else if (this.m == 3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sv", "0");
                I();
            } else {
                H(false, false, false, 1);
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Sw", "0");
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R(com.pushsdk.a.d, this.j)) {
                if (this.j == null) {
                    str = ImString.get(R.string.permission_location_toast);
                } else {
                    str = this.j;
                }
                ToastUtil.showToast(G, str);
            }
            PermissionManager.trackPermissionResult(G, "android.permission.ACCESS_FINE_LOCATION", -1);
            if (this.c) {
                J();
            } else {
                H(false, false, false, 1);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.address.lbs.a.b
    public void D(Activity activity) {
        if (!p.c(this.k, this.b)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071NY", "0");
            if (!this.b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071NZ", "0");
                if (this.f6085a != null) {
                    this.f6085a.e(false, false, false, 4);
                    return;
                }
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071O0", "0");
            if (!x.a(activity)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Oc", "0");
                I();
                return;
            } else if (!android.support.v4.app.a.k(activity, "android.permission.ACCESS_FINE_LOCATION")) {
                PermissionManager.trackPermissionResult(activity, "android.permission.ACCESS_FINE_LOCATION", -2);
                if (this.m == 2) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071OC", "0");
                    PermissionManager.goPermissionSettings(activity, 6);
                    a.f().g(this, a.b, this.k);
                    return;
                } else if (this.m == 1) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071P8", "0");
                    PermissionManager.settingPermission(activity, "android.permission.ACCESS_FINE_LOCATION", new PermissionManager.b() { // from class: com.xunmeng.pinduoduo.address.lbs.a.j.1
                        @Override // com.xunmeng.pinduoduo.permission.PermissionManager.b
                        public void b(boolean z) {
                            if (z) {
                                a.f().g(j.this, a.b, j.this.k);
                            } else {
                                j.this.I();
                            }
                        }
                    });
                    return;
                } else if (this.m == 3) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00071P9", "0");
                    I();
                    return;
                } else {
                    H(false, false, false, 1);
                    return;
                }
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pa", "0");
                ToastUtil.showToast(activity, ImString.get(R.string.permission_location_toast));
                PermissionManager.trackPermissionResult(activity, "android.permission.ACCESS_FINE_LOCATION", -1);
                if (this.c) {
                    J();
                    return;
                } else {
                    H(false, false, false, 1);
                    return;
                }
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Pt", "0");
        if (AbTest.isTrue("ab_location_fix_per_66800", true)) {
            Y(activity, new Runnable(this) { // from class: com.xunmeng.pinduoduo.address.lbs.a.k

                /* renamed from: a  reason: collision with root package name */
                private final j f6098a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6098a.U();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6098a = this;
                }
            });
        } else {
            ae();
        }
    }

    @Override // com.xunmeng.pinduoduo.address.lbs.a.b
    public void F(int i) {
        if (i == a.f6083a) {
            Activity g = com.xunmeng.pinduoduo.util.a.f().g();
            if (!x.a(g)) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071QQ", "0");
                H(false, false, true, 6);
            } else if (!com.xunmeng.pinduoduo.address.lbs.d.b(g)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071R8", "0");
                K();
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071R9", "0");
                D(g);
            }
        } else if (i == a.b) {
            if (!x.a(com.xunmeng.pinduoduo.util.a.f().g())) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00071QQ", "0");
                H(false, false, true, 6);
            } else if (!p.c(this.k, this.b)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071Rh", "0");
                I();
            } else {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071RB", "0");
                H(true, true, false, 0);
            }
        }
    }

    public void S(final Activity activity, final String str) {
        this.k = str;
        if (!x.a(activity)) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071Q3", "0");
            H(false, false, true, 6);
        } else if (!com.xunmeng.pinduoduo.address.lbs.d.b(activity)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071Q4", "0");
            if (!this.b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071NZ", "0");
                if (this.f6085a != null) {
                    this.f6085a.e(false, false, false, 4);
                }
            } else if (this.n == 2) {
                try {
                    com.xunmeng.pinduoduo.sa.aop.b.a(activity, new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), "com.xunmeng.pinduoduo.address.lbs.a.c_1#a");
                    Logger.logE(com.pushsdk.a.d, "\u0005\u00071Qj", "0");
                    a.f().g(this, a.f6083a, str);
                } catch (Exception e) {
                    Logger.i("Pdd.Location.PermissionGranterSpecial", e);
                    K();
                }
            } else if (this.n == 1) {
                AlertDialogHelper.build(activity).title(ImString.getString((int) R.string.app_location_go_gps_permission)).cancel().confirm(ImString.getString((int) R.string.app_location_go_gps_permission_btn_yes)).showCloseBtn(true).setOnCloseBtnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.address.lbs.a.j.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        j.this.K();
                        Logger.logE(com.pushsdk.a.d, "\u0005\u00071NX", "0");
                    }
                }).onConfirm(new View.OnClickListener(this, activity, str) { // from class: com.xunmeng.pinduoduo.address.lbs.a.n

                    /* renamed from: a  reason: collision with root package name */
                    private final j f6100a;
                    private final Activity b;
                    private final String c;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f6100a.W(this.b, this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6100a = this;
                        this.b = activity;
                        this.c = str;
                    }
                }).onCancel(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.address.lbs.a.o

                    /* renamed from: a  reason: collision with root package name */
                    private final j f6101a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f6101a.T(view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f6101a = this;
                    }
                }).cancelable(false).canceledOnTouchOutside(false).show();
            } else if (this.n == 3) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071QC", "0");
                K();
            } else {
                H(false, false, false, 1);
            }
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071QD", "0");
            D(activity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(boolean z, int i, int i2, b.a aVar) {
        this.c = z;
        this.m = i;
        this.n = i2;
        this.f6085a = aVar;
    }

    private void Y(final Activity activity, final Runnable runnable) {
        int i;
        int a2 = com.xunmeng.pinduoduo.permission.scene_manager.f.a(com.xunmeng.pinduoduo.permission.scene_manager.a.f().a(this.k).b("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION"));
        if (a2 == f.a.c) {
            Logger.logI("Pdd.Location.PermissionGranterSpecial", "requestPermissionV2.no location permission scene=" + this.k, "0");
            if (!this.b) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071PH", "0");
                H(false, false, false, 4);
                return;
            }
            com.xunmeng.pinduoduo.permission.scene_manager.c cVar = new com.xunmeng.pinduoduo.permission.scene_manager.c(this, activity, runnable) { // from class: com.xunmeng.pinduoduo.address.lbs.a.l
                private final j c;
                private final Activity d;
                private final Runnable e;

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void a(boolean z) {
                    this.c.V(this.d, this.e, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.c = this;
                    this.d = activity;
                    this.e = runnable;
                }

                @Override // com.xunmeng.pinduoduo.permission.scene_manager.c
                public void b(boolean z, com.xunmeng.pinduoduo.permission.scene_manager.e eVar) {
                    com.xunmeng.pinduoduo.permission.scene_manager.d.a(this, z, eVar);
                }
            };
            if (this.m == 2) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071PI", "0");
                i = j.a.b;
            } else if (this.m == 1) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071PJ", "0");
                i = j.a.c;
            } else if (this.m == 3) {
                i = j.a.f19061a;
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071PK", "0");
                I();
            } else {
                i = 0;
            }
            com.xunmeng.pinduoduo.permission.scene_manager.j.c(PermissionRequestBuilder.build().scene(this.k).permissions("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION").refuseMode(i).settingContent(this.d).settingConfirm(this.f).settingCancel(this.h).callback(cVar));
        } else if (a2 == f.a.d) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071PL", "0");
            runnable.run();
        } else if (a2 == f.a.b || a2 == f.a.f19056a) {
            Logger.logI("Pdd.Location.PermissionGranterSpecial", "requestPermissionV2. error= " + a2, "0");
            I();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aa */
    public /* synthetic */ void T(View view) {
        K();
        Logger.logE(com.pushsdk.a.d, "\u0005\u00071NX", "0");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: ab */
    public /* synthetic */ void W(Activity activity, String str, View view) {
        try {
            com.xunmeng.pinduoduo.sa.aop.b.a(G(activity), new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), "com.xunmeng.pinduoduo.address.lbs.a.c_1#a");
            Logger.logE(com.pushsdk.a.d, "\u0005\u00071RK", "0");
            a.f().g(this, a.f6083a, str);
        } catch (Exception e) {
            K();
            Logger.i("Pdd.Location.PermissionGranterSpecial", e);
        }
    }
}
