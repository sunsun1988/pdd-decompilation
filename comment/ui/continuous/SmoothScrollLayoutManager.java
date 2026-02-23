package com.xunmeng.pinduoduo.comment.ui.continuous;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.support.v7.widget.aa;
import android.util.DisplayMetrics;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class SmoothScrollLayoutManager extends LinearLayoutManager {

    /* renamed from: a  reason: collision with root package name */
    public static final float f13700a;
    private static final int b;

    static {
        int dip2px = ScreenUtil.dip2px(64.0f);
        b = dip2px;
        f13700a = 200.0f / dip2px;
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.State state, int i) {
        aa aaVar = new aa(recyclerView.getContext()) { // from class: com.xunmeng.pinduoduo.comment.ui.continuous.SmoothScrollLayoutManager.1
            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.support.v7.widget.aa
            public float j(DisplayMetrics displayMetrics) {
                return SmoothScrollLayoutManager.f13700a;
            }
        };
        aaVar.u(i);
        startSmoothScroll(aaVar);
    }

    @Override // android.support.v7.widget.LinearLayoutManager, android.support.v7.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.k kVar, RecyclerView.State state) {
        try {
            super.onLayoutChildren(kVar, state);
        } catch (IndexOutOfBoundsException e) {
            Logger.e("SmoothScrollLayoutManager", e);
        }
    }

    public SmoothScrollLayoutManager(Context context) {
        super(context);
    }
}
