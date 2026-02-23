package com.xunmeng.pinduoduo.share.utils;

import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;

/* loaded from: classes5.dex */
final /* synthetic */ class t implements Runnable {
    private final LoadingViewHolder b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(LoadingViewHolder loadingViewHolder) {
        return new t(loadingViewHolder);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.hideLoading();
    }

    private t(LoadingViewHolder loadingViewHolder) {
        this.b = loadingViewHolder;
    }
}
