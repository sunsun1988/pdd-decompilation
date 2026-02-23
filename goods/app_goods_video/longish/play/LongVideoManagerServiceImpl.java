package com.xunmeng.pinduoduo.goods.app_goods_video.longish.play;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService;
import com.xunmeng.pinduoduo.goods.service.video.a.a;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LongVideoManagerServiceImpl implements ILongVideoManagerService {
    private int mAudioFocusPriority = -1;
    private d mLongVideoHolder;

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public RecyclerView.ViewHolder createLongVideo(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        if (viewGroup == null || layoutInflater == null) {
            return null;
        }
        View i = d.i(viewGroup, layoutInflater);
        Context context = viewGroup.getContext();
        if (context == null) {
            return null;
        }
        d dVar = new d(i, layoutInflater, context);
        this.mLongVideoHolder = dVar;
        dVar.h = this.mAudioFocusPriority;
        return this.mLongVideoHolder;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public boolean onBackPressed() {
        d dVar = this.mLongVideoHolder;
        if (dVar != null && dVar.r()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public void onFragmentDestroy() {
        if (this.mLongVideoHolder != null) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("LongVideoHolder", "onFragmentDestroy");
            this.mLongVideoHolder.u();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public void onFragmentPause() {
        if (this.mLongVideoHolder != null) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("LongVideoHolder", "onFragmentPause");
            this.mLongVideoHolder.n();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public void onFragmentResume() {
        if (this.mLongVideoHolder != null) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("LongVideoHolder", "onFragmentResume");
            this.mLongVideoHolder.m();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public void onScrolled() {
        if (this.mLongVideoHolder != null) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("LongVideoHolder", "onScrolled");
            this.mLongVideoHolder.s();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public void pauseVideo() {
        if (this.mLongVideoHolder != null) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("LongVideoHolder", "pauseVideo");
            this.mLongVideoHolder.o();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public void setAudioFocusPriority(int i) {
        d dVar = this.mLongVideoHolder;
        if (dVar != null) {
            dVar.h = i;
        }
        this.mAudioFocusPriority = i;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.ILongVideoManagerService
    public void setVideo(a.C0673a c0673a, int i, com.xunmeng.pinduoduo.goods.service.video.a.a aVar) {
        if (c0673a != null && aVar != null) {
            aVar.k(c0673a, i);
        }
    }
}
