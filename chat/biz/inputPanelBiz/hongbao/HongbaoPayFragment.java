package com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao;

import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventTrackInfo;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.model.bean.HongbaoOrder;
import com.xunmeng.pinduoduo.chat.foundation.utils.n;
import com.xunmeng.pinduoduo.util.ImString;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class HongbaoPayFragment extends PDDFragment {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f9223a;
    private View k;
    private TextView l;
    private EditText m;
    private TextView n;
    private EditText o;
    private TextView p;
    @EventTrackInfo(key = "page_name", value = "chat_give_red_bag")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "75283")
    private String pageSn;
    private TextView q;
    private TextView r;
    private String s;
    private com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.model.a t = new com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.model.a();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a implements TextWatcher {
        private final com.xunmeng.pinduoduo.chat.api.foundation.c<Editable> b;

        @Override // android.text.TextWatcher
        public void afterTextChanged(final Editable editable) {
            m.b(this.b, new com.xunmeng.pinduoduo.chat.api.foundation.c(editable) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.k

                /* renamed from: a  reason: collision with root package name */
                private final Editable f9234a;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.api.foundation.c) obj).accept(this.f9234a);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9234a = editable;
                }
            });
        }

        a(com.xunmeng.pinduoduo.chat.api.foundation.c<Editable> cVar) {
            this.b = cVar;
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    private void A() {
        if (com.android.efix.d.c(new Object[0], this, f9223a, false, 4894).f1422a) {
            return;
        }
        final DecimalFormat decimalFormat = new DecimalFormat("0.00");
        decimalFormat.setRoundingMode(RoundingMode.FLOOR);
        this.m.setFilters(new InputFilter[]{new InputFilter(this) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.e

            /* renamed from: a  reason: collision with root package name */
            private final HongbaoPayFragment f9228a;

            @Override // android.text.InputFilter
            public CharSequence filter(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
                return this.f9228a.f(charSequence, i, i2, spanned, i3, i4);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9228a = this;
            }
        }});
        this.m.addTextChangedListener(new a(new com.xunmeng.pinduoduo.chat.api.foundation.c(this, decimalFormat) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.f

            /* renamed from: a  reason: collision with root package name */
            private final HongbaoPayFragment f9229a;
            private final DecimalFormat b;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f9229a.e(this.b, (Editable) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9229a = this;
                this.b = decimalFormat;
            }
        }));
    }

    private long B(EditText editText) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{editText}, this, f9223a, false, 4895);
        if (c.f1422a) {
            return ((Long) c.b).longValue();
        }
        return new BigDecimal(editText.getText().toString()).multiply(new BigDecimal(100)).longValue();
    }

    private void C() {
        if (com.android.efix.d.c(new Object[0], this, f9223a, false, 4896).f1422a) {
            return;
        }
        this.q.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.g

            /* renamed from: a  reason: collision with root package name */
            private final HongbaoPayFragment f9230a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f9230a.c(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9230a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D(HongbaoOrder hongbaoOrder) {
        if (com.android.efix.d.c(new Object[]{hongbaoOrder}, this, f9223a, false, 4897).f1422a || hongbaoOrder == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("repayOrderSn", hongbaoOrder.order_sn);
            jSONObject.put("orderAmount", hongbaoOrder.order_amount);
        } catch (JSONException e) {
            PLog.logE("HongbaoPayFragment", "checkSuccess " + e.getMessage(), "0");
        }
        com.xunmeng.pinduoduo.chat.foundation.utils.d.c(getContext(), n.d(), "transac_unify_prepay_popup", jSONObject.toString(), new ICommonCallBack(this) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.h

            /* renamed from: a  reason: collision with root package name */
            private final HongbaoPayFragment f9231a;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f9231a.b(i, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9231a = this;
            }
        });
    }

    private void u() {
        Bundle arguments;
        ForwardProps forwardProps;
        if (!com.android.efix.d.c(new Object[0], this, f9223a, false, 4887).f1422a && (arguments = getArguments()) != null && arguments.containsKey(BaseFragment.EXTRA_KEY_PROPS) && (forwardProps = (ForwardProps) arguments.getSerializable(BaseFragment.EXTRA_KEY_PROPS)) != null) {
            JsonObject jsonObject = (JsonObject) com.xunmeng.pinduoduo.chat.api.foundation.f.a(forwardProps.getProps(), JsonObject.class);
            if (jsonObject.has("mall_id")) {
                this.s = jsonObject.get("mall_id").getAsString();
            }
        }
    }

    private void v(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f9223a, false, 4888).f1422a) {
            return;
        }
        final View findViewById = view.findViewById(R.id.pdd_res_0x7f090728);
        l.O((TextView) view.findViewById(R.id.tv_title), "发红包");
        findViewById.setOnClickListener(new View.OnClickListener(this, findViewById) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.b

            /* renamed from: a  reason: collision with root package name */
            private final HongbaoPayFragment f9225a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f9225a.i(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9225a = this;
                this.b = findViewById;
            }
        });
    }

    private boolean w() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f9223a, false, 4890);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return com.xunmeng.pinduoduo.apollo.a.l().s("app_chat_hongbao_pay_enable_decimals", true);
    }

    private void x(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f9223a, false, 4891).f1422a) {
            return;
        }
        this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f0901ca);
        this.m = (EditText) view.findViewById(R.id.pdd_res_0x7f0901c9);
        this.n = (TextView) view.findViewById(R.id.pdd_res_0x7f0901cb);
        this.o = (EditText) view.findViewById(R.id.pdd_res_0x7f0901ce);
        this.p = (TextView) view.findViewById(R.id.pdd_res_0x7f0901cc);
        this.q = (TextView) view.findViewById(R.id.pdd_res_0x7f0901c5);
        this.r = (TextView) view.findViewById(R.id.pdd_res_0x7f0901c6);
        l.O(this.p, "0.00");
        l.O(this.q, ImString.getString((int) R.string.app_chat_pay_button_text));
        this.q.setEnabled(false);
        l.O(this.r, "温馨提示：支付成功后，红包无法撤回");
        z();
        A();
        y();
        C();
    }

    private void y() {
        if (com.android.efix.d.c(new Object[0], this, f9223a, false, 4892).f1422a) {
            return;
        }
        this.o.addTextChangedListener(new a(new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.c

            /* renamed from: a  reason: collision with root package name */
            private final HongbaoPayFragment f9226a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f9226a.h((Editable) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9226a = this;
            }
        }));
    }

    private void z() {
        if (com.android.efix.d.c(new Object[0], this, f9223a, false, 4893).f1422a) {
            return;
        }
        this.m.postDelayed(new Runnable(this) { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.d

            /* renamed from: a  reason: collision with root package name */
            private final HongbaoPayFragment f9227a;

            @Override // java.lang.Runnable
            public void run() {
                this.f9227a.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9227a = this;
            }
        }, 100L);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f9223a, false, 4886);
        if (c.f1422a) {
            return (View) c.b;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c011e, viewGroup, false);
        this.k = inflate;
        x(inflate);
        v(this.k);
        u();
        return this.k;
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean onBackPressed() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f9223a, false, 4889);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        getActivity().overridePendingTransition(0, R.anim.pdd_res_0x7f010076);
        return super.onBackPressed();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f9223a, false, 4884).f1422a) {
            return;
        }
        super.onCreate(bundle);
        getActivity().overridePendingTransition(R.anim.pdd_res_0x7f010075, R.anim.pdd_res_0x7f010072);
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onFinished() {
        if (com.android.efix.d.c(new Object[0], this, f9223a, false, 4885).f1422a) {
            return;
        }
        getActivity().overridePendingTransition(0, R.anim.pdd_res_0x7f010076);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(int i, Object obj) {
        if ((obj instanceof JSONObject) && ((JSONObject) obj).optBoolean("success", false)) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        String obj = this.o.getText().toString();
        String str = (String) m.b.a(getPageContext()).g(i.f9232a).g(j.f9233a).b();
        final com.xunmeng.pinduoduo.chat.chatBiz.a.c cVar = new com.xunmeng.pinduoduo.chat.chatBiz.a.c(this);
        cVar.c();
        this.t.a(B(this.m), this.s, str, obj, new com.xunmeng.pinduoduo.chat.foundation.baseComponent.a<HongbaoOrder>() { // from class: com.xunmeng.pinduoduo.chat.biz.inputPanelBiz.hongbao.HongbaoPayFragment.1
            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            /* renamed from: c */
            public void e(HongbaoOrder hongbaoOrder) {
                cVar.d();
                HongbaoPayFragment.this.D(hongbaoOrder);
            }

            @Override // com.xunmeng.pinduoduo.chat.foundation.baseComponent.a
            public void d(String str2, Object obj2) {
                cVar.d();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ CharSequence f(CharSequence charSequence, int i, int i2, Spanned spanned, int i3, int i4) {
        String str;
        if (i2 - i != 0 && charSequence != null) {
            if (w() && TextUtils.equals(".", charSequence.toString()) && i3 == 0) {
                return "0.";
            }
            if (!TextUtils.equals(".", charSequence.toString()) && l.R(spanned.toString(), "0")) {
                return com.pushsdk.a.d;
            }
            StringBuilder sb = new StringBuilder(spanned);
            sb.replace(i3, i4, com.xunmeng.pinduoduo.aop_defensor.i.c(charSequence, i, i2).toString());
            if (w()) {
                str = "^\\d{1,4}(\\.\\d{0,2})?$";
            } else {
                str = "^[1-9]\\d{0,3}$";
            }
            if (!sb.toString().matches(str)) {
                return com.pushsdk.a.d;
            }
            return charSequence;
        }
        return charSequence;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        this.m.setFocusable(true);
        this.m.requestFocus();
        this.m.setCursorVisible(true);
        showSoftInputFromWindow(this.m.getContext(), this.m);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(DecimalFormat decimalFormat, Editable editable) {
        if (!l.R(com.pushsdk.a.d, editable.toString())) {
            long B = B(this.m);
            l.O(this.p, SourceReFormat.formatPriceAb(B, decimalFormat, 100L, false, false));
            if (B != 0) {
                this.q.setEnabled(true);
                this.q.setAlpha(1.0f);
            }
            this.m.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0600c5));
            return;
        }
        l.O(this.p, "0.00");
        this.q.setEnabled(false);
        this.q.setAlpha(0.3f);
        this.m.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0600c1));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(Editable editable) {
        if (!l.R(com.pushsdk.a.d, editable.toString())) {
            this.o.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0600c5));
        } else {
            this.o.setTextColor(getResources().getColor(R.color.pdd_res_0x7f0600c1));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view, View view2) {
        hideSoftInputFromWindow(getActivity(), view);
        finish();
    }
}
