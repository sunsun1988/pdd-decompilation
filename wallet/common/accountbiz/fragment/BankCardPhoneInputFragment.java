package com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment;

import android.content.Context;
import android.graphics.Typeface;
import android.os.Bundle;
import android.support.constraint.ConstraintLayout;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentActivity;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.EventTrackInfo;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.BaseHeaderPromptFragment;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.card.entity.CardEntity;
import com.xunmeng.pinduoduo.wallet.common.card.rec.widget.RecPopWindow;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.util.n;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.input.PhoneInputView;
import com.xunmeng.pinduoduo.wallet.common.widget.k;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class BankCardPhoneInputFragment extends BaseHeaderPromptFragment implements View.OnClickListener, com.xunmeng.pinduoduo.fragment_slide.b.a {
    private String A;
    private RecPopWindow C;
    private Fragment D;
    private CardEntity E;
    private a F;
    private PhoneInputView p;
    @EventTrackInfo(key = "page_name", value = "bank_information")
    private String pageName;
    @EventTrackInfo(key = "page_sn", value = "78109")
    private String pageSn;
    private ViewGroup q;
    @EventTrackInfo(key = "speedy_binding")
    private int speedyBinding;
    private TextView w;
    @EventTrackInfo(key = "wallet_status")
    private int walletStatus;
    private TextView x;
    private TextView y;
    private String z;
    private boolean B = true;
    private IdInputView.a G = new IdInputView.a() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardPhoneInputFragment.3
        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.a
        public void e() {
            ITracker.event().with(BankCardPhoneInputFragment.this).append("clear_style", 3).pageElSn(4016890).impr().track();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.a
        public void f() {
            ITracker.event().with(BankCardPhoneInputFragment.this).append("clear_style", 3).pageElSn(4016890).click().track();
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView.a
        public void g() {
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b(com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(CardEntity cardEntity) {
        if (this.B) {
            K();
            this.B = false;
        }
        RichTextData richTextData = cardEntity.mainTitle;
        if (com.xunmeng.pinduoduo.wallet.common.accountbiz.i.c(richTextData)) {
            this.w.setTypeface(Typeface.defaultFromStyle(0));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            com.xunmeng.pinduoduo.wallet.common.accountbiz.i.a(spannableStringBuilder, this.w, richTextData);
            l.O(this.w, spannableStringBuilder);
        } else {
            this.w.setText(R.string.wallet_common_bank_card_input_phone_number);
        }
        RichTextData richTextData2 = cardEntity.subTitle;
        if (com.xunmeng.pinduoduo.wallet.common.accountbiz.i.c(richTextData2)) {
            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
            com.xunmeng.pinduoduo.wallet.common.accountbiz.i.a(spannableStringBuilder2, this.x, richTextData2);
            l.O(this.x, spannableStringBuilder2);
        } else {
            String f = com.xunmeng.pinduoduo.wallet.common.a.a.f(cardEntity.bankName, cardEntity.getCardTypeName(), com.xunmeng.pinduoduo.wallet.common.util.j.b(cardEntity.cardId, 4));
            com.xunmeng.pinduoduo.wallet.common.b.c.d(getContext(), this.x, cardEntity.iconUrl, ImString.format(R.string.wallet_common_join_str, "#shield", ImString.format(R.string.wallet_common_bank_card_input_phone_number_tips, "#bank-icon#", f)), f);
        }
        String str = cardEntity.buttonTitle;
        if (TextUtils.isEmpty(str)) {
            str = ImString.getStringForAop(this, R.string.wallet_common_confirm);
        }
        l.O(this.y, str);
    }

    private void K() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Br", "0");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        L();
        this.p.setRecWindow(null);
        RecPopWindow recPopWindow = new RecPopWindow(activity);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.wallet.common.card.rec.widget.RecPopWindow");
        this.C = recPopWindow;
        recPopWindow.t(getContext());
        this.C.s(new com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.g
            private final BankCardPhoneInputFragment b;

            @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c
            public void a(Object obj) {
                this.b.h((com.xunmeng.pinduoduo.wallet.common.card.rec.d) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        f();
        this.p.setRecWindow(this.C);
        this.p.setEventCallback(this.G);
        this.C.w(requestTag(), 1);
    }

    private void L() {
        RecPopWindow recPopWindow = this.C;
        if (recPopWindow != null) {
            recPopWindow.H();
            this.C.dismiss();
        }
    }

    public static BankCardPhoneInputFragment a(CardEntity cardEntity, String str, String str2, a aVar) {
        BankCardPhoneInputFragment bankCardPhoneInputFragment = new BankCardPhoneInputFragment();
        bankCardPhoneInputFragment.E = cardEntity;
        bankCardPhoneInputFragment.z = str;
        bankCardPhoneInputFragment.A = str2;
        bankCardPhoneInputFragment.F = aVar;
        return bankCardPhoneInputFragment;
    }

    public void c(CardEntity cardEntity, String str, String str2, a aVar) {
        this.E = cardEntity;
        this.z = str;
        this.A = str2;
        this.F = aVar;
        this.B = false;
        I();
    }

    public void f() {
        RecPopWindow recPopWindow = this.C;
        if (recPopWindow == null) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.card.rec.a aVar = recPopWindow.r;
        aVar.b(1);
        aVar.f25509a = new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.h

            /* renamed from: a  reason: collision with root package name */
            private final BankCardPhoneInputFragment f25399a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25399a.g();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25399a = this;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g() {
        boolean z;
        RecPopWindow recPopWindow;
        com.xunmeng.pinduoduo.wallet.common.card.rec.d dVar;
        Context context;
        if (this.p.getEditText().getText().length() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && (recPopWindow = this.C) != null && recPopWindow.h != null) {
            if (this.C.h.isEmpty()) {
                dVar = null;
            } else {
                dVar = (com.xunmeng.pinduoduo.wallet.common.card.rec.d) l.y(this.C.h, 0);
            }
            if (this.p.h(dVar) && (context = getContext()) != null) {
                k.d(context, ImString.getString((int) R.string.wallet_common_bind_card_recent_phone));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(com.xunmeng.pinduoduo.wallet.common.card.rec.d dVar) {
        this.p.ad(dVar.f25514a, dVar.b);
    }

    private void I() {
        u();
        if (this.E != null) {
            com.xunmeng.pinduoduo.wallet.common.network.g c = new com.xunmeng.pinduoduo.wallet.common.network.g().c("service_code", 100145).c("bank_card_no", this.E.cardId);
            if (!TextUtils.isEmpty(this.z)) {
                c.c("wormhole_ext_map", this.z);
            }
            if (!TextUtils.isEmpty(this.A)) {
                c.c("wormhole_extend_map_info", this.A);
            }
            loadingWithDelay(com.pushsdk.a.d);
            n.h(requestTag(), c, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardPhoneInputFragment.2
                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: b */
                public void onResponseSuccess(int i, JSONObject jSONObject) {
                    BankCardPhoneInputFragment.this.hideLoading();
                    if (jSONObject != null && BankCardPhoneInputFragment.this.E != null) {
                        BankCardPhoneInputFragment.this.E.mainTitle = (RichTextData) JSONFormatUtils.fromJson(jSONObject.optJSONObject("main_title"), RichTextData.class);
                        BankCardPhoneInputFragment.this.E.subTitle = (RichTextData) JSONFormatUtils.fromJson(jSONObject.optJSONObject("sub_title"), RichTextData.class);
                        BankCardPhoneInputFragment.this.E.buttonTitle = jSONObject.optString("button_title");
                        BankCardPhoneInputFragment bankCardPhoneInputFragment = BankCardPhoneInputFragment.this;
                        bankCardPhoneInputFragment.H(bankCardPhoneInputFragment.E);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: c */
                public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                    BankCardPhoneInputFragment.this.hideLoading();
                    if (httpError != null) {
                        Logger.logI("DDPay.BankCardPhoneInputFragment", "requestCardInfo fail , " + httpError.toString(), "0");
                    }
                    if (BankCardPhoneInputFragment.this.E != null) {
                        BankCardPhoneInputFragment.this.E.mainTitle = null;
                        BankCardPhoneInputFragment.this.E.subTitle = null;
                        BankCardPhoneInputFragment.this.E.buttonTitle = null;
                        BankCardPhoneInputFragment bankCardPhoneInputFragment = BankCardPhoneInputFragment.this;
                        bankCardPhoneInputFragment.H(bankCardPhoneInputFragment.E);
                    }
                }
            });
        }
    }

    private void J() {
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            com.xunmeng.pinduoduo.wallet.common.util.a.d(this.E, null).A(activity);
        }
    }

    public void e() {
        Context context = getContext();
        if (context != null && isAdded()) {
            if (!this.p.a()) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075Bp", "0");
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.d(context, ImString.getString((int) R.string.wallet_common_bind_card_error_phone));
                return;
            } else if (this.F != null) {
                com.xunmeng.pinduoduo.wallet.common.card.entity.d dVar = new com.xunmeng.pinduoduo.wallet.common.card.entity.d();
                dVar.d = this.p.getInputText();
                if (this.p.af()) {
                    dVar.f = this.p.getIdIndex();
                } else {
                    dVar.f = com.pushsdk.a.d;
                }
                this.F.b(dVar);
                return;
            } else {
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075AP", "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        ITracker.event().with(this).append("message_style", 3).pageElSn(4053407).click().track();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.BaseHeaderPromptFragment, com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.b
    public void j(int i) {
        super.j(i);
        this.w.setVisibility(8);
        ((ViewGroup.MarginLayoutParams) this.x.getLayoutParams()).topMargin = 0;
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.q.getLayoutParams();
        layoutParams.topToBottom = i;
        this.q.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.p.getLayoutParams();
        layoutParams2.topMargin = ScreenUtil.dip2px(16.0f);
        this.p.setLayoutParams(layoutParams2);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.BaseHeaderPromptFragment, com.xunmeng.pinduoduo.wallet.common.accountbiz.prompt.b
    public void k() {
        super.k();
        this.w.setVisibility(0);
        ((ViewGroup.MarginLayoutParams) this.x.getLayoutParams()).topMargin = ScreenUtil.dip2px(16.0f);
        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.q.getLayoutParams();
        layoutParams.topToBottom = R.id.pdd_res_0x7f091d51;
        this.q.setLayoutParams(layoutParams);
        ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.p.getLayoutParams();
        layoutParams2.topMargin = ScreenUtil.dip2px(20.0f);
        this.p.setLayoutParams(layoutParams2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!checkClickable(view)) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0916ca) {
            J();
            ITracker.event().with(this).pageElSn(4017065).click().track();
        } else if (id == R.id.pdd_res_0x7f091d0d) {
            ITracker.event().with(this).pageElSn(4016876).click().track();
            e();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment
    public void onRootTouched(MotionEvent motionEvent) {
        super.onRootTouched(motionEvent);
        L();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        l.T(view.findViewById(R.id.pdd_res_0x7f090557), 8);
        this.r = (PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091d51);
        initPddTitleBar(this.r, new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.BankCardPhoneInputFragment.1
            @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
            public void onBack(View view2) {
                ITracker.event().with(BankCardPhoneInputFragment.this).pageElSn(4016871).click().track();
                if (BankCardPhoneInputFragment.this.F != null) {
                    BankCardPhoneInputFragment.this.F.a();
                }
            }
        });
        view.findViewById(R.id.pdd_res_0x7f0916ca).setOnClickListener(this);
        this.q = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090f8f);
        this.p = (PhoneInputView) view.findViewById(R.id.pdd_res_0x7f0911fd);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ef);
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ee);
        this.x = textView;
        textView.setTextColor(-15395562);
        this.x.setPadding(0, ScreenUtil.dip2px(3.0f), 0, 0);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f091d0d);
        this.w.setText(R.string.wallet_common_bank_card_input_phone_number);
        this.p.setTextHint(R.string.wallet_common_phonenum_hint);
        this.p.e(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.accountbiz.fragment.f

            /* renamed from: a  reason: collision with root package name */
            private final BankCardPhoneInputFragment f25398a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f25398a.i(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25398a = this;
            }
        });
        registerWalletKeyboardEt(this.p);
        setLastFocusEditText(this.p.getEditText());
        this.y.setOnClickListener(this);
        I();
        ITracker.event().with(this).append("message_style", 3).pageElSn(4053407).impr().track();
    }

    public void d(Fragment fragment) {
        this.D = fragment;
    }

    @Override // com.xunmeng.pinduoduo.fragment_slide.b.a
    public Fragment b() {
        return this.D;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment
    protected int getPageLayoutResourceId() {
        return R.layout.pdd_res_0x7f0c091c;
    }
}
