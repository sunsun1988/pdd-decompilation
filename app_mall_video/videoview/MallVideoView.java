package com.xunmeng.pinduoduo.app_mall_video.videoview;

import android.content.Context;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.common.util.j;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class MallVideoView extends BaseH5LegoVideoView implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    protected ImageView f7604a;
    private boolean aS;
    protected ImageView b;

    public void aJ() {
        this.aS = true;
        if (this.o != null) {
            this.o.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aQ(View view) {
        setMute(true);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aR(View view) {
        setMute(false);
    }

    public void aL(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726I", "0");
        if (z) {
            setMute(this.G);
            return;
        }
        ImageView imageView = this.f7604a;
        if (imageView != null) {
            l.U(imageView, 4);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            l.U(imageView2, 4);
        }
    }

    public void aM() {
        ImageView imageView = this.f7604a;
        if (imageView != null) {
            l.U(imageView, 8);
            this.f7604a = null;
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            l.U(imageView2, 8);
            this.b = null;
        }
    }

    public boolean aO() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727e", "0");
        if (this.R && av()) {
            ao();
            as(this.G);
            if (this.o != null) {
                this.o.u(0);
            }
            if (this.t != null) {
                this.t.setBackgroundColor(-16777216);
                return true;
            }
            return true;
        }
        ToastUtil.showCustomToast(ImString.get(R.string.app_video_play_error));
        if (this.t != null) {
            this.t.setBackgroundColor(-16777216);
        }
        Logger.logI("Mall.MallVideoView", "video error >>> videoPrepared: " + this.R + " url: " + getPlayingUrl() + " videoCoreManager: " + this.o, "0");
        return false;
    }

    public void aP() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727M", "0");
        if (l.R("NON_NETWORK", j.c(getContext()))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728k", "0");
            ToastUtil.showCustomToast(ImString.get(R.string.app_video_change_network));
            aL(false);
            aN(true);
            ah(true);
            return;
        }
        if (!j.j(this.ac)) {
            ToastUtil.showCustomToast(ImString.get(R.string.app_video_network_mobile_toast));
        }
        if (!av()) {
            return;
        }
        if (!this.R) {
            setVideoPath(getPlayingUrl());
            aB(this.t);
            return;
        }
        aO();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void ae() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726G", "0");
        if (this.o != null) {
            this.t = (FrameLayout) this.o.w(R.layout.pdd_res_0x7f0c06e2, this);
        }
        if (this.t != null) {
            this.f7604a = (ImageView) this.t.findViewById(R.id.pdd_res_0x7f09105d);
            this.b = (ImageView) this.t.findViewById(R.id.pdd_res_0x7f09105e);
        }
        ImageView imageView = this.f7604a;
        if (imageView != null) {
            imageView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_mall_video.videoview.a

                /* renamed from: a  reason: collision with root package name */
                private final MallVideoView f7606a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7606a.aR(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7606a = this;
                }
            });
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.app_mall_video.videoview.b

                /* renamed from: a  reason: collision with root package name */
                private final MallVideoView f7607a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f7607a.aQ(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7607a = this;
                }
            });
        }
        MessageCenter.getInstance().register(this, BotMessageConstants.NETWORK_STATUS_CHANGE);
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public void aw() {
        Logger.logI("Mall.MallVideoView", "[release] hasPrepare:" + aG(), "0");
        if (aG()) {
            MessageCenter.getInstance().unregister(this, BotMessageConstants.NETWORK_STATUS_CHANGE);
            super.aw();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728Y", "0");
        this.P = 2;
        this.R = true;
        this.S = false;
        aC();
        aO();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728Z", "0");
        if (!this.aS) {
            setVisibility(4);
            aN(true);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.e.b
    public void g() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000729G", "0");
        if (this.P == 3) {
            aB(this.t);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public Pair<String, String> getBusinessInfo() {
        return new Pair<>(PlayConstant.BUSINESS_ID.PDD_MALL.value, "*");
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        if (l.i(str) == -1443605460 && l.R(str, BotMessageConstants.NETWORK_STATUS_CHANGE)) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00072al", "0");
            if (aq()) {
                aP();
            }
        }
    }

    public void setMute(boolean z) {
        int i;
        ImageView imageView = this.f7604a;
        int i2 = 0;
        if (imageView != null) {
            if (z) {
                i = 0;
            } else {
                i = 4;
            }
            l.U(imageView, i);
        }
        ImageView imageView2 = this.b;
        if (imageView2 != null) {
            if (z) {
                i2 = 4;
            }
            l.U(imageView2, i2);
        }
        as(z);
    }

    public void aK(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setVideoUrl(str);
        setVideoPath(str);
        setMute(true);
    }

    public void aN(boolean z) {
        int i;
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) parent;
            View childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
            if (childAt != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 4;
                }
                l.T(childAt, i);
            }
        }
    }

    public MallVideoView(Context context) {
        super(context);
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public void ah(boolean z) {
        ap(z);
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void ai(int i) {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.e.b
    public void h() {
        aC();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void j() {
    }
}
