package com.xunmeng.pinduoduo.social.common.a;

import android.support.v7.widget.RecyclerView;
import android.view.ViewPropertyAnimator;
import com.xunmeng.pinduoduo.social.common.a.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends b {
    @Override // com.xunmeng.pinduoduo.social.common.a.b, com.xunmeng.pinduoduo.social.common.a.c
    public ViewPropertyAnimator w(RecyclerView.ViewHolder viewHolder, a.C0878a c0878a) {
        ViewPropertyAnimator duration = viewHolder.itemView.animate().setDuration(getChangeDuration());
        if (c0878a.e == c0878a.c && c0878a.f == c0878a.d) {
            duration.scaleX(0.0f).scaleY(0.0f);
        }
        duration.alpha(0.0f).translationX(c0878a.e - c0878a.c).translationY(c0878a.f - c0878a.d).setInterpolator(n());
        return duration;
    }

    @Override // com.xunmeng.pinduoduo.social.common.a.b, com.xunmeng.pinduoduo.social.common.a.c
    public ViewPropertyAnimator x(RecyclerView.ViewHolder viewHolder) {
        ViewPropertyAnimator duration = viewHolder.itemView.animate().setDuration(getChangeDuration());
        if (viewHolder.itemView.getTranslationX() == 0.0f && viewHolder.itemView.getTranslationY() == 0.0f) {
            viewHolder.itemView.setScaleX(0.0f);
            viewHolder.itemView.setScaleY(0.0f);
            duration.scaleX(1.0f).scaleY(1.0f);
        }
        duration.alpha(1.0f).translationX(0.0f).translationY(0.0f).setInterpolator(n());
        return duration;
    }

    @Override // com.xunmeng.pinduoduo.social.common.a.b, com.xunmeng.pinduoduo.social.common.a.c
    public void y(RecyclerView.ViewHolder viewHolder) {
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setScaleX(1.0f);
        viewHolder.itemView.setScaleY(1.0f);
    }
}
