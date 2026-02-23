package com.xunmeng.pinduoduo.timeline.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.r.a;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.timeline.view.b.a;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class an extends com.xunmeng.pinduoduo.widget.j implements com.xunmeng.pinduoduo.social.common.view.q {
    public final com.xunmeng.pinduoduo.social.common.g.b b;
    public Activity d;
    private final Moment q;
    private TextView r;
    private final TimelineInternalService s;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.a.an$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 implements ModuleServiceCallback<Boolean> {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Moment f22886a;
        final /* synthetic */ boolean b;

        AnonymousClass1(Moment moment, boolean z) {
            this.f22886a = moment;
            this.b = z;
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
        /* renamed from: d */
        public void onAction(Boolean bool) {
            if (com.xunmeng.pinduoduo.util.x.a(an.this.d)) {
                if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
                    if (an.this.b != null) {
                        an.this.b.e(this.f22886a);
                    }
                    if (this.b) {
                        an.this.e();
                        return;
                    }
                    return;
                }
                ActivityToastUtil.showActivityToast(an.this.d, ImString.get(R.string.moment_delete_feed_fail));
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
        public void onError(final int i, String str) {
            String str2 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.social.common.e.b.a()).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.timeline.a.aw

                /* renamed from: a  reason: collision with root package name */
                private final int f22894a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    String optString;
                    optString = ((JSONObject) obj).optString(this.f22894a + com.pushsdk.a.d);
                    return optString;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22894a = i;
                }
            }).j(com.pushsdk.a.d);
            if (!TextUtils.isEmpty(str2)) {
                ActivityToastUtil.showActivityToast(an.this.d, str2);
            } else {
                ActivityToastUtil.showActivityToast(an.this.d, ImString.get(R.string.moment_delete_feed_fail));
            }
        }

        @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
        public void onError(int i, String str, String str2) {
            com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
        }
    }

    private void v(Moment moment) {
        i(moment, false);
    }

    private void t(final Moment moment) {
        if (com.xunmeng.pinduoduo.util.x.a(this.d)) {
            com.xunmeng.pinduoduo.timeline.view.b.a aVar = new com.xunmeng.pinduoduo.timeline.view.b.a(this.d, moment, new a.InterfaceC0919a(this, moment) { // from class: com.xunmeng.pinduoduo.timeline.a.ar
                private final an b;
                private final Moment c;

                @Override // com.xunmeng.pinduoduo.timeline.view.b.a.InterfaceC0919a
                public void a(boolean z) {
                    this.b.i(this.c, z);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = moment;
                }
            });
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.timeline.view.b.a_5");
            aVar.show();
        }
    }

    private void u(final Moment moment) {
        if (com.xunmeng.pinduoduo.util.x.a(this.d)) {
            String str = ImString.get(R.string.app_timeline_moment_delete_feed);
            String str2 = ImString.get(R.string.app_timeline_moment_delete_feed_ok_btn);
            String str3 = ImString.get(R.string.app_timeline_moment_delete_feed_cancel_btn);
            String str4 = (String) a.C0881a.a(moment.getDeleteConfirmWindow()).g(as.f22890a).b();
            AlertDialogHelper.Builder onConfirm = AlertDialogHelper.build(this.d).title(str).showCloseBtn(true).confirm(str2).cancel(str3).onConfirm(new View.OnClickListener(this, moment) { // from class: com.xunmeng.pinduoduo.timeline.a.at

                /* renamed from: a  reason: collision with root package name */
                private final an f22891a;
                private final Moment b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f22891a.h(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22891a = this;
                    this.b = moment;
                }
            });
            if (!TextUtils.isEmpty(str4)) {
                onConfirm.content(str4);
            }
            onConfirm.show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: w */
    public void i(Moment moment, boolean z) {
        this.s.deleteMoment(this.d, moment.getTimestamp(), moment.getBroadcastSn(), new AnonymousClass1(moment, z));
    }

    private void x() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("10004");
        this.s.querySetting(this.d, jSONArray, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.a.au

            /* renamed from: a  reason: collision with root package name */
            private final an f22892a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj) {
                this.f22892a.g((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22892a = this;
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
            }

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onError(int i, String str, String str2) {
                com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
            }
        });
    }

    public void e() {
        if (this.q.getType() == 501 && this.q.getStorageType() == 203) {
            this.s.setSetting(this.d, "10004", false, 17, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.a.av

                /* renamed from: a  reason: collision with root package name */
                private final an f22893a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f22893a.f((JSONObject) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22893a = this;
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.a(this, i, str);
                }

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onError(int i, String str, String str2) {
                    com.xunmeng.pinduoduo.timeline.extension.interfaces.e.b(this, i, str, str2);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(JSONObject jSONObject) {
        if (jSONObject != null) {
            ActivityToastUtil.showActivityToast(this.d, ImString.get(R.string.app_timeline_del_dialog_close_confirm_receipt_sync_toast));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(JSONObject jSONObject) {
        boolean z;
        JSONObject optJSONObject;
        if (jSONObject != null && jSONObject.has("switch_map") && (optJSONObject = jSONObject.optJSONObject("switch_map")) != null && optJSONObject.has("10004")) {
            z = optJSONObject.optBoolean("10004");
        } else {
            z = false;
        }
        if (z) {
            t(this.q);
        } else {
            u(this.q);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view) {
        if (!com.xunmeng.pinduoduo.util.x.a(this.d)) {
            return;
        }
        com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.q).pageElSn(1365222).click().track();
        if (this.q.getType() == 501 && this.q.getStorageType() == 203) {
            x();
        } else if (this.q.getType() == 403) {
            t(this.q);
        } else {
            u(this.q);
        }
    }

    public an(Context context, Moment moment, com.xunmeng.pinduoduo.social.common.g.b bVar) {
        super(context, R.layout.pdd_res_0x7f0c06b9);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.PopupDialog");
        this.q = moment;
        this.b = bVar;
        this.s = new TimelineInternalServiceImpl();
        this.d = com.xunmeng.pinduoduo.social.common.util.au.a(context);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091a9f);
        long timestamp = moment.getTimestamp();
        if (timestamp > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString(R.string.app_timeline_moment_publish_timestamp_desc, DateUtil.dateToString(new Date(DateUtil.getMills(timestamp)), "yyyy.MM.dd HH:mm")));
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f09180b);
        this.r = textView2;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString((int) R.string.app_timeline_moment_delete_feed_ok_btn));
        this.r.setOnClickListener(this);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void a(Context context, int i) {
        super.a(context, i);
        setCanceledOnTouchOutside(true);
        this.o = findViewById(R.id.pdd_res_0x7f090f59);
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.ao

            /* renamed from: a  reason: collision with root package name */
            private final an f22887a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22887a.l(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22887a = this;
            }
        });
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091783);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_share_cancel));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.ap

            /* renamed from: a  reason: collision with root package name */
            private final an f22888a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22888a.k(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22888a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(final View view) {
        int id = view.getId();
        dismiss();
        if (id == R.id.pdd_res_0x7f09180b) {
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "RecFeedSelfMomentActionDialog#onRealClick", new Runnable(this, view) { // from class: com.xunmeng.pinduoduo.timeline.a.aq

                /* renamed from: a  reason: collision with root package name */
                private final an f22889a;
                private final View b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22889a.j(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22889a = this;
                    this.b = view;
                }
            }, 220L);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return com.xunmeng.pinduoduo.social.common.view.r.b(this);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        BarUtils.m(getWindow());
        Window window = getWindow();
        if (window != null) {
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.dimAmount = 0.8f;
            }
            window.setGravity(80);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Moment moment, View view) {
        v(moment);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(View view) {
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }
}
