package com.xunmeng.pinduoduo.timeline.a;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.util.BarUtils;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.entity.MomentsUserProfileInfo;
import com.xunmeng.pinduoduo.timeline.service.cz;
import com.xunmeng.pinduoduo.timeline.service.dh;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bg extends com.xunmeng.pinduoduo.widget.j {
    public final MomentsUserProfileInfo b;
    private final cz j;
    private TextView k;
    private View l;
    private TextView q;
    private View r;
    private final boolean s;
    private TextView t;
    private View u;
    private final boolean v;
    private final boolean w;
    private List<MomentsUserProfileInfo.FriendSource> x;

    private void y() {
        int i;
        int i2;
        MomentsUserProfileInfo momentsUserProfileInfo = this.b;
        if (momentsUserProfileInfo == null) {
            return;
        }
        List<MomentsUserProfileInfo.FriendSource> friendSourceDetail = momentsUserProfileInfo.getFriendSourceDetail();
        this.x = friendSourceDetail;
        if (friendSourceDetail == null || friendSourceDetail.isEmpty()) {
            this.t.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.u, 8);
        }
        if (this.w) {
            this.q.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 0);
        } else {
            this.q.setVisibility(8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.r, 8);
        }
        TextView textView = this.k;
        if (this.s) {
            i = R.string.app_timeline_user_receive_message;
        } else {
            i = R.string.app_timeline_user_block_message;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i));
        TextView textView2 = this.q;
        if (this.v) {
            i2 = R.string.app_timeline_user_pxq_unblock;
        } else {
            i2 = R.string.app_timeline_user_pxq_block;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(i2));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        cz czVar = this.j;
        if (czVar != null) {
            czVar.b(this.v);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        z(!this.s, this.b.getOtherScid());
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        this.j.c(this.x);
        dismiss();
    }

    public bg(Context context, MomentsUserProfileInfo momentsUserProfileInfo, cz czVar) {
        super(context, R.layout.pdd_res_0x7f0c06b3);
        boolean z;
        boolean z2;
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.PopupDialog");
        this.b = momentsUserProfileInfo;
        boolean z3 = true;
        if (momentsUserProfileInfo != null && momentsUserProfileInfo.isBlock()) {
            z = true;
        } else {
            z = false;
        }
        this.s = z;
        if (momentsUserProfileInfo != null && momentsUserProfileInfo.getUserInfo().isInBlack()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.v = z2;
        this.w = (momentsUserProfileInfo == null || !momentsUserProfileInfo.isPxqBlockEnable()) ? false : false;
        this.j = czVar;
        y();
    }

    private void z(final boolean z, String str) {
        dh.a().c(getContext(), z, str, new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.timeline.a.bg.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                bg.this.b.setBlock(z);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_set_message_block_success));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_set_message_block_fail));
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                ToastUtil.showCustomToast(ImString.get(R.string.app_timeline_set_message_block_fail));
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.widget.j
    public void a(Context context, int i) {
        super.a(context, i);
        setCanceledOnTouchOutside(true);
        this.o = findViewById(R.id.pdd_res_0x7f090f59);
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.bh

            /* renamed from: a  reason: collision with root package name */
            private final bg f22904a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22904a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22904a = this;
            }
        });
        this.k = (TextView) findViewById(R.id.pdd_res_0x7f091799);
        this.l = findViewById(R.id.pdd_res_0x7f09150b);
        this.q = (TextView) findViewById(R.id.pdd_res_0x7f0919b2);
        this.r = findViewById(R.id.pdd_res_0x7f09033f);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f0918a1);
        this.t = textView;
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(R.string.app_timeline_source_dialog_title));
        this.u = findViewById(R.id.pdd_res_0x7f0907d3);
        this.t.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.bi

            /* renamed from: a  reason: collision with root package name */
            private final bg f22905a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22905a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22905a = this;
            }
        });
        this.k.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.bj

            /* renamed from: a  reason: collision with root package name */
            private final bg f22906a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22906a.g(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22906a = this;
            }
        });
        this.q.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.bk

            /* renamed from: a  reason: collision with root package name */
            private final bg f22907a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22907a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22907a = this;
            }
        });
        TextView textView2 = (TextView) findViewById(R.id.pdd_res_0x7f091783);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.getString((int) R.string.app_timeline_share_cancel));
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.timeline.a.bl

            /* renamed from: a  reason: collision with root package name */
            private final bg f22908a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f22908a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22908a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.j
    public void c() {
        int i;
        super.c();
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(getContext());
        if (this.v) {
            i = 3158577;
        } else {
            i = 3158576;
        }
        with.pageElSn(i).impr().track();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        int i;
        dismiss();
        EventTrackSafetyUtils.Builder with = EventTrackSafetyUtils.with(view.getContext());
        if (this.v) {
            i = 3158577;
        } else {
            i = 3158576;
        }
        with.pageElSn(i).click().track();
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "UserProfileSettingDialog#clickBlock", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.a.bm

            /* renamed from: a  reason: collision with root package name */
            private final bg f22909a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22909a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22909a = this;
            }
        }, 300L);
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
    public final /* synthetic */ void d(View view) {
        dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        dismiss();
    }
}
