package com.xunmeng.pinduoduo.social.topic.d;

import com.xunmeng.pinduoduo.social.common.view.RefreshRecyclerView;

/* loaded from: classes6.dex */
public final /* synthetic */ class j implements Runnable {
    private final RefreshRecyclerView b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Runnable a(RefreshRecyclerView refreshRecyclerView) {
        return new j(refreshRecyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        this.b.stopRefresh();
    }

    private j(RefreshRecyclerView refreshRecyclerView) {
        this.b = refreshRecyclerView;
    }
}
