package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.content.Intent;
import android.text.TextUtils;
import android.view.View;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleRelativeLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.entity.ExtUserInfo;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ay extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.r> {
    private MomentsUserProfileInfo l;
    private FlexibleRelativeLayout m;
    private RoundedImageView n;
    private FlexibleTextView o;
    private FlexibleTextView p;
    private ExtUserInfo q;
    private String r;

    private void P() {
        int i;
        String str = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(bk.f24337a).h(bl.f24338a).j(com.pushsdk.a.d);
        if (!TextUtils.isEmpty(str)) {
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(5264076).append("scid", this.r);
            ExtUserInfo extUserInfo = this.q;
            if (extUserInfo != null && extUserInfo.isFriend()) {
                i = 1;
            } else {
                i = 0;
            }
            RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(this.itemView.getContext(), str).t(append.append("profile_scene", i).click().track()).y(new RouterService.a(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.bb
                private final ay b;

                @Override // com.xunmeng.pinduoduo.api_router.interfaces.RouterService.a
                public void a(int i2, Intent intent) {
                    this.b.f(i2, intent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }));
        }
    }

    private void t() {
        if (this.m == null) {
            return;
        }
        MomentsUserProfileInfo momentsUserProfileInfo = this.l;
        if (momentsUserProfileInfo != null && momentsUserProfileInfo.getLowActiveCellVo() != null) {
            int i = 0;
            this.m.setVisibility(0);
            com.xunmeng.pinduoduo.social.common.util.e.e(this.itemView.getContext()).load((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(ba.f24328a).h(be.f24331a).j(com.pushsdk.a.d)).centerCrop().into(this.n);
            this.o.setText((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(bf.f24332a).h(bg.f24333a).k(new com.xunmeng.pinduoduo.arch.foundation.a.e(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.bh

                /* renamed from: a  reason: collision with root package name */
                private final ay f24334a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.e
                public Object get() {
                    return this.f24334a.g();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f24334a = this;
                }
            }));
            this.p.setText((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(bi.f24335a).h(bj.f24336a).j(ImString.getString((int) R.string.app_timeline_profile_page_go_red_envelope)));
            EventTrackSafetyUtils.Builder append = EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(5264076).append("scid", this.r);
            ExtUserInfo extUserInfo = this.q;
            if (extUserInfo != null && extUserInfo.isFriend()) {
                i = 1;
            }
            append.append("profile_scene", i).impr().track();
            return;
        }
        this.m.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.r rVar) {
        MomentsUserProfileInfo momentsUserProfileInfo = rVar.b;
        this.l = momentsUserProfileInfo;
        if (momentsUserProfileInfo == null) {
            return;
        }
        this.r = momentsUserProfileInfo.getOtherScid();
        this.q = this.l.getUserInfo();
        t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(int i, Intent intent) {
        MomentsUserProfileInfo momentsUserProfileInfo = this.l;
        if (momentsUserProfileInfo != null) {
            momentsUserProfileInfo.setLowActiveCellVo(null);
        }
        t();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ String g() {
        return ImString.getString(R.string.app_timeline_profile_page_red_envelope, com.xunmeng.pinduoduo.social.common.util.ar.e((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(bc.f24329a).h(bd.f24330a).j(com.pushsdk.a.d), 6));
    }

    public ay(View view) {
        super(view);
        s(view);
    }

    private void s(View view) {
        FlexibleRelativeLayout flexibleRelativeLayout = (FlexibleRelativeLayout) view.findViewById(R.id.pdd_res_0x7f0907d4);
        this.m = flexibleRelativeLayout;
        if (flexibleRelativeLayout != null) {
            flexibleRelativeLayout.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.az
                private final ay b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.h(view2);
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
            });
        }
        this.n = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f090140);
        this.o = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907e6);
        this.p = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0907e5);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        P();
    }
}
