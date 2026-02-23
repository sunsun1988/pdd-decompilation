package com.xunmeng.pinduoduo.activity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Window;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.n;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.activity.NewPageMaskActivity;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.interfaces.o;
import com.xunmeng.pinduoduo.interfaces.u;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.MainIdleTask;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.web.WebFragment;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NewPageMaskActivity extends NewPageActivity implements o, u {
    private static final String K = "NewPageMaskActivity";
    private boolean ar;
    private boolean as = false;
    private boolean ax = false;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.activity.NewPageMaskActivity$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends MainIdleTask {
        AnonymousClass1(ThreadBiz threadBiz, String str) {
            super(threadBiz, str);
        }

        @Override // android.os.MessageQueue.IdleHandler
        public boolean queueIdle() {
            HandlerBuilder.getMainHandler(ThreadBiz.PddUI).post("NewPageMaskActivity#checkBackgroundAlpha#MainHandler", new Runnable(this) { // from class: com.xunmeng.pinduoduo.activity.a

                /* renamed from: a  reason: collision with root package name */
                private final NewPageMaskActivity.AnonymousClass1 f6034a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f6034a.b();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f6034a = this;
                }
            });
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* JADX WARN: Removed duplicated region for block: B:27:0x008a  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0098  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final /* synthetic */ void b() {
            /*
                Method dump skipped, instructions count: 330
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.activity.NewPageMaskActivity.AnonymousClass1.b():void");
        }
    }

    private void ay(Intent intent) {
        ForwardProps forwardProps = (ForwardProps) j.i(intent, BaseFragment.EXTRA_KEY_PROPS);
        if (forwardProps == null) {
            return;
        }
        String props = forwardProps.getProps();
        if (!TextUtils.isEmpty(props)) {
            try {
                JSONObject a2 = k.a(props);
                if (!this.as) {
                    this.as = a2.optBoolean("support_slide", false);
                }
                if (!this.ax) {
                    this.ax = a2.optBoolean("support_anim", false);
                }
            } catch (JSONException e) {
                Logger.logI(K, e.getMessage(), "0");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        this.Q.setProperty(7, 1);
        super.onCreate(bundle);
        if (bundle != null && (this.am instanceof WebFragment) && com.xunmeng.pinduoduo.apollo.a.l().s("ab_uni_popup_finish_when_recreate_4840", true)) {
            int h = n.h(this, com.aimi.android.common.build.a.b);
            int i = bundle.getInt("CREATE_PID", -1);
            if (i != -1 && i != h) {
                Logger.logI(K, "\u0005\u00071LF\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(h));
                finish();
            }
        }
        try {
            Intent intent = getIntent();
            if (intent != null) {
                this.ar = intent.getBooleanExtra("support_transition_animation_in_mask_activity", false);
                this.as = intent.getBooleanExtra("support_slide", false);
                this.ax = intent.getBooleanExtra("support_anim", false);
                ay(intent);
            }
        } catch (Throwable th) {
            PLog.w(K, th);
        }
        az();
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    private void az() {
        if (!com.xunmeng.pinduoduo.app_activity.a.a.c()) {
            return;
        }
        ThreadPool.getInstance().addMainIdleHandler(new AnonymousClass1(ThreadBiz.PddUI, "NewPageMaskActivity#checkBackgroundAlpha#MainIdleTask"));
    }

    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (!this.ax) {
            overridePendingTransition(0, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        if (!this.ar && !this.ax) {
            if (AbTest.instance().isFlowControl("ab_NewPageMaskActivity_onPause_5390", false) || isFinishing()) {
                overridePendingTransition(0, 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        try {
            Window window = getWindow();
            if (Build.VERSION.SDK_INT >= 21 && window != null) {
                window.clearFlags(201326592);
                window.getDecorView().setSystemUiVisibility(window.getDecorView().getSystemUiVisibility() | 1024 | TDnsSourceType.kDSourceProxy);
                window.addFlags(Integer.MIN_VALUE);
                window.setStatusBarColor(0);
                if (this.L != null) {
                    this.L.setFitsSystemWindows(false);
                    this.L.setPadding(0, 0, 0, 0);
                    changeStatusBarColor(0, getIntent().getBooleanExtra("enable_dark_mode", true));
                }
            }
        } catch (Exception e) {
            PLog.logE(K, l.s(e), "0");
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        int h = n.h(this, com.aimi.android.common.build.a.b);
        if (bundle != null) {
            bundle.putInt("CREATE_PID", h);
            Logger.logI(K, "\u0005\u00071Mf\u0005\u0007%s", "0", Integer.valueOf(h));
        }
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

    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.app_swipe.a
    public boolean m() {
        return this.as;
    }
}
