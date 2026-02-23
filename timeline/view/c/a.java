package com.xunmeng.pinduoduo.timeline.view.c;

import android.app.Activity;
import android.view.MotionEvent;
import android.view.View;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pdd_av_foundation.pdd_live_push.config.VideoResolutionLevel;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.util.au;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalServiceImpl;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.x;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class a extends com.xunmeng.pinduoduo.amui.popupwindow.a implements View.OnTouchListener, q {
    private View J;
    private FlexibleView K;
    private View L;
    private FlexibleView M;
    private Moment N;
    private Activity O;
    private TimelineInternalService P;

    private void Q() {
        Object obj;
        final long c = com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.N.getMallUpdateInfo()).h(b.f25004a).j(-1L));
        if (-1 == c) {
            return;
        }
        Activity activity = this.O;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        this.P.ignoreSingleMall(obj, String.valueOf(c), 1, 1, new ModuleServiceCallback(this, c) { // from class: com.xunmeng.pinduoduo.timeline.view.c.c

            /* renamed from: a  reason: collision with root package name */
            private final a f25005a;
            private final long b;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj2) {
                this.f25005a.G(this.b, (JSONObject) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25005a = this;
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

    private void R() {
        Object obj;
        Activity activity = this.O;
        if (activity instanceof BaseActivity) {
            obj = ((BaseActivity) activity).requestTag();
        } else {
            obj = null;
        }
        this.P.ignoreAllMall(obj, false, 10010, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.view.c.d

            /* renamed from: a  reason: collision with root package name */
            private final a f25006a;

            @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
            public void onAction(Object obj2) {
                this.f25006a.D((JSONObject) obj2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25006a = this;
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(JSONObject jSONObject) {
        if (jSONObject != null) {
            MessageCenter.getInstance().send(new Message0("msg_timeline_ignore_all_mall_trends"));
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreAllMall#success", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.view.c.e

                /* renamed from: a  reason: collision with root package name */
                private final a f25007a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25007a.F();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25007a = this;
                }
            });
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreAllMall#fail", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.view.c.f

            /* renamed from: a  reason: collision with root package name */
            private final a f25008a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25008a.E();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25008a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E() {
        if (x.a(this.O)) {
            new ActivityToastUtil.a().a(this.O).d(17).b(ImString.get(R.string.app_timeline_setting_fail)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F() {
        if (x.a(this.O)) {
            new ActivityToastUtil.a().a(this.O).d(17).b(ImString.get(R.string.app_timeline_mall_update_ignore_all_succeed)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G(long j, JSONObject jSONObject) {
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
            ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreSingleMall#success", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.view.c.g

                /* renamed from: a  reason: collision with root package name */
                private final a f25009a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f25009a.I();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25009a = this;
                }
            });
            return;
        }
        ThreadPool.getInstance().uiTask(ThreadBiz.PXQ, "ignoreSingleMall#fail", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.view.c.h

            /* renamed from: a  reason: collision with root package name */
            private final a f25010a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25010a.H();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25010a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void H() {
        if (x.a(this.O)) {
            new ActivityToastUtil.a().a(this.O).d(17).b(ImString.get(R.string.app_timeline_setting_fail)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void I() {
        if (x.a(this.O)) {
            new ActivityToastUtil.a().a(this.O).d(17).b(ImString.get(R.string.app_timeline_mall_update_ignore_single_succeed)).c(VideoResolutionLevel.DEFAULT_MAX_HARD_ENCODE_KBPS).f();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.amui.popupwindow.a
    public void x(View view) {
        this.P = new TimelineInternalServiceImpl();
        this.J = view.findViewById(R.id.pdd_res_0x7f09068f);
        this.K = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091edd);
        this.L = view.findViewById(R.id.pdd_res_0x7f09068e);
        this.M = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091edc);
        this.J.setOnTouchListener(this);
        this.J.setOnClickListener(this);
        this.L.setOnTouchListener(this);
        this.L.setOnClickListener(this);
    }

    public a(View view, Moment moment) {
        super(view, (int) R.layout.pdd_res_0x7f0c06a6);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.AdaptivePopupWindow");
        this.N = moment;
        this.O = au.a(view.getContext());
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public void a(View view) {
        int i;
        int id = view.getId();
        dismiss();
        if (id == R.id.pdd_res_0x7f09068f) {
            i = 8075165;
            Q();
        } else if (id == R.id.pdd_res_0x7f09068e) {
            i = 8075166;
            R();
        } else {
            i = -1;
        }
        if (-1 != i) {
            com.xunmeng.pinduoduo.social.common.util.h.c(view.getContext(), this.N).pageElSn(i).click().track();
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return r.b(this);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int id = view.getId();
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1 || actionMasked == 3) {
                this.K.setVisibility(8);
                this.M.setVisibility(8);
            }
        } else if (id == R.id.pdd_res_0x7f09068f) {
            this.K.setVisibility(0);
            this.M.setVisibility(8);
        } else if (id == R.id.pdd_res_0x7f09068e) {
            this.K.setVisibility(8);
            this.M.setVisibility(0);
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        r.a(this, view);
    }
}
