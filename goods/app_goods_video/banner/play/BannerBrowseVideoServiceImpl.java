package com.xunmeng.pinduoduo.goods.app_goods_video.banner.play;

import android.support.v4.view.ViewPager;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class BannerBrowseVideoServiceImpl implements IBannerBrowseVideoService {
    private a mBrowseVideoHolder;
    private String mVideoUrl;
    private boolean shouldPlayBtnCenter = false;
    private int mAudioFocusPriority = -1;

    private void removeChildViewSafe(View view) {
        if (view != null && (view.getParent() instanceof ViewGroup)) {
            ((ViewGroup) view.getParent()).removeView(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void initVideoData(String str) {
        if (str == null) {
            return;
        }
        this.mVideoUrl = str;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public View initVideoView(ViewGroup viewGroup, BaseActivity baseActivity, ViewPager viewPager, int i) {
        if (viewGroup != null && viewPager != null) {
            if (this.mBrowseVideoHolder == null) {
                com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("IBannerBrowseVideoService", "setVideo, new BannerBrowseVideoHolder");
                a aVar = new a(viewGroup, baseActivity, viewPager, this.mVideoUrl, i, this.shouldPlayBtnCenter);
                this.mBrowseVideoHolder = aVar;
                aVar.c = this.mAudioFocusPriority;
            }
            View view = this.mBrowseVideoHolder.f15632a;
            if (view != null && view.getParent() != null) {
                com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("IBannerBrowseVideoService", "setVideo, addView");
                View e = this.mBrowseVideoHolder.e();
                removeChildViewSafe(e);
                FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
                frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -2));
                frameLayout.addView(e);
                a aVar2 = this.mBrowseVideoHolder;
                if (aVar2 != null) {
                    aVar2.f15632a = frameLayout;
                }
                return frameLayout;
            }
            return view;
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void onFragmentPause() {
        if (this.mBrowseVideoHolder != null) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("IBannerBrowseVideoService", "onFragmentPause");
            this.mBrowseVideoHolder.j();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void onFragmentResume() {
        if (this.mBrowseVideoHolder != null) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a("IBannerBrowseVideoService", "onFragmentResume");
            this.mBrowseVideoHolder.i();
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void release() {
        a aVar = this.mBrowseVideoHolder;
        if (aVar != null) {
            aVar.k();
            return;
        }
        com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.a u = com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.a.u();
        if (u != null) {
            u.e--;
            if (u.e > 0) {
                Logger.logI("GoodsDetail.BannerBrowseVideoServiceImpl", "release, overZero, mBrowseVideoController.getUsePageCount() = " + u.e, "0");
            } else {
                u.o();
                Logger.logI("GoodsDetail.BannerBrowseVideoServiceImpl", "release, isZero, mBrowseVideoController.getUsePageCount() = " + u.e, "0");
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073zC", "0");
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void setAudioFocusPriority(int i) {
        a aVar = this.mBrowseVideoHolder;
        if (aVar != null) {
            aVar.c = i;
        }
        this.mAudioFocusPriority = i;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void setVideo(int i) {
        a aVar = this.mBrowseVideoHolder;
        if (aVar != null) {
            aVar.f(i);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void setVideoResult(BaseActivity baseActivity) {
        a aVar = this.mBrowseVideoHolder;
        if (aVar != null) {
            aVar.n(baseActivity);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.IBannerBrowseVideoService
    public void setPlayBtnCenter(boolean z) {
        this.shouldPlayBtnCenter = z;
    }
}
