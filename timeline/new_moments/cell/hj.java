package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.content.Intent;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.timeline.guidance.tipmanager.ClickGuideTipManager;
import com.xunmeng.pinduoduo.timeline.internal.BaseSocialFragment;
import java.util.HashSet;
import java.util.Set;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class hj extends am<com.xunmeng.pinduoduo.social.new_moments.a.w> implements com.xunmeng.pinduoduo.timeline.guidance.a.d {
    public static com.android.efix.a W;
    private boolean aa;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.cell.am
    public void U(final View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, W, false, 23730).f1422a) {
            return;
        }
        this.Q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b03);
        this.R = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090e7d);
        this.S = (TextView) view.findViewById(R.id.pdd_res_0x7f091acd);
        if (this.R != null) {
            this.R.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.hk
                private final hj b;
                private final View c;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.Y(this.c, view2);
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
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.c, com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: X */
    public void e(com.xunmeng.pinduoduo.social.new_moments.a.w wVar) {
        Moment.RedEnvelopeInfo redEnvelopeInfo;
        boolean z = true;
        if (com.android.efix.d.c(new Object[]{wVar}, this, W, false, 23732).f1422a) {
            return;
        }
        this.T = wVar.f22316a;
        if (this.T == null || (redEnvelopeInfo = this.T.getRedEnvelopeInfo()) == null) {
            return;
        }
        V(redEnvelopeInfo);
        this.aa = (redEnvelopeInfo.getAnimation() == 1 && redEnvelopeInfo.getStatus() == 0) ? false : false;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Set<String> o() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, W, false, 23736);
        if (c.f1422a) {
            return (Set) c.b;
        }
        HashSet hashSet = new HashSet();
        hashSet.add(ClickGuideTipManager.class.getCanonicalName());
        return hashSet;
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public View p(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, W, false, 23737);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (TextUtils.equals(str, ClickGuideTipManager.class.getCanonicalName())) {
            return this.R;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.a(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public boolean q(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, W, false, 23739);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (TextUtils.equals(str, ClickGuideTipManager.class.getCanonicalName())) {
            return this.aa;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.b(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object r(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, W, false, 23743);
        if (c.f1422a) {
            return c.b;
        }
        if (TextUtils.equals(str, ClickGuideTipManager.class.getCanonicalName())) {
            return com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.w) this.i).h(hl.f24053a).j(null);
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.c(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public String s(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, W, false, 23751);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.d(this, str);
    }

    @Override // com.xunmeng.pinduoduo.timeline.guidance.a.d
    public Object t(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, W, false, 23750);
        if (c.f1422a) {
            return c.b;
        }
        if (TextUtils.equals(str, ClickGuideTipManager.class.getCanonicalName())) {
            return com.xunmeng.pinduoduo.arch.foundation.b.f.c((com.xunmeng.pinduoduo.social.new_moments.a.w) this.i).h(hm.f24054a).j(null);
        }
        return com.xunmeng.pinduoduo.timeline.guidance.a.e.e(this, str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Y(View view, View view2) {
        if (this.T == null) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.T).pageElSn(2543030).click().track();
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075iP\u0005\u0007%s", "0", this.T.getRouteUrl());
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.T).h(hn.f24055a).j(com.pushsdk.a.d);
        if (F()) {
            com.xunmeng.pinduoduo.timeline.manager.k.c().b = str;
        }
        com.xunmeng.pinduoduo.timeline.redenvelope.c.f.d(view.getContext(), this.T, this.x, 2, null, new RouterService.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.cell.ho
            private final hj b;

            @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
            public void a(int i, Intent intent) {
                this.b.Z(i, intent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        Fragment d = d();
        if (d instanceof BaseSocialFragment) {
            ((BaseSocialFragment) d).s().hideTip(ClickGuideTipManager.class.getCanonicalName());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void Z(int i, Intent intent) {
        l(this.T);
    }

    public hj(View view) {
        super(view);
    }
}
