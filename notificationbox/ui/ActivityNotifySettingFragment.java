package com.xunmeng.pinduoduo.notificationbox.ui;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.notificationbox.aj;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ActivityNotifySettingFragment extends PDDFragment implements com.xunmeng.pinduoduo.notificationbox.f.b {
    com.xunmeng.pinduoduo.notificationbox.e.a c = new com.xunmeng.pinduoduo.notificationbox.e.a();
    private String e;
    @EventTrackInfo(key = "page_name", value = "promotion_notification_reminder_setting")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "32261")
    private String pageSn;

    @Override // com.xunmeng.pinduoduo.notificationbox.f.b
    public void a(long j, boolean z) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074dO\u0005\u0007%s\u0005\u0007%s", "0", Long.valueOf(j), Boolean.valueOf(z));
        if (isAdded()) {
            if (!h() && !i()) {
                new aj().c(j, !z ? 1 : 0, "1", 50);
                return;
            }
            NewEventTrackerUtils.with(getContext()).pageElSn(4890649).append("checked", z ? 1 : 0).click().track();
            Message0 message0 = new Message0("notibox_activity_notify_set_changed");
            message0.put("tag_id", Long.valueOf(j));
            message0.put("is_remind_closed", Boolean.valueOf(!z ? 1 : 0));
            MessageCenter.getInstance().send(message0);
        }
    }

    private String f() {
        if (TextUtils.isEmpty(this.e)) {
            String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(getReferPageContext(), "refer_page_id");
            if (!TextUtils.isEmpty(str) && str.contains("_")) {
                for (String str2 : com.xunmeng.pinduoduo.aop_defensor.l.k(str, "_")) {
                    if (TextUtils.equals("10076", str2)) {
                        return "pdd_notification_box";
                    }
                }
            }
        }
        return this.e;
    }

    private boolean h() {
        return TextUtils.equals(this.e, "pdd_notification_box");
    }

    private boolean i() {
        return TextUtils.equals(this.e, "old_notification_setting");
    }

    private void g(View view) {
        CommonTitleBar commonTitleBar = (CommonTitleBar) view.findViewById(R.id.pdd_res_0x7f09057a);
        commonTitleBar.setTitle(ImString.getString((int) R.string.app_notification_activity_notify_remind_set_title));
        commonTitleBar.setOnTitleBarListener(new CommonTitleBar.OnTitleBarListener() { // from class: com.xunmeng.pinduoduo.notificationbox.ui.ActivityNotifySettingFragment.1
            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                ActivityNotifySettingFragment.this.finish();
            }

            @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
            public void onShare(View view2) {
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    protected View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0383, viewGroup, false);
        String f = f();
        this.e = f;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074dM\u0005\u0007%s", "0", f);
        g(inflate);
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        String str;
        JsonObject jsonObject;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS)) {
            ForwardProps forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS);
            if (forwardProps != null && !TextUtils.isEmpty(forwardProps.getProps()) && (jsonObject = (JsonObject) JSONFormatUtils.fromJson(forwardProps.getProps(), JsonObject.class)) != null) {
                jsonObject.get("pass_value");
                JsonElement jsonElement = jsonObject.get("from_page");
                if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                    this.e = jsonElement.getAsString();
                }
            }
            if (!h() && !i()) {
                str = com.pushsdk.a.d;
            } else {
                str = "box_activity_setting";
            }
            this.c.f(str);
            this.c.d = this;
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        LoadingType loadingType = LoadingType.BLACK;
        String str = com.pushsdk.a.d;
        showLoading(com.pushsdk.a.d, loadingType);
        this.c.g((ViewGroup) view.findViewById(R.id.pdd_res_0x7f090e2b), (h() || i()) ? "box_activity_setting" : "box_activity_setting", this);
    }

    @Override // com.xunmeng.pinduoduo.notificationbox.f.b
    public void b() {
        hideLoading();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }
}
