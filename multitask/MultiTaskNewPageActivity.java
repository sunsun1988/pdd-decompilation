package com.xunmeng.pinduoduo.multitask;

import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.activity.NewPageActivity;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.router.Router;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MultiTaskNewPageActivity extends NewPageActivity {
    private boolean ar = false;
    private boolean as = false;
    private int ax = -1;
    private final PddHandler ay = HandlerBuilder.getMainHandler(ThreadBiz.Startup);
    private final Runnable az = new Runnable(this) { // from class: com.xunmeng.pinduoduo.multitask.b

        /* renamed from: a  reason: collision with root package name */
        private final MultiTaskNewPageActivity f18220a;

        @Override // java.lang.Runnable
        public void run() {
            this.f18220a.J();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f18220a = this;
        }
    };
    private final Runnable aA = new Runnable(this) { // from class: com.xunmeng.pinduoduo.multitask.c

        /* renamed from: a  reason: collision with root package name */
        private final MultiTaskNewPageActivity f18221a;

        @Override // java.lang.Runnable
        public void run() {
            this.f18221a.K();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f18221a = this;
        }
    };

    private void aB() {
        if (this.ax < 0) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000745Y", "0");
        registerEvent("ui_render_ready");
        if (AbTest.instance().isFlowControl("ab_need_multitask_timeout", true)) {
            this.ay.postDelayed("multitask#rendertimeout", this.az, 20000L);
        }
    }

    private String aC(Message0 message0) {
        if (!l.R("ui_render_ready", message0.name) || message0.payload == null) {
            return null;
        }
        return message0.payload.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
    }

    private String aE() {
        if (this.f6026a != null) {
            return this.f6026a.getUrl();
        }
        return com.pushsdk.a.d;
    }

    private boolean aF() {
        if (this.ax >= 0 && !com.xunmeng.pinduoduo.ai.c.a().l(this.ax) && !isFinishing() && this.ar && (Build.VERSION.SDK_INT < 24 || (!isInMultiWindowMode() && !isInPictureInPictureMode()))) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void J() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747U", "0");
        this.as = true;
        K();
    }

    private void aD() {
        String aE = aE();
        int p = com.xunmeng.pinduoduo.ai.c.a().p(aE);
        this.ax = p;
        if (p > 0) {
            Logger.logI("multitask", "MultiTaskNewPageActivity handleRunningRecord, runningRecordId = " + this.ax, "0");
            com.xunmeng.pinduoduo.ai.c.a().e(this.ax, this);
            return;
        }
        Bundle n = j.n(getIntent());
        if (n != null && this.f6026a != null) {
            this.ax = com.xunmeng.pinduoduo.ai.c.a().u(aE, f.d(aE));
            Logger.logI("multitask", "MultiTaskNewPageActivity handleRunningRecord, createRunningRecord, id = " + this.ax, "0");
            if (this.ax > 0) {
                com.xunmeng.pinduoduo.ai.c.a().e(this.ax, this);
                Logger.logI(com.pushsdk.a.d, "\u0005\u000746D", "0");
                com.xunmeng.pinduoduo.ai.c.a().r(this.ax, f.a(n, this.f6026a));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aG */
    public void K() {
        if (aF()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747o", "0");
            return;
        }
        Bitmap c = g.c(this);
        String d = com.xunmeng.pinduoduo.ai.c.a().d(this.ax);
        if (c != null && !TextUtils.isEmpty(d)) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747P", "0");
            com.xunmeng.pinduoduo.ai.c.a().f(this.ax, c);
            Bundle b = g.b(this);
            b.putInt("runningRecordId", this.ax);
            Router.build(d).with(b).go(this);
            overridePendingTransition(0, 0);
            return;
        }
        Logger.logI("multitask", "jumpToSubTask bitmap is null, subStackActivityType = " + d, "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.logI("multitask", "MultiTaskNewPageActivity onCreate, savedInstanceState = " + bundle + ", this = " + this, "0");
        aD();
        aB();
        com.xunmeng.pinduoduo.a.a.a().f(SingleTaskActivity.class.getName());
        com.xunmeng.pdd_av_foundation.a.a.c();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        unRegisterEvent("ui_render_ready");
        com.xunmeng.pinduoduo.ai.c.a().k(this.ax);
        this.ay.removeCallbacks(this.az);
        Logger.logI("multitask", "MultiTaskNewPageActivity onDestroy, " + this, "0");
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        Logger.logI("multitask", "MultiTaskNewPageActivity onPause, " + this, "0");
        this.ar = false;
    }

    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity
    public void onReceive(Message0 message0) {
        super.onReceive(message0);
        if (this.ax < 0 || com.xunmeng.pinduoduo.util.a.d(this) || f.d(aC(message0)) != this.ax) {
            return;
        }
        this.ay.removeCallbacks(this.az);
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746y", "0");
        this.as = true;
        K();
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        Logger.logI("multitask", "MultiTaskNewPageActivity onRestoreInstanceState, outState = " + bundle, "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.web.activity.BaseWebActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, android.support.v4.app.FragmentActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        this.ar = true;
        Logger.logI("multitask", "MultiTaskNewPageActivity onResume, " + this, "0");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.activity.NewPageActivity, com.xunmeng.pinduoduo.base.activity.BaseActivity, com.xunmeng.pinduoduo.base.activity.BaseFragmentActivity, android.support.v4.app.FragmentActivity, android.support.v4.app.SupportActivity, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Logger.logI("multitask", "MultiTaskNewPageActivity onSaveInstanceState, outState = " + bundle, "0");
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
        Logger.logI("multitask", "MultiTaskNewPageActivity onStop, " + this, "0");
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // com.xunmeng.pinduoduo.base.activity.BaseActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Logger.logI("multitask", "MultiTaskNewPageActivity onWindowFocusChanged, " + this + ", hasFocus = " + z, "0");
        if (!z) {
            this.ay.removeCallbacks(this.aA);
        } else if (aF()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747i", "0");
        } else if (this.as) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747j", "0");
            this.ay.postDelayed("multitask#windowFocus", this.aA, 2000L);
        }
    }
}
