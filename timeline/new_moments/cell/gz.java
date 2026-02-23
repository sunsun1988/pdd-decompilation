package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Medal;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class gz extends com.xunmeng.pinduoduo.timeline.new_moments.base.c<com.xunmeng.pinduoduo.social.new_moments.a.v> {
    public static com.android.efix.a o;
    private final ImageView Q;
    private final TextView R;
    private final View S;
    private final FlexibleLinearLayout T;
    private final FlexibleLinearLayout U;
    private final ImageView V;
    private final FlexibleTextView W;
    private final View.OnClickListener X;
    public Moment p;

    private void Y(Medal medal) {
        if (!com.android.efix.d.c(new Object[]{medal}, this, o, false, 23728).f1422a && this.T != null && this.U != null && this.V != null && this.W != null) {
            final Medal.MedalTicket medalTicket = (Medal.MedalTicket) com.xunmeng.pinduoduo.arch.foundation.b.f.c(medal).h(hb.f24046a).j(null);
            if (medalTicket != null) {
                this.U.setVisibility(0);
                com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(medalTicket.getIcon()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.V);
                this.W.setText(medalTicket.getText());
                this.T.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, medalTicket) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hc
                    private final gz b;
                    private final Medal.MedalTicket c;

                    @Override // com.xunmeng.pinduoduo.social.common.view.q
                    public void a(View view) {
                        this.b.r(this.c, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = this;
                        this.c = medalTicket;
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
                return;
            }
            this.U.setVisibility(8);
            this.T.setOnClickListener(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: q */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.v vVar) {
        float f;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{vVar}, this, o, false, 23726).f1422a) {
            return;
        }
        Moment moment = vVar.f22316a;
        this.p = moment;
        if (moment == null) {
            return;
        }
        if (ScreenUtil.getDisplayWidth(this.itemView.getContext()) < ScreenUtil.dip2px(360.0f)) {
            z = true;
        }
        View view = this.S;
        if (view != null) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (z) {
                f = 246.0f;
            } else {
                f = 276.0f;
            }
            layoutParams.width = ScreenUtil.dip2px(f);
            this.S.setLayoutParams(layoutParams);
        }
        Medal medal = this.p.getMedal();
        if (medal != null) {
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(medal.getMedalIcon()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(this.Q);
            Medal.MedalTicket medalTicket = medal.getMedalTicket();
            TextView textView = this.R;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, medal.getAchieveDesc());
                if (medalTicket != null) {
                    this.R.setTextSize(1, 16.0f);
                } else {
                    this.R.setTextSize(1, 14.0f);
                }
            }
            View view2 = this.S;
            if (view2 != null) {
                view2.setOnClickListener(this.X);
            }
            Y(medal);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(Medal.MedalTicket medalTicket, View view) {
        final Moment moment = (Moment) com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.v) this.i).h(hd.f24047a).j(null);
        RouterService.getInstance().builder(this.itemView.getContext(), medalTicket.getLinkUrl()).t(com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), moment).pageElSn(7803376).click().track()).y(new RouterService.a(this, moment) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.he
            private final gz b;
            private final Moment c;

            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i, Intent intent) {
                this.b.s(this.c, i, intent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = moment;
            }
        }).r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(View view) {
        String str;
        Moment moment = this.p;
        if (moment != null && moment.getMedal() != null) {
            Medal medal = this.p.getMedal();
            Map<String, String> track = com.xunmeng.pinduoduo.social.common.util.h.c(this.itemView.getContext(), this.p).append("medal_level", medal.getMedalLevel()).append("medal_type", medal.getMedalType()).pageElSn(8261672).click().track();
            User user = this.p.getUser();
            Context context = this.itemView.getContext();
            String momentScid = this.p.getMomentScid();
            if (user != null) {
                str = user.getDisplayName();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.timeline.b.ar.u(context, momentScid, str, track, new RouterService.a() { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.gz.1
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
                public void a(int i, Intent intent) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i), intent}, this, b, false, 23727).f1422a) {
                        return;
                    }
                    gz gzVar = gz.this;
                    gzVar.g(gzVar.p);
                }
            });
        }
    }

    public gz(View view) {
        super(view);
        this.X = new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ha
            private final gz b;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.t(view2);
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
            public void onClick(View view2) {
                com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
            }
        };
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b39);
        this.R = (TextView) view.findViewById(R.id.pdd_res_0x7f0916a7);
        this.S = view.findViewById(R.id.pdd_res_0x7f090ed6);
        this.T = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090ed9);
        this.U = (FlexibleLinearLayout) view.findViewById(R.id.pdd_res_0x7f090ed8);
        this.V = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b3a);
        this.W = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f09198f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(Moment moment, int i, Intent intent) {
        g(moment);
    }
}
