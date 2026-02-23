package com.xunmeng.pinduoduo.social.topic.component.element;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicEmptyViewComponent extends AbsTopicUiComponent {
    private final boolean showBottomGuideButton;
    private final boolean showYellowBanner;
    private String textEmpty;

    private void addTopicBottomGuideButtonComponent(View view) {
        TopicBottomGuideButtonComponent topicBottomGuideButtonComponent = new TopicBottomGuideButtonComponent(true);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.pdd_res_0x7f0906a3);
        if (frameLayout != null) {
            addChildComponent(topicBottomGuideButtonComponent, this.mContext, frameLayout, getProps());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$iniView$0$TopicEmptyViewComponent(View view) {
        dispatchSingleEvent(Event.obtain("event_back_click", null));
    }

    public TopicEmptyViewComponent(boolean z) {
        this.showYellowBanner = z;
        this.showBottomGuideButton = false;
    }

    public TopicEmptyViewComponent(boolean z, String str, boolean z2) {
        this.showYellowBanner = z;
        this.textEmpty = str;
        this.showBottomGuideButton = z2;
    }

    private void handleYellowBannerView(boolean z, View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091f08);
        if (findViewById != null) {
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) findViewById.findViewById(R.id.pdd_res_0x7f091beb), ImString.getString((int) R.string.app_social_topic_banner_hint_v2));
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
        }
    }

    private void iniView(View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090602);
        if (findViewById != null) {
            ((ViewGroup.MarginLayoutParams) findViewById.getLayoutParams()).topMargin = (int) (ScreenUtil.getScreenHeight() / 4.0f);
        }
        FlexibleTextView flexibleTextView = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090601);
        if (flexibleTextView != null) {
            flexibleTextView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.c

                /* renamed from: a  reason: collision with root package name */
                private final TopicEmptyViewComponent f22518a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f22518a.lambda$iniView$0$TopicEmptyViewComponent(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22518a = this;
                }
            });
        }
        TextView textView = (TextView) view.findViewById(R.id.tv_title);
        if (!TextUtils.isEmpty(this.textEmpty) && textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.textEmpty);
        }
        handleYellowBannerView(this.showYellowBanner, view);
        if (this.showBottomGuideButton) {
            if (flexibleTextView != null) {
                flexibleTextView.setVisibility(8);
            }
            addTopicBottomGuideButtonComponent(view);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        super.onComponentCreate(context, view, (View) bVar);
        View inflate = LayoutInflater.from(context).inflate(R.layout.pdd_res_0x7f0c05c5, (ViewGroup) view);
        if (inflate != null) {
            iniView(inflate);
        }
        this.mUiView = inflate;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "component_moments_view_empty";
    }
}
