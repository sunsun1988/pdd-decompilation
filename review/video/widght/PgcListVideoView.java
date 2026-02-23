package com.xunmeng.pinduoduo.review.video.widght;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.i;
import com.aimi.android.common.util.j;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.review.utils.t;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class PgcListVideoView extends BaseVideoView {
    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    public boolean B() {
        if (TextUtils.equals(j.f1120a, i.a())) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074Fm", "0");
            if (this.k) {
                ActivityToastUtil.showActivityToast(x.d(this.f19902a), ImString.getString((int) R.string.app_review_load_video_failed));
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    protected void C(boolean z) {
        if (z) {
            this.e.setBackgroundResource(R.drawable.pdd_res_0x7f07039a);
            t.j(this.e, ImString.getString((int) R.string.app_review_stop_icon_desc));
            return;
        }
        this.e.setBackgroundResource(R.drawable.pdd_res_0x7f07039d);
        t.j(this.e, ImString.getString((int) R.string.app_review_play_icon_desc));
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    protected void D(boolean z) {
        if (z) {
            this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070394);
            t.j(this.f, ImString.getString((int) R.string.app_review_close_mute_icon_desc));
            return;
        }
        this.f.setBackgroundResource(R.drawable.pdd_res_0x7f070397);
        t.j(this.f, ImString.getString((int) R.string.app_review_mute_icon_desc));
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    public void E(int i, Bundle bundle) {
        Logger.logI("PgcListVideoView", "Something went wrong when playing video with error code : " + i, "0");
        p();
        x();
        l.U(this.d, 0);
        if (this.k) {
            ActivityToastUtil.showActivityToast(x.d(this.f19902a), ImString.getString((int) R.string.app_review_load_video_failed));
        }
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    public void F(int i, Bundle bundle) {
        if (i == 1002) {
            t();
        } else if (i == 1001) {
            p();
        }
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    protected Transformation<Bitmap> getTransformation() {
        return new CenterCrop(this.f19902a);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        if (view == this.e) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074FJ", "0");
            if (this.m != null) {
                this.m.n(this.j, view);
            }
            v(!this.j, true);
        } else if (view == this.f) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074FK", "0");
            if (this.m != null) {
                this.m.o(this.i, view);
            }
            setMuteState(!this.i);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074FL", "0");
            if (this.m != null) {
                this.m.p(this.j, view);
            }
        }
    }

    public PgcListVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    public PgcListVideoView(Context context) {
        super(context);
    }

    public PgcListVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    protected int getDefaultCoverRes() {
        return R.color.pdd_res_0x7f0602b7;
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    protected int getLayoutRes() {
        return R.layout.pdd_res_0x7f0c0453;
    }

    @Override // com.xunmeng.pinduoduo.review.video.widght.BaseVideoView
    protected String getLogTag() {
        return "PgcListVideoView";
    }
}
