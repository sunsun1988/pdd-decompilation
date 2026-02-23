package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.app.Activity;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.social.common.util.by;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.view.c.k;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class t extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.h> implements com.xunmeng.pinduoduo.social.common.view.q {
    public static com.android.efix.a f;
    private TextView P;
    private boolean n;
    private View o;
    private TextView p;
    private IconView q;
    private TextView r;
    private ExtUserInfo s;
    private String t;

    private void Q(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 17345).f1422a) {
            return;
        }
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f0919a5);
        this.o = view.findViewById(R.id.pdd_res_0x7f091e47);
        this.q = (IconView) view.findViewById(R.id.pdd_res_0x7f090a84);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e50);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091879);
        this.r = textView;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_profile_page_filter));
        }
        if (linearLayout != null) {
            linearLayout.setOnClickListener(this);
        }
        TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091a87);
        this.P = textView2;
        textView2.setOnClickListener(this);
        R();
    }

    private void R() {
        if (com.android.efix.d.c(new Object[0], this, f, false, 17348).f1422a) {
            return;
        }
        g.a d = com.xunmeng.pinduoduo.rich.g.d(this.itemView.getContext());
        StringBuilder sb = new StringBuilder();
        sb.append(ImString.get(R.string.app_timeline_profile_page_privacy_prefix));
        com.xunmeng.pinduoduo.app_base_ui.widget.f s = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f06021c)).o(ScreenUtil.dip2px(14.0f)).n(by.a(this.itemView.getContext())).q().r().s("\ue661", 0);
        com.xunmeng.pinduoduo.app_base_ui.widget.f s2 = com.xunmeng.pinduoduo.app_base_ui.widget.f.a().p().m(ContextCompat.getColor(this.itemView.getContext(), R.color.pdd_res_0x7f060210)).o(ScreenUtil.dip2px(14.0f)).n(by.a(this.itemView.getContext())).q().r().s("\ue661", 0);
        int dip2px = ScreenUtil.dip2px(2.0f);
        int dip2px2 = ScreenUtil.dip2px(14.0f);
        s.setBounds(0, 0, dip2px2, dip2px2);
        s2.setBounds(0, 0, dip2px2, dip2px2);
        com.xunmeng.pinduoduo.rich.span.q qVar = new com.xunmeng.pinduoduo.rich.span.q(s, s2);
        qVar.a(dip2px, dip2px);
        int length = sb.length();
        sb.append("#");
        int length2 = sb.length();
        d.n(length, length2, qVar);
        d.n(length, length2, new com.xunmeng.pinduoduo.rich.span.r(0, 0, 0, new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.u

            /* renamed from: a  reason: collision with root package name */
            private final t f24349a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f24349a.m(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f24349a = this;
            }
        }));
        d.l(new com.xunmeng.pinduoduo.rich.span.p(v.b(qVar)));
        sb.append(ImString.get(R.string.app_timeline_profile_page_privacy_suffix));
        d.d(sb.toString()).c().q(this.P);
    }

    private void S(MomentsUserProfileInfo momentsUserProfileInfo) {
        String str;
        int i;
        boolean z = true;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{momentsUserProfileInfo}, this, f, false, 17352).f1422a || momentsUserProfileInfo == null) {
            return;
        }
        if (com.xunmeng.pinduoduo.timeline.b.bc.a(this.t, momentsUserProfileInfo)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.p, ImString.get(R.string.app_timeline_profile_page_title));
            if (com.xunmeng.pinduoduo.timeline.b.ap.Y()) {
                this.P.setVisibility(0);
                z = false;
            } else {
                this.P.setVisibility(8);
            }
        } else {
            TextView textView = this.p;
            Object[] objArr = new Object[1];
            ExtUserInfo extUserInfo = this.s;
            if (extUserInfo != null && extUserInfo.getGender() == 1) {
                str = ImString.get(R.string.app_timeline_male);
            } else {
                str = ImString.get(R.string.app_timeline_female);
            }
            objArr[0] = str;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString(R.string.app_timeline_profile_other_title, objArr));
            this.P.setVisibility(8);
        }
        TextView textView2 = this.r;
        if (textView2 != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            textView2.setVisibility(i);
        }
        this.q.setText(ImString.get(R.string.app_timeline_expand_more));
        IconView iconView = this.q;
        if (!z) {
            i2 = 8;
        }
        iconView.setVisibility(i2);
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(3640192).impr().track();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.o, 8);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, f, false, 17353).f1422a && view.getId() == R.id.pdd_res_0x7f090e50) {
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(3640192).click().track();
            com.xunmeng.pinduoduo.amui.popupwindow.a g = com.xunmeng.pinduoduo.timeline.b.ai.g(this.q, this.n, new k.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.w
                private final t b;

                @Override // com.xunmeng.pinduoduo.timeline.view.c.k.a
                public void a(boolean z) {
                    this.b.l(z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
            if (g != null) {
                g.setOnDismissListener(new PopupWindow.OnDismissListener(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.x

                    /* renamed from: a  reason: collision with root package name */
                    private final t f24350a;

                    @Override // android.widget.PopupWindow.OnDismissListener
                    public void onDismiss() {
                        this.f24350a.h();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f24350a = this;
                    }
                });
                g.t();
                this.q.setText(ImString.get(R.string.app_timeline_expand_show_icon));
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: g */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.h hVar) {
        MomentsUserProfileInfo momentsUserProfileInfo;
        if (com.android.efix.d.c(new Object[]{hVar}, this, f, false, 17350).f1422a || (momentsUserProfileInfo = hVar.b) == null) {
            return;
        }
        this.t = momentsUserProfileInfo.getOtherScid();
        this.s = momentsUserProfileInfo.getUserInfo();
        S(momentsUserProfileInfo);
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f, false, 17357);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(boolean z) {
        String str;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075kI\u0005\u0007%s\u0005\u0007%s", "0", Boolean.valueOf(this.n), Boolean.valueOf(z));
        TextView textView = this.r;
        if (textView != null) {
            if (z) {
                str = ImString.get(R.string.app_timeline_profile_page_filter_selected);
            } else {
                str = ImString.get(R.string.app_timeline_profile_page_filter_all);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, str);
        }
        if (z != this.n) {
            this.n = z;
            if (this.x != null && (this.x instanceof com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a)) {
                ((com.xunmeng.pinduoduo.timeline.new_moments.profile.b.a) this.x).aj(this.n);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f, false, 17354).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        this.q.setText(ImString.get(R.string.app_timeline_expand_more));
    }

    public t(View view) {
        super(view);
        Q(view);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        Activity activity = (Activity) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.v).h(y.f24351a).j(null);
        if (com.xunmeng.pinduoduo.util.x.a(activity)) {
            com.xunmeng.pinduoduo.social.common.util.bj.b(activity, ImString.get(R.string.app_timeline_profile_page_privacy_url), "ProfileFilterCell", "pxq_privacy_protection_notice_popup");
        }
    }
}
