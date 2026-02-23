package com.xunmeng.pinduoduo.login.e;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleLinearLayout;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.o;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.login.util.b;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private TextView f17097a;
    private TextView b;
    private TextView c;
    private TextView d;
    private View e;
    private FlexibleLinearLayout f;
    private ConstraintLayout g;
    private TextView h;
    private TextView i;
    private Runnable j;
    private Runnable k;
    private Runnable l;
    private boolean m;
    private int n;

    public a(Context context, Runnable runnable, Runnable runnable2) {
        super(context, R.style.pdd_res_0x7f110204);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.j = runnable;
        this.k = runnable2;
    }

    public a(Context context, Runnable runnable, Runnable runnable2, Runnable runnable3, int i) {
        this(context, runnable, runnable2);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.login.e.a_3");
        if (runnable3 != null) {
            this.m = true;
        }
        this.l = runnable3;
        this.n = i;
    }

    private void o() {
        String str;
        Window window = getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
        String str2 = null;
        View inflate = LayoutInflater.from(getContext()).inflate(R.layout.pdd_res_0x7f0c02b3, (ViewGroup) null);
        setContentView(inflate);
        this.f17097a = (TextView) b.f(inflate, R.id.tv_title);
        this.b = (TextView) b.f(inflate, R.id.pdd_res_0x7f091965);
        this.c = (TextView) b.f(inflate, R.id.pdd_res_0x7f091a13);
        this.e = b.f(inflate, R.id.pdd_res_0x7f091cbe);
        l.O(this.f17097a, ImString.get(R.string.app_login_agree_dialog_privacy_agree));
        l.O(this.b, ImString.get(R.string.app_login_agree_dialog_login));
        l.O(this.c, ImString.get(R.string.app_login_agree_dialog_other_login));
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.e.setOnClickListener(this);
        this.f17097a.setOnClickListener(this);
        if (this.m) {
            this.f = (FlexibleLinearLayout) b.f(inflate, R.id.pdd_res_0x7f091d73);
            this.g = (ConstraintLayout) b.f(inflate, R.id.pdd_res_0x7f09024c);
            this.d = (TextView) b.f(inflate, R.id.pdd_res_0x7f09024a);
            this.h = (TextView) b.f(inflate, R.id.pdd_res_0x7f090248);
            this.i = (TextView) b.f(inflate, R.id.pdd_res_0x7f090249);
            this.f.getLayoutParams().height = ScreenUtil.dip2px(213.0f);
            this.d.setOnClickListener(this);
            this.g.setVisibility(0);
            this.d.setVisibility(0);
            int i = this.n;
            if (i == 1) {
                this.i.setVisibility(8);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) ImString.get(R.string.app_login_privacy_dialog_content));
                b.g(getContext(), spannableStringBuilder, ImString.get(R.string.app_login_service_contract), ImString.get(R.string.app_login_user_agreement_url));
                spannableStringBuilder.append((CharSequence) ImString.get(R.string.app_login_privacy_little_point));
                b.g(getContext(), spannableStringBuilder, ImString.get(R.string.app_login_privacy_policy), ImString.get(R.string.app_login_private_policy_url));
                Pair<String, String> h = b.h();
                if (h != null) {
                    str2 = (String) h.first;
                    str = (String) h.second;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
                    spannableStringBuilder.append((CharSequence) ImString.get(R.string.app_login_and));
                    b.g(getContext(), spannableStringBuilder, str2, str);
                }
                l.O(this.h, spannableStringBuilder);
                this.h.setHighlightColor(0);
                this.h.setMovementMethod(LinkMovementMethod.getInstance());
            } else if (i == 2) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                b.g(getContext(), spannableStringBuilder2, ImString.get(R.string.app_login_service_contract), ImString.get(R.string.app_login_user_agreement_url));
                spannableStringBuilder2.append((CharSequence) ImString.get(R.string.app_login_privacy_little_point));
                b.g(getContext(), spannableStringBuilder2, ImString.get(R.string.app_login_privacy_policy), ImString.get(R.string.app_login_private_policy_url));
                l.O(this.i, spannableStringBuilder2);
                this.i.setHighlightColor(0);
                this.i.setMovementMethod(LinkMovementMethod.getInstance());
            }
            this.f17097a.setVisibility(8);
            this.c.setVisibility(8);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091cbe) {
            dismiss();
        } else if (id == R.id.pdd_res_0x7f091965) {
            Runnable runnable = this.j;
            if (runnable != null) {
                runnable.run();
            }
            dismiss();
        } else if (id == R.id.pdd_res_0x7f091a13) {
            Runnable runnable2 = this.k;
            if (runnable2 != null) {
                runnable2.run();
            }
        } else if (id == R.id.tv_title) {
            RouterService.getInstance().go(getContext(), com.xunmeng.pinduoduo.login.a.a.j(), null);
        } else if (id == R.id.pdd_res_0x7f09024a) {
            Runnable runnable3 = this.l;
            if (runnable3 != null) {
                runnable3.run();
            }
            dismiss();
        }
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        o();
    }
}
