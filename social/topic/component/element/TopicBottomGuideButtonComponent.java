package com.xunmeng.pinduoduo.social.topic.component.element;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicBottomGuideButtonComponent extends AbsTopicUiComponent {
    private final boolean isInEmptyView;
    private FrameLayout mFrameLayout;

    private void reportTrack() {
        NewEventTrackerUtils.with(this.mContext).pageElSn(7501429).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public boolean handleSingleEvent(Event event) {
        int i;
        if (TextUtils.equals(event.name, "component_event_page_fetch_data_success")) {
            Boolean bool = (Boolean) Event.getObject(event, Boolean.class);
            FrameLayout frameLayout = this.mFrameLayout;
            if (frameLayout != null && bool != null) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    i = 0;
                } else {
                    i = 8;
                }
                frameLayout.setVisibility(i);
                if (com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    reportTrack();
                    return true;
                }
                return true;
            }
            return true;
        }
        return super.handleSingleEvent(event);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$iniView$0$TopicBottomGuideButtonComponent(View view) {
        RouterService.getInstance().builder(this.mContext, com.xunmeng.pinduoduo.aop_defensor.r.a("pxq_public_topic_page.html").buildUpon().appendQueryParameter("activity_style_", String.valueOf(2)).appendQueryParameter("soc_from", "personal_homepage_entrance").appendQueryParameter("_x_popup_soc_from", "personal_homepage_entrance").appendQueryParameter("tab_id", "99999").build().toString()).t(EventTrackSafetyUtils.with(this.mContext).pageElSn(7501429).click().track()).r();
    }

    public TopicBottomGuideButtonComponent(boolean z) {
        this.isInEmptyView = z;
    }

    private void iniView(View view) {
        FlexibleIconView flexibleIconView = (FlexibleIconView) view.findViewById(R.id.pdd_res_0x7f0918b3);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906a1);
        this.mFrameLayout = frameLayout;
        if (frameLayout != null && this.isInEmptyView) {
            frameLayout.setPadding(ScreenUtil.dip2px(64.0f), ScreenUtil.dip2px(20.0f), ScreenUtil.dip2px(64.0f), 0);
            this.mFrameLayout.setBackgroundColor(0);
            this.mFrameLayout.setVisibility(0);
            reportTrack();
        }
        if (flexibleIconView != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(ImString.getString((int) R.string.app_social_topic_go_to_topic_recommend));
            spannableStringBuilder.append((CharSequence) "#");
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.amui.flexibleview.squire.a(ScreenUtil.dip2px(1.0f), 0), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) ImString.getString((int) R.string.app_social_topic_expand_right_icon));
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.social.common.s.j(ScreenUtil.dip2px(14.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            flexibleIconView.setText(spannableStringBuilder);
            flexibleIconView.setOnClickListener(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.b
                private final TopicBottomGuideButtonComponent b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view2) {
                    this.b.lambda$iniView$0$TopicBottomGuideButtonComponent(view2);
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
        com.xunmeng.pinduoduo.social.common.util.al.a(view.getContext()).r().q(flexibleIconView);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        super.onComponentCreate(context, view, (View) bVar);
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c05a0, (ViewGroup) view);
        if (inflate != null) {
            iniView(inflate);
        }
        this.mUiView = inflate;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "component_moments_view_bottom_guide";
    }
}
