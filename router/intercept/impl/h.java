package com.xunmeng.pinduoduo.router.intercept.impl;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_login.entity.RelayAction;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.router.RouteRequest;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class h extends j {
    private void c(Context context) {
        try {
            Cursor a2 = com.xunmeng.pinduoduo.sensitive_api_impl.a.a(com.xunmeng.pinduoduo.sa.e.c.a(context, "com.xunmeng.pinduoduo.router.intercept.impl.h_2"), Uri.parse("content://com.tencent.mm.sdk.comm.provider/"), null, null, null, null, "com.xunmeng.pinduoduo.router.intercept.impl.h_2");
            if (a2 != null) {
                a2.close();
            }
        } catch (Throwable th) {
            Logger.i("PassLoginInterceptor", th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a() {
        long currentTimeMillis = System.currentTimeMillis();
        c(NewBaseApplication.getContext());
        long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
        Logger.logI("PassLoginInterceptor", "launch wx consume " + currentTimeMillis2, "0");
    }

    @Override // com.xunmeng.pinduoduo.router.intercept.impl.j, com.xunmeng.pinduoduo.router.intercept.a
    public boolean intercept(Context context, RouteRequest routeRequest) {
        Bundle extras = routeRequest.getExtras();
        if (extras != null && extras.containsKey(BaseFragment.EXTRA_ACTION)) {
            if (!com.aimi.android.common.auth.b.K() && Build.VERSION.SDK_INT < 29 && AbTest.instance().isFlowControl("pre_launch_wx_login_4880", true)) {
                ThreadPool.getInstance().ioTask(ThreadBiz.Router, "PassLoginInterceptor#launchWeixinByProvider", new Runnable(this) { // from class: com.xunmeng.pinduoduo.router.intercept.impl.i

                    /* renamed from: a  reason: collision with root package name */
                    private final h f20028a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f20028a.a();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f20028a = this;
                    }
                });
            }
            Parcelable parcelable = extras.getParcelable(BaseFragment.EXTRA_ACTION);
            if (parcelable instanceof RelayAction) {
                try {
                    return b(context, ((RelayAction) parcelable).a().getExtras());
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }
        return false;
    }
}
