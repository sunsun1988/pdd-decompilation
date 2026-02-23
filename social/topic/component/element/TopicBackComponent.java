package com.xunmeng.pinduoduo.social.topic.component.element;

import android.content.Context;
import android.support.v4.content.ContextCompat;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleIconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.component.Event;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicBackComponent extends AbsTopicUiComponent {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentCreate$0$TopicBackComponent(View view) {
        dispatchSingleEvent(Event.obtain("event_back_click", null));
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.topic.component.c.b bVar) {
        super.onComponentCreate(context, view, (View) bVar);
        FlexibleIconView flexibleIconView = new FlexibleIconView(context);
        flexibleIconView.setLayoutParams(new ViewGroup.LayoutParams(-2, ScreenUtil.dip2px(41.0f)));
        flexibleIconView.setPadding(ScreenUtil.dip2px(15.0f), 0, ScreenUtil.dip2px(12.0f), 0);
        flexibleIconView.setGravity(17);
        flexibleIconView.setText(R.string.app_social_common_video_back);
        flexibleIconView.setTextSize(1, 22.0f);
        flexibleIconView.getRender().aN().a(ContextCompat.getColor(context, R.color.pdd_res_0x7f060210)).b(ContextCompat.getColor(context, R.color.pdd_res_0x7f060209)).c();
        ((ViewGroup) view).addView(flexibleIconView);
        flexibleIconView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.social.topic.component.element.a

            /* renamed from: a  reason: collision with root package name */
            private final TopicBackComponent f22484a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f22484a.lambda$onComponentCreate$0$TopicBackComponent(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22484a = this;
            }
        });
        this.mUiView = flexibleIconView;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "BackComponent";
    }
}
