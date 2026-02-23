package com.xunmeng.pinduoduo.app_widget.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_widget.desk_shortcut.activities.DsCkActivity;
import com.xunmeng.pinduoduo.basekit.util.RomOsUtil;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c {

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public boolean f8071a;
        public String b;

        public String toString() {
            return "exi: " + this.f8071a + ", til: " + this.b;
        }
    }

    public static synchronized Map<String, a> a(String[] strArr) {
        HashMap hashMap;
        synchronized (c.class) {
            hashMap = new HashMap();
            for (String str : strArr) {
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str, new a());
            }
            if (RomOsUtil.d() || RomOsUtil.b()) {
                for (String str2 : strArr) {
                    if (p.y(str2)) {
                        String z = p.z(str2);
                        a aVar = new a();
                        aVar.b = z;
                        aVar.f8071a = true;
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, str2, aVar);
                    }
                }
            }
        }
        return hashMap;
    }

    public static void b() {
        if (com.aimi.android.common.build.a.s && l.T("QyStUtils")) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072kA", "0");
        } else if (Build.VERSION.SDK_INT >= 25) {
            final boolean d = RomOsUtil.d();
            if (d && Build.VERSION.SDK_INT < 29) {
                return;
            }
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "QyStUtils#freshSt", new Runnable(d) { // from class: com.xunmeng.pinduoduo.app_widget.utils.d

                /* renamed from: a  reason: collision with root package name */
                private final boolean f8072a;

                @Override // java.lang.Runnable
                public void run() {
                    c.e(this.f8072a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f8072a = d;
                }
            });
        }
    }

    public static void c() {
        if (Build.VERSION.SDK_INT >= 25) {
            ThreadPool.getInstance().computeTask(ThreadBiz.CS, "QyStUtils#dsStAc", e.f8073a);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void d() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072kN", "0");
        if (m.b().au()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072l8", "0");
            return;
        }
        ShortcutManager shortcutManager = (ShortcutManager) com.xunmeng.pinduoduo.sa.e.c.b(NewBaseApplication.getContext(), ShortcutManager.class, "com.xunmeng.pinduoduo.app_widget.utils.QyStUtils");
        if (shortcutManager == null) {
            return;
        }
        String A = p.A(l.J("QyStUtils"), p.B(), p.n());
        String A2 = p.A(l.K("QyStUtils"), p.B(), p.n());
        String A3 = p.A(l.L("QyStUtils"), p.B(), p.n());
        if (!TextUtils.isEmpty(A) && !TextUtils.isEmpty(A2) && !TextUtils.isEmpty(A3)) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(A);
            arrayList.add(A2);
            arrayList.add(A3);
            m.b().av(true);
            shortcutManager.disableShortcuts(arrayList, l.P("QyStUtils"));
            shortcutManager.removeDynamicShortcuts(arrayList);
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072lk", "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(boolean z) {
        boolean z2;
        a aVar;
        try {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072ll", "0");
            if (m.b().as()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00072lG", "0");
                return;
            }
            Context context = NewBaseApplication.getContext();
            ShortcutManager shortcutManager = (ShortcutManager) com.xunmeng.pinduoduo.sa.e.c.b(context, ShortcutManager.class, "com.xunmeng.pinduoduo.app_widget.utils.QyStUtils");
            if (shortcutManager == null) {
                return;
            }
            String A = p.A(l.J("QyStUtils"), p.B(), p.n());
            String A2 = p.A(l.K("QyStUtils"), p.B(), p.n());
            String A3 = p.A(l.L("QyStUtils"), p.B(), p.n());
            if (!TextUtils.isEmpty(A) && !TextUtils.isEmpty(A2) && !TextUtils.isEmpty(A3)) {
                int i = 0;
                String[] strArr = {A, A2, A3};
                boolean R = l.R("QyStUtils");
                Map hashMap = new HashMap();
                if (R) {
                    hashMap.clear();
                    hashMap = a(strArr);
                    Logger.logI("QyStUtils", "re existMap == " + hashMap, "0");
                }
                ArrayList arrayList = new ArrayList();
                for (int i2 = 3; i < i2; i2 = 3) {
                    String str = strArr[i];
                    if (R && (aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.h(hashMap, str)) != null && !aVar.f8071a) {
                        Logger.logI("QyStUtils", str + " re by hs nt", "0");
                        z2 = R;
                    } else {
                        Bitmap decodeResource = BitmapFactory.decodeResource(context.getResources(), R.drawable.pdd_res_0x7f0704a0);
                        ComponentName componentName = new ComponentName(context, DsCkActivity.class);
                        Bundle bundle = new Bundle();
                        bundle.putString("shortcut_id", str);
                        StringBuilder sb = new StringBuilder();
                        z2 = R;
                        sb.append("update ");
                        sb.append(str);
                        Logger.logI("QyStUtils", sb.toString(), "0");
                        Intent intent = new Intent("android.intent.action.VIEW");
                        intent.setComponent(componentName);
                        if (!bundle.isEmpty()) {
                            intent.putExtras(bundle);
                        }
                        if (z) {
                            intent.setFlags(268435456);
                        }
                        ShortcutInfo.Builder intent2 = new ShortcutInfo.Builder(context, str).setIcon(Icon.createWithBitmap(decodeResource)).setShortLabel(" ").setIntent(intent);
                        if (z) {
                            intent2.setLongLabel(" ");
                            intent2.setRank(p.C());
                            intent2.setActivity(componentName);
                        }
                        arrayList.add(intent2.build());
                    }
                    i++;
                    R = z2;
                }
                m.b().at(true);
                if (!arrayList.isEmpty()) {
                    if (z && !l.S("QyStUtils")) {
                        boolean addDynamicShortcuts = shortcutManager.addDynamicShortcuts(arrayList);
                        Logger.logI("QyStUtils", "u re = " + addDynamicShortcuts, "0");
                    } else {
                        shortcutManager.updateShortcuts(arrayList);
                    }
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00072lW", "0");
                }
            }
        } catch (Exception e) {
            Logger.logE("QyStUtils", "fr ex", "0");
            Logger.e("QyStUtils", e);
        }
    }
}
