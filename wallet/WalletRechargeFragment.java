package com.xunmeng.pinduoduo.wallet;

import android.app.Dialog;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.support.v4.app.FragmentManager;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventWrapper;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ActivityToastUtil;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.base.widget.loading.LoadingType;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.ui.widget.KeyboardAwareLinearLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ai;
import com.xunmeng.pinduoduo.wallet.WalletRechargeFragment;
import com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment;
import com.xunmeng.pinduoduo.wallet.common.bean.RichTextData;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import com.xunmeng.pinduoduo.wallet.common.card.j;
import com.xunmeng.pinduoduo.wallet.common.error.ErrorInfo;
import com.xunmeng.pinduoduo.wallet.common.error.WalletMarmot;
import com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorInterceptor;
import com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker;
import com.xunmeng.pinduoduo.wallet.common.error.v2.h;
import com.xunmeng.pinduoduo.wallet.common.network.Action;
import com.xunmeng.pinduoduo.wallet.common.paytypelist.PayTypeCallback;
import com.xunmeng.pinduoduo.wallet.common.paytypelist.SelectCardDialogFragment;
import com.xunmeng.pinduoduo.wallet.common.sms.g;
import com.xunmeng.pinduoduo.wallet.common.sms.k;
import com.xunmeng.pinduoduo.wallet.common.util.AmountFormatUtils;
import com.xunmeng.pinduoduo.wallet.common.util.InputAmountTextWatcher;
import com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.WalletFaceIdentifyDialog;
import com.xunmeng.pinduoduo.wallet.recharge.RechargeViewModel;
import com.xunmeng.pinduoduo.wallet.widget.EnterPwdDialogFragment;
import com.xunmeng.pinduoduo.wallet.widget.yellowbar.MarqueeTextView;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletRechargeFragment extends WalletBaseFragment implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f25269a;
    private KeyboardAwareLinearLayout aA;
    private com.xunmeng.pinduoduo.wallet.common.widget.loading.a aB;
    private SelectCardDialogFragment aC;
    private com.xunmeng.pinduoduo.wallet.common.sms.k aD;
    private String aE;
    private String aF;
    private ai aG;
    private String aH;
    private RechargeViewModel aJ;
    private String aK;
    private String aL;
    private boolean aM;
    private int aN;
    private String aP;
    private com.xunmeng.pinduoduo.wallet.common.sms.g aT;
    private ImageView an;
    private TextView ao;
    private TextView ap;
    private TextView aq;
    private FlexibleTextView ar;
    private EditText as;
    private TextView at;
    private TextView au;
    private TextView av;
    private TextView aw;
    private TextView ax;
    private MarqueeTextView ay;
    private View az;
    private boolean am = true;
    private u aI = new u(this);
    private int aO = -1;
    private Runnable aQ = new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.4
        @Override // java.lang.Runnable
        public void run() {
            if (WalletRechargeFragment.this.aB != null) {
                WalletRechargeFragment.this.aB.c();
            }
        }
    };
    private final com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aR = new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.8
        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: b */
        public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
            if (!WalletRechargeFragment.this.isAdded()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
                return;
            }
            WalletRechargeFragment.this.hideLoading();
            WalletRechargeFragment.this.bj(ErrorInfo.create(httpError, jSONObject, action, 0));
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: c */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            Context context = WalletRechargeFragment.this.getContext();
            if (context != null && WalletRechargeFragment.this.isAdded()) {
                WalletRechargeFragment.this.hideLoading();
                WalletRechargeFragment.this.bc();
                if (jSONObject == null) {
                    com.xunmeng.pinduoduo.wallet.common.util.n.d(context, i, null);
                    return;
                }
                WalletRechargeFragment.this.bn();
                WalletRechargeFragment.this.finish();
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
        }
    };
    private final com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject> aS = new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.11

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f25272a;

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: c */
        public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, jSONObject, action}, this, f25272a, false, 18268).f1422a) {
                return;
            }
            if (!WalletRechargeFragment.this.isAdded()) {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
                return;
            }
            WalletRechargeFragment.this.hideLoading();
            WalletRechargeFragment.this.bj(ErrorInfo.create(httpError, jSONObject, action, 0));
        }

        @Override // com.xunmeng.pinduoduo.wallet.common.network.i
        /* renamed from: d */
        public void onResponseSuccess(int i, JSONObject jSONObject) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f25272a, false, 18273).f1422a) {
                return;
            }
            Context context = WalletRechargeFragment.this.getContext();
            if (context != null && WalletRechargeFragment.this.isAdded()) {
                WalletRechargeFragment.this.hideLoading();
                WalletRechargeFragment.this.bc();
                if (jSONObject == null) {
                    com.xunmeng.pinduoduo.wallet.common.util.n.d(context, i, null);
                    return;
                }
                WalletRechargeFragment.this.bo(jSONObject.toString());
                WalletRechargeFragment.this.finish();
                return;
            }
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
        }
    };
    private final View.OnClickListener aU = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.b

        /* renamed from: a  reason: collision with root package name */
        private final WalletRechargeFragment f25292a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25292a.d(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25292a = this;
        }
    };
    private final View.OnClickListener aV = new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.c

        /* renamed from: a  reason: collision with root package name */
        private final WalletRechargeFragment f25303a;

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f25303a.c(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f25303a = this;
        }
    };
    private long aW = 0;
    private final Runnable aX = new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.18

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f25279a;

        @Override // java.lang.Runnable
        public void run() {
            if (com.android.efix.d.c(new Object[0], this, f25279a, false, 18285).f1422a) {
                return;
            }
            WalletRechargeFragment walletRechargeFragment = WalletRechargeFragment.this;
            walletRechargeFragment.showInputBoard(walletRechargeFragment.as);
        }
    };
    private MessageReceiver aY = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.2

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f25280a;

        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (!com.android.efix.d.c(new Object[]{message0}, this, f25280a, false, 18262).f1422a && com.xunmeng.pinduoduo.aop_defensor.l.R("onWalletBankCardBindSuccess", message0.name)) {
                WalletRechargeFragment.this.aM = true;
            }
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment$7  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass7 implements com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a {
        final /* synthetic */ String c;

        AnonymousClass7(String str) {
            this.c = str;
        }

        @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
        public void a(int i, String str) {
            com.xunmeng.pinduoduo.wallet.common.network.a aVar;
            if (i == 0 && !TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.WalletRechargeFragment#showWalletFaceIdentifyDialog", new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.r

                    /* renamed from: a  reason: collision with root package name */
                    private final WalletRechargeFragment.AnonymousClass7 f25903a;

                    @Override // java.lang.Runnable
                    public void run() {
                        this.f25903a.e();
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f25903a = this;
                    }
                }, 200L);
                u uVar = WalletRechargeFragment.this.aI;
                boolean z = WalletRechargeFragment.this.am;
                String g = WalletRechargeFragment.this.aJ.f25904a.g();
                String str2 = this.c;
                String bh = WalletRechargeFragment.this.bh();
                String f = WalletRechargeFragment.this.aJ.f25904a.f();
                if (WalletRechargeFragment.this.am) {
                    aVar = WalletRechargeFragment.this.aR;
                } else {
                    aVar = WalletRechargeFragment.this.aS;
                }
                uVar.f(z, g, str2, bh, f, str, aVar);
                return;
            }
            Logger.logW("DDPay.WalletRechargeFragment", "FaceAntiSpoofingSDK onSuccess but code = " + i + ",verifyTicket = " + str, "0");
        }

        @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
        public void b(int i, String str, boolean z) {
            Logger.logI("DDPay.WalletRechargeFragment", "face identify fail , code is " + i + " reason:" + str, "0");
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e() {
            WalletRechargeFragment.this.bb();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a(String str, String str2, JSONObject jSONObject);
    }

    private void aZ() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18291).f1422a) {
            return;
        }
        this.mEventBus.getChannel("show_sms_auth_dialog", JSONObject.class).observe(new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.j

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25712a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25712a.al((JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25712a = this;
            }
        });
        this.mEventBus.getChannel("show_sms_auth_failure").observe(new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.k

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25724a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25724a.n(obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25724a = this;
            }
        });
        this.mEventBus.getChannel("loading_status", Boolean.class).observe(new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.l

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25725a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25725a.m((Boolean) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25725a = this;
            }
        });
        this.mEventBus.getChannel("error_handle", ErrorInfo.class).observe(new Observer(this) { // from class: com.xunmeng.pinduoduo.wallet.m

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25726a;

            @Override // android.arch.lifecycle.Observer
            public void onChanged(Object obj) {
                this.f25726a.l((ErrorInfo) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25726a = this;
            }
        });
    }

    private void bA() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18328).f1422a) {
            return;
        }
        bB(3);
    }

    private void bB(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, f25269a, false, 18329).f1422a) {
            return;
        }
        if (!bC()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075BI", "0");
            return;
        }
        Logger.logI("DDPay.WalletRechargeFragment", "[toAddCard] " + i, "0");
        Context context = getContext();
        if (isAdded() && context != null) {
            new j.a(context, "BIND_CARD", bE()).g(this.aP).d(this, i).o().e();
        }
    }

    private boolean bC() {
        String str;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25269a, false, 18330);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        if (hasSetPassword()) {
            return true;
        }
        Context context = getContext();
        if (isAdded() && context != null) {
            ForwardProps forwardProps = getForwardProps();
            j.a d = new j.a(context, "BIND_CARD_SET_PWD", bE()).d(this, 2);
            if (forwardProps != null) {
                str = forwardProps.getProps();
            } else {
                str = null;
            }
            d.f(str).o().e();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bD() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18331).f1422a) {
            return;
        }
        Context context = getContext();
        if (isAdded() && context != null) {
            com.xunmeng.pinduoduo.wallet.common.card.j.h(context).d(this, 4).o().e();
        }
    }

    private void ba(final View view) {
        int i;
        int i2;
        if (com.android.efix.d.c(new Object[]{view}, this, f25269a, false, 18293).f1422a) {
            return;
        }
        FragmentActivity activity = getActivity();
        JSONObject g = com.xunmeng.pinduoduo.wallet.common.util.n.g(this);
        if (activity != null && g != null) {
            this.am = g.optBoolean("is_recharge", true);
            this.aN = g.optInt("recharge_amt", 0);
            this.aO = g.optInt(Consts.PAGE_SOURCE, -1);
            View findViewById = view.findViewById(R.id.pdd_res_0x7f0908d7);
            this.az = findViewById;
            findViewById.setOnClickListener(this);
            this.ar = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0917df);
            KeyboardAwareLinearLayout keyboardAwareLinearLayout = (KeyboardAwareLinearLayout) view.findViewById(R.id.pdd_res_0x7f091d83);
            this.aA = keyboardAwareLinearLayout;
            keyboardAwareLinearLayout.setVisibility(8);
            initPddTitleBar((PddTitleBar) view.findViewById(R.id.pdd_res_0x7f091d1d), new PddTitleBarHelper.TitleBarListenerAdapter() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.1
                @Override // com.xunmeng.pinduoduo.wallet.common.widget.PddTitleBarHelper.TitleBarListenerAdapter, com.xunmeng.pinduoduo.app_base_ui.widget.PddTitleBar.OnTitleBarListener
                public void onBack(View view2) {
                    WalletRechargeFragment.this.hideInputBoard(view);
                    WalletRechargeFragment.this.onActivityBackPressed();
                }
            });
            this.ax = (TextView) view.findViewById(R.id.pdd_res_0x7f091abd);
            this.an = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b1f);
            this.ap = (TextView) view.findViewById(R.id.pdd_res_0x7f091739);
            this.aq = (TextView) view.findViewById(R.id.pdd_res_0x7f091740);
            this.ao = (TextView) view.findViewById(R.id.pdd_res_0x7f09193c);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0916b9);
            this.at = textView;
            if (this.am) {
                i = R.string.app_wallet_select_card_add_card_recharge;
            } else {
                i = R.string.app_wallet_select_card_add_card_withdraw;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.get(i));
            TextView textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f091b03);
            this.au = textView2;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, ImString.get(R.string.app_wallet_rmb));
            android.support.v4.view.u.p(this.au, 2);
            TextView textView3 = (TextView) view.findViewById(R.id.pdd_res_0x7f091a17);
            this.aw = textView3;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, ImString.get(R.string.app_wallet_withdraw_over_limit));
            this.aw.setVisibility(8);
            TextView textView4 = (TextView) view.findViewById(R.id.pdd_res_0x7f0916d0);
            this.av = textView4;
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView4, ImString.get(R.string.app_wallet_withdraw_all));
            this.av.setOnClickListener(this);
            this.av.setVisibility(8);
            this.ay = (MarqueeTextView) view.findViewById(R.id.pdd_res_0x7f091d5c);
            EditText editText = (EditText) view.findViewById(R.id.pdd_res_0x7f090611);
            this.as = editText;
            if (this.am) {
                i2 = R.string.wallet_common_access_recharge_hint;
            } else {
                i2 = R.string.wallet_common_access_withdraw_hint;
            }
            editText.setContentDescription(ImString.getString(i2));
            initWalletKeyboard(ScreenUtil.px2dip(ScreenUtil.getScreenHeight()) <= 700);
            registerWalletKeyboardEt(this.as, 3);
            this.as.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.3
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    int measuredWidth = WalletRechargeFragment.this.as.getMeasuredWidth();
                    if (measuredWidth > 0) {
                        if (Build.VERSION.SDK_INT >= 16) {
                            WalletRechargeFragment.this.as.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                        } else {
                            WalletRechargeFragment.this.as.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                        }
                        int measureText = (int) WalletRechargeFragment.this.as.getPaint().measureText("9999999.99");
                        Logger.logI("DDPay.WalletRechargeFragment", "measureText " + measureText + ", width" + measuredWidth, "0");
                        if (measureText > measuredWidth) {
                            WalletRechargeFragment.this.as.setTextSize(1, 36.0f);
                            WalletRechargeFragment.this.au.setTextSize(1, 22.0f);
                        }
                    }
                }
            });
            EditText editText2 = this.as;
            editText2.addTextChangedListener(new InputAmountTextWatcher(editText2, this.az, new InputAmountTextWatcher.OnTextChangedListener(this) { // from class: com.xunmeng.pinduoduo.wallet.n

                /* renamed from: a  reason: collision with root package name */
                private final WalletRechargeFragment f25727a;

                @Override // com.xunmeng.pinduoduo.wallet.common.util.InputAmountTextWatcher.OnTextChangedListener
                public void afterTextChanged(String str) {
                    this.f25727a.ak(str);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25727a = this;
                }
            }));
            int i3 = this.aN;
            if (i3 != 0) {
                String num = Integer.toString(i3);
                this.as.setText(num);
                this.as.setSelection(com.xunmeng.pinduoduo.aop_defensor.l.m(num));
            }
            view.findViewById(R.id.pdd_res_0x7f0917df).setOnClickListener(this);
            view.findViewById(R.id.pdd_res_0x7f091d8f).setOnClickListener(this);
            if (this.am) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ax, ImString.get(R.string.app_wallet_title_recharge));
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f091abe), ImString.get(R.string.app_wallet_recharge_way));
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0916d4), ImString.get(R.string.app_wallet_recharge_amount));
                this.ar.setText(ImString.get(R.string.app_wallet_recharge_confirm));
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.ax, ImString.get(R.string.app_wallet_title_withdraw));
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f091abe), ImString.get(R.string.app_wallet_withdraw_way));
                com.xunmeng.pinduoduo.aop_defensor.l.O((TextView) view.findViewById(R.id.pdd_res_0x7f0916d4), ImString.get(R.string.app_wallet_withdraw_amount));
                this.ar.setText(ImString.get(R.string.app_wallet_withdraw_confirm));
            }
            if (activity instanceof BaseActivity) {
                ((BaseActivity) activity).setBackgroundColor(R.color.pdd_res_0x7f060086);
            }
            com.xunmeng.pinduoduo.wallet.common.util.n.f(activity, 12);
            return;
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00075zP", "0");
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bb() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18294).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.util.q.c(this.aQ);
        if (this.aB == null) {
            this.aB = new com.xunmeng.pinduoduo.wallet.common.widget.loading.a();
        }
        this.aB.a(getFragmentManager());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bc() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18295).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.util.q.c(this.aQ);
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.WalletRechargeFragment#hidePayLoading", this.aQ, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bd */
    public void aj() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18299).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zR", "0");
        this.aM = false;
        showLoading(com.pushsdk.a.d, LoadingType.TRANSPARENT);
        if (this.am) {
            this.aI.b(this.aK, new com.xunmeng.pinduoduo.wallet.common.network.a<com.xunmeng.pinduoduo.wallet.a.b>() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.5
                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: b */
                public void onResponseErrorWithAction(int i, HttpError httpError, com.xunmeng.pinduoduo.wallet.a.b bVar, Action action) {
                    if (!WalletRechargeFragment.this.isAdded()) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
                        return;
                    }
                    WalletRechargeFragment.this.hideLoading();
                    WalletRechargeFragment.this.showErrorStateView(i);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: c */
                public void onResponseSuccess(int i, com.xunmeng.pinduoduo.wallet.a.b bVar) {
                    int i2;
                    List<CardInfo> list;
                    String str;
                    int i3;
                    Dialog dialog;
                    if (!WalletRechargeFragment.this.isAdded()) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
                        return;
                    }
                    WalletRechargeFragment walletRechargeFragment = WalletRechargeFragment.this;
                    if (bVar != null) {
                        i2 = bVar.b;
                    } else {
                        i2 = 0;
                    }
                    walletRechargeFragment.setPayPasswordStatus(i2);
                    WalletRechargeFragment.this.hideLoading();
                    WalletRechargeFragment.this.dismissErrorStateView();
                    WalletRechargeFragment.this.aA.setVisibility(0);
                    WalletRechargeFragment.this.bw();
                    if (bVar != null) {
                        list = bVar.c();
                    } else {
                        list = null;
                    }
                    Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(4017247);
                    if (!WalletRechargeFragment.this.hasSetPassword()) {
                        str = "0";
                    } else {
                        str = "1";
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "password_set", str);
                    com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_sn", "78124");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_id", "78124" + com.aimi.android.common.stat.c.l());
                    com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_name", "balance_recharge");
                    EventTrackSafetyUtils.trackEvent(WalletRechargeFragment.this, EventWrapper.wrap(EventStat.Op.IMPR), pageMap);
                    Object[] objArr = new Object[1];
                    if (list != null) {
                        i3 = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
                    } else {
                        i3 = 0;
                    }
                    objArr[0] = Integer.valueOf(i3);
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075A0\u0005\u0007%s", "0", objArr);
                    CardInfo d = WalletRechargeFragment.this.aJ.f25904a.d(bVar, list);
                    if (bVar == null && TextUtils.isEmpty(d.bindId)) {
                        WalletRechargeFragment.this.at.setVisibility(0);
                        WalletRechargeFragment.this.be(d);
                    } else if (TextUtils.isEmpty(d.bindId)) {
                        WalletRechargeFragment.this.at.setVisibility(0);
                        WalletRechargeFragment.this.be(d);
                    } else {
                        WalletRechargeFragment.this.at.setVisibility(8);
                        WalletRechargeFragment.this.aw.setVisibility(8);
                        WalletRechargeFragment.this.be(d);
                        if (WalletRechargeFragment.this.aC != null && (dialog = WalletRechargeFragment.this.aC.getDialog()) != null && dialog.isShowing()) {
                            WalletRechargeFragment.this.aC.dismissAllowingStateLoss();
                        }
                        if (!TextUtils.isEmpty(WalletRechargeFragment.this.aH)) {
                            WalletRechargeFragment walletRechargeFragment2 = WalletRechargeFragment.this;
                            walletRechargeFragment2.bt(walletRechargeFragment2.aH);
                            WalletRechargeFragment.this.aH = null;
                        }
                    }
                }
            });
        } else {
            this.aI.c(this.aK, new com.xunmeng.pinduoduo.wallet.common.network.a<com.xunmeng.pinduoduo.wallet.a.d>() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.6
                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: b */
                public void onResponseErrorWithAction(int i, HttpError httpError, com.xunmeng.pinduoduo.wallet.a.d dVar, Action action) {
                    if (!WalletRechargeFragment.this.isAdded()) {
                        Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
                        return;
                    }
                    WalletRechargeFragment.this.hideLoading();
                    WalletRechargeFragment.this.showErrorStateView(i);
                }

                /* JADX WARN: Removed duplicated region for block: B:43:0x00ac  */
                /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
                /* JADX WARN: Removed duplicated region for block: B:60:0x013a  */
                @Override // com.xunmeng.pinduoduo.wallet.common.network.i
                /* renamed from: c */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public void onResponseSuccess(int r9, com.xunmeng.pinduoduo.wallet.a.d r10) {
                    /*
                        Method dump skipped, instructions count: 392
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.AnonymousClass6.onResponseSuccess(int, com.xunmeng.pinduoduo.wallet.a.d):void");
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void be(CardInfo cardInfo) {
        int i;
        int i2;
        String str;
        String str2;
        if (com.android.efix.d.c(new Object[]{cardInfo}, this, f25269a, false, 18300).f1422a) {
            return;
        }
        String iconUrl = cardInfo.getIconUrl();
        if (iconUrl != null) {
            GlideUtils.with(this).load(iconUrl).placeholder(R.drawable.pdd_res_0x7f070706).build().into(this.an);
        }
        ImageView imageView = this.an;
        int i3 = 8;
        if (TextUtils.isEmpty(cardInfo.getIconUrl())) {
            i = 8;
        } else {
            i = 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ap, com.xunmeng.pinduoduo.wallet.common.a.a.j(cardInfo.bankShort, com.xunmeng.pinduoduo.wallet.common.a.a.c(cardInfo)));
        TextView textView = this.ap;
        if (TextUtils.isEmpty(cardInfo.bankShort)) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        textView.setVisibility(i2);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.aq, com.xunmeng.pinduoduo.wallet.common.a.a.g(cardInfo.cardEnc));
        TextView textView2 = this.aq;
        if (!TextUtils.isEmpty(cardInfo.cardEnc)) {
            i3 = 0;
        }
        textView2.setVisibility(i3);
        if (this.am) {
            str = bg(cardInfo);
        } else if (TextUtils.isEmpty(cardInfo.chargeLimit)) {
            str = com.pushsdk.a.d;
        } else {
            String format = ImString.format(R.string.app_wallet_withdraw_limit_amount, cardInfo.chargeLimit);
            int indexOf = format.indexOf(ImString.get(R.string.wallet_common_unit_RMB)) - 1;
            int m = com.xunmeng.pinduoduo.aop_defensor.l.m(format);
            if (indexOf >= 0 && m > indexOf) {
                SpannableString spannableString = new SpannableString(format);
                spannableString.setSpan(com.xunmeng.pinduoduo.widget.pay.a.c(this.ao.getContext()), indexOf, m, 33);
                str = spannableString;
            } else {
                str = format;
            }
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.wallet.common.widget.j(ScreenUtil.dip2px(23.0f)), 0, com.xunmeng.pinduoduo.aop_defensor.l.t(str), 33);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ao, spannableStringBuilder);
        this.aJ.f25904a.c = cardInfo;
        if (this.as.getText() != null) {
            str2 = this.as.getText().toString();
        } else {
            str2 = null;
        }
        ak(str2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bf */
    public void ak(String str) {
        int i = 0;
        if (com.android.efix.d.c(new Object[]{str}, this, f25269a, false, 18301).f1422a) {
            return;
        }
        BigDecimal valueOf = BigDecimal.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.d(str));
        BigDecimal valueOf2 = BigDecimal.valueOf(this.aJ.f25904a.k());
        if (this.aJ.f25904a.c != null) {
            if (this.am) {
                TextView textView = this.ao;
                textView.setVisibility((textView.getText() == null || TextUtils.isEmpty(this.ao.getText().toString())) ? 8 : 8);
                this.av.setVisibility(8);
                this.aw.setVisibility(8);
                return;
            } else if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) > 0 && valueOf.compareTo(valueOf2) > 0) {
                this.aw.setVisibility(0);
                this.ao.setVisibility(8);
                this.av.setVisibility(8);
                return;
            } else {
                this.aw.setVisibility(8);
                this.ao.setVisibility(0);
                if (valueOf2.compareTo(BigDecimal.ZERO) == 0) {
                    this.av.setVisibility(8);
                    return;
                } else {
                    this.av.setVisibility(0);
                    return;
                }
            }
        }
        this.ao.setVisibility(8);
        this.aw.setVisibility(8);
        this.av.setVisibility(8);
    }

    private String bg(CardInfo cardInfo) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{cardInfo}, this, f25269a, false, 18302);
        if (c.f1422a) {
            return (String) c.b;
        }
        if (!TextUtils.isEmpty(cardInfo.displayMsg)) {
            return cardInfo.displayMsg;
        }
        if (!TextUtils.isEmpty(cardInfo.chargeLimit)) {
            return ImString.format(R.string.app_wallet_recharge_limit_amount, cardInfo.chargeLimit);
        }
        return com.pushsdk.a.d;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String bh() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25269a, false, 18303);
        if (c.f1422a) {
            return (String) c.b;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.l(this.as.getText().toString());
    }

    private void bi(String str) {
        String str2;
        if (com.android.efix.d.c(new Object[]{str}, this, f25269a, false, 18304).f1422a) {
            return;
        }
        WalletFaceIdentifyDialog.b a2 = new WalletFaceIdentifyDialog.b().a(getActivity());
        if (this.am) {
            str2 = "wallet";
        } else {
            str2 = "ddp_withdraw_risk";
        }
        a2.c(str2).b(new AnonymousClass7(str)).h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bj(ErrorInfo errorInfo) {
        if (com.android.efix.d.c(new Object[]{errorInfo}, this, f25269a, false, 18305).f1422a) {
            return;
        }
        if (getContext() == null) {
            ToastUtil.showCustomToast(ImString.getStringForAop(this, R.string.wallet_common_err_network));
            return;
        }
        final JSONObject jSONObject = errorInfo.result;
        new com.xunmeng.pinduoduo.wallet.common.error.v2.d().addInterceptor(new ErrorInterceptor(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.p

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25729a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorInterceptor
            public boolean intercept(int i, ErrorInfo errorInfo2) {
                return this.f25729a.k(this.b, i, errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25729a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(new ErrorInterceptor(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.q

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25902a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorInterceptor
            public boolean intercept(int i, ErrorInfo errorInfo2) {
                return this.f25902a.j(this.b, i, errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25902a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(2000312, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.d

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25707a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo2) {
                this.f25707a.i(this.b, errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25707a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(2000322, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.e

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25708a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo2) {
                this.f25708a.h(this.b, errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25708a = this;
                this.b = jSONObject;
            }
        }).addInterceptor(3100069, new ErrorMethodInvoker(this, jSONObject) { // from class: com.xunmeng.pinduoduo.wallet.f

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25709a;
            private final JSONObject b;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo2) {
                this.f25709a.g(this.b, errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25709a = this;
                this.b = jSONObject;
            }
        }).handle(errorInfo, new ErrorMethodInvoker(this) { // from class: com.xunmeng.pinduoduo.wallet.g

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25710a;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.ErrorMethodInvoker
            public void invoke(ErrorInfo errorInfo2) {
                this.f25710a.ai(errorInfo2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25710a = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bk */
    public void ai(ErrorInfo errorInfo) {
        if (com.android.efix.d.c(new Object[]{errorInfo}, this, f25269a, false, 18306).f1422a) {
            return;
        }
        bc();
        new com.xunmeng.pinduoduo.wallet.common.error.v2.h(errorInfo, new h.a() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.10

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25271a;

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            public void c(boolean z, int i, int i2, JsonObject jsonObject) {
                JsonElement jsonElement;
                if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i), new Integer(i2), jsonObject}, this, f25271a, false, 18265).f1422a) {
                    return;
                }
                if (i != -6) {
                    if (i != -5) {
                        if (i != -4) {
                            if (i != -3) {
                                if (i != 4) {
                                    if (i != 5) {
                                        if (i != 6) {
                                            return;
                                        }
                                    }
                                } else if (jsonObject != null && (jsonElement = jsonObject.get(BaseFragment.EXTRA_KEY_PUSH_URL)) != null) {
                                    RouterService.getInstance().builder(WalletRechargeFragment.this.getContext(), jsonElement.getAsString()).r();
                                    return;
                                } else {
                                    return;
                                }
                            }
                            WalletRechargeFragment.this.bu();
                            return;
                        }
                        WalletRechargeFragment.this.bD();
                        return;
                    }
                    WalletRechargeFragment.this.bz();
                    return;
                }
                WalletRechargeFragment.this.by();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.error.v2.h.a
            public List<Integer> d() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25271a, false, 18270);
                if (c.f1422a) {
                    return (List) c.b;
                }
                ArrayList arrayList = new ArrayList();
                arrayList.add(6);
                arrayList.add(5);
                arrayList.add(1);
                arrayList.add(4);
                return arrayList;
            }
        }).d(getContext());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bl(String str, String str2, String str3) {
        if (com.android.efix.d.c(new Object[]{str, str2, str3}, this, f25269a, false, 18307).f1422a) {
            return;
        }
        bb();
        String f = this.aJ.f25904a.f();
        this.aJ.f25904a.h(str);
        if (this.aL == null) {
            this.aL = com.pushsdk.a.d;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Aw", "0");
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "orderAmountNull", "true");
            WalletMarmot.d(WalletMarmot.MarmotError.AMOUNT_NOT_EQUAL).g(hashMap).l();
        }
        if (this.am) {
            if (TextUtils.isEmpty(str3)) {
                this.aI.e(str, str2, this.aL, f, 1, this.aR);
            } else {
                this.aI.i(str, str3, this.aL, f, this.aR);
            }
        } else if (TextUtils.isEmpty(str3)) {
            this.aI.g(str, str2, this.aL, f, this.aS);
        } else {
            this.aI.h(str, str3, this.aL, f, this.aS);
        }
    }

    private void bm(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f25269a, false, 18308).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.f.a aVar = new com.xunmeng.pinduoduo.wallet.common.f.a() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.12

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25273a;

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public boolean c() {
                com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25273a, false, 18271);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                return WalletRechargeFragment.this.isAdded();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void d(com.xunmeng.pinduoduo.wallet.common.f.b bVar) {
                if (com.android.efix.d.c(new Object[]{bVar}, this, f25273a, false, 18274).f1422a) {
                    return;
                }
                WalletRechargeFragment.this.bc();
                WalletRechargeFragment.this.bn();
                WalletRechargeFragment.this.finish();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void e(int i, HttpError httpError) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError}, this, f25273a, false, 18275).f1422a) {
                    return;
                }
                Context context = WalletRechargeFragment.this.getContext();
                if (context != null && WalletRechargeFragment.this.isAdded()) {
                    WalletRechargeFragment.this.bc();
                    com.xunmeng.pinduoduo.wallet.common.util.n.c(context, i, httpError, WalletRechargeFragment.this.aU);
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.f.a
            public void f(String str2) {
                if (com.android.efix.d.c(new Object[]{str2}, this, f25273a, false, 18277).f1422a) {
                    return;
                }
                Context context = WalletRechargeFragment.this.getContext();
                if (context != null && WalletRechargeFragment.this.isAdded()) {
                    WalletRechargeFragment.this.bc();
                    com.xunmeng.pinduoduo.wallet.common.util.n.b(context, str2);
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
            }
        };
        if (this.am) {
            com.xunmeng.pinduoduo.wallet.common.f.c.c(str, aVar);
        } else {
            com.xunmeng.pinduoduo.wallet.common.f.c.d(str, aVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bn() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18309).f1422a) {
            return;
        }
        Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(com.xunmeng.pinduoduo.wallet.c.b.b()).buildUpon();
        buildUpon.appendQueryParameter("amount", this.aE);
        buildUpon.appendQueryParameter("bankName", this.aJ.f25904a.j());
        RouterService.getInstance().go(getContext(), buildUpon.toString(), null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bo(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f25269a, false, 18310).f1422a) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("amount", this.aE);
            if (!TextUtils.isEmpty(this.aF)) {
                jSONObject.put("fee", this.aF);
            }
            jSONObject.put("way", this.aJ.f25904a.j());
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("response", str);
            }
        } catch (JSONException e) {
            Logger.e("DDPay.WalletRechargeFragment", e);
        }
        com.xunmeng.pinduoduo.router.e.a(getContext(), RouterService.getInstance().getForwardProps("transac_wallet_withdraw_result.html", jSONObject), null);
    }

    private void bp(final a aVar) {
        String str;
        if (com.android.efix.d.c(new Object[]{aVar}, this, f25269a, false, 18311).f1422a) {
            return;
        }
        bb();
        this.aL = bh();
        u uVar = this.aI;
        String f = this.aJ.f25904a.f();
        if (this.am) {
            str = "1";
        } else {
            str = "2";
        }
        uVar.d(f, str, this.aL, this.aO, new com.xunmeng.pinduoduo.wallet.common.network.a<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.13

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25274a;

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: d */
            public void onResponseErrorWithAction(int i, HttpError httpError, JSONObject jSONObject, Action action) {
                if (com.android.efix.d.c(new Object[]{new Integer(i), httpError, jSONObject, action}, this, f25274a, false, 18272).f1422a) {
                    return;
                }
                if (WalletRechargeFragment.this.getContext() != null && WalletRechargeFragment.this.isAdded()) {
                    WalletRechargeFragment.this.bc();
                    WalletRechargeFragment.this.bj(ErrorInfo.create(httpError, jSONObject, action, 0));
                    return;
                }
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.network.i
            /* renamed from: e */
            public void onResponseSuccess(int i, JSONObject jSONObject) {
                a aVar2;
                if (com.android.efix.d.c(new Object[]{new Integer(i), jSONObject}, this, f25274a, false, 18276).f1422a) {
                    return;
                }
                if (!WalletRechargeFragment.this.isAdded()) {
                    Logger.logW(com.pushsdk.a.d, "\u0005\u00075zJ", "0");
                    return;
                }
                WalletRechargeFragment.this.bc();
                if (jSONObject == null) {
                    onResponseErrorWithAction(i, null, null, null);
                    return;
                }
                String optString = jSONObject.optString("biz_id");
                String optString2 = jSONObject.optString("extra");
                if (!TextUtils.isEmpty(optString) && (aVar2 = aVar) != null) {
                    aVar2.a(optString, optString2, jSONObject);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: bq */
    public void al(JSONObject jSONObject) {
        if (com.android.efix.d.c(new Object[]{jSONObject}, this, f25269a, false, 18312).f1422a) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ay", "0");
        if (jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("phone_no");
        boolean optBoolean = jSONObject.optBoolean("first_time");
        String optString2 = jSONObject.optString("verify_sms_title");
        String optString3 = jSONObject.optString("verify_sms_text");
        if (this.aT == null) {
            com.xunmeng.pinduoduo.wallet.common.sms.g gVar = new com.xunmeng.pinduoduo.wallet.common.sms.g(getContext(), optString);
            com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.wallet.common.sms.a_0");
            this.aT = gVar;
            gVar.b = getResources().getColor(R.color.pdd_res_0x7f0603a8);
            this.aT.d = new g.b() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.14

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f25275a;

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void c(String str) {
                    if (com.android.efix.d.c(new Object[]{str}, this, f25275a, false, 18279).f1422a) {
                        return;
                    }
                    WalletRechargeFragment.this.aT.dismiss();
                    WalletRechargeFragment.this.bb();
                    if (WalletRechargeFragment.this.am) {
                        WalletRechargeFragment.this.aJ.f(WalletRechargeFragment.this.bh(), str, WalletRechargeFragment.this.aR);
                    } else {
                        WalletRechargeFragment.this.aJ.g(WalletRechargeFragment.this.bh(), str, WalletRechargeFragment.this.aS);
                    }
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void d() {
                    if (com.android.efix.d.c(new Object[0], this, f25275a, false, 18280).f1422a) {
                        return;
                    }
                    WalletRechargeFragment.this.aT.i();
                    WalletRechargeFragment.this.aJ.e(WalletRechargeFragment.this.am);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void f() {
                    if (com.android.efix.d.c(new Object[0], this, f25275a, false, 18281).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.wallet.common.sms.h.a(this);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.g.b
                public void e() {
                }
            };
            this.aT.f25649a = optString;
        }
        if (this.aT.isShowing()) {
            return;
        }
        this.aT.e(optString);
        this.aT.f(optString2, optString3);
        if (optBoolean) {
            this.aT.j();
            this.aT.show();
            return;
        }
        this.aT.h();
    }

    private void br(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f25269a, false, 18315).f1422a) {
            return;
        }
        if (isKeyboardShowing()) {
            hideInputBoard(view);
            com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.WalletRechargeFragment#jumpToSelectCardDialog", new Runnable() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.15

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f25276a;

                @Override // java.lang.Runnable
                public void run() {
                    if (com.android.efix.d.c(new Object[0], this, f25276a, false, 18278).f1422a) {
                        return;
                    }
                    WalletRechargeFragment.this.bs();
                }
            }, 200L);
            return;
        }
        bs();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bs() {
        int i;
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18316).f1422a) {
            return;
        }
        SelectCardDialogFragment.UIParams uIParams = new SelectCardDialogFragment.UIParams();
        uIParams.cards = new ArrayList();
        uIParams.cards.addAll(this.aJ.f25904a.b);
        uIParams.selectedCard = this.aJ.f25904a.c;
        if (this.am) {
            i = R.string.app_wallet_select_card_add_card_recharge;
        } else {
            i = R.string.app_wallet_select_card_add_card_withdraw;
        }
        uIParams.addNewCardContent = ImString.get(i);
        SelectCardDialogFragment a2 = SelectCardDialogFragment.a(uIParams);
        this.aC = a2;
        a2.e(new PayTypeCallback() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.16

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f25277a;

            @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.PayTypeCallback
            public void onClose() {
                if (com.android.efix.d.c(new Object[0], this, f25277a, false, 18282).f1422a) {
                    return;
                }
                WalletRechargeFragment.this.bw();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.PayTypeCallback
            public void onSelectCard(CardInfo cardInfo) {
                if (com.android.efix.d.c(new Object[]{cardInfo}, this, f25277a, false, 18284).f1422a) {
                    return;
                }
                WalletRechargeFragment.this.be(cardInfo);
                WalletRechargeFragment.this.bw();
            }

            @Override // com.xunmeng.pinduoduo.wallet.common.paytypelist.PayTypeCallback
            public void onSelectNewCard() {
                if (com.android.efix.d.c(new Object[0], this, f25277a, false, 18287).f1422a) {
                    return;
                }
                WalletRechargeFragment.this.bz();
            }
        });
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && !this.aC.isAdded() && fragmentManager.findFragmentByTag("SelectCard") == null) {
            showDialogFragment(this.aC, "SelectCard");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bt(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f25269a, false, 18317).f1422a || !bv()) {
            return;
        }
        bp(new a(this, str) { // from class: com.xunmeng.pinduoduo.wallet.h
            private final WalletRechargeFragment b;
            private final String c;

            @Override // com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.a
            public void a(String str2, String str3, JSONObject jSONObject) {
                this.b.f(this.c, str2, str3, jSONObject);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bu() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18318).f1422a || !bv() || !bC()) {
            return;
        }
        bp(new a() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.17
            public static com.android.efix.a b;

            @Override // com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.a
            public void a(final String str, String str2, JSONObject jSONObject) {
                if (com.android.efix.d.c(new Object[]{str, str2, jSONObject}, this, b, false, 18288).f1422a) {
                    return;
                }
                EnterPwdDialogFragment.UiParams uiParams = new EnterPwdDialogFragment.UiParams();
                String optString = jSONObject.optString("real_amount");
                WalletRechargeFragment.this.aE = optString;
                String optString2 = jSONObject.optString("rate_info");
                String optString3 = jSONObject.optString("cmms_amount");
                WalletRechargeFragment.this.aF = optString3;
                if (!TextUtils.isEmpty(optString)) {
                    uiParams.amountDesc = AmountFormatUtils.formatPrice(optString);
                } else {
                    uiParams.amountDesc = AmountFormatUtils.formatPrice(WalletRechargeFragment.this.bh());
                }
                uiParams.isRecharge = WalletRechargeFragment.this.am;
                if (!TextUtils.isEmpty(optString2)) {
                    uiParams.commissionChargeIntro = ImString.getStringForAop(WalletRechargeFragment.this, R.string.app_wallet_withdraw_charge_intro_value, optString2);
                }
                if (!TextUtils.isEmpty(optString3)) {
                    uiParams.commissionChargeAmount = ImString.getStringForAop(WalletRechargeFragment.this, R.string.app_wallet_withdraw_charge_rate, optString3);
                }
                uiParams.cardInfo = WalletRechargeFragment.this.aJ.f25904a.c;
                EnterPwdDialogFragment a2 = EnterPwdDialogFragment.a(uiParams);
                a2.e(new EnterPwdDialogFragment.a() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.17.1

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f25278a;

                    @Override // com.xunmeng.pinduoduo.wallet.widget.EnterPwdDialogFragment.a
                    public void d() {
                        if (com.android.efix.d.c(new Object[0], this, f25278a, false, 18283).f1422a) {
                            return;
                        }
                        WalletRechargeFragment.this.bw();
                    }

                    @Override // com.xunmeng.pinduoduo.wallet.widget.EnterPwdDialogFragment.a
                    public void e(String str3) {
                        if (com.android.efix.d.c(new Object[]{str3}, this, f25278a, false, 18286).f1422a) {
                            return;
                        }
                        WalletRechargeFragment.this.bl(str, str3, null);
                    }
                });
                WalletRechargeFragment.this.showDialogFragment(a2, "EnterPwd");
            }
        });
    }

    private boolean bv() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f25269a, false, 18320);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        Context context = getContext();
        if (context == null) {
            return false;
        }
        CardInfo cardInfo = this.aJ.f25904a.c;
        if (cardInfo != null && cardInfo.bankShort != null) {
            String bh = bh();
            int n = com.xunmeng.pinduoduo.aop_defensor.l.n(bh, 46);
            if ((n > 0 && n < com.xunmeng.pinduoduo.aop_defensor.l.m(bh) - 3) || com.xunmeng.pinduoduo.aop_defensor.l.m(bh) == 0) {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    if (this.am) {
                        ActivityToastUtil.showActivityToast(activity, ImString.get(R.string.app_wallet_recharge_wrong_withraw_amount));
                    } else {
                        ActivityToastUtil.showActivityToast(activity, ImString.get(R.string.app_wallet_recharge_wrong_amount2));
                    }
                }
                bw();
                return false;
            }
            BigDecimal valueOf = BigDecimal.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.d(bh));
            BigDecimal valueOf2 = BigDecimal.valueOf(com.xunmeng.pinduoduo.basekit.commonutil.b.d(cardInfo.chargeLimit));
            if (this.am) {
                if (valueOf.compareTo(BigDecimal.ZERO) <= 0) {
                    com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(ImString.get(R.string.app_wallet_recharge_wrong_amount)).confirm().setOnCloseBtnClickListener(this.aU).onConfirm(this.aU).show();
                    return false;
                } else if (valueOf2.compareTo(BigDecimal.ZERO) <= 0) {
                    com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(ImString.get(R.string.app_wallet_recharge_limit_change_card)).cancel().onCancel(this.aU).confirm(ImString.get(R.string.app_wallet_recharge_change_card)).setOnCloseBtnClickListener(this.aU).onConfirm(this.aV).show();
                    return false;
                } else {
                    return true;
                }
            }
            String str = null;
            if (valueOf.compareTo(BigDecimal.ZERO) <= 0) {
                str = ImString.get(R.string.app_wallet_recharge_wrong_amount);
            } else if (valueOf2.compareTo(BigDecimal.ZERO) <= 0) {
                str = ImString.get(R.string.app_wallet_withdraw_limit_zero);
            } else if (valueOf.compareTo(valueOf2) > 0) {
                str = ImString.get(R.string.app_wallet_withdraw_limit_change_card);
            }
            if (str != null) {
                com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(str).confirm(ImString.get(R.string.app_wallet_withdraw_limit_dialog_button_ok)).setOnCloseBtnClickListener(this.aU).onConfirm(this.aU).show();
                return false;
            }
            return true;
        }
        com.xunmeng.pinduoduo.wallet.common.widget.dialog.e.a(context).content(ImString.get(R.string.app_wallet_recharge_no_card)).cancel().onCancel(this.aU).setOnCloseBtnClickListener(this.aU).confirm(ImString.get(R.string.app_wallet_recharge_no_card_confirm)).onConfirm(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.i

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25711a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25711a.e(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25711a = this;
            }
        }).show();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bw() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18322).f1422a) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - this.aW;
        if (currentTimeMillis > 400) {
            showInputBoard(this.as);
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.util.q.c(this.aX);
        com.xunmeng.pinduoduo.wallet.common.util.q.b("DDPay.WalletRechargeFragment#showKeyboard", this.aX, 400 - currentTimeMillis);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bx(String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f25269a, false, 18325).f1422a || this.ay == null) {
            return;
        }
        boolean a2 = this.ay.a(JSONFormatUtils.fromJson2List(str, RichTextData.class));
        KeyboardAwareLinearLayout keyboardAwareLinearLayout = this.aA;
        if (keyboardAwareLinearLayout != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) keyboardAwareLinearLayout.getLayoutParams();
            if (a2) {
                layoutParams.topMargin = ScreenUtil.dip2px(46.0f) + ScreenUtil.dip2px(36.0f);
                if (this.ax != null) {
                    int dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080149);
                    int dimensionPixelSize2 = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080147);
                    TextView textView = this.ax;
                    textView.setPadding(textView.getPaddingLeft(), dimensionPixelSize, this.ax.getPaddingRight(), dimensionPixelSize2);
                }
                this.ay.setVisibility(0);
            } else {
                layoutParams.topMargin = ScreenUtil.dip2px(46.0f);
                if (this.ax != null) {
                    int dimensionPixelSize3 = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080148);
                    int dimensionPixelSize4 = getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080146);
                    TextView textView2 = this.ax;
                    textView2.setPadding(textView2.getPaddingLeft(), dimensionPixelSize3, this.ax.getPaddingRight(), dimensionPixelSize4);
                }
                this.ay.setVisibility(8);
            }
            this.aA.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void by() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18326).f1422a) {
            return;
        }
        if (!this.aJ.f25904a.b.isEmpty()) {
            bs();
        } else {
            bz();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bz() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18327).f1422a) {
            return;
        }
        bB(1);
    }

    public void b() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18313).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.sms.g gVar = this.aT;
        if (gVar != null && !gVar.isShowing()) {
            this.aT.h();
        }
        ToastUtil.showCustomToast(ImString.get(R.string.wallet_common_pay_sms_auth_failed));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(String str, String str2, String str3, JSONObject jSONObject) {
        bl(str2, null, str);
        this.aE = jSONObject.optString("real_amount");
        this.aF = jSONObject.optString("cmms_amount");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment
    public View initView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, bundle}, this, f25269a, false, 18292);
        if (c.f1422a) {
            return (View) c.b;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c06ec, viewGroup, false);
        ba(inflate);
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean j(JSONObject jSONObject, int i, ErrorInfo errorInfo) {
        if (i == 2000308) {
            bc();
            this.aJ.d(jSONObject);
            if (jSONObject != null) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075BK", "0");
                try {
                    jSONObject.put("first_time", true);
                } catch (JSONException e) {
                    Logger.e("DDPay.WalletRechargeFragment", e);
                }
                this.mEventBus.getChannel("show_sms_auth_dialog", JSONObject.class).setValue(jSONObject);
                return true;
            }
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f25269a, false, 18298).f1422a) {
            return;
        }
        super.onActivityCreated(bundle);
        ai aiVar = new ai(this, new Runnable(this) { // from class: com.xunmeng.pinduoduo.wallet.o

            /* renamed from: a  reason: collision with root package name */
            private final WalletRechargeFragment f25728a;

            @Override // java.lang.Runnable
            public void run() {
                this.f25728a.aj();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25728a = this;
            }
        });
        this.aG = aiVar;
        aiVar.b();
    }

    @Override // android.support.v4.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), intent}, this, f25269a, false, 18319).f1422a) {
            return;
        }
        super.onActivityResult(i, i2, intent);
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075B7\u0005\u0007%s\u0005\u0007%s", "0", Integer.valueOf(i), Integer.valueOf(i2));
        if (i2 == -1 && intent != null) {
            removeDialogFragment(this.aC);
            if (i == 3) {
                String f = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "PAYTOKEN_CB_KEY");
                if (!TextUtils.isEmpty(f)) {
                    this.aH = f;
                    aj();
                }
            }
            if (i == 1) {
                this.aK = com.xunmeng.pinduoduo.aop_defensor.j.f(intent, "BINDID_CB_KEY");
            }
            aj();
        } else if (this.aM) {
            removeDialogFragment("EnterPwd");
            removeDialogFragment("SelectCard");
            aj();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onAttach(Context context) {
        if (com.android.efix.d.c(new Object[]{context}, this, f25269a, false, 18289).f1422a) {
            return;
        }
        super.onAttach(context);
        RechargeViewModel rechargeViewModel = (RechargeViewModel) ViewModelProviders.of(this).get(RechargeViewModel.class);
        this.aJ = rechargeViewModel;
        rechargeViewModel.c(this.mEventBus);
        aZ();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.android.efix.d.c(new Object[]{view}, this, f25269a, false, 18314).f1422a) {
            return;
        }
        if (aa.a()) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075B5", "0");
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0916d0) {
            CardInfo cardInfo = this.aJ.f25904a.c;
            if (cardInfo != null) {
                this.as.setText(cardInfo.chargeLimit);
            }
            EditText editText = this.as;
            editText.setSelection(editText.length());
        } else if (id == R.id.pdd_res_0x7f0917df) {
            hideInputBoard(view);
            bu();
        } else if (view.getId() == R.id.pdd_res_0x7f091d8f) {
            if (this.at.getVisibility() == 0) {
                hideInputBoard(view);
                by();
                return;
            }
            br(view);
        } else if (id == R.id.pdd_res_0x7f0908d7) {
            this.as.getText().clear();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onCreate(Bundle bundle) {
        if (com.android.efix.d.c(new Object[]{bundle}, this, f25269a, false, 18290).f1422a) {
            return;
        }
        super.onCreate(bundle);
        MessageCenter.getInstance().register(this.aY, "onWalletBankCardBindSuccess");
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18324).f1422a) {
            return;
        }
        super.onDestroy();
        MessageCenter.getInstance().unregister(this.aY);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onPause() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18323).f1422a) {
            return;
        }
        super.onPause();
        com.xunmeng.pinduoduo.wallet.common.util.q.c(this.aX);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public void onReceive(Message0 message0) {
        if (com.android.efix.d.c(new Object[]{message0}, this, f25269a, false, 18297).f1422a) {
            return;
        }
        super.onReceive(message0);
        ai aiVar = this.aG;
        if (aiVar != null) {
            aiVar.a(message0);
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.xunmeng.pinduoduo.app_base_ui.widget.OnRetryListener
    public void onRetry() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18296).f1422a) {
            return;
        }
        aj();
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.PDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment, android.support.v4.app.Fragment
    public void onStart() {
        if (com.android.efix.d.c(new Object[0], this, f25269a, false, 18321).f1422a) {
            return;
        }
        super.onStart();
        this.aW = System.currentTimeMillis();
    }

    private int bE() {
        if (this.am) {
            return 1005;
        }
        return 1006;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(ErrorInfo errorInfo) {
        if (errorInfo != null) {
            bj(errorInfo);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void m(Boolean bool) {
        if (Boolean.TRUE.equals(bool)) {
            showLoading(com.pushsdk.a.d, LoadingType.MESSAGE);
        } else {
            hideLoading();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(JSONObject jSONObject, ErrorInfo errorInfo) {
        String str;
        int i;
        bc();
        String str2 = com.pushsdk.a.d;
        if (jSONObject != null) {
            str = jSONObject.optString("channel_type");
        } else {
            str = com.pushsdk.a.d;
        }
        if (this.aD == null) {
            Context context = getContext();
            if (this.am) {
                i = 1;
            } else {
                i = 2;
            }
            this.aD = new com.xunmeng.pinduoduo.wallet.common.sms.k(context, i, new k.a() { // from class: com.xunmeng.pinduoduo.wallet.WalletRechargeFragment.9

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f25286a;

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void c(String str3) {
                    if (com.android.efix.d.c(new Object[]{str3}, this, f25286a, false, 18263).f1422a) {
                        return;
                    }
                    WalletRechargeFragment walletRechargeFragment = WalletRechargeFragment.this;
                    walletRechargeFragment.bl(walletRechargeFragment.aJ.f25904a.g(), null, str3);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void d(int i2, HttpError httpError, Action action) {
                    if (com.android.efix.d.c(new Object[]{new Integer(i2), httpError, action}, this, f25286a, false, 18264).f1422a) {
                        return;
                    }
                    WalletRechargeFragment.this.bj(ErrorInfo.create(httpError, null, action, 0));
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void f() {
                    if (com.android.efix.d.c(new Object[0], this, f25286a, false, 18266).f1422a) {
                        return;
                    }
                    WalletRechargeFragment.this.bb();
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void g() {
                    if (com.android.efix.d.c(new Object[0], this, f25286a, false, 18267).f1422a) {
                        return;
                    }
                    WalletRechargeFragment.this.bc();
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void h() {
                    if (com.android.efix.d.c(new Object[0], this, f25286a, false, 18269).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.wallet.common.sms.q.a(this);
                }

                @Override // com.xunmeng.pinduoduo.wallet.common.sms.k.a
                public void e() {
                }
            });
        }
        CardInfo cardInfo = this.aJ.f25904a.c;
        if (cardInfo != null) {
            if (errorInfo.result != null) {
                str2 = errorInfo.result.optString("phone_no");
            }
            cardInfo.tel = str2;
            this.aD.f(cardInfo, str, this.aJ.f25904a.g());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(JSONObject jSONObject, ErrorInfo errorInfo) {
        String str;
        bc();
        if (jSONObject != null) {
            str = jSONObject.optString("pay_token");
        } else {
            str = com.pushsdk.a.d;
        }
        bi(str);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(JSONObject jSONObject, ErrorInfo errorInfo) {
        bc();
        this.aJ.d(jSONObject);
        this.mEventBus.getChannel("show_sms_auth_failure").setValue(new Object());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean k(JSONObject jSONObject, int i, ErrorInfo errorInfo) {
        String str;
        if (i == 2000038) {
            String str2 = null;
            if (jSONObject != null) {
                if (this.am) {
                    str = "charge_id";
                } else {
                    str = "withdraw_id";
                }
                str2 = jSONObject.optString(str);
            }
            if (TextUtils.isEmpty(str2) || TextUtils.equals("null", str2)) {
                str2 = this.aJ.f25904a.g();
            }
            if (!TextUtils.isEmpty(str2)) {
                bm(str2);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        bs();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        bw();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(View view) {
        bA();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void n(Object obj) {
        b();
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.base.WalletBaseFragment, com.xunmeng.pinduoduo.base.fragment.SlidePDDFragment, com.xunmeng.pinduoduo.base.fragment.BaseFragment
    public boolean supportSlideBack() {
        return true;
    }
}
