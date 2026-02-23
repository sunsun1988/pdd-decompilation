package com.xunmeng.pinduoduo.timeline.a;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.MessageQueue;
import android.support.constraint.ConstraintLayout;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.config.Configuration;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.timeline.a.ax;
import com.xunmeng.pinduoduo.timeline.entity.UserNameResponse;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import com.xunmeng.pinduoduo.timeline.service.TimelineInternalService;
import com.xunmeng.pinduoduo.timeline.view.bq;
import com.xunmeng.pinduoduo.ui.widget.BorderTextView;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ax extends com.xunmeng.pinduoduo.widget.a implements View.OnClickListener {
    public static final String b = "ax";
    private String A;
    private TextView B;
    private TextView C;
    private boolean D;
    private String E;
    private String F;
    private String G;
    public String c;
    public a d;
    private Context q;
    private TextView r;
    private EditText s;
    private BorderTextView t;
    private BorderTextView u;
    private IconView v;
    private ConstraintLayout w;
    private String x;
    private int y;
    private String z;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void b(UserNameResponse userNameResponse);

        void c();

        void d();
    }

    private void I() {
        this.s.setFilters(new InputFilter[]{new InputFilter.LengthFilter(Q())});
        this.u.setOnClickListener(this);
        this.t.setOnClickListener(this);
        float dip2px = ScreenUtil.dip2px(8.0f);
        this.t.setFourCornerRadius(new float[]{0.0f, 0.0f, 0.0f, 0.0f, dip2px, dip2px, 0.0f, 0.0f});
        this.u.setFourCornerRadius(new float[]{0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, dip2px, dip2px});
        this.v.setOnClickListener(this);
        this.C.setOnClickListener(this);
        final TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f0903d4);
        this.s.addTextChangedListener(new bq() { // from class: com.xunmeng.pinduoduo.timeline.a.ax.1
            @Override // com.xunmeng.pinduoduo.timeline.view.bq, android.text.TextWatcher
            public void afterTextChanged(Editable editable) {
                int i;
                super.afterTextChanged(editable);
                TextView textView2 = textView;
                if (!TextUtils.isEmpty(editable)) {
                    i = 0;
                } else {
                    i = 8;
                }
                textView2.setVisibility(i);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(final UserNameResponse userNameResponse) {
        this.D = true;
        if (userNameResponse != null && userNameResponse.isSuccess()) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(userNameResponse) { // from class: com.xunmeng.pinduoduo.timeline.a.bb
                private final UserNameResponse b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    ((ax.a) obj).b(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = userNameResponse;
                }
            });
        } else {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.d).f(bc.b);
        }
    }

    private String N() {
        if (!TextUtils.isEmpty(this.F) && !TextUtils.equals(this.F, this.z)) {
            return ImString.format(R.string.app_timeline_use_self_introduction_hint, this.F);
        }
        if (TextUtils.isEmpty(this.E) || TextUtils.equals(this.z, this.E)) {
            return null;
        }
        return ImString.getString(R.string.app_timeline_use_verify_info_hint, this.E);
    }

    private String O() {
        if (!TextUtils.isEmpty(this.F) && !TextUtils.equals(this.F, this.z)) {
            return this.F;
        }
        if (!TextUtils.isEmpty(this.E) && !TextUtils.equals(this.z, this.E)) {
            return this.E;
        }
        return null;
    }

    private void P() {
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(this.s.getText().toString());
        if (TextUtils.equals(this.c, l)) {
            dismiss();
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.m(l) > Q()) {
            ToastUtil.showCustomToast(ImString.format(R.string.app_timeline_remark_name_length_not_allow, Integer.valueOf(Q())));
        } else {
            this.D = false;
            ((TimelineInternalService) Router.build("app_route_timeline_internal_service").getModuleService(TimelineInternalService.class)).changeRemarkName(getContext(), this.x, l, this.G, new ModuleServiceCallback(this) { // from class: com.xunmeng.pinduoduo.timeline.a.az

                /* renamed from: a  reason: collision with root package name */
                private final ax f22897a;

                @Override // com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback
                public void onAction(Object obj) {
                    this.f22897a.i((UserNameResponse) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22897a = this;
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
            dismiss();
            ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "SetRemarkNameDialog#showLoading", new Runnable(this) { // from class: com.xunmeng.pinduoduo.timeline.a.ba

                /* renamed from: a  reason: collision with root package name */
                private final ax f22898a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f22898a.h();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f22898a = this;
                }
            }, 200L);
        }
    }

    private int Q() {
        if (this.y < 0) {
            this.y = com.xunmeng.pinduoduo.basekit.commonutil.b.e(Configuration.getInstance().getConfiguration("im.remark_name_limit_length", "16"), 16);
        }
        return this.y;
    }

    private int R() {
        if (!TextUtils.isEmpty(this.F) && !TextUtils.equals(this.F, this.z)) {
            return 1;
        }
        if (!TextUtils.isEmpty(this.E) && !TextUtils.equals(this.z, this.E)) {
            return 2;
        }
        return -1;
    }

    public void e() {
        if (com.xunmeng.pinduoduo.util.a.c(this.q)) {
            dismiss();
        }
        if (getWindow() != null) {
            if (AbTest.instance().isFlowControl("ab_timeline_enable_set_remark_show_keyboard_5890", true)) {
                getWindow().setSoftInputMode(37);
            } else {
                getWindow().setSoftInputMode(18);
            }
            getWindow().setGravity(17);
        }
        H();
        I();
        setCanceledOnTouchOutside(false);
    }

    public void g(String str) {
        if (str != null && str.startsWith("我是")) {
            str = com.xunmeng.pinduoduo.aop_defensor.i.a(str, 2);
        }
        this.E = str;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h() {
        a aVar;
        if (!this.D && (aVar = this.d) != null) {
            aVar.c();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k() {
        this.s.requestFocus();
        com.xunmeng.pinduoduo.basekit.util.v.b(getContext(), this.s);
        return false;
    }

    public ax(Context context, String str, String str2, String str3, String str4, String str5, String str6) {
        super(context, R.style.pdd_res_0x7f110267);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.widget.AbstractAlertDialog");
        this.y = -1;
        this.G = com.pushsdk.a.d;
        this.q = context;
        this.x = str3;
        this.G = str6;
        this.z = str;
        this.A = str4;
        this.c = str2;
        String str7 = ImString.get(R.string.app_timeline_reason_head);
        this.F = str5.startsWith(str7) ? com.xunmeng.pinduoduo.aop_defensor.i.a(str5, com.xunmeng.pinduoduo.aop_defensor.l.m(str7)) : str5;
    }

    private void H() {
        this.r = (TextView) findViewById(R.id.title);
        this.s = (EditText) findViewById(R.id.pdd_res_0x7f09061c);
        this.t = (BorderTextView) findViewById(R.id.pdd_res_0x7f0914b3);
        this.u = (BorderTextView) findViewById(R.id.pdd_res_0x7f0904e9);
        this.v = (IconView) findViewById(R.id.pdd_res_0x7f0903d4);
        this.B = (TextView) findViewById(R.id.pdd_res_0x7f0918f2);
        this.C = (TextView) findViewById(R.id.pdd_res_0x7f091c35);
        this.w = (ConstraintLayout) findViewById(R.id.pdd_res_0x7f090473);
    }

    private void J() {
        M();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.r, ImString.get(R.string.app_timeline_remark_setting));
        this.s.setHint(R.string.app_timeline_remark_hint_setting);
        this.s.setText(this.z);
        if (this.s.getText().length() > 0) {
            EditText editText = this.s;
            editText.setSelection(editText.getText().length());
        }
    }

    private void M() {
        String N = N();
        if (TextUtils.isEmpty(N)) {
            this.B.setVisibility(8);
            this.C.setVisibility(8);
            return;
        }
        com.xunmeng.pinduoduo.rich.g.a(N).f(N.indexOf("“") + 1, com.xunmeng.pinduoduo.aop_defensor.l.m(N) - 1, getContext().getResources().getColor(R.color.pdd_res_0x7f060361)).q(this.B);
        this.B.setVisibility(0);
        this.C.setVisibility(0);
    }

    @Override // com.xunmeng.pinduoduo.widget.a, com.xunmeng.pinduoduo.widget.c, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.s);
        super.dismiss();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0914b3) {
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            P();
            EventTrackSafetyUtils.with(getContext()).pageElSn(2378560).click().track();
        } else if (id == R.id.pdd_res_0x7f0904e9) {
            dismiss();
        } else if (id == R.id.pdd_res_0x7f0903d4) {
            this.s.setText(com.pushsdk.a.d);
        } else if (id == R.id.pdd_res_0x7f091c35) {
            this.s.setText(O());
            this.B.setVisibility(8);
            this.C.setVisibility(8);
            if (this.s.getText().length() > 0) {
                EditText editText = this.s;
                editText.setSelection(editText.getText().length());
            }
            com.xunmeng.pinduoduo.basekit.util.v.a(getContext(), this.s);
            EventTrackSafetyUtils.with(this.q).pageElSn(2378396).append("suggestion_type", R()).click().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.widget.a, com.xunmeng.pinduoduo.widget.c, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        e();
    }

    @Override // com.xunmeng.pinduoduo.widget.c, com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        J();
        Looper.myQueue().addIdleHandler(new MessageQueue.IdleHandler(this) { // from class: com.xunmeng.pinduoduo.timeline.a.ay

            /* renamed from: a  reason: collision with root package name */
            private final ax f22896a;

            @Override // android.os.MessageQueue.IdleHandler
            public boolean queueIdle() {
                return this.f22896a.k();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22896a = this;
            }
        });
        com.xunmeng.pinduoduo.social.common.util.l.b(getWindow(), new WeakReference(this.m), new WeakReference(this.w));
        EventTrackSafetyUtils.with(this.q).pageElSn(2378395).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.widget.a
    protected int a() {
        return R.layout.pdd_res_0x7f0c063a;
    }
}
