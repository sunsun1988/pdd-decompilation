package com.xunmeng.pinduoduo.app_activity.lego;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.aimi.android.common.entity.ForwardProps;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.activity.NewPageActivity;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.sa.aop.b;
import com.xunmeng.pinduoduo.sensitive_api.d;
import com.xunmeng.pinduoduo.util.a;
import java.util.HashMap;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class LegoContainerTitanActivity extends NewPageActivity {
    private static final String ar = "LegoContainerTitanActivity";

    public static void J(Context context, String str) {
        if (context == null) {
            return;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, BaseFragment.EXTRA_KEY_PUSH_URL, str);
        ITracker.error().e(30104).a("LegoContainerTitan").c(context).d(630401).f("not lego v8 container type").g(hashMap).l();
    }

    public static void K(Context context) {
        String str;
        if (context == null) {
            return;
        }
        Intent d = d.d(context.getPackageManager(), l.F(context), "com.xunmeng.pinduoduo.app_activity.lego.LegoContainerTitanActivity");
        if (d == null) {
            d = new Intent("android.intent.action.MAIN");
            d.addCategory("android.intent.category.LAUNCHER");
            d.setPackage(l.F(context));
            List<ResolveInfo> c = d.c(context.getPackageManager(), d, 0, "com.xunmeng.pinduoduo.app_activity.lego.LegoContainerTitanActivity");
            if (l.u(c) > 0 && ((ResolveInfo) l.y(c, 0)).activityInfo != null) {
                str = ((ResolveInfo) l.y(c, 0)).activityInfo.name;
            } else {
                str = "com.xunmeng.pinduoduo.ui.activity.MainFrameActivity";
            }
            d.setClassName(l.F(context), str);
        }
        b.a(context, d, "com.xunmeng.pinduoduo.app_activity.lego.LegoContainerTitanActivity#a");
    }

    private void as(ForwardProps forwardProps, String str) {
        if (forwardProps == null || !l.R("pdd_lego_v8_container", forwardProps.getType())) {
            String str2 = ar;
            Logger.logE(str2, "props: " + forwardProps + " is not lego v8 container, skipped", "0");
            J(this, str);
            try {
                K(this);
            } catch (Exception e) {
                Logger.e(ar, "launch pdd app error", e);
            }
            ax();
        }
    }

    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity
    public void finish() {
        Logger.logI(ar, "\u0005\u00071Z8", "0");
        ax();
    }

    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onBackPressed() {
        Logger.logI(ar, "\u0005\u00071Bd", "0");
        ax();
    }

    private void ax() {
        if (a.d(this)) {
            Logger.logI(ar, "\u0005\u00071ZH", "0");
        } else if (Build.VERSION.SDK_INT >= 21) {
            Logger.logI(ar, "\u0005\u00071ZI", "0");
            finishAndRemoveTask();
        } else {
            Logger.logI(ar, "\u0005\u00071Z8", "0");
            super.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        PLog.logD(ar, "\u0005\u00071l5", "0");
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity
    public ForwardProps t(Intent intent) {
        ForwardProps t = super.t(intent);
        if (t == null) {
            String str = ar;
            Logger.logI(str, "\u0005\u00071Y6", "0");
            String f = j.f(intent, BaseFragment.EXTRA_KEY_PUSH_URL);
            if (!TextUtils.isEmpty(f)) {
                t = RouterService.getInstance().url2ForwardProps(f);
                com.xunmeng.pinduoduo.router.b.a(t);
                com.xunmeng.pinduoduo.router.b.b(t);
            }
            Logger.logI(str, "try create ForwardProps from url: " + f + ", " + t, "0");
            as(t, f);
        }
        return t;
    }
}
