package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.makeramen.roundedimageview.RoundedImageView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.media_browser.gv;
import com.xunmeng.pinduoduo.social.common.util.by;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.view.ExpandIconTextView;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ah extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.l> implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f24315a;
    private static final int af = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("timeline.max_name_length", "16"), 16);
    private String P;
    private RoundedImageView Q;
    private TextView R;
    private View S;
    private View T;
    private ExtUserInfo U;
    private MomentsUserProfileInfo V;
    private List<String> W;
    private TextView X;
    private TextView Y;
    private LinearLayout Z;
    private View aa;
    private TextView ab;
    private LinearLayout ac;
    private LinearLayout ad;
    private TextView ae;
    private final Runnable ag;
    private final View.OnClickListener ah;
    public ExpandIconTextView f;
    public View g;
    public TagCloudLayout h;
    public View l;
    public boolean m;
    private final boolean t;

    private void ai(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f24315a, false, 17367).f1422a) {
            return;
        }
        this.g = view.findViewById(R.id.pdd_res_0x7f0913d7);
        RoundedImageView roundedImageView = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.Q = roundedImageView;
        if (roundedImageView != null) {
            roundedImageView.setOnClickListener(this);
        }
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0919c8);
        this.R = textView;
        if (textView != null && Build.VERSION.SDK_INT >= 17) {
            this.R.setTextDirection(3);
        }
        this.h = (TagCloudLayout) view.findViewById(R.id.pdd_res_0x7f091637);
        this.X = (TextView) view.findViewById(R.id.pdd_res_0x7f091bbb);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f0916c1);
        this.l = view.findViewById(R.id.pdd_res_0x7f0915c6);
        this.Z = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f76);
        ExpandIconTextView expandIconTextView = (ExpandIconTextView) view.findViewById(R.id.pdd_res_0x7f09191f);
        this.f = expandIconTextView;
        if (expandIconTextView != null) {
            expandIconTextView.d(ScreenUtil.getDisplayWidth(NewBaseApplication.getContext()) - ScreenUtil.dip2px(120.0f));
        }
        this.S = view.findViewById(R.id.pdd_res_0x7f090aeb);
        this.T = view.findViewById(R.id.pdd_res_0x7f090ea5);
        this.aa = view.findViewById(R.id.pdd_res_0x7f090e86);
        this.ab = (TextView) view.findViewById(R.id.pdd_res_0x7f0907d8);
        this.ac = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e4c);
        this.ad = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f3b);
        this.ae = (TextView) view.findViewById(R.id.pdd_res_0x7f091ad5);
    }

    private void aj() {
        boolean z;
        boolean z2;
        if (com.android.efix.d.c(new Object[0], this, f24315a, false, 17369).f1422a) {
            return;
        }
        if (this.Z.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.Y.getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && z) {
            this.h.setMaxLines(2);
            this.h.post(this.ag);
            this.h.setVisibility(0);
        } else if (!z && !z2) {
            this.h.setVisibility(8);
        } else {
            this.h.setMaxLines(1);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.l, 8);
            this.h.setVisibility(0);
        }
    }

    private void ak(String str) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{str}, this, f24315a, false, 17371).f1422a || this.f == null) {
            return;
        }
        boolean a2 = com.xunmeng.pinduoduo.timeline.b.bc.a(this.P, this.V);
        if (a2) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.S, 0);
            this.T.setOnClickListener(this);
        } else {
            if (!TextUtils.isEmpty(str)) {
                this.f.setOnLongClickListener(new com.xunmeng.pinduoduo.social.common.o.n(d(), this.f, ScreenUtil.dip2px(67.0f), ImString.get(R.string.app_social_common_script_copy), str, false));
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.S, 8);
            this.T.setOnClickListener(null);
        }
        if (a2 && TextUtils.isEmpty(str)) {
            this.f.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#9C9C9C"));
        } else {
            this.f.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#58595B"));
        }
        if (TextUtils.isEmpty(str)) {
            if (a2) {
                str = ImString.get(R.string.app_timeline_user_introduction_default);
            }
        } else {
            str = ImString.getString(R.string.app_timeline_user_introduction, str);
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(2195622).impr().track();
        }
        View view = this.T;
        if (TextUtils.isEmpty(str)) {
            i = 8;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, i);
        if (a2) {
            this.f.setMaxLines(Integer.MAX_VALUE);
            this.f.setText(str);
            return;
        }
        this.f.b(p(this.m), str, this.m);
        this.f.setTag(str);
        this.f.setOnClickListener(this.ah);
    }

    private void al(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f24315a, false, 17372).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load(str).centerCrop().into(this.Q);
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, com.aimi.android.common.auth.b.p()) && com.xunmeng.pinduoduo.timeline.b.bc.a(this.P, this.V)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kY\u0005\u0007%s\u0005\u0007%s", "0", com.aimi.android.common.auth.b.p(), str);
            com.aimi.android.common.auth.b.q(str);
            Message0 message0 = new Message0("MSG_MY_OWN_AVATAR_CHANGED");
            message0.put("avatar", str);
            MessageCenter.getInstance().send(message0);
        }
    }

    private void am(View view) {
        List list;
        if (com.android.efix.d.c(new Object[]{view}, this, f24315a, false, 17375).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075l8", "0");
        if (!this.U.isFriend() && !com.xunmeng.pinduoduo.timeline.b.bc.a(this.P, this.V)) {
            list = new ArrayList();
            if (!TextUtils.isEmpty(this.U.getAvatar())) {
                list.add(this.U.getAvatar());
            }
        } else {
            list = this.W;
        }
        if (list != null && !list.isEmpty()) {
            gv.a.L().M("pxq_media_browser").N("pxq_default").T(true).O(Collections.singletonList(view)).Q(com.xunmeng.pinduoduo.social.common.util.w.a(list)).R(0).ak().f(view.getContext());
        } else {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075lw", "0");
        }
    }

    private void an(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f24315a, false, 17376).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, str);
            this.Y.setVisibility(0);
            return;
        }
        this.Y.setVisibility(8);
    }

    private void ao(String str, String str2) {
        String str3;
        String str4;
        float f;
        if (com.android.efix.d.c(new Object[]{str, str2}, this, f24315a, false, 17377).f1422a) {
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075lK\u0005\u0007%s\u0005\u0007%s", "0", str, str2);
        this.U.setDisplayName(str2);
        String a2 = com.xunmeng.pinduoduo.social.common.util.as.a(str2, af);
        TextView textView = this.R;
        if (textView != null) {
            if (!TextUtils.isEmpty(a2) && com.xunmeng.pinduoduo.aop_defensor.l.m(a2) > 8) {
                f = 18.0f;
            } else {
                f = 21.0f;
            }
            textView.setTextSize(1, f);
        }
        StringBuilder sb = new StringBuilder();
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
        sb.append(a2);
        if (this.U.getGender() == 1 || this.U.getGender() == 2) {
            if (this.U.getGender() == 1) {
                str3 = "\ue93a";
            } else {
                str3 = "\ue939";
            }
            if (this.U.getGender() == 1) {
                str4 = "#B1D2FF";
            } else {
                str4 = "#FBB5D4";
            }
            com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(com.xunmeng.pinduoduo.aop_defensor.h.a(str4)).o(ScreenUtil.dip2px(12.0f)).n(by.a(this.itemView.getContext())).q().r().s(str3, 0);
            int dip2px = ScreenUtil.dip2px(12.0f);
            s.setBounds(0, ScreenUtil.dip2px(1.0f), dip2px, dip2px);
            com.xunmeng.pinduoduo.widget.d dVar = new com.xunmeng.pinduoduo.widget.d(s);
            dVar.a(ScreenUtil.dip2px(6.0f), 0);
            sb.append("#");
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), dVar);
        }
        if (com.xunmeng.pinduoduo.timeline.b.bc.a(this.P, this.V)) {
            com.xunmeng.pinduoduo.app_base_ui.widget.f s2 = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(-6513508).o(ScreenUtil.dip2px(17.0f)).n(by.a(this.itemView.getContext())).q().r().s("\ue94b", 0);
            com.xunmeng.pinduoduo.app_base_ui.widget.f s3 = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(-10987173).o(ScreenUtil.dip2px(17.0f)).n(by.a(this.itemView.getContext())).q().r().s("\ue94b", 0);
            int dip2px2 = ScreenUtil.dip2px(17.0f);
            s2.setBounds(0, 0, dip2px2, dip2px2);
            s3.setBounds(0, 0, dip2px2, dip2px2);
            com.xunmeng.pinduoduo.rich.span.q qVar = new com.xunmeng.pinduoduo.rich.span.q(s2, s3);
            qVar.a(ScreenUtil.dip2px(6.0f), 0);
            sb.append("#");
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), qVar);
            d.n(sb.length() - com.xunmeng.pinduoduo.aop_defensor.l.m("#"), sb.length(), new com.xunmeng.pinduoduo.rich.span.r(0, 0, 0, ak.f24319a));
            if (this.t) {
                d.l(new com.xunmeng.pinduoduo.social.common.s.e());
            } else {
                d.l(new com.xunmeng.pinduoduo.rich.span.p(null));
            }
        }
        d.n(0, sb.length(), new com.xunmeng.pinduoduo.social.common.s.c());
        d.d(sb.toString()).q(this.R);
        if (!TextUtils.equals(this.U.getDisplayName(), str)) {
            this.X.setVisibility(0);
            this.Z.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.X, ImString.format(R.string.app_timeline_sub_nick_name, str));
            return;
        }
        this.X.setVisibility(8);
        this.Z.setVisibility(8);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: n */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.l lVar) {
        if (com.android.efix.d.c(new Object[]{lVar}, this, f24315a, false, 17368).f1422a) {
            return;
        }
        MomentsUserProfileInfo momentsUserProfileInfo = lVar.b;
        this.V = momentsUserProfileInfo;
        if (momentsUserProfileInfo == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00075kA", "0");
            return;
        }
        o();
        this.P = this.V.getOtherScid();
        this.U = this.V.getUserInfo();
        this.W = this.V.getHistoryHdAvatars();
        al(this.U.getAvatarNew());
        ao(this.U.getNickname(), this.U.getDisplayName());
        an(this.V.getAddress());
        aj();
        ak(this.V.getSelfIntroductionEntity().getDisplaySelfIntroduction());
        if (this.V.isCloseAccount()) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aa, 8);
            this.ab.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, ImString.getString((int) R.string.app_timeline_profile_page_close_account));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.aa, 0);
            this.ab.setVisibility(8);
        }
        this.ac.setVisibility(0);
        Pair pair = (Pair) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.V.getRelatedInfo()).h(ai.f24318a).j(null);
        if (pair != null && !TextUtils.isEmpty((CharSequence) pair.first)) {
            this.ad.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ae, (CharSequence) pair.first);
            this.ad.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.aj
                private final ah b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.s(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                }
            });
        } else {
            this.ad.setVisibility(8);
        }
        if (this.ad.getVisibility() != 0) {
            this.ac.setVisibility(8);
        }
    }

    public void o() {
        View view;
        if (!com.android.efix.d.c(new Object[0], this, f24315a, false, 17370).f1422a && (view = this.g) != null && view.getLayoutParams() != null) {
            this.g.getLayoutParams().height = -2;
            View view2 = this.g;
            view2.setLayoutParams(view2.getLayoutParams());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        MomentsUserProfileInfo momentsUserProfileInfo;
        if (com.android.efix.d.c(new Object[]{view}, this, f24315a, false, 17373).f1422a) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0909c6) {
            am(view);
        } else if (id == R.id.pdd_res_0x7f090ea5 && (momentsUserProfileInfo = this.V) != null) {
            q(JSONFormatUtils.toJson(momentsUserProfileInfo.getSelfIntroductionEntity()));
        }
    }

    public void q(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f24315a, false, 17374).f1422a || d() == null) {
            return;
        }
        try {
            JSONObject a2 = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            a2.put("activity_style_", 1);
            RouterService.getInstance().builder(this.itemView.getContext(), "friends_self_intro_pop.html").x(888, d()).s(a2).r();
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public int p(boolean z) {
        if (z) {
            return 3;
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(View view) {
        if (this.V != null) {
            com.xunmeng.pinduoduo.timeline.a.o oVar = new com.xunmeng.pinduoduo.timeline.a.o(this.itemView.getContext(), this.V.getRelatedInfo());
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.a.d_5");
            oVar.show();
        }
    }

    public ah(View view) {
        super(view);
        this.t = ci.af();
        this.W = new ArrayList();
        this.ag = new Runnable() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ah.1
            @Override // java.lang.Runnable
            public void run() {
                if (ah.this.h == null) {
                    return;
                }
                if (com.xunmeng.pinduoduo.util.a.c(ah.this.itemView.getContext())) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075kx", "0");
                    return;
                }
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075ky\u0005\u0007%s", "0", Integer.valueOf(ah.this.h.getLineCount()));
                if (ah.this.h.getLineCount() > 1) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(ah.this.l, 8);
                }
                if (ah.this.h.getLineCount() == 1) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(ah.this.l, 0);
                }
            }
        };
        this.ah = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.ah.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (ah.this.m) {
                    PLog.logI(com.pushsdk.a.d, "\u0005\u00075kv", "0");
                    return;
                }
                String str = (String) view2.getTag();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00075kw\u0005\u0007%s", "0", str);
                ah.this.o();
                ah ahVar = ah.this;
                ahVar.m = true ^ ahVar.m;
                if (ah.this.f != null) {
                    ExpandIconTextView expandIconTextView = ah.this.f;
                    ah ahVar2 = ah.this;
                    expandIconTextView.b(ahVar2.p(ahVar2.m), str, ah.this.m);
                }
            }
        };
        ai(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void r(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.b.b(view.getContext());
    }
}
