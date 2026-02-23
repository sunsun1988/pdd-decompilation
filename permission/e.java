package com.xunmeng.pinduoduo.permission;

import android.app.Activity;
import android.app.Application;
import android.app.PddActivityThread;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.Html;
import android.text.TextUtils;
import android.view.View;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.r;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.basekit.util.p;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.permission.PermissionSettingsConfig;
import com.xunmeng.pinduoduo.permission.request.PermissionRequestActivity;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19047a;
    private static volatile e h;
    private String i;
    private List<PermissionSettingsConfig> j;

    public static e b() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], null, f19047a, true, 10459);
        if (c.f1422a) {
            return (e) c.b;
        }
        if (h == null) {
            synchronized (e.class) {
                if (h == null) {
                    h = new e();
                }
            }
        }
        return h;
    }

    private String k(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f19047a, false, 10473);
        if (c.f1422a) {
            return (String) c.b;
        }
        PermissionSettingsConfig l = l();
        if (l == null) {
            return com.pushsdk.a.d;
        }
        if (n(l.intent) && l.specificMap != null) {
            return (String) l.h(l.specificMap, str);
        }
        if (l.appDetailMap == null) {
            return com.pushsdk.a.d;
        }
        return (String) l.h(l.appDetailMap, str);
    }

    private PermissionSettingsConfig l() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19047a, false, 10475);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        List<PermissionSettingsConfig> list = this.j;
        if (list != null && !list.isEmpty()) {
            Iterator V = l.V(this.j);
            while (V.hasNext()) {
                PermissionSettingsConfig permissionSettingsConfig = (PermissionSettingsConfig) V.next();
                if (n(permissionSettingsConfig.intent)) {
                    return permissionSettingsConfig;
                }
            }
            Iterator V2 = l.V(this.j);
            while (V2.hasNext()) {
                PermissionSettingsConfig permissionSettingsConfig2 = (PermissionSettingsConfig) V2.next();
                if (permissionSettingsConfig2.appDetailMap != null && !permissionSettingsConfig2.appDetailMap.isEmpty()) {
                    return permissionSettingsConfig2;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0111  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private java.util.List<com.xunmeng.pinduoduo.permission.PermissionSettingsConfig> m() {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.permission.e.m():java.util.List");
    }

    private boolean n(Intent intent) {
        ResolveInfo resolveActivity;
        ActivityInfo activityInfo;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{intent}, this, f19047a, false, 10489);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (intent == null || (resolveActivity = PddActivityThread.getApplication().getPackageManager().resolveActivity(intent, 65536)) == null || (activityInfo = resolveActivity.activityInfo) == null || !activityInfo.exported) ? false : true;
    }

    private void o(Intent intent, String str) {
        if (!com.android.efix.d.c(new Object[]{intent, str}, this, f19047a, false, 10492).f1422a && RomOsUtil.B() && Build.VERSION.SDK_INT >= 34 && !TextUtils.isEmpty(str) && com.xunmeng.pinduoduo.permission.a.a.d()) {
            Bundle bundle = new Bundle();
            ArrayList<String> arrayList = new ArrayList<>();
            arrayList.add(str);
            bundle.putStringArrayList("permissionList", arrayList);
            intent.putExtras(bundle);
            intent.putExtra("isGetPermission", true);
        }
    }

    private boolean p(PermissionSettingsConfig.IntentParams intentParams, String str, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{intentParams, str, new Integer(i)}, this, f19047a, false, 10495);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Application application = PddActivityThread.getApplication();
        Intent z = z(intentParams);
        o(z, str);
        try {
            if (!n(z)) {
                return false;
            }
            if (application instanceof Activity) {
                com.xunmeng.pinduoduo.sa.aop.b.c((Activity) application, z, i, "com.xunmeng.pinduoduo.permission.a_0#a");
            } else {
                z.addFlags(268435456);
                com.xunmeng.pinduoduo.sa.aop.b.a(application, z, "com.xunmeng.pinduoduo.permission.a_0#a");
            }
            return true;
        } catch (Exception e) {
            Logger.e("Pdd.PermissionSettingsHelper", e);
            return false;
        }
    }

    private static Map<String, List<PermissionSettingsConfig>> q(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10500);
        if (c.f1422a) {
            return (Map) c.b;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList = new ArrayList();
        arrayList.add(r(str, "com.miui.permcenter.permissions.AppPermissionsEditorActivity"));
        arrayList.add(r(str, "com.miui.permcenter.permissions.PermissionsEditorActivity"));
        l.I(linkedHashMap, "xiaomi", arrayList);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(t(str));
        arrayList2.add(s(str));
        l.I(linkedHashMap, "huawei", arrayList2);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(u(str));
        arrayList3.add(v(str));
        arrayList3.add(w(str));
        l.I(linkedHashMap, "oppo", arrayList3);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(x(str));
        l.I(linkedHashMap, "vivo", arrayList4);
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(y(str));
        l.I(linkedHashMap, "meizu", arrayList5);
        return linkedHashMap;
    }

    private static PermissionSettingsConfig r(String str, String str2) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str, str2}, null, f19047a, true, 10502);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        PermissionSettingsConfig.IntentParams intentParams = new PermissionSettingsConfig.IntentParams();
        intentParams.action = "miui.intentParams.action.APP_PERM_EDITOR";
        intentParams.cmpPkg = "com.miui.securitycenter";
        intentParams.cmpCls = str2;
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("extra_pkgname", str);
        intentParams.extra = linkedHashMap;
        permissionSettingsConfig.intentParams = intentParams;
        return permissionSettingsConfig;
    }

    private static PermissionSettingsConfig s(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10504);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        PermissionSettingsConfig.IntentParams intentParams = new PermissionSettingsConfig.IntentParams();
        intentParams.cmpPkg = "com.huawei.systemmanager";
        intentParams.cmpCls = "com.huawei.permissionmanager.ui.MainActivity";
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("packageName", str);
        intentParams.extra = linkedHashMap;
        permissionSettingsConfig.intentParams = intentParams;
        return permissionSettingsConfig;
    }

    private static PermissionSettingsConfig t(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10506);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        PermissionSettingsConfig.IntentParams intentParams = new PermissionSettingsConfig.IntentParams();
        intentParams.cmpPkg = "com.huawei.systemmanager";
        intentParams.cmpCls = "com.huawei.permissionmanager.ui.SingleAppActivity";
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("packageName", str);
        intentParams.extra = linkedHashMap;
        permissionSettingsConfig.intentParams = intentParams;
        return permissionSettingsConfig;
    }

    private static PermissionSettingsConfig u(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10507);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        PermissionSettingsConfig.IntentParams intentParams = new PermissionSettingsConfig.IntentParams();
        intentParams.cmpPkg = "com.coloros.safecenter";
        intentParams.cmpCls = "com.coloros.safecenter.permission.PermissionManagerActivity";
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("packageName", str);
        intentParams.extra = linkedHashMap;
        permissionSettingsConfig.intentParams = intentParams;
        return permissionSettingsConfig;
    }

    private static PermissionSettingsConfig v(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10509);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        PermissionSettingsConfig.IntentParams intentParams = new PermissionSettingsConfig.IntentParams();
        intentParams.cmpPkg = "com.coloros.securitypermission";
        intentParams.cmpCls = "com.coloros.securitypermission.permission.PermissionAppAllPermissionActivity";
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("packageName", str);
        intentParams.extra = linkedHashMap;
        permissionSettingsConfig.intentParams = intentParams;
        return permissionSettingsConfig;
    }

    private static PermissionSettingsConfig w(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10511);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        PermissionSettingsConfig.IntentParams intentParams = new PermissionSettingsConfig.IntentParams();
        intentParams.cmpPkg = "com.coloros.safecenter";
        intentParams.cmpCls = "com.coloros.privacypermissionsentry.PermissionTopActivity";
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("packageName", str);
        intentParams.extra = linkedHashMap;
        permissionSettingsConfig.intentParams = intentParams;
        return permissionSettingsConfig;
    }

    private static PermissionSettingsConfig x(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10512);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        HashMap hashMap = new HashMap();
        l.I(hashMap, "android.permission.READ_EXTERNAL_STORAGE", "请在设备的“权限-存储”选项中，允许拼多多访问你的相册");
        l.I(hashMap, "android.permission.WRITE_EXTERNAL_STORAGE", "请在设备的“权限-存储”选项中，允许拼多多访问你的相册");
        l.I(hashMap, "android.permission.CAMERA", "请在设备的“权限-相机”选项中，允许拼多多访问你的相机");
        l.I(hashMap, "android.permission.RECORD_AUDIO", "请在设备的“权限-麦克风”选项中，允许拼多多访问你的麦克风");
        permissionSettingsConfig.appDetailMap = hashMap;
        return permissionSettingsConfig;
    }

    private static PermissionSettingsConfig y(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, null, f19047a, true, 10513);
        if (c.f1422a) {
            return (PermissionSettingsConfig) c.b;
        }
        PermissionSettingsConfig permissionSettingsConfig = new PermissionSettingsConfig();
        permissionSettingsConfig.minSdk = 23;
        permissionSettingsConfig.maxSdk = Integer.MAX_VALUE;
        PermissionSettingsConfig.IntentParams intentParams = new PermissionSettingsConfig.IntentParams();
        intentParams.action = "com.meizu.safe.security.SHOW_APPSEC";
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<>();
        linkedHashMap.put("packageName", str);
        intentParams.extra = linkedHashMap;
        permissionSettingsConfig.intentParams = intentParams;
        return permissionSettingsConfig;
    }

    private static Intent z(PermissionSettingsConfig.IntentParams intentParams) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{intentParams}, null, f19047a, true, 10515);
        if (c.f1422a) {
            return (Intent) c.b;
        }
        if (intentParams == null) {
            return null;
        }
        Intent intent = new Intent();
        if (!TextUtils.isEmpty(intentParams.action)) {
            intent.setAction(intentParams.action);
        }
        if (!TextUtils.isEmpty(intentParams.cmpPkg) && !TextUtils.isEmpty(intentParams.cmpCls)) {
            intent.setComponent(new ComponentName(intentParams.cmpPkg, intentParams.cmpCls));
        }
        if (intentParams.extra != null && !intentParams.extra.isEmpty()) {
            for (String str : intentParams.extra.keySet()) {
                intent.putExtra(str, intentParams.extra.get(str));
            }
        }
        return intent;
    }

    public void c() {
        if (com.android.efix.d.c(new Object[0], this, f19047a, false, 10463).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074kg", "0");
        this.i = Configuration.getInstance().getConfiguration("base.permission_settings_config_5030", com.pushsdk.a.d);
        this.j = null;
        m();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x007b, code lost:
        if (com.xunmeng.pinduoduo.aop_defensor.l.R(r6, "android.permission.READ_EXTERNAL_STORAGE") != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String d(java.lang.String r6) {
        /*
            Method dump skipped, instructions count: 328
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.permission.e.d(java.lang.String):java.lang.String");
    }

    public void e(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f19047a, false, 10482).f1422a) {
            return;
        }
        List<PermissionSettingsConfig> m = m();
        if (m != null && l.u(m) > 0) {
            Iterator V = l.V(m);
            while (V.hasNext()) {
                PermissionSettingsConfig permissionSettingsConfig = (PermissionSettingsConfig) V.next();
                if (permissionSettingsConfig.intentParams != null && (!TextUtils.isEmpty(permissionSettingsConfig.intentParams.action) || (!TextUtils.isEmpty(permissionSettingsConfig.intentParams.cmpPkg) && !TextUtils.isEmpty(permissionSettingsConfig.intentParams.cmpCls)))) {
                    if (p(permissionSettingsConfig.intentParams, str, i)) {
                        return;
                    }
                }
            }
        }
        g(str, i);
    }

    public void g(String str, int i) {
        if (com.android.efix.d.c(new Object[]{str, new Integer(i)}, this, f19047a, false, 10498).f1422a) {
            return;
        }
        Application application = PddActivityThread.getApplication();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        o(intent, str);
        intent.setData(r.a("package:" + l.F(application)));
        try {
            if (application instanceof Activity) {
                com.xunmeng.pinduoduo.sa.aop.b.c((Activity) application, intent, i, "com.xunmeng.pinduoduo.permission.a_0#b");
            } else {
                intent.addFlags(268435456);
                com.xunmeng.pinduoduo.sa.aop.b.a(application, intent, "com.xunmeng.pinduoduo.permission.a_0#b");
            }
        } catch (Exception unused) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074kE", "0");
            ToastUtil.showToast(application, ImString.get(R.string.permission_can_not_go_settings));
        }
    }

    public void f(final Context context, final String str, String str2, String str3, String str4, final PermissionManager.b bVar) {
        String str5;
        String str6;
        if (!com.android.efix.d.c(new Object[]{context, str, str2, str3, str4, bVar}, this, f19047a, false, 10485).f1422a && (context instanceof Activity)) {
            final Activity activity = (Activity) context;
            if (!activity.isFinishing()) {
                CharSequence d = b().d(str);
                if (!TextUtils.isEmpty(str2)) {
                    d = Html.fromHtml(str2);
                }
                final boolean R = l.R(str, "android.permission.READ_CONTACTS");
                View.OnClickListener onClickListener = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.permission.e.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f19049a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (com.android.efix.d.c(new Object[]{view}, this, f19049a, false, 10449).f1422a) {
                            return;
                        }
                        PermissionManager.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.b(false);
                        }
                        if (R) {
                            com.xunmeng.pinduoduo.permission.a.d.d(context, false, false);
                        }
                        Activity activity2 = activity;
                        if (activity2 instanceof PermissionRequestActivity) {
                            com.xunmeng.pinduoduo.permission.a.b.a(activity2);
                        }
                    }
                };
                AlertDialogHelper.Builder showCloseBtn = AlertDialogHelper.build(context).title(d).showCloseBtn(true);
                if (TextUtils.isEmpty(str4)) {
                    str5 = "取消";
                } else {
                    str5 = str4;
                }
                AlertDialogHelper.Builder cancel = showCloseBtn.cancel(str5);
                if (TextUtils.isEmpty(str3)) {
                    str6 = "设置";
                } else {
                    str6 = str3;
                }
                cancel.confirm(str6).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.permission.e.3

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f19050a;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (com.android.efix.d.c(new Object[]{view}, this, f19050a, false, 10447).f1422a) {
                            return;
                        }
                        PermissionManager.b bVar2 = bVar;
                        if (bVar2 != null) {
                            bVar2.b(true);
                        }
                        if (R) {
                            com.xunmeng.pinduoduo.permission.a.d.d(context, false, true);
                        }
                        if (l.R("android.permission.POST_NOTIFICATIONS", str)) {
                            p.b(context);
                        } else {
                            e.this.e(null, -1);
                        }
                        Activity activity2 = activity;
                        if (activity2 instanceof PermissionRequestActivity) {
                            com.xunmeng.pinduoduo.permission.a.b.a(activity2);
                        }
                    }
                }).onCancel(onClickListener).setOnCloseBtnClickListener(onClickListener).cancelable(false).canceledOnTouchOutside(false).show();
                if (R) {
                    com.xunmeng.pinduoduo.permission.a.d.d(context, true, true);
                }
            }
        }
    }

    private e() {
        c();
        Configuration.getInstance().registerListener("base.permission_settings_config_5030", new com.xunmeng.core.config.d() { // from class: com.xunmeng.pinduoduo.permission.e.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f19048a;

            @Override // com.xunmeng.core.config.d
            public void onConfigChanged(String str, String str2, String str3) {
                if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f19048a, false, 10445).f1422a) {
                    return;
                }
                Logger.logI(com.pushsdk.a.d, "\u0005\u00074kb", "0");
                e.this.c();
            }
        });
    }
}
