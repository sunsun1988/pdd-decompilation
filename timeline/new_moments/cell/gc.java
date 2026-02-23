package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class gc extends am<com.xunmeng.pinduoduo.social.new_moments.a.r> {
    public static com.android.efix.a o;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.am
    public void U(final View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, o, false, 23700).f1422a) {
            return;
        }
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b03);
        this.R = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090e7d);
        if (this.R != null) {
            this.R.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.gd
                private final gc b;
                private final View c;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.q(this.c, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = view;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view2) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view2);
                }
            });
        }
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f091acd);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: p */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.r rVar) {
        Moment.RedEnvelopeInfo redEnvelopeInfo;
        if (com.android.efix.d.c(new Object[]{rVar}, this, o, false, 23723).f1422a) {
            return;
        }
        this.T = rVar.f22316a;
        if (this.T == null || (redEnvelopeInfo = this.T.getRedEnvelopeInfo()) == null) {
            return;
        }
        V(redEnvelopeInfo);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view, View view2) {
        if (this.T == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.T).pageElSn(2543030).click().track();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iV\u0005\u0007%s", "0", this.T.getRouteUrl());
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T.getMallUpdateInfo()).h(ge.f24026a).j(0L));
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mall_id", c);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
        com.xunmeng.pinduoduo.timeline.redenvelope.c.f.d(view.getContext(), this.T, this.x, 4, jSONObject, new RouterService.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.gf
            private final gc b;

            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i, Intent intent) {
                this.b.r(i, intent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(int i, Intent intent) {
        g(this.T);
    }

    public gc(View view) {
        super(view);
    }
}
