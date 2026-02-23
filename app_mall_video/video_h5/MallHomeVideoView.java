package com.xunmeng.pinduoduo.app_mall_video.video_h5;

import android.content.Context;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_mall_video.view.PddH5NativeVideoLayout;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MallHomeVideoView extends H5VideoView {
    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.H5VideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public void ah(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726i", "0");
        if (!an()) {
            return;
        }
        ap(z);
        if (this.aM != null) {
            this.aM.setImageResource(R.drawable.pdd_res_0x7f070561);
        }
        if (this.o != null) {
            this.aW = this.o.l();
        }
        if (!this.aU) {
            if (!this.bf) {
                this.aP.setVisibility(0);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.aS, 8);
            this.aL.setVisibility(8);
        } else {
            if (this.aL.getVisibility() != 0) {
                this.aL.setVisibility(0);
            }
            if (this.aS.getVisibility() != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.aS, 0);
            }
            if (this.aN.getVisibility() != 0) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.aN, 0);
            }
        }
        bp("H5NativeVideoPause");
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.H5VideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public boolean b() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000725T", "0");
        if (aq()) {
            return false;
        }
        ao();
        if (this.aZ) {
            if (this.aP != null) {
                this.aP.setVisibility(8);
            }
            if (this.aR != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.aR, 8);
            }
        }
        this.aY = false;
        if (this.aM != null) {
            this.aM.setImageResource(R.drawable.pdd_res_0x7f070560);
        }
        if (!this.bd) {
            if (this.aV || s()) {
                aB(this.aT);
            }
        } else {
            aC();
        }
        this.bd = true;
        bp("H5NativeVideoPlay");
        return true;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.H5VideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.e.b
    public void n() {
        if (!this.aZ) {
            this.aZ = true;
            if (this.aP != null) {
                this.aP.setVisibility(8);
            }
            if (this.aR != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.aR, 8);
            }
        }
    }

    public MallHomeVideoView(Context context, String str, boolean z, boolean z2, int i, PddH5NativeVideoLayout pddH5NativeVideoLayout, int i2, boolean z3) {
        super(context, str, z, z2, i, pddH5NativeVideoLayout, i2, z3);
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.H5VideoView
    protected int getLayout() {
        return R.layout.pdd_res_0x7f0c034f;
    }
}
