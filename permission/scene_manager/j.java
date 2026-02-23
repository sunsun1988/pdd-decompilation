package com.xunmeng.pinduoduo.permission.scene_manager;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.popup.base.PopupState;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.ut.util.UTConsts;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19059a;
    public static b b;
    private static final boolean n;
    private static final Map<Integer, PermissionRequestBuilder> o;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public static int f19061a = -1;
        public static int b = 1;
        public static int c;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b implements MessageReceiver {
        private PermissionRequestBuilder b;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.R(BotMessageConstants.APP_GO_TO_FRONT, message0.name)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074lb", "0");
                MessageCenter.getInstance().unregister(this);
                j.b = null;
                if (this.b == null) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074lc", "0");
                    j.i(this.b, false);
                }
                if (f.d(this.b.getPermissions())) {
                    j.g(this.b, false);
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ld\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this.b)));
                j.i(this.b, false);
            }
        }

        public void a(PermissionRequestBuilder permissionRequestBuilder) {
            this.b = permissionRequestBuilder;
        }

        private b() {
        }
    }

    public static void c(PermissionRequestBuilder permissionRequestBuilder) {
        if (com.android.efix.d.c(new Object[]{permissionRequestBuilder}, null, f19059a, true, 10520).f1422a) {
            return;
        }
        Logger.logI("Pdd.ScenePermissionRequester", "requestPermission.PermissionRequestBuilder@%s subScene:%s ,permissions:%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), permissionRequestBuilder.getScene(), Arrays.toString(permissionRequestBuilder.getPermissions()));
        if (Looper.myLooper() != Looper.getMainLooper()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074le\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, false);
        } else if (p()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lk\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, false);
        } else if (permissionRequestBuilder.getScene() == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lD\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, false);
        } else if (permissionRequestBuilder.getPermissions().length == 0 && !permissionRequestBuilder.isWriteStorage()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074lI\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, false);
        } else {
            Pair<Boolean, String> d = q.a().d(permissionRequestBuilder.getPermissions());
            if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) d.first)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074m9\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                i(permissionRequestBuilder, false);
            } else if (q.a().o((String) d.second, permissionRequestBuilder.getScene())) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074ma\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                i(permissionRequestBuilder, false);
            } else if (d.second != null && !q.a().e(permissionRequestBuilder.getScene(), (String) d.second)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074mf\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                i(permissionRequestBuilder, false);
            } else if (f.d(permissionRequestBuilder.getPermissions())) {
                g(permissionRequestBuilder, false);
            } else if (Build.VERSION.SDK_INT < 23) {
                if (permissionRequestBuilder.getRefuseMode() == a.b) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074mg\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                    s(permissionRequestBuilder, permissionRequestBuilder.getPermissions()[0]);
                } else if (permissionRequestBuilder.getRefuseMode() == a.f19061a) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074mh\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                    i(permissionRequestBuilder, false);
                } else {
                    Activity g = com.xunmeng.pinduoduo.util.a.f().g();
                    if (g != null && !com.xunmeng.pinduoduo.util.a.d(g)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074mi\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                        h(g, permissionRequestBuilder);
                        return;
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074mL\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                    i(permissionRequestBuilder, false);
                }
            } else {
                q(permissionRequestBuilder, d);
            }
        }
    }

    public static void d(PermissionRequestBuilder permissionRequestBuilder, Pair<Boolean, String> pair) {
        if (com.android.efix.d.c(new Object[]{permissionRequestBuilder, pair}, null, f19059a, true, 10530).f1422a) {
            return;
        }
        Intent intent = new Intent(NewBaseApplication.c(), ScenePermissionRequestActivity.class);
        int q = com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder);
        com.xunmeng.pinduoduo.aop_defensor.l.I(o, Integer.valueOf(q), permissionRequestBuilder);
        intent.putExtra("request_code", q);
        intent.putExtra("permissions", permissionRequestBuilder.getPermissions());
        if (pair.second != null) {
            intent.putExtra("permission_id", (String) pair.second);
            intent.putExtra("permission_scene", q.a().m((String) pair.second, permissionRequestBuilder.getScene()));
        } else {
            intent.putExtra("permission_sub_scene", permissionRequestBuilder.getScene());
        }
        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        if (g != null) {
            try {
                permissionRequestBuilder.getRequestInfo().b = Boolean.valueOf(android.support.v4.app.a.k(g, permissionRequestBuilder.getPermissions()[0]));
            } catch (Exception e) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074mS\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                Logger.e("Pdd.ScenePermissionRequester", e);
                i(permissionRequestBuilder, false);
                return;
            }
        }
        if (!com.xunmeng.pinduoduo.util.a.d(g)) {
            intent.addFlags(65536);
            intent.putExtra("activity_name", g.getClass().getName());
            com.xunmeng.pinduoduo.sa.aop.b.a(g, intent, "com.xunmeng.pinduoduo.permission.scene_manager.ScenePermissionRequester#b");
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074mQ\u0005\u0007%s", "0", Integer.valueOf(permissionRequestBuilder.hashCode()));
            return;
        }
        intent.addFlags(268435456);
        com.xunmeng.pinduoduo.sa.aop.b.a(NewBaseApplication.c(), intent, "com.xunmeng.pinduoduo.permission.scene_manager.ScenePermissionRequester#b");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074mR\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(permissionRequestBuilder.hashCode()), g);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void e(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, null, f19059a, true, 10533).f1422a) {
            return;
        }
        PermissionRequestBuilder remove = o.remove(Integer.valueOf(i));
        if (remove == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nj\u0005\u0007%s", "0", Integer.valueOf(i));
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074nk\u0005\u0007%s", "0", Integer.valueOf(i));
        i(remove, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static void f(Activity activity, int i, String[] strArr, int[] iArr) {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[]{activity, new Integer(i), strArr, iArr}, null, f19059a, true, 10535).f1422a) {
            return;
        }
        PermissionRequestBuilder remove = o.remove(Integer.valueOf(i));
        if (remove == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nl\u0005\u0007%d", "0", Integer.valueOf(i));
            com.xunmeng.pinduoduo.permission.a.b.a(activity);
            return;
        }
        remove.getRequestInfo().f19055a = true;
        if (strArr.length != 0 && strArr.length == iArr.length) {
            ArrayList arrayList = new ArrayList();
            for (int i2 = 0; i2 < strArr.length; i2++) {
                if (com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, i2) != 0) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00074nn\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), strArr[i2]);
                    arrayList.add(strArr[i2]);
                }
            }
            if (f.e(strArr) && f.f(strArr)) {
                z = true;
            } else {
                z = false;
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) != 0 && !z) {
                z2 = false;
            } else {
                z2 = true;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074no\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Boolean.valueOf(z2));
            String str = strArr[0];
            v(z2, str);
            if (z2) {
                com.xunmeng.pinduoduo.permission.a.b.a(activity);
                com.xunmeng.pinduoduo.permission.a.d.b((String) com.xunmeng.pinduoduo.aop_defensor.l.h(remove.getPageContext(), "page_sn"), str, 0);
                g(remove, true);
                return;
            }
            boolean k = android.support.v4.app.a.k(activity, remove.getPermissions()[0]);
            remove.getRequestInfo().c = Boolean.valueOf(k);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074nv\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", remove.getRequestInfo().b, Boolean.valueOf(k), Boolean.valueOf(remove.getRequestInfo().d()));
            if (remove.getRefuseMode() == a.b) {
                com.xunmeng.pinduoduo.permission.a.b.a(activity);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074nw\u0005\u0007%s", "0", Integer.valueOf(i));
                s(remove, str);
                return;
            } else if (remove.getRefuseMode() == a.f19061a) {
                com.xunmeng.pinduoduo.permission.a.b.a(activity);
                com.xunmeng.pinduoduo.permission.a.d.b((String) com.xunmeng.pinduoduo.aop_defensor.l.h(remove.getPageContext(), "page_sn"), str, -1);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074nx\u0005\u0007%s", "0", Integer.valueOf(i));
                i(remove, false);
                return;
            } else if (!com.xunmeng.pinduoduo.util.a.d(activity)) {
                if (!k) {
                    com.xunmeng.pinduoduo.permission.a.d.b((String) com.xunmeng.pinduoduo.aop_defensor.l.h(remove.getPageContext(), "page_sn"), str, -2);
                    h(activity, remove);
                    return;
                }
                com.xunmeng.pinduoduo.permission.a.b.a(activity);
                ToastUtil.showToast(NewBaseApplication.getContext(), remove.getDenyToast(str));
                com.xunmeng.pinduoduo.permission.a.d.b((String) com.xunmeng.pinduoduo.aop_defensor.l.h(remove.getPageContext(), "page_sn"), str, -1);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074o2\u0005\u0007%s", "0", Integer.valueOf(i));
                i(remove, false);
                return;
            } else {
                com.xunmeng.pinduoduo.permission.a.b.a(activity);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074o3\u0005\u0007%s", "0", Integer.valueOf(i));
                i(remove, false);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074nm\u0005\u0007%s", "0", Integer.valueOf(i));
        com.xunmeng.pinduoduo.permission.a.b.a(activity);
        i(remove, false);
    }

    public static void g(PermissionRequestBuilder permissionRequestBuilder, boolean z) {
        String str = null;
        if (com.android.efix.d.c(new Object[]{permissionRequestBuilder, new Byte(z ? (byte) 1 : (byte) 0)}, null, f19059a, true, 10541).f1422a) {
            return;
        }
        if (!permissionRequestBuilder.showSwitchEnable) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074o8\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, true);
            return;
        }
        String[] permissions = permissionRequestBuilder.getPermissions();
        int length = permissions.length;
        int i = 0;
        while (true) {
            if (i < length) {
                String str2 = permissions[i];
                if (str2 != null && q.a().c(str2)) {
                    str = str2;
                    break;
                }
                i++;
            } else {
                break;
            }
        }
        if (str == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074oy\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, true);
        } else if (!q.a().f(str)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074oE\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
            i(permissionRequestBuilder, true);
        } else {
            String scene = permissionRequestBuilder.getScene();
            if (scene == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074p3\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                i(permissionRequestBuilder, false);
                return;
            }
            String h = q.a().h(str);
            if (h == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074p9\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
                i(permissionRequestBuilder, true);
                return;
            }
            String m = q.a().m(h, scene);
            if (m == null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pa\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
                i(permissionRequestBuilder, false);
            } else if (!q.a().e(scene, h)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pb\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
                i(permissionRequestBuilder, false);
            } else if (t.f(h, m)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pF\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
                i(permissionRequestBuilder, true);
            } else if (!z) {
                r(str, h, permissionRequestBuilder, m);
            } else {
                t.e(true, h, m);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074pO\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
                i(permissionRequestBuilder, true);
            }
        }
    }

    public static void h(final Activity activity, final PermissionRequestBuilder permissionRequestBuilder) {
        if (com.android.efix.d.c(new Object[]{activity, permissionRequestBuilder}, null, f19059a, true, 10552).f1422a) {
            return;
        }
        if (permissionRequestBuilder.getPermissions().length == 0) {
            if (activity instanceof ScenePermissionRequestActivity) {
                com.xunmeng.pinduoduo.permission.a.b.a(activity);
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qt\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, false);
            return;
        }
        final String str = permissionRequestBuilder.getPermissions()[0];
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074qu\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
        View.OnClickListener onClickListener = new View.OnClickListener(activity, permissionRequestBuilder, str) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.m

            /* renamed from: a  reason: collision with root package name */
            private final Activity f19064a;
            private final PermissionRequestBuilder b;
            private final String c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                j.k(this.f19064a, this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19064a = activity;
                this.b = permissionRequestBuilder;
                this.c = str;
            }
        };
        AlertDialogHelper.build(activity).title(permissionRequestBuilder.getSettingContent(str)).showCloseBtn(true).cancel(permissionRequestBuilder.getSettingCancel()).confirm(permissionRequestBuilder.getSettingConfirm()).onConfirm(new View.OnClickListener(activity, permissionRequestBuilder, str) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.n

            /* renamed from: a  reason: collision with root package name */
            private final Activity f19065a;
            private final PermissionRequestBuilder b;
            private final String c;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                j.j(this.f19065a, this.b, this.c, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19065a = activity;
                this.b = permissionRequestBuilder;
                this.c = str;
            }
        }).onCancel(onClickListener).setOnCloseBtnClickListener(onClickListener).cancelable(false).canceledOnTouchOutside(false).show();
    }

    public static void i(PermissionRequestBuilder permissionRequestBuilder, boolean z) {
        c callback;
        if (!com.android.efix.d.c(new Object[]{permissionRequestBuilder, new Byte(z ? (byte) 1 : (byte) 0)}, null, f19059a, true, 10557).f1422a && (callback = permissionRequestBuilder.getCallback()) != null) {
            callback.a(z);
            callback.b(z, permissionRequestBuilder.getRequestInfo());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void l(PermissionRequestBuilder permissionRequestBuilder, String str, View view) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rd\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
        i(permissionRequestBuilder, false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void m(String str, String str2, PermissionRequestBuilder permissionRequestBuilder, String str3, View view) {
        t.e(true, str, str2);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rH\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str3);
        i(permissionRequestBuilder, true);
    }

    private static boolean p() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19059a, true, 10516);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return n && !com.xunmeng.pinduoduo.app_status.c.a();
    }

    private static void q(final PermissionRequestBuilder permissionRequestBuilder, final Pair<Boolean, String> pair) {
        if (com.android.efix.d.c(new Object[]{permissionRequestBuilder, pair}, null, f19059a, true, 10527).f1422a) {
            return;
        }
        if (com.aimi.android.common.build.a.r && TextUtils.equals((CharSequence) pair.second, "position") && RomOsUtil.p()) {
            Activity g = com.xunmeng.pinduoduo.util.a.f().g();
            if (g == null) {
                i(permissionRequestBuilder, false);
                return;
            }
            String a2 = p.a((String) pair.second, q.a().m((String) pair.second, permissionRequestBuilder.getScene()), permissionRequestBuilder.getPermissions(), permissionRequestBuilder.getScene());
            if (TextUtils.isEmpty(a2)) {
                i(permissionRequestBuilder, false);
                return;
            }
            com.xunmeng.pinduoduo.popup.highlayer.a.b m = com.xunmeng.pinduoduo.popup.j.w().m();
            m.c("permission_apply_" + ((String) pair.second)).d(a2).b("market_permission_request_highlayer.html").q().s(new com.xunmeng.pinduoduo.popup.highlayer.e() { // from class: com.xunmeng.pinduoduo.permission.scene_manager.j.1
                @Override // com.xunmeng.pinduoduo.popup.highlayer.e
                public void e(com.xunmeng.pinduoduo.popup.highlayer.a aVar, PopupState popupState, PopupState popupState2) {
                    super.e(aVar, popupState, popupState2);
                    if (popupState2 == PopupState.DISMISSED) {
                        try {
                            if (((JSONObject) aVar.getCompleteResult()).optInt("type") == 1) {
                                j.d(PermissionRequestBuilder.this, pair);
                            } else {
                                j.i(PermissionRequestBuilder.this, false);
                            }
                        } catch (Exception e) {
                            Logger.e("Pdd.ScenePermissionRequester", "exception ", e);
                            j.i(PermissionRequestBuilder.this, false);
                        }
                    }
                }
            }).A(g);
            return;
        }
        d(permissionRequestBuilder, pair);
    }

    private static void r(final String str, final String str2, final PermissionRequestBuilder permissionRequestBuilder, final String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, permissionRequestBuilder, str3}, null, f19059a, true, 10548).f1422a) {
            return;
        }
        String l = q.a().l(str2, str3);
        if (TextUtils.isEmpty(l)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qk\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)), str);
            i(permissionRequestBuilder, false);
            return;
        }
        Activity g = com.xunmeng.pinduoduo.util.a.f().g();
        if (g instanceof ScenePermissionRequestActivity) {
            g = com.xunmeng.pinduoduo.util.a.f().h();
        }
        if (com.xunmeng.pinduoduo.util.a.d(g)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074qs\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
            i(permissionRequestBuilder, false);
            return;
        }
        v vVar = new v(g);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.permission.scene_manager.g_0");
        vVar.b(l).c(new View.OnClickListener(str2, str3, permissionRequestBuilder, str) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.k

            /* renamed from: a  reason: collision with root package name */
            private final String f19062a;
            private final String b;
            private final PermissionRequestBuilder c;
            private final String d;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                j.m(this.f19062a, this.b, this.c, this.d, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19062a = str2;
                this.b = str3;
                this.c = permissionRequestBuilder;
                this.d = str;
            }
        }).d(new View.OnClickListener(permissionRequestBuilder, str) { // from class: com.xunmeng.pinduoduo.permission.scene_manager.l

            /* renamed from: a  reason: collision with root package name */
            private final PermissionRequestBuilder f19063a;
            private final String b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                j.l(this.f19063a, this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19063a = permissionRequestBuilder;
                this.b = str;
            }
        }).show();
    }

    private static void s(PermissionRequestBuilder permissionRequestBuilder, String str) {
        if (com.android.efix.d.c(new Object[]{permissionRequestBuilder, str}, null, f19059a, true, 10553).f1422a || str == null) {
            return;
        }
        u(permissionRequestBuilder);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.POST_NOTIFICATIONS", str)) {
            t(NewBaseApplication.getContext());
        } else {
            com.xunmeng.pinduoduo.permission.e.b().e(str, -1);
        }
    }

    private static void t(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, null, f19059a, true, 10554).f1422a) {
            return;
        }
        try {
            Intent intent = new Intent();
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            if (Build.VERSION.SDK_INT >= 26) {
                intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
                intent.putExtra("android.provider.extra.CHANNEL_ID", context.getApplicationInfo().uid);
            } else {
                intent.putExtra("app_package", context.getPackageName());
                intent.putExtra("app_uid", context.getApplicationInfo().uid);
            }
            com.xunmeng.pinduoduo.sa.aop.b.a(context, intent, "com.xunmeng.pinduoduo.permission.scene_manager.ScenePermissionRequester#a");
        } catch (Throwable unused) {
            com.xunmeng.pinduoduo.permission.e.b().g(null, -1);
        }
    }

    private static void u(PermissionRequestBuilder permissionRequestBuilder) {
        if (com.android.efix.d.c(new Object[]{permissionRequestBuilder}, null, f19059a, true, 10555).f1422a) {
            return;
        }
        b bVar = new b();
        b = bVar;
        bVar.a(permissionRequestBuilder);
        MessageCenter.getInstance().register(b, BotMessageConstants.APP_GO_TO_FRONT);
    }

    private static void v(boolean z, String str) {
        UTConsts.ACTION action;
        String str2 = null;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), str}, null, f19059a, true, 10556).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.READ_CONTACTS", str)) {
            str2 = com.xunmeng.pinduoduo.permission.a.c.a(true, z);
            action = UTConsts.ACTION.PERM_CHANGE_CT;
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.READ_EXTERNAL_STORAGE", str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.WRITE_EXTERNAL_STORAGE", str)) {
            if (!com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.ACCESS_FINE_LOCATION", str) && !com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.ACCESS_COARSE_LOCATION", str)) {
                action = null;
            } else {
                str2 = com.xunmeng.pinduoduo.permission.a.c.c(true, z);
                action = UTConsts.ACTION.PERM_CHANGE_LOC;
            }
        } else {
            str2 = com.xunmeng.pinduoduo.permission.a.c.b(true, z);
            action = UTConsts.ACTION.PERM_CHANGE_STG;
        }
        if (!TextUtils.isEmpty(str2) && action != null) {
            com.xunmeng.pinduoduo.ut.track.a.c(false, action);
        }
    }

    static {
        boolean z = false;
        n = (com.xunmeng.pinduoduo.e.e.c("ab_scene_permission_filter_in_bg_65300", false) || !com.aimi.android.common.build.a.Y()) ? true : true;
        o = new HashMap();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void j(Activity activity, PermissionRequestBuilder permissionRequestBuilder, String str, View view) {
        if (activity instanceof ScenePermissionRequestActivity) {
            com.xunmeng.pinduoduo.permission.a.b.a(activity);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074r2\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.READ_CONTACTS", str)) {
            com.xunmeng.pinduoduo.permission.a.d.d(NewBaseApplication.getContext(), false, true);
        }
        s(permissionRequestBuilder, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void k(Activity activity, PermissionRequestBuilder permissionRequestBuilder, String str, View view) {
        if (activity instanceof ScenePermissionRequestActivity) {
            com.xunmeng.pinduoduo.permission.a.b.a(activity);
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074rc\u0005\u0007%s", "0", Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(permissionRequestBuilder)));
        i(permissionRequestBuilder, false);
        if (com.xunmeng.pinduoduo.aop_defensor.l.R("android.permission.READ_CONTACTS", str)) {
            com.xunmeng.pinduoduo.permission.a.d.d(NewBaseApplication.getContext(), false, true);
        }
    }
}
