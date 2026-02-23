package com.xunmeng.pinduoduo.timeline.a;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.BarUtils;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.social.common.entity.MallUpdateInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Date;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class r extends com.xunmeng.pinduoduo.widget.j implements com.xunmeng.pinduoduo.social.common.view.q {
    private Moment l;
    private TextView q;
    private TextView r;
    private TextView s;
    private Activity t;
    private TimelineInternalService u;

    private void v() {
        Object obj;
        final long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l.getMallUpdateInfo()).h(ab.f22873a).j(-1L));
        if (-1 == c) {
            return;
        }
        Activity activity = this.t;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        this.u.ignoreSingleMall(obj, String.valueOf(c), 1, 1, new ModuleServiceCallback(this, c) { // from class: com.xunmeng.pinduoduo.timeline.a.ac

            /* renamed from: a  reason: collision with root package name */
            private final r f22874a;
            private final long b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj2) {
                this.f22874a.g(this.b, (JSONObject) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22874a = this;
                this.b = c;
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

    private void w() {
        Object obj;
        Activity activity = this.t;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        this.u.ignoreAllMall(obj, false, 10010, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.a.ad

            /* renamed from: a  reason: collision with root package name */
            private final r f22875a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj2) {
                this.f22875a.d((JSONObject) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22875a = this;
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

    private void x() {
        final MallUpdateInfo mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(ae.f22876a).j(null);
        if (mallUpdateInfo != null && mallUpdateInfo.getMallId() != 0) {
            mallUpdateInfo.setFav(true);
            this.u.followMall(mallUpdateInfo.getMallId(), this.t, new ModuleServiceCallback(this, mallUpdateInfo) { // from class: com.xunmeng.pinduoduo.timeline.a.af

                /* renamed from: a  reason: collision with root package name */
                private final r f22877a;
                private final MallUpdateInfo b;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f22877a.b(this.b, (Boolean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22877a = this;
                    this.b = mallUpdateInfo;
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
    public final /* synthetic */ void b(MallUpdateInfo mallUpdateInfo, Boolean bool) {
        if (bool != null && com.xunmeng.pinduoduo.aop_defensor.p.g(bool)) {
            Message0 message0 = new Message0("msg_timeline_follow_mall_trends");
            try {
                message0.payload.put("mall_id", mallUpdateInfo.getMallId());
            } catch (Exception e) {
                PLog.e("RecFeedMallMomentActionDialog", "followMall", e);
            }
            MessageCenter.getInstance().send(message0);
            com.xunmeng.pinduoduo.app_toast.utils.a.showActivityToast(com.xunmeng.pinduoduo.social.common.util.au.a(this.t), ImString.getString(R.string.app_timeline_mall_update_follow_mall, com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.l).h(ag.f22878a).h(u.f22924a).j(com.pushsdk.a.d)));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            MessageCenter.getInstance().send(new Message0("msg_timeline_ignore_all_mall_trends"));
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreAllMall#success", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.a.v

                /* renamed from: a  reason: collision with root package name */
                private final r f22925a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22925a.f();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22925a = this;
                }
            });
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreAllMall#fail", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.a.w

            /* renamed from: a  reason: collision with root package name */
            private final r f22926a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22926a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22926a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        if (com.xunmeng.pinduoduo.util.x.a(this.t)) {
            new ActivityToastUtil.a().a(this.t).d(17).b(ImString.get(R.string.app_timeline_setting_fail)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        if (com.xunmeng.pinduoduo.util.x.a(this.t)) {
            new ActivityToastUtil.a().a(this.t).d(17).b(ImString.get(R.string.app_timeline_mall_update_ignore_all_succeed)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(long j, JSONObject jSONObject) {
        if (jSONObject != null) {
            Message0 message0 = new Message0("msg_timeline_ignore_single_mall_trends");
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("mall_id", j);
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            message0.payload = jSONObject2;
            MessageCenter.getInstance().send(message0);
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreSingleMall#success", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.a.x

                /* renamed from: a  reason: collision with root package name */
                private final r f22927a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22927a.i();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22927a = this;
                }
            });
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreSingleMall#fail", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.a.y

            /* renamed from: a  reason: collision with root package name */
            private final r f22928a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22928a.h();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22928a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        if (com.xunmeng.pinduoduo.util.x.a(this.t)) {
            new ActivityToastUtil.a().a(this.t).d(17).b(ImString.get(R.string.app_timeline_setting_fail)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i() {
        if (com.xunmeng.pinduoduo.util.x.a(this.t)) {
            new ActivityToastUtil.a().a(this.t).d(17).b(ImString.get(R.string.app_timeline_mall_update_ignore_single_succeed)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    public r(Context context, Moment moment) {
        super(context, R.layout.pdd_res_0x7f0c06b7);
        int i;
        int i2;
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.PopupDialog");
        this.l = moment;
        this.u = new TimelineInternalServiceImpl();
        this.t = com.xunmeng.pinduoduo.social.common.util.au.a(context);
        this.q = (TextView) findViewById(R.id.pdd_res_0x7f09190b);
        this.r = (TextView) findViewById(R.id.pdd_res_0x7f09190a);
        this.s = (TextView) findViewById(R.id.pdd_res_0x7f091893);
        this.q.setOnClickListener(this);
        this.r.setOnClickListener(this);
        this.s.setOnClickListener(this);
        View findViewById = findViewById(R.id.pdd_res_0x7f091ded);
        TextView textView = this.r;
        if (com.xunmeng.pinduoduo.timeline.b.ap.aE()) {
            i = 8;
        } else {
            i = 0;
        }
        textView.setVisibility(i);
        if (com.xunmeng.pinduoduo.timeline.b.ap.aE()) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, i2);
        View findViewById2 = findViewById(R.id.pdd_res_0x7f091de6);
        MallUpdateInfo mallUpdateInfo = (MallUpdateInfo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(s.f22922a).j(null);
        if (com.xunmeng.pinduoduo.timeline.b.ap.aR() && mallUpdateInfo != null && mallUpdateInfo.getFav() != null && !com.xunmeng.pinduoduo.aop_defensor.p.g(mallUpdateInfo.getFav())) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
            this.s.setVisibility(0);
        }
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f091a9f);
        long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment.getMallUpdateInfo()).h(t.f22923a).j(-1L));
        if (c > 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString(R.string.app_timeline_moment_publish_timestamp_desc, DateUtil.dateToString(new Date(DateUtil.getMills(c)), "yyyy.MM.dd HH:mm")));
            textView2.setVisibility(0);
            return;
        }
        textView2.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void a(Context context, int i) {
        super.a(context, i);
        setCanceledOnTouchOutside(true);
        this.o = findViewById(R.id.pdd_res_0x7f090f59);
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.z

            /* renamed from: a  reason: collision with root package name */
            private final r f22929a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22929a.k(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22929a = this;
            }
        });
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091783);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.getString((int) R.string.app_timeline_share_cancel));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.aa

            /* renamed from: a  reason: collision with root package name */
            private final r f22872a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22872a.j(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22872a = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        int i;
        int id = view.getId();
        dismiss();
        if (id == R.id.pdd_res_0x7f09190b) {
            i = 8075165;
            v();
        } else if (id == R.id.pdd_res_0x7f09190a) {
            i = 8075166;
            w();
        } else if (id == R.id.pdd_res_0x7f091893) {
            i = 8706957;
            x();
        } else {
            i = -1;
        }
        if (-1 != i) {
            com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.l).pageElSn(i).click().track();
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
    public final /* synthetic */ void j(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        dismiss();
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
    }
}
