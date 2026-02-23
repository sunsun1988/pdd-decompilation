package com.xunmeng.pinduoduo.notificationbox.ui;

import android.content.Intent;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MessageSettingFragment extends PDDFragment implements CompoundButton.OnCheckedChangeListener, CommonTitleBar.OnTitleBarListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18529a;
    private boolean j;
    private boolean k = false;
    @EventTrackInfo(key = "page_name", value = "message_receiving_settings")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "52956")
    private String pageSn;

    private void l() {
        if (com.android.efix.d.c(new Object[0], this, f18529a, false, 10107).f1422a) {
            return;
        }
        m();
        o();
        p();
    }

    private void m() {
        if (com.android.efix.d.c(new Object[0], this, f18529a, false, 10109).f1422a) {
            return;
        }
        CommonTitleBar commonTitleBar = (CommonTitleBar) this.rootView.findViewById(R.id.pdd_res_0x7f09057a);
        commonTitleBar.setTitle(ImString.getString((int) R.string.app_notification_activity_message_setting));
        commonTitleBar.setOnTitleBarListener(this);
    }

    private void n() {
        if (com.android.efix.d.c(new Object[0], this, f18529a, false, 10110).f1422a) {
            return;
        }
        TextView textView = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0919e5);
        TextView textView2 = (TextView) this.rootView.findViewById(R.id.pdd_res_0x7f0919e8);
        if (com.xunmeng.pinduoduo.basekit.util.p.a(getContext())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_notification_box_switch_on));
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString((int) R.string.app_notification_box_notification_on_note));
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_notification_box_switch_off));
        ClickableSpan clickableSpan = new ClickableSpan() { // from class: com.xunmeng.pinduoduo.notificationbox.ui.MessageSettingFragment.1
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint textPaint) {
                textPaint.setColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#0077f3"));
                textPaint.setUnderlineText(false);
            }

            @Override // android.text.style.ClickableSpan
            public void onClick(View view) {
                PermissionManager.requestNotificationPermission(view.getContext(), new PermissionManager.CallBack() { // from class: com.xunmeng.pinduoduo.notificationbox.ui.MessageSettingFragment.1.1
                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onFailedCallBack() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074e0", "0");
                    }

                    @Override // com.xunmeng.pinduoduo.permission.PermissionManager.CallBack
                    public void onSuccessCallBack() {
                        PLog.logI(com.pushsdk.a.d, "\u0005\u00074dw", "0");
                    }
                });
                NewEventTrackerUtils.with(MessageSettingFragment.this.getContext()).pageElSn(2593928).click().track();
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074dC", "0");
            }
        };
        if (!this.k) {
            this.k = true;
            NewEventTrackerUtils.with(getContext()).pageElSn(2593928).impr().track();
        }
        SpannableString spannableString = new SpannableString(ImString.getString((int) R.string.app_notification_box_notification_off_note));
        spannableString.setSpan(clickableSpan, spannableString.length() - 3, spannableString.length(), 33);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, spannableString);
        textView2.setMovementMethod(LinkMovementMethod.getInstance());
    }

    private void o() {
        if (com.android.efix.d.c(new Object[0], this, f18529a, false, 10111).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.chat.api.c.d b = com.xunmeng.pinduoduo.chat.api.c.a.a().b();
        Switch r1 = (Switch) this.rootView.findViewById(R.id.pdd_res_0x7f0915f1);
        Switch r2 = (Switch) this.rootView.findViewById(R.id.pdd_res_0x7f0915f4);
        Switch r3 = (Switch) this.rootView.findViewById(R.id.pdd_res_0x7f0915f5);
        r1.setChecked(b.c);
        r2.setChecked(b.b);
        r3.setChecked(b.f8954a);
        r1.setOnCheckedChangeListener(this);
        r2.setOnCheckedChangeListener(this);
        r3.setOnCheckedChangeListener(this);
    }

    private void p() {
        if (com.android.efix.d.c(new Object[0], this, f18529a, false, 10113).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageSettingFragment#setMsgBoxCell", new Runnable(this) { // from class: com.xunmeng.pinduoduo.notificationbox.ui.a

            /* renamed from: a  reason: collision with root package name */
            private final MessageSettingFragment f18535a;

            @Override // java.lang.Runnable
            public void run() {
                this.f18535a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18535a = this;
            }
        });
        NewEventTrackerUtils.with(getContext()).pageElSn(2593952).impr().track();
        this.rootView.findViewById(R.id.pdd_res_0x7f0913f1).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.ui.b

            /* renamed from: a  reason: collision with root package name */
            private final MessageSettingFragment f18536a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f18536a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18536a = this;
            }
        });
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_live_notification_switch_5330", true)) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView.findViewById(R.id.pdd_res_0x7f0913b6), 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.rootView.findViewById(R.id.pdd_res_0x7f0913b6), 8);
        }
        this.rootView.findViewById(R.id.pdd_res_0x7f0913b6).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.ui.c

            /* renamed from: a  reason: collision with root package name */
            private final MessageSettingFragment f18537a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f18537a.f(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18537a = this;
            }
        });
        View findViewById = this.rootView.findViewById(R.id.pdd_res_0x7f091408);
        if (com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_enable_promotion_msg_notify_setting_6580", true)) {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(findViewById, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.notificationbox.ui.d

                /* renamed from: a  reason: collision with root package name */
                private final MessageSettingFragment f18538a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    this.f18538a.d((View) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f18538a = this;
                }
            });
        } else {
            com.xunmeng.pinduoduo.chat.api.foundation.m.a(findViewById, e.f18539a);
        }
    }

    private void q() {
        if (com.android.efix.d.c(new Object[0], this, f18529a, false, 10115).f1422a) {
            return;
        }
        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "MessageSettingFragment#setMsgBoxCell2", new Runnable(this) { // from class: com.xunmeng.pinduoduo.notificationbox.ui.f

            /* renamed from: a  reason: collision with root package name */
            private final MessageSettingFragment f18540a;

            @Override // java.lang.Runnable
            public void run() {
                this.f18540a.b();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18540a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r(JSONObject jSONObject) {
        JSONObject optJSONObject;
        boolean z = false;
        if (!com.android.efix.d.c(new Object[]{jSONObject}, this, f18529a, false, 10116).f1422a && isAdded() && jSONObject != null) {
            if (jSONObject.has("result") && (optJSONObject = jSONObject.optJSONObject("result")) != null) {
                if (optJSONObject.has("send_market")) {
                    z = optJSONObject.optBoolean("send_market");
                }
                if (optJSONObject.has("send_live_card")) {
                    optJSONObject.optBoolean("send_live_card");
                }
            }
            this.j = z;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.notificationbox.ui.g

            /* renamed from: a  reason: collision with root package name */
            private final MessageSettingFragment f18541a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f18541a.e(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f18541a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f18529a, false, 10100);
        if (c.f1422a) {
            return (View) c.b;
        }
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c0749, viewGroup, false);
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, f18529a, false, 10117).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        if (i == 100) {
            q();
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
    public void onBack(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f18529a, false, 10118).f1422a) {
            return;
        }
        finish();
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        if (com.android.efix.d.c(new Object[]{compoundButton, new Byte(z ? (byte) 1 : (byte) 0)}, this, f18529a, false, 10119).f1422a) {
            return;
        }
        int id = compoundButton.getId();
        if (id == R.id.pdd_res_0x7f0915f1) {
            com.xunmeng.pinduoduo.chat.api.c.a.a().c(z);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dD\u0005\u0007%b", "0", Boolean.valueOf(z));
        } else if (id == R.id.pdd_res_0x7f0915f4) {
            com.xunmeng.pinduoduo.chat.api.c.a.a().e(z);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dE\u0005\u0007%b", "0", Boolean.valueOf(z));
        } else if (id == R.id.pdd_res_0x7f0915f5) {
            com.xunmeng.pinduoduo.chat.api.c.a.a().d(z);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074dV\u0005\u0007%b", "0", Boolean.valueOf(z));
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, f18529a, false, 10105).f1422a) {
            return;
        }
        super.onStart();
        n();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{view, bundle}, this, f18529a, false, 10103).f1422a) {
            return;
        }
        super.onViewCreated(view, bundle);
        l();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b() {
        HttpCall.get().url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/fission/functions/app-chat/chat-settings?pdduid=" + com.aimi.android.common.auth.b.g()).tag(requestTag()).method("GET").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.notificationbox.ui.MessageSettingFragment.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                MessageSettingFragment.this.r(jSONObject);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        new com.xunmeng.pinduoduo.api_router.interfaces.d(getContext(), "pdd_promotion_msg_notify_setting.html").r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(View view) {
        com.xunmeng.pinduoduo.api_router.interfaces.d dVar = new com.xunmeng.pinduoduo.api_router.interfaces.d(getContext(), "chat_file_detail.html?page_redirect=chat_live_notify_setting&force_use_web_bundle=1");
        dVar.x(100, this);
        dVar.r();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        HttpCall.get().url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/fission/functions/app-chat/chat-settings?pdduid=" + com.aimi.android.common.auth.b.g()).tag(requestTag()).method("GET").header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.notificationbox.ui.MessageSettingFragment.2
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                MessageSettingFragment.this.r(jSONObject);
            }
        }).build().execute();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        NewEventTrackerUtils.with(getContext()).pageElSn(2593952).click().track();
        ForwardProps forwardProps = new ForwardProps("notification_box_notify_setting.html");
        forwardProps.setType("pdd_notification_box_notify_setting");
        forwardProps.setProps("{\"pass_value\":" + this.j + ",\"from_page\":\"new_message_setting\"}");
        com.xunmeng.pinduoduo.router.e.g(this, 100, forwardProps, null);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.CommonTitleBar.OnTitleBarListener
    public void onShare(View view) {
    }
}
