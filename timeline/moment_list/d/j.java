package com.xunmeng.pinduoduo.timeline.moment_list.d;

import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.MomentResp;
import com.xunmeng.pinduoduo.timeline.moment_list.base.BaseMomentListChildFragment;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class j extends com.xunmeng.pinduoduo.timeline.moment_list.base.f {
    private String A;
    private String B;
    private int C;
    private String D;
    private int E;
    public boolean l;
    public TextView m;

    private void F() {
        if (this.b.i()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.b.getActivity()).f(n.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public void i(boolean z) {
        if (this.l) {
            return;
        }
        this.l = true;
        if (!TextUtils.isEmpty(this.A) && !TextUtils.isEmpty(this.B)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("broadcast_scid", this.A);
                jSONObject.put("broadcast_out_id", this.B);
                jSONObject.put("broadcast_storage_type", this.C);
                jSONObject.put("social_request_id", com.xunmeng.pinduoduo.social.common.util.ac.a());
            } catch (JSONException e) {
                ThrowableExtension.printStackTrace(e);
            }
            HttpCall.get().method("POST").tag(this.b.requestTag()).url(com.xunmeng.pinduoduo.timeline.constant.b.L()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<MomentResp>() { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.j.2
                @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
                /* renamed from: b */
                public void onResponseSuccess(int i, MomentResp momentResp) {
                    if (momentResp != null) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(j.this.m, j.this.n());
                        Moment timeline = momentResp.getTimeline();
                        if (timeline != null) {
                            timeline.setHideGap(true);
                            List<Moment> singletonList = Collections.singletonList(timeline);
                            com.xunmeng.pinduoduo.social.common.util.ai.a(singletonList, 28);
                            j.this.b.L(singletonList, false, true);
                            return;
                        }
                        j.this.b.L(Collections.emptyList(), false, true);
                        return;
                    }
                    j.this.b.O(-1);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onErrorWithOriginResponse(int i, HttpError httpError, String str) {
                    int error_code;
                    BaseMomentListChildFragment baseMomentListChildFragment = j.this.b;
                    if (httpError == null) {
                        error_code = -1;
                    } else {
                        error_code = httpError.getError_code();
                    }
                    baseMomentListChildFragment.O(error_code);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onFailure(Exception exc) {
                    j.this.b.O(-1);
                }

                @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
                public void onEndCall() {
                    super.onEndCall();
                    j.this.l = false;
                }
            }).build().execute();
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hd\u0005\u0007%s\u0005\u0007%s", "0", this.A, this.B);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void o() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.b).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.o
            private final j b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.p((BaseMomentListChildFragment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(View view) {
        NewEventTrackerUtils.with(this.b.getContext()).pageElSn(7463732).click().track();
        F();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(JSONObject jSONObject, BaseMomentListChildFragment baseMomentListChildFragment, JSONObject jSONObject2) {
        this.A = jSONObject2.optString("broadcast_scid");
        this.B = jSONObject2.optString("broadcast_out_id");
        this.C = jSONObject2.optInt("broadcast_storage_type");
        this.E = jSONObject2.optInt("source_type");
        this.D = jSONObject2.optString("title");
        PLog.logI(com.pushsdk.a.d, "\u0005\u00075hn\u0005\u0007%s", "0", jSONObject);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(baseMomentListChildFragment.getActivity()).g(p.f23746a).h(q.f23747a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.r
            private final j b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.s((Map) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void s(Map map) {
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "page_sn", "10104");
        com.xunmeng.pinduoduo.aop_defensor.l.I(map, "source_type", String.valueOf(this.E));
    }

    public j(final BaseMomentListChildFragment baseMomentListChildFragment, final JSONObject jSONObject) {
        super(baseMomentListChildFragment, jSONObject);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(jSONObject).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, jSONObject, baseMomentListChildFragment) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.k
            private final j b;
            private final JSONObject c;
            private final BaseMomentListChildFragment d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.r(this.c, this.d, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = jSONObject;
                this.d = baseMomentListChildFragment;
            }
        });
        baseMomentListChildFragment.addLifecycle(new com.xunmeng.pinduoduo.timeline.moment_list.base.g() { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.j.1
            @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.g, com.xunmeng.pinduoduo.interfaces.h
            public void c(View view, Bundle bundle) {
                NewEventTrackerUtils.with(baseMomentListChildFragment.getActivity()).pageElSn(7463731).impr().track();
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.f
    public void e(JSONObject jSONObject) {
        super.e(jSONObject);
        ActivityToastUtil.showActivityToast(this.b.getActivity(), ImString.get(R.string.app_timeline_moment_detail_not_exist));
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "Pdd.MomentDetailV2PopupController#delete", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.m

            /* renamed from: a  reason: collision with root package name */
            private final j f23745a;

            @Override // java.lang.Runnable
            public void run() {
                this.f23745a.o();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23745a = this;
            }
        }, 200L);
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public void h(View view) {
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090472);
        if (findViewById != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
        }
        view.setBackgroundColor(-1);
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f09011d);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) findViewById2.getLayoutParams();
        layoutParams.topMargin = ScreenUtil.dip2px(50.0f);
        findViewById2.setLayoutParams(layoutParams);
        findViewById2.setBackgroundColor(-723724);
        this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f0917e2);
        view.findViewById(R.id.pdd_res_0x7f090032).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.moment_list.d.l

            /* renamed from: a  reason: collision with root package name */
            private final j f23744a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f23744a.q(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f23744a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void p(BaseMomentListChildFragment baseMomentListChildFragment) {
        if (baseMomentListChildFragment.i()) {
            F();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean u(FragmentActivity fragmentActivity) {
        return fragmentActivity instanceof com.aimi.android.common.interfaces.c;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public int j() {
        return 66;
    }

    @Override // com.xunmeng.pinduoduo.timeline.moment_list.base.h
    public String k() {
        return "10104";
    }

    public String n() {
        return this.D;
    }
}
