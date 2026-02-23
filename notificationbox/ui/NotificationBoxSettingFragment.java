package com.xunmeng.pinduoduo.notificationbox.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class NotificationBoxSettingFragment extends PDDFragment implements CommonTitleBar.OnTitleBarListener {
    @EventTrackInfo(key = "page_name", value = "promotion_message_setting")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "32337")
    private String pageSn;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void a(View view) {
        ForwardProps forwardProps = new ForwardProps("notification_box_notify_setting.html");
        forwardProps.setType("pdd_notification_box_notify_setting");
        forwardProps.setProps("{\"from_page\":\"old_notification_setting\"}");
        com.xunmeng.pinduoduo.router.e.a(getContext(), forwardProps, null);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c074a, viewGroup, false);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        CommonTitleBar commonTitleBar = (CommonTitleBar) view.findViewById(R.id.pdd_res_0x7f09057a);
        commonTitleBar.setTitle(ImString.getString((int) R.string.app_notification_activity_notify_set_title));
        commonTitleBar.setOnTitleBarListener(this);
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0916b2), ImString.getString((int) R.string.app_notification_activity_notify_remind_set_hint));
        com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0916b1), ImString.getString((int) R.string.app_notification_activity_notify_remind_set_title));
        view.findViewById(R.id.pdd_res_0x7f091407).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.ui.h

            /* renamed from: a  reason: collision with root package name */
            private final NotificationBoxSettingFragment f18542a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f18542a.a(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18542a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
    public void onBack(View view) {
        finish();
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
    public void onShare(View view) {
    }
}
