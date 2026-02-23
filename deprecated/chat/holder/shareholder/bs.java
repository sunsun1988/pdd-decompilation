package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieCompositionFactory;
import com.airbnb.lottie.LottieListener;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.live.ChatLiveView;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LiveStreamInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class bs extends BaseShareViewHolder implements ChatLiveView.a, com.xunmeng.pinduoduo.chat.biz.live.f {
    private ImageView P;
    private TextView Q;
    private ImageView R;
    private ChatLiveView S;
    private View T;
    private View U;
    private LottieAnimationView V;
    private ImageView W;
    private ImageView X;
    private TextView Y;
    private View Z;
    private FrameLayout aa;
    private LiveStreamInfo ac;
    private String ad;
    private LstMessage ae;
    private Animator ah;
    public ImageView g;
    private com.xunmeng.pinduoduo.chat.biz.live.a.a ab = new com.xunmeng.pinduoduo.chat.biz.live.a.a();
    private long af = 0;
    private boolean ag = false;
    public boolean h = false;

    private int ak(LstMessage lstMessage) {
        String str;
        if (lstMessage == null) {
            return 3;
        }
        long b = com.xunmeng.basiccomponent.titan.util.a.b(lstMessage.getTs(), 0L);
        boolean isMills = TimeStamp.isMills(b);
        long realLocalTimeV2 = TimeStamp.getRealLocalTimeV2();
        if (!isMills) {
            realLocalTimeV2 /= 1000;
        }
        if (isMills) {
            if (realLocalTimeV2 - b <= 60000) {
                return 1;
            }
        } else if (realLocalTimeV2 - b <= 60) {
            return 1;
        }
        if (lstMessage.getChat_type_id() == 1) {
            str = lstMessage.getMallId();
        } else {
            str = (String) m.a.a(lstMessage.getFrom()).g(bu.f14115a).c(com.pushsdk.a.d);
        }
        if (com.xunmeng.pinduoduo.chat.service.live.f.b().h(str)) {
            return 1;
        }
        return com.xunmeng.pinduoduo.chat.service.live.f.b().k(str) ? 2 : 3;
    }

    private void al(com.xunmeng.pinduoduo.chat.biz.live.j jVar) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.Z, 0);
        GlideUtils.with(this.W.getContext()).load(jVar.d).build().into(this.W);
        if (!TextUtils.isEmpty(jVar.e)) {
            GlideUtils.with(this.X.getContext()).load(jVar.e).build().into(this.X);
            am(this.X).start();
        }
        if (jVar.f > 0) {
            this.Y.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, Integer.toString(jVar.f));
            return;
        }
        this.Y.setVisibility(8);
    }

    private Animator am(View view) {
        if (this.ah == null) {
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 1.4f, 1.0f);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 1.4f, 1.0f);
            final AnimatorSet animatorSet = new AnimatorSet();
            animatorSet.playTogether(ofFloat, ofFloat2);
            animatorSet.setDuration(1200L);
            animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bs.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (!bs.this.h) {
                        animatorSet.start();
                    }
                }
            });
            animatorSet.setInterpolator(new LinearInterpolator());
            animatorSet.setStartDelay(200L);
            this.ah = animatorSet;
        }
        return this.ah;
    }

    private void ao(int i) {
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.P.getLayoutParams();
        if (i == 1) {
            layoutParams.height = ScreenUtil.dip2px(16.0f);
            layoutParams.width = (int) (layoutParams.height * 3.4444444f);
            GlideUtils.with(this.P.getContext()).load("https://funimg.pddpic.com/cecdacd3-a95f-43a4-9c55-6f726597a2d8.gif").build().into(this.P);
        } else if (i == 2) {
            layoutParams.height = ScreenUtil.dip2px(16.0f);
            layoutParams.width = (int) (layoutParams.height * 4.0555553f);
            GlideUtils.with(this.P.getContext()).load("https://commimg.pddpic.com/nemo_console/2021-05-25/0b74404d-5fb2-482f-bf6f-d162864f4fb3.png").build().into(this.P);
        } else {
            layoutParams.height = ScreenUtil.dip2px(16.0f);
            layoutParams.width = (int) (layoutParams.height * 4.1666665f);
            GlideUtils.with(this.P.getContext()).load("https://commimg.pddpic.com/nemo_console/2021-05-25/5e13eaff-3dac-41d0-b120-cac9a280e118.png").build().into(this.P);
        }
    }

    public void L() {
        if (this.S != null) {
            com.xunmeng.pinduoduo.chat.biz.live.g.c().g(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()));
        }
        this.h = false;
    }

    public void M() {
        ChatLiveView chatLiveView = this.S;
        if (chatLiveView != null) {
            chatLiveView.d();
            com.xunmeng.pinduoduo.chat.biz.live.g.c().j(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()));
        }
        this.Z.clearAnimation();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(LottieComposition lottieComposition) {
        this.V.setComposition(lottieComposition);
        this.V.playAnimation();
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.live.ChatLiveView.a
    public void a() {
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.R, 0);
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.live.ChatLiveView.a
    public void b() {
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.R, 0);
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.live.ChatLiveView.a
    public void c() {
        LiveStreamInfo liveStreamInfo;
        if (this.R.getVisibility() == 0) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073hx", "0");
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.R, 4);
            com.xunmeng.pinduoduo.chat.biz.live.j e = com.xunmeng.pinduoduo.chat.biz.live.g.c().e(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()));
            if (e != null && !TextUtils.isEmpty(e.d)) {
                al(e);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 8);
            } else if (!this.ag && (liveStreamInfo = this.ac) != null && liveStreamInfo.cardType == 1) {
                this.ag = true;
                LottieCompositionFactory.fromUrl(this.V.getContext(), "https://funimg.pddpic.com/2db843ac-5718-479b-b39b-96e4c6fd407a.zip").addListener(new LottieListener(this) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bv

                    /* renamed from: a  reason: collision with root package name */
                    private final bs f14116a;

                    @Override // com.airbnb.lottie.LottieListener
                    public void onResult(Object obj) {
                        this.f14116a.N((LottieComposition) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f14116a = this;
                    }
                });
            }
        }
        if (this.U.getVisibility() != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.U, 0);
        }
        if (!TextUtils.isEmpty(this.ad)) {
            com.xunmeng.pinduoduo.chat.service.live.f.b().f(this.ad);
            ao(ak(this.ae));
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.live.f
    public void e(long j) {
        String str;
        if (this.ac != null && j == this.af && !this.h && !an()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073hQ\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S)));
            com.xunmeng.pinduoduo.chat.biz.live.j e = com.xunmeng.pinduoduo.chat.biz.live.g.c().e(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()));
            if (e != null) {
                str = e.c;
            } else {
                str = com.pushsdk.a.d;
            }
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073hW\u0005\u0007%s", "0", str);
            if (!TextUtils.isEmpty(str) && this.S.h()) {
                ChatLiveView chatLiveView = this.S;
                chatLiveView.a(chatLiveView.getContext());
                this.S.setPlayCallback(this);
                this.S.setUrl(str);
                this.S.b();
            } else {
                this.S.c();
            }
            if (e != null && this.ae != null && com.xunmeng.pinduoduo.chat.biz.live.g.c().k()) {
                com.xunmeng.pinduoduo.chat.biz.live.g.c().i(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()), this.ae.getMsg_id());
                this.ab.a(this.aa, this.ae.getMsg_id(), e.i);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.live.f
    public void f(long j) {
        if (j == this.af) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073im\u0005\u0007%d\u0005\u0007%d", "0", Long.valueOf(j), Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S)));
            this.S.c();
        }
    }

    public void j(final LstMessage lstMessage, long j, final LiveStreamInfo liveStreamInfo, boolean z) {
        String uid;
        String str;
        this.ae = lstMessage;
        if (lstMessage == null) {
            return;
        }
        this.ac = liveStreamInfo;
        this.af = j;
        if (liveStreamInfo == null) {
            return;
        }
        boolean isEmpty = TextUtils.isEmpty(liveStreamInfo.title);
        String str2 = com.pushsdk.a.d;
        if (!isEmpty) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.Q, liveStreamInfo.title);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.Q, com.pushsdk.a.d);
        }
        ao(ak(lstMessage));
        if (this.S.e()) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.R, 4);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.R, 0);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(this.R, 0);
        if (!TextUtils.isEmpty(liveStreamInfo.liveCoverUrl)) {
            GlideUtils.with(this.R.getContext()).load(liveStreamInfo.liveCoverUrl).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).build().into(this.R);
        } else {
            this.R.setImageDrawable(null);
        }
        if (liveStreamInfo.cardType == 1) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 0);
            GlideUtils.with(this.g.getContext()).load("https://funimg.pddpic.com/ceabd44f-9d78-4c5a-9e44-a5602b117ae1.png").build().into(this.g);
        } else {
            this.g.setImageDrawable(null);
            com.xunmeng.pinduoduo.aop_defensor.l.U(this.g, 8);
        }
        Animator animator = this.ah;
        if (animator != null && animator.isRunning()) {
            this.ah.cancel();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.Z, 8);
        }
        if (!TextUtils.isEmpty(liveStreamInfo.linkUrl) && j > 0) {
            if (z) {
                uid = com.pushsdk.a.d;
            } else {
                uid = lstMessage.getFrom().getUid();
            }
            if (z) {
                str2 = lstMessage.getMallId();
            }
            String str3 = str2;
            if (z) {
                str = str3;
            } else {
                str = uid;
            }
            this.ad = str;
            com.xunmeng.pinduoduo.chat.biz.live.g.c().d(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()), uid, str3, liveStreamInfo.linkUrl, 407);
            com.xunmeng.pinduoduo.chat.biz.live.g.c().f(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()), j, this);
            this.T.setOnClickListener(new View.OnClickListener(this, liveStreamInfo, lstMessage) { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bt

                /* renamed from: a  reason: collision with root package name */
                private final bs f14114a;
                private final LiveStreamInfo b;
                private final LstMessage c;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f14114a.O(this.b, this.c, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f14114a = this;
                    this.b = liveStreamInfo;
                    this.c = lstMessage;
                }
            });
        }
        com.xunmeng.pinduoduo.chat.biz.live.j e = com.xunmeng.pinduoduo.chat.biz.live.g.c().e(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()));
        if (com.xunmeng.pinduoduo.chat.biz.live.g.c().k() && e != null) {
            this.ab.a(this.aa, lstMessage.getMsg_id(), e.i);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.U, 8);
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(this.Q.getContext()).pageElSn(2107078).append("mall_id", lstMessage.getMallId()).append("source_id", lstMessage.getSourceId()).append("message_id", lstMessage.getMsg_id()).append("live_status", aj(lstMessage)).append("template_name", lstMessage.getTemplateName());
        if (e != null) {
            append.append("room_id", e.f9546a);
        }
        ai(append, lstMessage.getBizContext());
        append.impr().track();
    }

    public void k() {
        ChatLiveView chatLiveView = this.S;
        if (chatLiveView != null) {
            chatLiveView.c();
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073hr", "0");
        this.h = true;
    }

    private void ai(EventTrackSafetyUtils.Builder builder, JsonObject jsonObject) {
        if (com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_live_stream_track_biz_5790", true) && builder != null && jsonObject != null) {
            for (Map.Entry<String, JsonElement> entry : jsonObject.entrySet()) {
                String key = entry.getKey();
                String j = com.xunmeng.pinduoduo.basekit.util.l.j(jsonObject, entry.getKey());
                if (!TextUtils.isEmpty(key) && !TextUtils.isEmpty(j)) {
                    builder.append(key, j);
                }
            }
        }
    }

    private int aj(LstMessage lstMessage) {
        int ak = ak(lstMessage);
        if (ak == 1) {
            return 1;
        }
        if (ak == 2) {
            return 2;
        }
        return 0;
    }

    private boolean an() {
        if (!com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_check_background_6360", true)) {
            return false;
        }
        return !com.xunmeng.pinduoduo.app_status.c.a();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O(LiveStreamInfo liveStreamInfo, LstMessage lstMessage, View view) {
        String str;
        com.xunmeng.pinduoduo.chat.biz.live.j e = com.xunmeng.pinduoduo.chat.biz.live.g.c().e(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()));
        if (e != null && e.g && com.xunmeng.pinduoduo.apollo.a.l().s("ab_chat_live_stream_anti_gray_6220", true)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073iu\u0005\u0007%s\u0005\u0007%s\u0005\u0007%s", "0", this.ad, liveStreamInfo.linkUrl, e.h);
            Activity activity = (Activity) view.getContext();
            if (TextUtils.isEmpty(e.h)) {
                str = "直播已结束";
            } else {
                str = e.h;
            }
            ActivityToastUtil.showActivityToast(activity, str);
            return;
        }
        if (e != null && !TextUtils.isEmpty(e.b)) {
            PLog.logI("LiveStreamShareHolder", "jump %s", "0", e.b);
            RouterService.getInstance().go(view.getContext(), e.b, null);
        } else {
            RouterService.getInstance().go(view.getContext(), liveStreamInfo.linkUrl, null);
        }
        EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(view.getContext()).pageElSn(2107078).append("mall_id", lstMessage.getMallId()).append("source_id", lstMessage.getSourceId()).append("message_id", lstMessage.getMsg_id()).append("live_status", aj(lstMessage)).append("template_name", lstMessage.getTemplateName());
        if (e != null) {
            append.append("room_id", e.f9546a);
        }
        ai(append, lstMessage.getBizContext());
        append.click().track();
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.live.ChatLiveView.a
    public void d() {
        com.xunmeng.pinduoduo.chat.biz.live.g.c().g(com.xunmeng.pinduoduo.aop_defensor.l.q(this.S.getContext()));
    }

    public void i(View view, int i) {
        this.T = view.findViewById(R.id.pdd_res_0x7f09049c);
        this.R = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a4a);
        this.S = (ChatLiveView) view.findViewById(R.id.pdd_res_0x7f090fef);
        this.P = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b0c);
        this.Q = (TextView) view.findViewById(R.id.tv_title);
        this.g = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bca);
        this.V = (LottieAnimationView) view.findViewById(R.id.pdd_res_0x7f090ca7);
        this.U = view.findViewById(R.id.pdd_res_0x7f090eb7);
        this.W = (ImageView) view.findViewById(R.id.pdd_res_0x7f090bcb);
        this.X = (ImageView) view.findViewById(R.id.pdd_res_0x7f090aa3);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f091a58);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0904bb);
        this.Z = findViewById;
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
        this.aa = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f09072d);
        this.V.addAnimatorListener(new com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah() { // from class: com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.bs.1
            @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (bs.this.g.getVisibility() == 0) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(bs.this.g, 4);
                }
            }

            @Override // com.xunmeng.pinduoduo.chat.chatBiz.view.widget.ah, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
            }
        });
        if (i == 1) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.T.getLayoutParams();
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = ScreenUtil.dip2px(5.0f);
        }
        if (Build.VERSION.SDK_INT >= 16) {
            View findViewById2 = view.findViewById(R.id.pdd_res_0x7f091d5b);
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setGradientType(0);
            gradientDrawable.setColors(new int[]{com.xunmeng.pinduoduo.aop_defensor.h.a("#99000000"), 0});
            gradientDrawable.setOrientation(GradientDrawable.Orientation.BOTTOM_TOP);
            findViewById2.setBackground(gradientDrawable);
        }
    }
}
