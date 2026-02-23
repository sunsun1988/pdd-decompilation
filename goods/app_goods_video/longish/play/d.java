package com.xunmeng.pinduoduo.goods.app_goods_video.longish.play;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.i;
import com.aimi.android.common.util.j;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.playcontrol.data.PlayConstant;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener;
import com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingViewHolder;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.VideoFrameLayout;
import com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.b;
import com.xunmeng.pinduoduo.goods.service.video.a.a;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends com.xunmeng.pinduoduo.goods.service.video.a.a implements View.OnClickListener, MessageReceiver, VideoFrameLayout.a, b.InterfaceC0655b, PddHandler.e {
    private final VideoFrameLayout A;
    private final ImageView B;
    private final ImageView C;
    private final ImageView D;
    private final ImageView E;
    private final View F;
    private final IconSVGView G;
    private LoadingViewHolder H;
    private View I;
    private final b J;
    private final c K;
    private boolean L;
    private a.C0673a M;
    private String N;
    private String O;
    private boolean P;
    private boolean Q;
    private boolean R;
    private boolean S;
    private boolean T;
    private final LayoutInflater U;
    private boolean V;
    private final PddHandler W;
    private int X;
    private IPlayEventListener Y;
    private IPlayErrorListener Z;
    private final int[] aa;
    private int ab;
    private int ac;
    private int ad;
    private int ae;
    private int af;
    private int ag;
    private boolean ah;
    public final String c;
    public final ImageView d;
    public boolean e;
    public boolean f;
    public boolean g;
    public int h;
    private final a y;
    private final ViewGroup z;

    private void aj() {
        this.Q = false;
        this.R = false;
        this.P = false;
        this.f = false;
        this.S = false;
        ai("reset_state");
    }

    private void al() {
        this.f = true;
        this.S = false;
        l(this.g);
        this.y.l();
        this.A.setWindowListener(this);
        this.J.p(this.z);
        this.K.k(this.z);
        ai("start_video");
        Message0 message0 = new Message0("MESSAGE_GOODS_LONG_VIDEO_START");
        message0.put("identify", Integer.valueOf(l.q(this)));
        MessageCenter.getInstance().send(message0);
    }

    @Override // com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.b.InterfaceC0655b
    public void b() {
        this.ah = true;
    }

    public void m() {
        this.T = false;
    }

    public void n() {
        this.T = true;
        o();
    }

    public void o() {
        this.S = true;
        this.y.m();
        ai("pause_video");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(int i, Bundle bundle) {
        switch (i) {
            case 1001:
                String str = this.c;
                Logger.logI(str, "PlayEventListener, eventType = " + i + ", mVideoUrl = " + this.N, "0");
                at();
                this.P = true;
                if (this.R) {
                    aq();
                    if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.a()) {
                        if (!this.T) {
                            al();
                            return;
                        }
                        return;
                    }
                    al();
                    return;
                }
                return;
            case 1002:
                String str2 = this.c;
                Logger.logI(str2, "PlayEventListener, eventType = " + i + ", mVideoUrl = " + this.N, "0");
                this.Q = true;
                if (this.f && !this.S) {
                    l.U(this.d, 8);
                    return;
                }
                return;
            case 1003:
                String str3 = this.c;
                Logger.logI(str3, "PlayEventListener, eventType = " + i + ", mVideoUrl = " + this.N, "0");
                aj();
                this.y.n();
                this.y.k();
                return;
            default:
                return;
        }
    }

    private void ai(String str) {
        if (this.W.hasMessages(0)) {
            this.W.removeMessages(0);
        }
        char c = 65535;
        switch (l.i(str)) {
            case -1521030562:
                if (l.R(str, "start_video")) {
                    c = 1;
                    break;
                }
                break;
            case -1460548366:
                if (l.R(str, "pause_video")) {
                    c = 2;
                    break;
                }
                break;
            case -573917202:
                if (l.R(str, "playing_touch")) {
                    c = 3;
                    break;
                }
                break;
            case -429929055:
                if (l.R(str, "reset_state")) {
                    c = 0;
                    break;
                }
                break;
        }
        if (c != 0) {
            if (c != 1) {
                if (c != 2) {
                    if (c == 3) {
                        am();
                        this.J.j();
                        this.K.h();
                        l.U(this.C, 0);
                        this.W.sendEmptyMessageDelayed("LongVideoHolder#showStateView#PLAYING_TOUCH", 0, 3000L);
                        return;
                    }
                    return;
                }
                l.U(this.B, 0);
                l.U(this.C, 8);
                return;
            }
            if (this.Q) {
                l.U(this.d, 8);
            }
            l.U(this.B, 8);
            l.U(this.C, 8);
            am();
            this.J.j();
            this.K.h();
            this.W.sendEmptyMessageDelayed("LongVideoHolder#showStateView#VIDEO_START", 0, 3000L);
            return;
        }
        l.U(this.B, 0);
        l.U(this.C, 8);
        if (this.e) {
            l.U(this.d, 0);
        }
        an();
        this.J.k();
        this.K.h();
    }

    private void ak(a.C0673a c0673a, int i, int i2) {
        if (c0673a == this.M && this.e) {
            l.U(this.d, 0);
            return;
        }
        final String str = c0673a.b;
        if (!TextUtils.isEmpty(str)) {
            final Context context = this.d.getContext();
            GlideUtils.with(context).load(str).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).decodeDesiredSize(i, i2).fade().diskCacheStrategy(DiskCacheStrategy.SOURCE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.d.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    if (!x.b(context)) {
                        return false;
                    }
                    String str2 = d.this.c;
                    Logger.logE(str2, "showThumbImageView, imageUrl = " + str + ", exception =" + exc, "0");
                    d.this.e = false;
                    l.U(d.this.d, 8);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    int i3;
                    if (!x.b(context)) {
                        return false;
                    }
                    d.this.e = true;
                    ImageView imageView = d.this.d;
                    if (d.this.f) {
                        i3 = 8;
                    } else {
                        i3 = 0;
                    }
                    l.U(imageView, i3);
                    return false;
                }
            }).into(this.d);
        }
    }

    private void am() {
        l.T(this.F, 0);
    }

    private void an() {
        l.T(this.F, 8);
    }

    private void ao() {
        if (this.g) {
            this.E.setImageResource(R.drawable.pdd_res_0x7f070472);
            com.xunmeng.pinduoduo.goods.app_goods_video.b.c.a(this.E, ImString.getString((int) R.string.app_goods_video_close_mute_icon_desc));
            return;
        }
        this.E.setImageResource(R.drawable.pdd_res_0x7f07046e);
        com.xunmeng.pinduoduo.goods.app_goods_video.b.c.a(this.E, ImString.getString((int) R.string.app_goods_video_mute_icon_desc));
    }

    private View ar() {
        if (this.I == null) {
            View inflate = this.U.inflate(R.layout.pdd_res_0x7f0c028c, this.z, false);
            this.I = inflate;
            this.z.addView(inflate);
            View findViewById = this.z.findViewById(R.id.pdd_res_0x7f0918d3);
            if (findViewById != null) {
                findViewById.setOnClickListener(this);
            }
        }
        return this.I;
    }

    private LoadingViewHolder au() {
        if (this.H == null) {
            this.H = new LoadingViewHolder();
        }
        return this.H;
    }

    private int av() {
        if (this.X == 0) {
            this.X = ScreenUtil.getDisplayWidth(this.itemView.getContext());
        }
        return this.X;
    }

    @Override // com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.b.InterfaceC0655b
    public void a(boolean z) {
        String str = this.c;
        Logger.logI(str, "onFullScreen(), fullScreen = " + z + ", mFullScreenMovedCount = " + this.ag, "0");
        this.L = z;
        this.ah = false;
        this.z.setBackgroundColor(-16777216);
        if (this.L) {
            l.U(this.D, 0);
            this.G.setText("\ue8d8");
            com.xunmeng.pinduoduo.goods.app_goods_video.b.c.a(this.G, ImString.getString((int) R.string.app_goods_video_exit_full_screen_icon_desc));
            return;
        }
        this.ag = 2;
        l.U(this.D, 8);
        this.G.setText("\ue8d9");
        com.xunmeng.pinduoduo.goods.app_goods_video.b.c.a(this.G, ImString.getString((int) R.string.app_goods_video_full_screen_icon_desc));
    }

    @Override // com.xunmeng.pinduoduo.threadpool.PddHandler.e
    public void handleMessage(Message message) {
        if (message.what == 0) {
            if (this.W.hasMessages(0)) {
                this.W.removeMessages(0);
            }
            com.xunmeng.pinduoduo.goods.utils.b.j(this.C, 8);
            an();
            this.J.k();
            if (this.f && !this.S) {
                this.K.g();
            }
        }
    }

    public boolean j() {
        if (this.f && !this.S) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.goods.service.video.a.a
    public void k(a.C0673a c0673a, int i) {
        int i2;
        if (c0673a == null) {
            return;
        }
        String str = this.c;
        com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a(str, "setVideo, mEntity = " + this.M);
        if (c0673a.equals(this.M)) {
            return;
        }
        int av = av();
        if (c0673a.e > 0 && c0673a.d > 0) {
            i2 = (c0673a.e * av) / c0673a.d;
        } else {
            i2 = 0;
        }
        ViewGroup.LayoutParams layoutParams = this.z.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = av;
            layoutParams.height = i2;
            this.z.setLayoutParams(layoutParams);
        } else {
            Logger.logE(this.c, "\u0005\u00073zq", "0");
        }
        aj();
        ak(c0673a, av, i2);
        this.M = c0673a;
        if (this.f) {
            this.y.n();
        }
        this.O = c0673a.c;
        if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.f()) {
            this.N = a.x(this.O);
        } else {
            this.N = a.w(this.O);
        }
        this.y.d = this.h;
        this.y.g(this.N, av, i2, PlayConstant.BUSINESS_ID.GOODS_DETAIL.value, PlayConstant.SUB_BUSINESS_ID.DETAIL_VIDEO.value);
        this.y.h(p());
        this.y.i(q());
    }

    public void l(boolean z) {
        this.g = z;
        this.y.j(z);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c;
        String str = message0.name;
        if (l.i(str) == 1879187535 && l.R(str, BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW)) {
            c = 0;
        } else {
            c = 65535;
        }
        if (c == 0) {
            if (message0.payload.optBoolean("show")) {
                if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.b() && !this.V) {
                    return;
                }
                this.V = false;
                if (com.xunmeng.pinduoduo.goods.app_goods_video.a.b.i()) {
                    if (!this.T && this.f) {
                        al();
                    }
                } else if (this.f) {
                    al();
                }
            } else {
                if (j()) {
                    this.V = true;
                }
                o();
            }
            Logger.logI(this.c, "\u0005\u00073zb", "0");
        }
    }

    public IPlayEventListener p() {
        if (this.Y == null) {
            this.Y = new IPlayEventListener(this) { // from class: com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.e

                /* renamed from: a  reason: collision with root package name */
                private final d f15650a;

                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayEventListener
                public void onPlayerEvent(int i, Bundle bundle) {
                    this.f15650a.x(i, bundle);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15650a = this;
                }
            };
        }
        return this.Y;
    }

    public IPlayErrorListener q() {
        if (this.Z == null) {
            this.Z = new IPlayErrorListener(this) { // from class: com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.f

                /* renamed from: a  reason: collision with root package name */
                private final d f15651a;

                @Override // com.xunmeng.pdd_av_foundation.playcontrol.listener.IPlayErrorListener
                public void onError(int i, Bundle bundle) {
                    this.f15651a.w(i, bundle);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15651a = this;
                }
            };
        }
        return this.Z;
    }

    public boolean r() {
        if (this.L) {
            this.J.o();
            return true;
        }
        return false;
    }

    public void s() {
        if (this.f && !this.S && !this.L) {
            this.A.getLocationOnScreen(this.aa);
            String str = this.c;
            Logger.logD(str, "onScroller(), mPos[0] = " + l.b(this.aa, 0) + ", mPos[1] = " + l.b(this.aa, 1), "0");
            if (l.b(this.aa, 1) <= 0) {
                if (this.ab <= 0) {
                    this.ab = this.A.getBottom();
                }
                String str2 = this.c;
                Logger.logD(str2, "onScroller(), mItemViewHeight = " + this.ab, "0");
                if (this.ab > 0) {
                    if (this.ac <= 0) {
                        this.ac = ScreenUtil.dip2px(50.0f);
                    }
                    if (this.ad <= 0) {
                        this.ad = ScreenUtil.getStatusBarHeight(this.A.getContext());
                    }
                    if (Math.abs(l.b(this.aa, 1)) >= (this.ab - this.ad) - this.ac) {
                        o();
                    }
                }
            }
            if (this.af <= 0) {
                this.af = ScreenUtil.getDisplayHeight(this.A.getContext());
            }
            if (this.ae <= 0) {
                this.ae = ScreenUtil.dip2px(54.0f);
            }
            if (l.b(this.aa, 1) >= this.af - this.ae) {
                o();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.app_goods_video.longish.play.VideoFrameLayout.a
    public void t(int i) {
        Logger.logI(this.c, "onWindowVisibilityChanged(), visibility = " + i + ", mOnTranslateToFullScreen = " + this.ah + ", mIsFullScreen = " + this.L + ", mFullScreenMovedCount = " + this.ag, "0");
        if (!this.ah && !this.L && this.ag <= 0) {
            if ((i == 4 || i == 8) && this.f) {
                o();
                return;
            }
            return;
        }
        this.ag--;
    }

    public void u() {
        this.y.o();
        this.J.l();
        v(x.d(this.z.getContext()));
        this.K.i();
        MessageCenter.getInstance().unregister(this, BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW);
    }

    public void v(Activity activity) {
        boolean z;
        if (!this.L) {
            com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a(this.c, "checkAndResetLandScreen(), mIsFullScreen is false");
        } else if (activity == null) {
            Logger.logE(this.c, "\u0005\u00073zP", "0");
        } else {
            if (com.xunmeng.pinduoduo.goods.app_goods_video.b.a.b(activity) == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Logger.logI(this.c, "\u0005\u00073zQ", "0");
                com.xunmeng.pinduoduo.goods.app_goods_video.b.a.a(activity, false);
                activity.setRequestedOrientation(1);
                Window window = activity.getWindow();
                if (window != null) {
                    window.clearFlags(TDnsSourceType.kDSourceSession);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void w(int i, Bundle bundle) {
        String str = this.c;
        Logger.logE(str, "PlayErrorListener, eventType = " + i + ", mVideoUrl = " + this.N, "0");
        this.P = false;
        at();
        if (this.R) {
            ap();
        }
    }

    public d(View view, LayoutInflater layoutInflater, Context context) {
        super(view);
        String str = "GoodsDetail.LongVideoHolder@" + l.q(this);
        this.c = str;
        this.S = false;
        this.g = false;
        this.h = -1;
        this.W = ThreadPool.getInstance().newMainHandler(ThreadBiz.Goods, this);
        this.aa = new int[2];
        this.ab = -1;
        this.ac = -1;
        this.ad = -1;
        this.ae = -1;
        this.af = -1;
        this.U = layoutInflater;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090793);
        this.z = viewGroup;
        VideoFrameLayout videoFrameLayout = (VideoFrameLayout) view.findViewById(R.id.pdd_res_0x7f090734);
        this.A = videoFrameLayout;
        this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b24);
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b23);
        this.B = imageView;
        ImageView imageView2 = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b22);
        this.C = imageView2;
        ImageView imageView3 = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b21);
        this.D = imageView3;
        ImageView imageView4 = (ImageView) view.findViewById(R.id.pdd_res_0x7f0908a7);
        this.E = imageView4;
        this.F = view.findViewById(R.id.pdd_res_0x7f091d02);
        IconSVGView iconSVGView = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090960);
        this.G = iconSVGView;
        viewGroup.setOnClickListener(this);
        imageView.setOnClickListener(this);
        imageView2.setOnClickListener(this);
        imageView3.setOnClickListener(this);
        imageView4.setOnClickListener(this);
        iconSVGView.setOnClickListener(this);
        com.xunmeng.pinduoduo.goods.app_goods_video.a.a.a(str, "create init");
        a aVar = new a(context, "business_info_goods_long_video");
        this.y = aVar;
        aVar.f(videoFrameLayout);
        b bVar = new b(context);
        this.J = bVar;
        bVar.c = this;
        bVar.f = aVar;
        c cVar = new c(context);
        this.K = cVar;
        cVar.c = aVar;
        MessageCenter.getInstance().register(this, BotMessageConstants.GOODS_DETAIL_DIALOG_SHOW);
    }

    private void ap() {
        l.T(ar(), 0);
    }

    private void aq() {
        l.T(ar(), 8);
    }

    private void as() {
        au().showLoading(this.z, com.pushsdk.a.d, LoadingType.MEDIA);
    }

    private void at() {
        au().hideLoading();
    }

    public static View i(ViewGroup viewGroup, LayoutInflater layoutInflater) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c028d, viewGroup, false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            Logger.logI(this.c, "\u0005\u00073zJ", "0");
        } else if (view == this.B) {
            Logger.logI(this.c, "\u0005\u00073zK", "0");
            this.R = true;
            Context context = this.B.getContext();
            if (this.P) {
                al();
            } else if (l.R(j.f1120a, i.a())) {
                String str = this.c;
                Logger.logI(str, "onClick(), checkNetStatus: " + j.f1120a, "0");
                ActivityToastUtil.showActivityToast(x.d(context), ImString.getString((int) R.string.app_goods_video_is_load_failed));
            } else {
                this.y.k();
                l.U(this.B, 8);
                as();
            }
            if (this.L) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).n().b(333408).h(BaseFragment.EXTRA_KEY_PUSH_URL, this.O).p();
            } else {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context).n().b(333403).h(BaseFragment.EXTRA_KEY_PUSH_URL, this.O).p();
            }
        } else if (view == this.C) {
            Logger.logI(this.c, "\u0005\u00073Av", "0");
            o();
            Context context2 = this.C.getContext();
            if (this.L) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context2).n().b(333409).p();
            } else {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(context2).n().b(333404).p();
            }
        } else if (view == this.D) {
            Logger.logI(this.c, "\u0005\u00073Az", "0");
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.D.getContext()).b(333413).n().p();
            this.J.o();
        } else if (view.getId() == R.id.pdd_res_0x7f0918d3) {
            Logger.logI(this.c, "\u0005\u00073An", "0");
            aq();
            as();
            this.y.k();
        } else if (view == this.z) {
            Logger.logI(this.c, "\u0005\u00073B9", "0");
            if (this.f && !this.S) {
                ai("playing_touch");
            }
        } else if (view == this.E) {
            Logger.logI(this.c, "\u0005\u00073Ba", "0");
            if (this.L) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(view.getContext()).b(333410).n().p();
            } else {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(view.getContext()).b(333405).n().p();
            }
            l(!this.g);
            ao();
        } else if (view == this.G) {
            Logger.logI(this.c, "\u0005\u00073By", "0");
            if (this.L) {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(view.getContext()).b(333411).n().p();
            } else {
                com.xunmeng.pinduoduo.goods.utils.track.b.b(view.getContext()).b(333406).n().p();
            }
            this.J.p(this.z);
            this.J.o();
        }
    }
}
