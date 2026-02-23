package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Medal;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ar extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.o> {
    private final TextView g;
    private final LinearLayout h;
    private MomentsUserProfileInfo l;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.o oVar) {
        String str;
        String str2;
        int i;
        MomentsUserProfileInfo momentsUserProfileInfo = oVar.b;
        this.l = momentsUserProfileInfo;
        if (momentsUserProfileInfo == null) {
            return;
        }
        int totalMedalCount = momentsUserProfileInfo.getMedal().getTotalMedalCount();
        String moduleName = this.l.getMedal().getModuleName();
        boolean z = true;
        if (!TextUtils.isEmpty(moduleName)) {
            if (totalMedalCount > 0) {
                moduleName = moduleName + ImString.getString(R.string.app_timeline_profile_common_interest_desc, Integer.valueOf(totalMedalCount));
            }
            TextView textView = this.g;
            if (textView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, moduleName);
            }
        } else if (totalMedalCount > 0) {
            TextView textView2 = this.g;
            Object[] objArr = new Object[2];
            if (this.l.getUserInfo().isSelf()) {
                str2 = ImString.getString((int) R.string.app_timeline_user_medal_me);
            } else if (this.l.getUserInfo().getGender() == 1) {
                str2 = ImString.get(R.string.app_timeline_male);
            } else {
                str2 = ImString.get(R.string.app_timeline_female);
            }
            objArr[0] = str2;
            objArr[1] = Integer.valueOf(totalMedalCount);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString(R.string.app_timeline_user_medal_entrance, objArr));
        } else {
            TextView textView3 = this.g;
            Object[] objArr2 = new Object[1];
            if (this.l.getUserInfo().isSelf()) {
                str = ImString.getString((int) R.string.app_timeline_user_medal_me);
            } else if (this.l.getUserInfo().getGender() == 1) {
                str = ImString.get(R.string.app_timeline_male);
            } else {
                str = ImString.get(R.string.app_timeline_female);
            }
            objArr2[0] = str;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.getString(R.string.app_timeline_user_medal_entrance_default, objArr2));
        }
        List<Medal> medalList = this.l.getMedal().getMedalList();
        this.h.removeAllViews();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(36.0f), ScreenUtil.dip2px(30.0f));
        if (ScreenUtil.px2dip(ScreenUtil.getDisplayWidth(this.itemView.getContext())) >= 350) {
            z = false;
        }
        if (z) {
            i = 4;
        } else {
            i = 5;
        }
        int min = Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(medalList), i);
        for (int i2 = 0; i2 < min; i2++) {
            ImageView imageView = new ImageView(this.itemView.getContext());
            imageView.setLayoutParams(layoutParams);
            this.h.addView(imageView);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(((Medal) com.xunmeng.pinduoduo.aop_defensor.l.y(medalList, i2)).getMedalIcon()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).into(imageView);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view, View view2) {
        if (this.l != null) {
            com.xunmeng.pinduoduo.timeline.b.ar.t(view.getContext(), this.l.getOtherScid(), this.l.getUserInfo().getDisplayName(), EventTrackSafetyUtils.with(view.getContext()).pageElSn(6254185).click().track());
        }
    }

    public ar(final View view) {
        super(view);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.h = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090ed7);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090df6);
        view.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, view) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.as
            private final ar b;
            private final View c;

            @Override // com.xunmeng.pinduoduo.social.common.view.q
            public void a(View view2) {
                this.b.f(this.c, view2);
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
        com.xunmeng.pinduoduo.social.common.util.al.a(view.getContext()).g(R.color.pdd_res_0x7f060086).h(R.color.pdd_res_0x7f060260).p(findViewById);
    }
}
