package com.xunmeng.pinduoduo.share.utils;

import android.content.Context;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class r {
    private static final LoadingViewHolder d = new LoadingViewHolder();

    public static void a(final Context context) {
        if (!(context instanceof BaseActivity)) {
            return;
        }
        ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT).post("ShareLoadingManager#showLoading", new Runnable(context) { // from class: com.xunmeng.pinduoduo.share.utils.s

            /* renamed from: a  reason: collision with root package name */
            private final Context f20781a;

            @Override // java.lang.Runnable
            public void run() {
                r.d.showLoading(((BaseActivity) this.f20781a).getRootView(), com.pushsdk.a.d, LoadingType.BLACK);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20781a = context;
            }
        });
    }

    public static void b() {
        PddHandler mainHandler = ThreadPool.getInstance().getMainHandler(ThreadBiz.ACT);
        LoadingViewHolder loadingViewHolder = d;
        loadingViewHolder.getClass();
        mainHandler.post("ShareLoadingManager#hideLoading", t.a(loadingViewHolder));
    }
}
