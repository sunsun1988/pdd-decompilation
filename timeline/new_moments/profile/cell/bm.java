package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bm extends com.xunmeng.pinduoduo.timeline.new_moments.base.a<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.t> {
    private static final boolean g = AbTest.instance().isFlowControl("app_timeline_enable_use_foreground_transform_6250", true);
    private final TextView h;
    private final LinearLayout l;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.a
    /* renamed from: a */
    public void e(com.xunmeng.pinduoduo.timeline.new_moments.profile.a.t tVar) {
        MomentsUserProfileInfo.TopicEntrance topicEntrance;
        boolean z;
        int i;
        MomentsUserProfileInfo momentsUserProfileInfo = tVar.b;
        if (momentsUserProfileInfo == null || (topicEntrance = momentsUserProfileInfo.getTopicEntrance()) == null) {
            return;
        }
        if (ScreenUtil.getDisplayWidth(this.itemView.getContext()) < ScreenUtil.dip2px(360.0f)) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = this.h;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, topicEntrance.getModuleName());
        }
        final List<String> guideImage = topicEntrance.getGuideImage();
        LinearLayout linearLayout = this.l;
        if (linearLayout != null) {
            linearLayout.removeAllViews();
            if (guideImage.isEmpty()) {
                this.l.setVisibility(8);
            } else {
                this.l.setVisibility(0);
                if (z) {
                    i = 2;
                } else {
                    i = 3;
                }
                int min = Math.min(i, com.xunmeng.pinduoduo.aop_defensor.l.u(guideImage));
                for (int i2 = 0; i2 < min; i2++) {
                    String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.y(guideImage, i2);
                    if (!TextUtils.isEmpty(str)) {
                        FlexibleImageView flexibleImageView = new FlexibleImageView(this.itemView.getContext());
                        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(ScreenUtil.dip2px(52.0f), ScreenUtil.dip2px(52.0f));
                        layoutParams.rightMargin = ScreenUtil.dip2px(6.0f);
                        flexibleImageView.c(ScreenUtil.dip2px(2.0f));
                        if (g) {
                            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).transform(new com.xunmeng.android_ui.transforms.c(this.itemView.getContext(), 167772160), new CenterCrop(this.itemView.getContext())).load(str).into(flexibleImageView);
                        } else {
                            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(str).centerCrop().into(flexibleImageView);
                        }
                        this.l.addView(flexibleImageView, layoutParams);
                    }
                }
            }
        }
        EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7354722).appendSafely("pic_num", (Object) Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(guideImage))).impr().track();
        final String landUrl = topicEntrance.getLandUrl();
        PLog.logI("ProfileTopicEntranceCell", "landurl is " + landUrl, "0");
        if (!TextUtils.isEmpty(landUrl)) {
            this.itemView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this, guideImage, landUrl) { // from class: com.xunmeng.pinduoduo.timeline.new_moments.profile.cell.bn
                private final bm b;
                private final List c;
                private final String d;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.f(this.c, this.d, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = guideImage;
                    this.d = landUrl;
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
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(List list, String str, View view) {
        RouterService.getInstance().go(this.itemView.getContext(), str, EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(7354722).appendSafely("pic_num", (Object) Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.u(list))).click().track());
    }

    public bm(View view) {
        super(view);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091c00);
        this.l = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f98);
    }
}
