package com.xunmeng.pinduoduo.app_mall_video.view;

import android.view.View;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {
    private LoadingViewHolder c = new LoadingViewHolder();

    public void a(View view) {
        LoadingViewHolder loadingViewHolder = this.c;
        if (loadingViewHolder != null && view != null) {
            loadingViewHolder.showLoading(view, com.pushsdk.a.d, LoadingType.MEDIA);
        }
    }

    public void b() {
        LoadingViewHolder loadingViewHolder = this.c;
        if (loadingViewHolder != null) {
            loadingViewHolder.hideLoading();
        }
    }
}
