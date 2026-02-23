package com.xunmeng.pinduoduo.app_mall_video.videoview;

import android.content.Context;
import android.support.v4.util.Pair;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.util.j;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.playcontrol.control.IPlayController;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_mall_video.a.c;
import com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class NoteVideoViewV2 extends BaseH5LegoVideoView implements View.OnClickListener, c.a {
    private ViewStub bc;
    private View bd;
    private View be;
    private com.xunmeng.pinduoduo.app_mall_video.a.c bf;
    private TextView bg;
    private View bh;
    private boolean bi;
    private boolean bj;
    private Pair<String, String> bk;
    private com.xunmeng.pinduoduo.app_mall_video.c.a bl;
    private boolean bm;
    private boolean bn;
    private String bo;
    private Map<String, String> bp;

    public void aM() {
        this.P = 2;
        aj(this.w);
        if (this.A != null) {
            l.U(this.A, 0);
        }
        br(false);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void aU() {
        bq(false);
        ak();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void e() {
        this.P = 2;
        this.R = true;
        this.S = false;
        aC();
        aL();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void f() {
        this.bn = true;
        if (this.o != null) {
            com.xunmeng.pinduoduo.app_mall_video.d.d.a(this.ac, 3, this.bo, com.xunmeng.pinduoduo.app_mall_video.d.d.b(this.o.l(), this.o.k(), this.bp));
        }
        if (this.bi) {
            this.o.m(0);
            this.o.i();
        }
    }

    private void bq(boolean z) {
        if (z) {
            if (this.A != null) {
                l.U(this.A, 0);
            }
            br(true);
            at();
            if (this.z != null) {
                l.U(this.z, 0);
            }
        } else {
            if (this.A != null) {
                l.U(this.A, 8);
            }
            if (this.B != null) {
                l.U(this.B, 8);
            }
            if (this.z != null) {
                l.U(this.z, 8);
            }
            au();
            ak();
        }
        com.xunmeng.pinduoduo.app_mall_video.a.c cVar = this.bf;
        if (cVar != null) {
            cVar.u(z);
        }
    }

    private void br(boolean z) {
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
            i2 = R.drawable.pdd_res_0x7f070482;
        } else {
            i2 = R.drawable.pdd_res_0x7f070486;
        }
        imageView2.setBackgroundResource(i2);
    }

    private boolean bs() {
        boolean z;
        if (!this.bj) {
            return false;
        }
        if (!TextUtils.isEmpty(com.xunmeng.pdd_av_foundation.pddplayerkit.d.c.a().b(getPlayingUrl()))) {
            return true;
        }
        if (!j.j(getContext()) && !j.h(getContext()) && !j.g(getContext())) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            return false;
        }
        return true;
    }

    public void aJ() {
        if (this.z != null) {
            this.z.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (this.v != null) {
            this.v.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
        if (this.t != null) {
            this.t.setBackgroundColor(-16777216);
        }
        aK();
    }

    public void aK() {
        com.xunmeng.pinduoduo.app_mall_video.a.c cVar = this.bf;
        if (cVar != null) {
            cVar.s();
        }
        setMediaController(this.bf);
        ai(0);
    }

    public boolean aL() {
        if (this.ac == null || this.o.n()) {
            return false;
        }
        if (this.Q == 2) {
            ah(true);
            return false;
        }
        aO();
        return true;
    }

    public boolean aN() {
        int i;
        if (!this.R) {
            if (this.A != null) {
                l.U(this.A, 8);
            }
            setVideoPath(getPlayingUrl());
            aB(this.t);
            return false;
        }
        if (this.o != null) {
            Context context = this.ac;
            if (this.bn) {
                i = 0;
            } else {
                i = 2;
            }
            com.xunmeng.pinduoduo.app_mall_video.d.d.a(context, i, this.bo, com.xunmeng.pinduoduo.app_mall_video.d.d.b(this.o.l(), this.o.k(), this.bp));
        }
        ao();
        this.bn = false;
        if (this.bm) {
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Mall).postDelayed("NoteVideoViewV2#defaultPlay", new Runnable(this) { // from class: com.xunmeng.pinduoduo.app_mall_video.videoview.c

                /* renamed from: a  reason: collision with root package name */
                private final NoteVideoViewV2 f7608a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f7608a.aU();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f7608a = this;
                }
            }, 200L);
        }
        aK();
        return true;
    }

    public void aP() {
        if (this.A != null) {
            l.U(this.A, 8);
        }
        if (this.B != null) {
            l.U(this.B, 8);
        }
        if (aq()) {
            if (this.z != null) {
                l.U(this.z, 8);
            }
            ak();
        }
        View view = this.bd;
        if (view != null) {
            l.T(view, 8);
        }
        aS();
    }

    public void aS() {
        View view = this.be;
        if (view != null) {
            l.T(view, 8);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void ae() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u000726F", "0");
        this.t = (FrameLayout) this.o.w(R.layout.pdd_res_0x7f0c034b, this);
        this.B = (ImageView) this.t.findViewById(R.id.pdd_res_0x7f090c6f);
        this.A = (ImageView) this.t.findViewById(R.id.pdd_res_0x7f090c71);
        this.bc = (ViewStub) this.t.findViewById(R.id.pdd_res_0x7f091071);
        this.z = (ImageView) this.t.findViewById(R.id.pdd_res_0x7f090c76);
        this.v = (ImageView) this.t.findViewById(R.id.pdd_res_0x7f090c77);
        View findViewById = this.t.findViewById(R.id.pdd_res_0x7f09060d);
        this.be = findViewById;
        if (findViewById != null) {
            this.bg = (TextView) findViewById.findViewById(R.id.pdd_res_0x7f091aee);
        }
        this.u = (FrameLayout) this.t.findViewById(R.id.pdd_res_0x7f09078f);
        com.xunmeng.pinduoduo.app_mall_video.a.c cVar = new com.xunmeng.pinduoduo.app_mall_video.a.c(this.ac);
        this.bf = cVar;
        cVar.t(this);
        if (this.z != null) {
            this.z.setOnClickListener(this);
        }
        if (this.A != null) {
            this.A.setOnClickListener(this);
        }
        if (this.B != null) {
            this.B.setOnClickListener(this);
        }
        if (this.u != null) {
            this.u.setOnClickListener(this);
        }
        this.bg.setOnClickListener(this);
        this.Q = 1;
        this.bl = com.xunmeng.pinduoduo.app_mall_video.c.a.a();
        if (this.o.h() != null) {
            this.bh = this.o.h();
        }
        aJ();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public void ah(boolean z) {
        if (this.P == 4) {
            return;
        }
        ap(z);
        bq(true);
        if (this.o != null) {
            com.xunmeng.pinduoduo.app_mall_video.d.d.a(this.ac, 1, this.bo, com.xunmeng.pinduoduo.app_mall_video.d.d.b(this.o.l(), this.o.k(), this.bp));
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void ai(int i) {
        aD(this.bf, true);
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void aj(String str) {
        if (am(this.ac) && this.v != null && !this.x && !TextUtils.isEmpty(str)) {
            GlideUtils.with(this.ac).load(str).fade().diskCache(DiskCacheStrategy.SOURCE).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.app_mall_video.videoview.NoteVideoViewV2.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    if (exc != null) {
                        Logger.logI("NoteVideoViewV2", "showThumbImageView Exception :" + l.s(exc), "0");
                    }
                    NoteVideoViewV2.this.x = false;
                    if (NoteVideoViewV2.this.v != null) {
                        l.U(NoteVideoViewV2.this.v, 4);
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    NoteVideoViewV2.this.x = true;
                    if (NoteVideoViewV2.this.v != null) {
                        if (NoteVideoViewV2.this.aq()) {
                            l.U(NoteVideoViewV2.this.v, 4);
                        } else {
                            l.U(NoteVideoViewV2.this.v, 0);
                        }
                    }
                    return false;
                }
            }).build().into(this.v);
        } else if (this.v != null) {
            l.U(this.v, 0);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.video_h5.d
    public void aw() {
        if (this.o != null) {
            this.o.s();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.a.c.a
    public void b() {
        if (this.Q != 2) {
            aN();
            com.xunmeng.pinduoduo.app_mall_video.a.c cVar = this.bf;
            if (cVar != null) {
                cVar.v(cVar.w(), false);
                return;
            }
            return;
        }
        aQ();
        com.xunmeng.pinduoduo.app_mall_video.a.c cVar2 = this.bf;
        if (cVar2 != null) {
            cVar2.v(cVar2.w(), true);
        }
    }

    @Override // android.view.View
    protected void onVisibilityChanged(View view, int i) {
        if (i == 8) {
            ah(false);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void setMediaController(com.xunmeng.pinduoduo.app_mall_video.e.d dVar) {
        View view;
        if (dVar != null && this.o != null) {
            dVar.l(this);
            View h = this.o.h();
            if (h != null) {
                if (h.getParent() instanceof View) {
                    view = (View) h.getParent();
                } else {
                    view = this;
                }
                dVar.j(view);
                dVar.k(an());
                dVar.i();
            }
        }
    }

    public NoteVideoViewV2(Context context) {
        super(context);
        this.bi = true;
        this.bj = true;
        this.bm = false;
        this.bn = true;
        this.bp = new HashMap();
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.a.c.a
    public void a() {
        if (aq()) {
            ap(false);
        }
        aP();
    }

    public void aO() {
        if (!av()) {
            aR();
        } else if (!this.R) {
            setVideoPath(getPlayingUrl());
            if (this.A != null) {
                l.U(this.A, 8);
            }
            aB(this.t);
        } else if (bs()) {
            aN();
        } else {
            ah(false);
        }
    }

    public void aQ() {
        if (!aq()) {
            if (this.A != null) {
                l.U(this.A, 0);
            }
            if (this.B != null) {
                l.U(this.B, 0);
            }
        }
        View view = this.bd;
        if (view != null) {
            l.T(view, 8);
        }
    }

    public void aR() {
        aP();
        aC();
        View view = this.be;
        if (view != null) {
            l.T(view, 0);
        }
        this.S = false;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public void af(String str, String str2) {
        super.af(str, str2);
        this.bk = new Pair<>(str, str2);
        this.bl.b(str);
        if (this.bh != null) {
            this.o.d(0);
            IPlayController a2 = this.o.a();
            if (a2 != null) {
                com.xunmeng.pdd_av_foundation.playcontrol.data.c cVar = new com.xunmeng.pdd_av_foundation.playcontrol.data.c();
                cVar.a("bool_set_cache_callback_option", true);
                a2.B(1042, cVar);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView, com.xunmeng.pinduoduo.app_mall_video.e.b
    public void k() {
        super.k();
        this.bm = true;
        bq(false);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.pdd_res_0x7f090c6f) {
            as(!this.G);
            br(true);
            EventTrackSafetyUtils.with(getContext()).pageElSn(4251118).append("mute", ar() ? 1 : 0).click().track();
        } else if (view.getId() == R.id.pdd_res_0x7f091aee) {
            setVideoPath(getVideoUrl());
            aS();
            aB(this.t);
        } else {
            if (aq()) {
                ah(true);
            } else {
                aN();
            }
            EventTrackSafetyUtils.with(getContext()).pageElSn(4251116).append("scene_id", this.bo).append("status", aq() ? 1 : 0).click().track();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        at();
        if (this.z != null) {
            l.U(this.z, 0);
        }
    }

    public void setAutoPlay(boolean z) {
        this.bj = z;
    }

    public boolean aT() {
        return this.R;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.video_h5.BaseH5LegoVideoView
    public Pair<String, String> getBusinessInfo() {
        return this.bk;
    }

    @Override // com.xunmeng.pinduoduo.app_mall_video.e.b
    public void j() {
        aR();
    }
}
