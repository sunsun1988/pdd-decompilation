package com.xunmeng.pinduoduo.multitask;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.PddActivityThread;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.ai.i;
import com.xunmeng.pinduoduo.aop_defensor.j;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class SingleTaskActivity extends Activity {
    private static int c;
    private int e;
    private int f;
    private int g;
    private int h;
    private String i;
    private String j;
    private String k;
    private boolean b = false;
    private int d = -1;
    private final PddHandler l = HandlerBuilder.getMainHandler(ThreadBiz.Startup);

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a() {
        this.b = true;
        v();
    }

    private void o() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746A", "0");
        this.d = -1;
        com.xunmeng.pinduoduo.util.a.f().m(this);
        this.l.post("multitask#handleActivityRestore", new Runnable(this) { // from class: com.xunmeng.pinduoduo.multitask.d

            /* renamed from: a  reason: collision with root package name */
            private final SingleTaskActivity f18222a;

            @Override // java.lang.Runnable
            public void run() {
                this.f18222a.finish();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18222a = this;
            }
        });
    }

    private void q() {
        ImageView imageView = new ImageView(this);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setImageBitmap(com.xunmeng.pinduoduo.ai.c.a().g(this.d));
        ((FrameLayout) getWindow().getDecorView()).addView(imageView, 0, new FrameLayout.LayoutParams(-1, -1));
        com.xunmeng.pinduoduo.ai.c.a().f(this.d, null);
    }

    private void u() {
        this.l.postDelayed("multitask#jumpToMainTask", new Runnable(this) { // from class: com.xunmeng.pinduoduo.multitask.e

            /* renamed from: a  reason: collision with root package name */
            private final SingleTaskActivity f18223a;

            @Override // java.lang.Runnable
            public void run() {
                this.f18223a.a();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18223a = this;
            }
        }, 50L);
    }

    private boolean m() {
        Intent intent = getIntent();
        if (intent != null && intent.hasExtra("statusBarColor") && intent.hasExtra("systemUiVisibility") && intent.hasExtra("navigationBarColor") && intent.hasExtra("navigationBarDividerColor") && intent.hasExtra("runningRecordId")) {
            this.e = j.b(intent, "statusBarColor", 0);
            this.f = j.b(intent, "systemUiVisibility", 0);
            this.g = j.b(intent, "navigationBarColor", 0);
            this.h = j.b(intent, "navigationBarDividerColor", 0);
            this.d = j.b(intent, "runningRecordId", -1);
            Logger.logI("multitask", "statusBarColor = " + this.e + ", systemUiVisibility = " + this.f + ", navigationBarColor = " + this.g + ", navigationBarDividerColor = " + this.h + ", runningRecordId = " + this.d, "0");
            return true;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746z", "0");
        com.xunmeng.pinduoduo.ai.g.a(PddActivityThread.currentApplication(), getTaskId());
        return false;
    }

    private boolean n() {
        if (com.xunmeng.pinduoduo.ai.c.a().g(this.d) == null && c == 1) {
            return true;
        }
        return false;
    }

    private void p() {
        i q = com.xunmeng.pinduoduo.ai.c.a().q(this.d);
        if (q != null && q.f6175a != 0 && Build.VERSION.SDK_INT >= 21) {
            setTaskDescription(new ActivityManager.TaskDescription(ImString.getStringForAop(this, q.f6175a)));
        }
        q();
        g.a(this, this.e, this.f, this.g, this.h);
    }

    private void r() {
        this.j = com.xunmeng.pinduoduo.ai.c.a().h(this.d);
        this.k = com.xunmeng.pinduoduo.ai.c.a().i(this.d);
        this.i = this.j + com.aimi.android.common.stat.c.l();
    }

    private void s() {
        NewEventTrackerUtils.with(this).impr().append("page_sn", this.j).append("page_el_sn", this.k).append("page_id", this.i).track();
    }

    private void t() {
        NewEventTrackerUtils.with(this).click().append("page_sn", this.j).append("page_el_sn", this.k).append("page_id", this.i).track();
    }

    private void v() {
        String c2 = com.xunmeng.pinduoduo.ai.c.a().c(this.d);
        Bundle s = com.xunmeng.pinduoduo.ai.c.a().s(this.d);
        if (!TextUtils.isEmpty(c2) && s != null) {
            boolean j = com.xunmeng.pinduoduo.ai.c.a().j(this.d);
            Logger.logI("multitask", "SingleTaskActivity jumpToMainTaskNow, MultiTaskNewPageActivity.exist = " + j, "0");
            if (!j) {
                Router.build(c2).with(s).addFlags(872415232).go(this);
                overridePendingTransition(R.anim.pdd_res_0x7f010008, R.anim.pdd_res_0x7f010009);
            } else {
                Router.build(c2).addFlags(872415232).go(this);
                overridePendingTransition(0, 0);
            }
            moveTaskToBack(true);
            return;
        }
        com.xunmeng.pinduoduo.ai.g.a(PddActivityThread.currentApplication(), getTaskId());
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        Logger.logI("multitask", "SingleTaskActivity onActivityResult, requestCode = " + i + ", resultCode = " + i2 + ", data = " + intent, "0");
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Logger.logI("multitask", "SingleTaskActivity onCreate, savedInstanceState = " + bundle + ", this = " + this, "0");
        c = c + 1;
        if (!m()) {
            com.xunmeng.pdd_av_foundation.a.a.c();
        } else if (n()) {
            o();
            com.xunmeng.pdd_av_foundation.a.a.c();
        } else {
            com.xunmeng.pinduoduo.ai.c.a().m(this.d, this);
            p();
            r();
            s();
            com.xunmeng.pdd_av_foundation.a.a.c();
        }
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.d > 0) {
            com.xunmeng.pinduoduo.ai.c.a().n(this.d);
        } else {
            com.xunmeng.pinduoduo.ai.g.a(PddActivityThread.currentApplication(), getTaskId());
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747k", "0");
        com.xunmeng.pdd_av_foundation.a.a.d();
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747n", "0");
    }

    @Override // android.app.Activity
    protected void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        Logger.logI("multitask", "SingleTaskActivity onRestoreInstanceState, outState = " + bundle, "0");
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000746C", "0");
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        Logger.logI("multitask", "SingleTaskActivity onSaveInstanceState, outState = " + bundle, "0");
    }

    @Override // android.app.Activity
    protected void onStart() {
        super.onStart();
        com.xunmeng.pdd_av_foundation.a.a.e();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747l", "0");
        com.xunmeng.pdd_av_foundation.a.a.f();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Logger.logI("multitask", "SingleTaskActivity onWindowFocusChanged, " + this + ", hasFocus = " + z, "0");
        if (!z) {
            return;
        }
        if (this.b) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000747Q", "0");
            t();
            v();
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u000747R", "0");
        u();
    }
}
