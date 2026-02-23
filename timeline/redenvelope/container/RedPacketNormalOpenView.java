package com.xunmeng.pinduoduo.timeline.redenvelope.container;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.android_ui.transforms.CircleAvatarTransform;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.util.au;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.b.aw;
import com.xunmeng.pinduoduo.timeline.redenvelope.entity.BaseUser;
import com.xunmeng.pinduoduo.timeline.redenvelope.entity.ReceiveRedEnvelopeInfo;
import com.xunmeng.pinduoduo.timeline.redenvelope.entity.RedEnvelopePageParams;
import com.xunmeng.pinduoduo.timeline.redenvelope.view.BaseRedPacketView;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class RedPacketNormalOpenView extends BaseRedPacketView implements w {
    public static com.android.efix.a h;
    private TextView B;
    private ImageView C;
    private ImageView P;
    private View Q;
    private View R;
    private TextView S;
    private ImageView T;
    private ImageView U;
    private ImageView V;
    private LinearLayout W;
    private LinearLayout aa;
    private ImageView ab;
    private TextView ac;
    private LinearLayout ad;
    private ImageView ae;
    private TextView af;
    private y ag;
    private ValueAnimator ah;
    private int ai;
    private int aj;
    private RedEnvelopePageParams ak;
    private boolean al;

    private void am() {
        if (com.android.efix.d.c(new Object[0], this, h, false, 17416).f1422a || an()) {
            return;
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(250);
        this.ah = ofInt;
        ofInt.setDuration(250L);
        this.ah.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.container.l

            /* renamed from: a  reason: collision with root package name */
            private final RedPacketNormalOpenView f24466a;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                this.f24466a.o(valueAnimator);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24466a = this;
            }
        });
        this.ah.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.container.RedPacketNormalOpenView.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f24458a;

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f24458a, false, 17409).f1422a) {
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075m3", "0");
                com.xunmeng.pinduoduo.aop_defensor.l.T(RedPacketNormalOpenView.this.D, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(RedPacketNormalOpenView.this.E, 8);
                RedPacketNormalOpenView.this.setVisibility(8);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(RedPacketNormalOpenView.this.ag).f(u.b);
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                if (com.android.efix.d.c(new Object[]{animator}, this, f24458a, false, 17408).f1422a || RedPacketNormalOpenView.this.an()) {
                    return;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.U(RedPacketNormalOpenView.this.H, 8);
                int height = (RedPacketNormalOpenView.this.Q.getHeight() - RedPacketNormalOpenView.this.R.getHeight()) / 2;
                RedPacketNormalOpenView redPacketNormalOpenView = RedPacketNormalOpenView.this;
                redPacketNormalOpenView.ai = redPacketNormalOpenView.D.getHeight() + height;
                RedPacketNormalOpenView redPacketNormalOpenView2 = RedPacketNormalOpenView.this;
                redPacketNormalOpenView2.aj = height + redPacketNormalOpenView2.E.getHeight();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075m2", "0");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
            }
        });
    }

    private void ao(ReceiveRedEnvelopeInfo receiveRedEnvelopeInfo, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{receiveRedEnvelopeInfo, jSONObject}, this, h, false, 17422).f1422a) {
            return;
        }
        if (jSONObject == null) {
            try {
                jSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(receiveRedEnvelopeInfo));
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075mK", "0");
            }
        }
        JSONObject optJSONObject = this.ak.getOriginPagePrams().optJSONObject("info");
        if (optJSONObject != null) {
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                if (TextUtils.equals(next, "open_result")) {
                    optJSONObject.put("receive_result", jSONObject.opt(next));
                } else if (!TextUtils.isEmpty(next)) {
                    optJSONObject.put(next, jSONObject.opt(next));
                }
            }
        }
        this.ak.getOriginPagePrams().put("justOpened", true);
        this.ak.getInfo().setAmount(receiveRedEnvelopeInfo.getAmount());
        this.ak.getInfo().setReceiveResult(receiveRedEnvelopeInfo.getReceiveResult());
        this.ak.getInfo().setDeductType(receiveRedEnvelopeInfo.getDeductType());
        this.ak.getInfo().setOpenedCount(receiveRedEnvelopeInfo.getOpenedCount());
        this.ak.getInfo().setTotalCount(receiveRedEnvelopeInfo.getTotalCount());
        this.ak.getInfo().setOpenedUserList(receiveRedEnvelopeInfo.getOpenedUserList());
        this.ak.getInfo().setQuickCommentList(receiveRedEnvelopeInfo.getQuickCommentList());
        this.ak.getInfo().setDoubleAmountRe(receiveRedEnvelopeInfo.isDoubleAmountRe());
        this.ak.getInfo().setPxqAlgos(receiveRedEnvelopeInfo.getPxqAlgos());
        this.ak.setJustOpened(true);
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.view.BaseRedPacketView
    public void a(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, h, false, 17410).f1422a) {
            return;
        }
        this.B = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.C = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.P = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909d8);
        this.Q = view.findViewById(R.id.pdd_res_0x7f0904ba);
        this.R = view.findViewById(R.id.pdd_res_0x7f091dc4);
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f09177a);
        this.T = (ImageView) view.findViewById(R.id.pdd_res_0x7f091e2d);
        this.U = (ImageView) view.findViewById(R.id.pdd_res_0x7f091e2e);
        this.V = (ImageView) view.findViewById(R.id.pdd_res_0x7f091e2f);
        this.W = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f1d);
        this.aa = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e59);
        this.ab = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b73);
        this.ac = (TextView) view.findViewById(R.id.pdd_res_0x7f091a1b);
        this.ad = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e58);
        this.ae = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a94);
        this.af = (TextView) view.findViewById(R.id.pdd_res_0x7f091891);
        com.xunmeng.pinduoduo.amui.popupwindow.c cVar = new com.xunmeng.pinduoduo.amui.popupwindow.c(this.S);
        cVar.i = -1683651;
        cVar.b = ScreenUtil.dip2px(11.0f);
        cVar.c = 129;
        cVar.f = ScreenUtil.dip2px(3.0f);
        cVar.f6415a = ScreenUtil.dip2px(6.0f);
        am();
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.container.w
    public void b() {
        this.al = true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.view.BaseRedPacketView
    public void e() {
        String ap;
        Object obj;
        if (com.android.efix.d.c(new Object[0], this, h, false, 17420).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075m8", "0");
        NewEventTrackerUtils.with(getContext()).pageElSn(4027998).click().track();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("red_envelope_owner_scid", this.ak.getOwnerScid());
            jSONObject.put("broadcast_sn", this.ak.getBroadcastSn());
            long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ak.getInfo().getMall()).h(r.f24470a).j(0L));
            if (c > 0) {
                jSONObject.put("mall_id", c);
            }
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        if (this.ak.getInfo().getRedEnvelopeType() == 25) {
            ap = com.xunmeng.pinduoduo.timeline.constant.b.aq();
        } else {
            ap = com.xunmeng.pinduoduo.timeline.constant.b.ap();
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (getContext() instanceof BaseActivity) {
            obj = ((BaseActivity) getContext()).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).params(jSONObject.toString()).url(ap).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<ReceiveRedEnvelopeInfo>() { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.container.RedPacketNormalOpenView.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f24459a;
            private volatile JSONObject e;

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, ReceiveRedEnvelopeInfo receiveRedEnvelopeInfo) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), receiveRedEnvelopeInfo}, this, f24459a, false, 17411).f1422a) {
                    return;
                }
                if (ReceiveRedEnvelopeInfo.checkTypeValid(receiveRedEnvelopeInfo)) {
                    RedPacketNormalOpenView.this.i(receiveRedEnvelopeInfo, this.e);
                } else {
                    RedPacketNormalOpenView.this.j(receiveRedEnvelopeInfo);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: d */
            public ReceiveRedEnvelopeInfo parseResponseString(String str) throws Throwable {
                com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, this, f24459a, false, 17413);
                if (c2.f1422a) {
                    return (ReceiveRedEnvelopeInfo) c2.b;
                }
                this.e = new JSONObject(str);
                return (ReceiveRedEnvelopeInfo) super.parseResponseString(str);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onEndCall() {
                if (com.android.efix.d.c(new Object[0], this, f24459a, false, 17419).f1422a) {
                    return;
                }
                super.onEndCall();
                aw.v(RedPacketNormalOpenView.this.ak.getOwnerScid(), RedPacketNormalOpenView.this.ak.getBroadcastSn());
                aw.w((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(RedPacketNormalOpenView.this.ak).h(v.f24471a).j(com.pushsdk.a.d));
                if (ci.f()) {
                    com.xunmeng.pinduoduo.timeline.redenvelope.c.m.a(RedPacketNormalOpenView.this.ak.getInfo().getRedEnvelopeType(), RedPacketNormalOpenView.this.ak.getInfo().getReceiveResult());
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                if (com.android.efix.d.c(new Object[]{exc}, this, f24459a, false, 17415).f1422a) {
                    return;
                }
                RedPacketNormalOpenView.this.j(null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f24459a, false, 17417).f1422a) {
                    return;
                }
                RedPacketNormalOpenView.this.j(null);
            }
        }).build().execute();
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.view.BaseRedPacketView
    public void f() {
        if (com.android.efix.d.c(new Object[0], this, h, false, 17412).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.I, 8);
        if (!this.al) {
            this.ah.start();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.view.BaseRedPacketView
    public void g() {
        if (com.android.efix.d.c(new Object[0], this, h, false, 17414).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(au.a(getContext())).f(k.b);
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.container.w
    public long getTargetVisibleDelayTime() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, h, false, 17424);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return super.getTargetDialogDelayTime();
    }

    public void i(ReceiveRedEnvelopeInfo receiveRedEnvelopeInfo, JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{receiveRedEnvelopeInfo, jSONObject}, this, h, false, 17421).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ml", "0");
        aw.u(this.ak.getBroadcastSn(), receiveRedEnvelopeInfo.getReceiveResult(), this.ak.getOwnerScid(), this.ak.getMsgId(), this.ak.getConvScid());
        ao(receiveRedEnvelopeInfo, jSONObject);
        M();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ag).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.container.s
            private final RedPacketNormalOpenView b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.l((y) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    public void j(ReceiveRedEnvelopeInfo receiveRedEnvelopeInfo) {
        int receiveResult;
        if (com.android.efix.d.c(new Object[]{receiveRedEnvelopeInfo}, this, h, false, 17423).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075mV", "0");
        int i = -1;
        try {
            JSONObject jSONObject = new JSONObject();
            if (receiveRedEnvelopeInfo == null) {
                receiveResult = -1;
            } else {
                receiveResult = receiveRedEnvelopeInfo.getReceiveResult();
            }
            jSONObject.put("receive_result", receiveResult);
            this.ak.getOriginPagePrams().put("info", jSONObject);
            this.ak.getOriginPagePrams().put("justOpened", true);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.ak.setJustOpened(true);
        ReceiveRedEnvelopeInfo info = this.ak.getInfo();
        if (receiveRedEnvelopeInfo != null) {
            i = receiveRedEnvelopeInfo.getReceiveResult();
        }
        info.setReceiveResult(i);
        M();
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.ag).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.redenvelope.container.t
            private final RedPacketNormalOpenView b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.k((y) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean an() {
        if (this.B != null && this.C != null && this.Q != null && this.R != null && this.S != null) {
            return false;
        }
        return true;
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.container.w
    public void d(RedEnvelopePageParams redEnvelopePageParams, y yVar) {
        if (com.android.efix.d.c(new Object[]{redEnvelopePageParams, yVar}, this, h, false, 17418).f1422a || an()) {
            return;
        }
        this.ak = redEnvelopePageParams;
        int redEnvelopeType = redEnvelopePageParams.getInfo().getRedEnvelopeType();
        if (redEnvelopeType == 26) {
            this.W.setVisibility(8);
            this.aa.setVisibility(0);
            com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).load(redEnvelopePageParams.getInfo().getOwner().getAvatar()).centerCrop().transform(new CircleAvatarTransform(getContext(), ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)).into(this.ab);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ac, redEnvelopePageParams.getInfo().getOwner().getDisplayName());
            BaseUser followBuyUser = redEnvelopePageParams.getInfo().getFollowBuyUser();
            if (followBuyUser != null) {
                this.ad.setVisibility(0);
                com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).load(followBuyUser.getAvatar()).centerCrop().transform(new CircleAvatarTransform(getContext(), ScreenUtil.dip2px(0.5f), 167772160, ScreenUtil.dip2px(1.0f), -1)).into(this.ae);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.af, followBuyUser.getDisplayName());
            } else {
                this.ad.setVisibility(8);
            }
        } else {
            this.W.setVisibility(0);
            this.aa.setVisibility(8);
            if (redEnvelopeType == 25) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).f(p.b);
                com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).load((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(redEnvelopePageParams.getInfo().getMall()).h(n.f24468a).j(com.pushsdk.a.d)).centerCrop().transform(new com.xunmeng.pinduoduo.glide.a(getContext(), ScreenUtil.dip2px(1.0f), -1)).into(this.P);
                com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).load((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(redEnvelopePageParams.getInfo().getMall()).h(m.f24467a).j(com.pushsdk.a.d)).centerCrop().transform(new com.xunmeng.pinduoduo.glide.a(getContext())).into(this.C);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(redEnvelopePageParams.getInfo().getMall()).h(o.f24469a).j(com.pushsdk.a.d));
            } else {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.P).f(q.b);
                com.xunmeng.pinduoduo.social.common.util.e.e(getContext()).load(redEnvelopePageParams.getInfo().getOwner().getAvatar()).centerCrop().transform(new com.xunmeng.pinduoduo.glide.a(getContext())).into(this.C);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.B, redEnvelopePageParams.getInfo().getOwner().getDisplayName());
            }
        }
        if (TextUtils.isEmpty(redEnvelopePageParams.getInfo().getBubbleText())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.S, ImString.getString(redEnvelopeType == 2 ? R.string.app_timeline_red_packet_open_album_desc : R.string.app_timeline_red_packet_open_goods_desc));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.S, redEnvelopePageParams.getInfo().getBubbleText());
        }
        this.S.setTextSize(1, redEnvelopeType == 26 ? 15.0f : 18.0f);
        this.ag = yVar;
        ImageView imageView = this.T;
        if (imageView != null && this.U != null && this.V != null) {
            if (redEnvelopeType == 23) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).imageCDNParams(GlideUtils.ImageCDNParams.FULL_SCREEN).load(ImString.getString((int) R.string.app_timeline_red_package_skin)).into(this.T);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.U, 0);
                com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).load(ImString.getString((int) R.string.app_timeline_red_package_skin_top)).into(this.U);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.V, 8);
            } else if (redEnvelopeType == 26) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.U, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.V, 0);
                com.xunmeng.pinduoduo.social.common.util.e.a(getContext()).imageCDNParams(GlideUtils.ImageCDNParams.THIRD_SCREEN).load(ImString.getString((int) R.string.app_timeline_red_package_skin_top_follow_buy)).into(this.V);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.U, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.U(this.V, 8);
            }
        }
        setVisibility(0);
        NewEventTrackerUtils.with(getContext()).pageElSn(4027998).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(y yVar) {
        yVar.b(this.ak.getInfo());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(y yVar) {
        yVar.b(this.ak.getInfo());
    }

    public RedPacketNormalOpenView(Context context) {
        super(context);
        this.al = false;
    }

    public RedPacketNormalOpenView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.al = false;
    }

    public RedPacketNormalOpenView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.al = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o(ValueAnimator valueAnimator) {
        if (an()) {
            return;
        }
        float animatedFraction = valueAnimator.getAnimatedFraction();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075ng\u0005\u0007%s", "0", Float.valueOf(animatedFraction));
        this.D.setTranslationY((-this.ai) * animatedFraction);
        this.E.setTranslationY(this.aj * animatedFraction);
        this.Q.setAlpha(1.0f - animatedFraction);
        float f = (animatedFraction * 0.2f) + 1.0f;
        this.D.setScaleX(f);
        this.D.setScaleY(f);
        this.E.setScaleX(f);
        this.E.setScaleY(f);
    }

    @Override // com.xunmeng.pinduoduo.timeline.redenvelope.view.BaseRedPacketView
    public int getLayoutRes() {
        return R.layout.pdd_res_0x7f0c06bf;
    }
}
