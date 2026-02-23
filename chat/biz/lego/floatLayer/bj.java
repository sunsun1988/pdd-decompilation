package com.xunmeng.pinduoduo.chat.biz.lego.floatLayer;

import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;

/* loaded from: classes3.dex */
public final /* synthetic */ class bj implements Runnable {
    private final LoadingViewHolder b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(LoadingViewHolder loadingViewHolder) {
        return new bj(loadingViewHolder);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.hideLoading();
    }

    private bj(LoadingViewHolder loadingViewHolder) {
        this.b = loadingViewHolder;
    }
}
