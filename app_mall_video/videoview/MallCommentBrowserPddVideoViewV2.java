package com.xunmeng.pinduoduo.app_mall_video.videoview;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.common.util.j;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* loaded from: classes3.dex */
public class MallCommentBrowserPddVideoViewV2 extends BaseH5LegoVideoView implements MessageReceiver {

    /* renamed from: a  reason: collision with root package name */
    long f7602a;
    private com.xunmeng.pinduoduo.app_mall_video.e.d aV;
    private boolean aW;

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void ai(int i) {
        if (i != 0) {
            if (i == 1) {
                this.F = false;
                aD(this.aV, false);
                return;
            }
            return;
        }
        this.F = true;
        aD(this.aV, true);
    }

    public MallCommentBrowserPddVideoViewV2(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, new HashMap());
    }

    private void aX(boolean z) {
        int i;
        int i2;
        if (this.B == null) {
            return;
        }
        ImageView imageView = this.B;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        l.U(imageView, i);
        ImageView imageView2 = this.B;
        if (this.G) {
            i2 = R.drawable.pdd_res_0x7f070473;
        } else {
            i2 = R.drawable.pdd_res_0x7f07046f;
        }
        imageView2.setBackgroundResource(i2);
    }

    public boolean aJ() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727J", "0");
        this.aW = false;
        if (this.R && av()) {
            if (this.o != null) {
                this.o.B();
            }
            ao();
            as(this.G);
            aX(true);
            if (this.o != null) {
                this.o.u(0);
            }
            al();
            au();
            l.U(this.A, 8);
            aK();
            this.t.setBackgroundColor(-16777216);
            com.xunmeng.pinduoduo.app_mall_video.b.a.b(l.q(this));
            return true;
        }
        ToastUtil.showCustomToast("视频暂时无法播放");
        if (this.t != null) {
            this.t.setBackgroundColor(0);
        }
        Logger.logI("MallCommentBrowserPddVideoViewV2", "video error >>> videoPrepared: " + this.R + " url: " + getPlayingUrl() + " videoCoreManager: " + this.o, "0");
        return false;
    }

    public void aK() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728g", "0");
        if (this.aV != null) {
            ai(0);
            return;
        }
        com.xunmeng.pinduoduo.app_mall_video.a.b bVar = new com.xunmeng.pinduoduo.app_mall_video.a.b(this.ac);
        this.aV = bVar;
        setMediaController(bVar);
        ai(0);
    }

    public void aL() {
        Logger.logI("MallCommentBrowserPddVideoViewV2", "failBack url： " + getPlayingUrl(), "0");
        if (!this.s) {
            this.s = true;
            aL();
            Logger.logI(com.pushsdk.a.d, "\u0005\u000728U", "0");
            return;
        }
        ToastUtil.showCustomToast("视频加载失败，请检查网络重试");
        this.P = 5;
        this.Q = 2;
        aj(this.w);
        au();
        aX(false);
        ai(1);
        if (this.A != null) {
            l.U(this.A, 0);
        }
        aC();
        this.R = false;
        this.S = false;
        this.s = false;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void ae() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726E", "0");
        this.s = true;
        this.f7602a = System.currentTimeMillis();
        this.ab = 5;
        if (this.o != null) {
            this.t = (FrameLayout) this.o.w(R.layout.pdd_res_0x7f0c034d, this);
        }
        this.u = (FrameLayout) findViewById(R.id.pdd_res_0x7f09078f);
        this.v = (ImageView) findViewById(R.id.pdd_res_0x7f090c77);
        this.z = (ImageView) findViewById(R.id.pdd_res_0x7f090c76);
        this.A = (ImageView) findViewById(R.id.pdd_res_0x7f090c72);
        this.B = (ImageView) findViewById(R.id.pdd_res_0x7f090c6f);
        if (this.t != null) {
            this.t.setBackgroundColor(this.E);
        }
        if (this.A != null) {
            this.A.setOnClickListener(this);
        }
        if (this.B != null) {
            this.B.setOnClickListener(this);
        }
        MessageCenter.getInstance().register(this, Arrays.asList(BotMessageConstants.NETWORK_STATUS_CHANGE, "MESSAGE_BROWSER_VIDEO_START", "MESSAGE_BROWSER_VIDEO_RELEASE"));
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public void ah(boolean z) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727P", "0");
        this.aW = true;
        if (this.R && av()) {
            aj(this.w);
            ap(z);
            if (this.A != null) {
                l.U(this.A, 0);
            }
            aC();
            ai(1);
            aX(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void aj(String str) {
        if (am(this.ac) && this.v != null && !this.x && !TextUtils.isEmpty(str)) {
            this.v.setScaleType(ImageView.ScaleType.FIT_CENTER);
            GlideUtils.Listener listener = new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_mall_video.videoview.MallCommentBrowserPddVideoViewV2.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    if (exc != null) {
                        Logger.logI("MallCommentBrowserPddVideoViewV2", "showThumbImageView Exception :" + l.s(exc), "0");
                    }
                    MallCommentBrowserPddVideoViewV2.this.x = false;
                    if (MallCommentBrowserPddVideoViewV2.this.v != null) {
                        l.U(MallCommentBrowserPddVideoViewV2.this.v, 4);
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    MallCommentBrowserPddVideoViewV2.this.x = true;
                    if (MallCommentBrowserPddVideoViewV2.this.v != null) {
                        if (MallCommentBrowserPddVideoViewV2.this.aq()) {
                            l.U(MallCommentBrowserPddVideoViewV2.this.v, 4);
                        } else {
                            l.U(MallCommentBrowserPddVideoViewV2.this.v, 0);
                        }
                    }
                    return false;
                }
            };
            com.bumptech.glide.a.a aVar = null;
            Iterator V = l.V(GlideUtils.getMemoryCacheInfoList(this.ac, str, 2));
            while (V.hasNext()) {
                com.bumptech.glide.a.a aVar2 = (com.bumptech.glide.a.a) V.next();
                if (aVar2.b() != aVar2.c()) {
                    aVar = aVar2;
                }
            }
            if (aVar != null && aVar.a()) {
                GlideUtils.with(this.ac).load(aVar.e()).override(aVar.b(), aVar.c()).transform(new d(aVar.d())).diskCache(DiskCacheStrategy.SOURCE).listener(listener).build().into(this.v);
            } else {
                GlideUtils.with(this.ac).load(str).fitCenter().fade().diskCache(DiskCacheStrategy.SOURCE).listener(listener).build().into(this.v);
            }
        } else if (this.v != null) {
            this.v.setScaleType(ImageView.ScaleType.FIT_CENTER);
            l.U(this.v, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public boolean aq() {
        if (this.R && an() && this.o.n()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public void aw() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000728n", "0");
        super.aw();
        com.xunmeng.pinduoduo.app_mall_video.e.d dVar = this.aV;
        if (dVar != null) {
            dVar.m();
        }
        MessageCenter.getInstance().unregister(this);
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void e() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726J", "0");
        this.P = 2;
        this.R = true;
        this.S = false;
        aC();
        if (!this.aW) {
            aJ();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void f() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727b", "0");
        if (this.o != null) {
            this.o.m(0);
            this.o.i();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.e.b
    public void g() {
        if (this.P == 3) {
            aB(this.t);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public Pair<String, String> getBusinessInfo() {
        return new Pair<>("business_info_base_browser", "*");
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.e.b
    public void h() {
        if (this.P == 3) {
            ai(0);
        }
        aC();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void j() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000727c", "0");
        this.P = -1;
        this.R = false;
        this.S = false;
        aL();
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        int i = l.i(str);
        if (i != -1763222348) {
            if (i != -1542372273) {
                if (i == -1443605460 && l.R(str, BotMessageConstants.NETWORK_STATUS_CHANGE)) {
                    c = 0;
                }
                c = 65535;
            } else {
                if (l.R(str, "MESSAGE_BROWSER_VIDEO_START")) {
                    c = 1;
                }
                c = 65535;
            }
        } else {
            if (l.R(str, "MESSAGE_BROWSER_VIDEO_RELEASE")) {
                c = 2;
            }
            c = 65535;
        }
        if (c != 0) {
            if (c != 1) {
                if (c == 2 && Build.VERSION.SDK_INT >= 19) {
                    isAttachedToWindow();
                    if (message0.payload.optLong("release_time") > this.f7602a) {
                        aw();
                        return;
                    }
                    return;
                }
                return;
            } else if (message0.payload.optInt("identify") == l.q(this)) {
                return;
            } else {
                if (aq()) {
                    ah(true);
                }
                ai(1);
                return;
            }
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u0007269", "0");
        if (aq()) {
            b();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void setMediaController(com.xunmeng.pinduoduo.app_mall_video.e.d dVar) {
        if (dVar != null && this.o != null) {
            dVar.l(this);
            View view = null;
            if (getContext() instanceof Activity) {
                ViewGroup viewGroup = (ViewGroup) ((Activity) getContext()).getWindow().getDecorView().findViewById(16908290);
                if (viewGroup != null) {
                    view = viewGroup.getChildAt(0);
                }
            } else {
                view = this;
            }
            dVar.j(view);
            dVar.k(false);
            dVar.i();
        }
    }

    public MallCommentBrowserPddVideoViewV2(Context context, AttributeSet attributeSet, Map<String, Object> map) {
        super(context, attributeSet, map);
        this.aW = false;
    }

    public void aM(String str, boolean z) {
        ax(str);
        com.xunmeng.pinduoduo.app_mall_video.e.d dVar = this.aV;
        if (dVar != null) {
            dVar.i();
        }
        this.G = true;
        if (z) {
            this.w = null;
            this.x = false;
            if (this.v != null) {
                GlideUtils.clear(this.v);
                this.v.setImageDrawable(null);
            }
        }
    }

    public void aN() {
        if (aq()) {
            return;
        }
        this.aW = false;
        b();
    }

    public void b() {
        if (l.R("NON_NETWORK", j.c(getContext()))) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u000727g", "0");
            ToastUtil.showCustomToast("视频播放失败，请检查网络");
            if (this.A != null) {
                l.U(this.A, 0);
            }
            ah(true);
        } else if (!av()) {
        } else {
            if (!this.R) {
                setVideoPath(getPlayingUrl());
                if (this.A != null) {
                    l.U(this.A, 8);
                }
                aB(this.t);
            } else if (!this.aW) {
                aJ();
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f090c72) {
            b();
            if (this.aa != null) {
                this.aa.a();
            }
        } else if (id == R.id.pdd_res_0x7f090c6f) {
            as(!this.G);
            aX(true);
        }
    }
}
