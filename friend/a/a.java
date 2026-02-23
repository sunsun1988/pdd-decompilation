package com.xunmeng.pinduoduo.friend.a;

import android.support.v7.widget.RecyclerView;
import android.view.ViewPropertyAnimator;
import com.xunmeng.pinduoduo.social.common.a.b;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends b {
    @Override // com.xunmeng.pinduoduo.social.common.a.b, com.xunmeng.pinduoduo.social.common.a.c
    public void a(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.setTranslationX(viewHolder.itemView.getRootView().getWidth());
    }

    @Override // com.xunmeng.pinduoduo.social.common.a.b, com.xunmeng.pinduoduo.social.common.a.c
    public ViewPropertyAnimator b(RecyclerView.ViewHolder viewHolder) {
        ViewPropertyAnimator animate = viewHolder.itemView.animate();
        animate.translationX(0.0f).setDuration(getAddDuration()).setInterpolator(n());
        return animate;
    }

    @Override // com.xunmeng.pinduoduo.social.common.a.b, com.xunmeng.pinduoduo.social.common.a.c
    public void c(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.setTranslationX(0.0f);
    }
}
