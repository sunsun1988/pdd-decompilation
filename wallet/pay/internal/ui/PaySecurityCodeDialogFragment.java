package com.xunmeng.pinduoduo.wallet.pay.internal.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.PasswordTransformationMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.common.keyboard.r;
import com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment;
import com.xunmeng.pinduoduo.wallet.pay.internal.data.ForeignCvvPopupDto;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PaySecurityCodeDialogFragment extends BaseDialogFragment implements View.OnClickListener {
    private int A;
    private a B;
    private com.xunmeng.pinduoduo.wallet.common.keyboard.a C;
    private ForeignCvvPopupDto E;
    private View w;
    private TextView x;
    private EditText y;
    private IconSVGView z;
    private boolean D = false;

    /* renamed from: a  reason: collision with root package name */
    public final TextWatcher f25875a = new TextWatcher() { // from class: com.xunmeng.pinduoduo.wallet.pay.internal.ui.PaySecurityCodeDialogFragment.1
        private String b;
        private String c;

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            int i;
            if (TextUtils.equals(this.b, this.c)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075Nf", "0");
                return;
            }
            if (PaySecurityCodeDialogFragment.this.z != null) {
                IconSVGView iconSVGView = PaySecurityCodeDialogFragment.this.z;
                if (TextUtils.isEmpty(editable.toString())) {
                    i = 8;
                } else {
                    i = 0;
                }
                iconSVGView.setVisibility(i);
            }
            if (!PaySecurityCodeDialogFragment.this.D) {
                PaySecurityCodeDialogFragment.this.D = true;
                PaySecurityCodeDialogFragment.this.I(true, 8451656);
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.b = charSequence.toString();
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            this.c = charSequence.toString();
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class UiParams implements Serializable {
        public String bankIconUrl;
        public String bankShort;
        public String cardEnc;
        public String cardType;
        public ForeignCvvPopupDto foreignCvvPopupDto;
        public int securityCodePay;
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void e();

        void f();

        void g(int i, String str);
    }

    private void F() {
        if (this.y == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00075Ng", "0");
            return;
        }
        ForeignCvvPopupDto foreignCvvPopupDto = this.E;
        if (foreignCvvPopupDto != null && !TextUtils.isEmpty(foreignCvvPopupDto.inputPrompt)) {
            this.y.setHint(this.E.inputPrompt);
        }
        this.y.setFilters(new InputFilter[]{new InputFilter.LengthFilter(3)});
        this.y.setTransformationMethod(PasswordTransformationMethod.getInstance());
        com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = new com.xunmeng.pinduoduo.wallet.common.keyboard.a(new r());
        this.C = aVar;
        aVar.h(this.y, 1);
        this.C.l(this.y);
        this.y.addTextChangedListener(this.f25875a);
    }

    private void G(UiParams uiParams) {
        if (this.x == null) {
            return;
        }
        ForeignCvvPopupDto foreignCvvPopupDto = this.E;
        if (foreignCvvPopupDto != null && foreignCvvPopupDto.popupBody != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.x, com.xunmeng.pinduoduo.wallet.common.util.i.a(this.E.popupBody, false, this.x, null));
            return;
        }
        com.xunmeng.pinduoduo.wallet.common.b.c.f(this.g, this.x, uiParams.bankIconUrl, ImString.getString(R.string.wallet_common_join_str, "#shield", ImString.getString(R.string.wallet_pay_foreign_card_dialog_content, "#bank-icon#", com.xunmeng.pinduoduo.wallet.common.a.a.d(uiParams.bankShort, uiParams.cardType, uiParams.cardEnc))), null, false, 0.0f, ScreenUtil.dip2px(14.0f), ScreenUtil.dip2px(15.0f));
    }

    private void H() {
        String string;
        if (this.y == null) {
            return;
        }
        I(true, 8452377);
        String l = com.xunmeng.pinduoduo.aop_defensor.l.l(this.y.getText().toString());
        if (!TextUtils.isEmpty(l) && com.xunmeng.pinduoduo.aop_defensor.l.m(l) >= 3) {
            a aVar = this.B;
            if (aVar != null) {
                aVar.g(this.A, l);
                return;
            }
            return;
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            ForeignCvvPopupDto foreignCvvPopupDto = this.E;
            if (foreignCvvPopupDto != null && !TextUtils.isEmpty(foreignCvvPopupDto.cvvWrongToast)) {
                string = this.E.cvvWrongToast;
            } else {
                string = ImString.getString((int) R.string.wallet_common_bind_card_error_security_code);
            }
            ActivityToastUtil.showActivityToastWithWindow(this.g, dialog.getWindow(), string);
        }
    }

    public static PaySecurityCodeDialogFragment e(UiParams uiParams) {
        PaySecurityCodeDialogFragment paySecurityCodeDialogFragment = new PaySecurityCodeDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putSerializable("extra_ui_param", uiParams);
        paySecurityCodeDialogFragment.setArguments(bundle);
        return paySecurityCodeDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(boolean z, int i) {
        FragmentActivity activity = getActivity();
        if (z) {
            ITracker.event().with(activity).click().pageElSn(i).track();
        } else {
            ITracker.event().with(activity).impr().pageElSn(i).track();
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public View b(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.pdd_res_0x7f0c094b, viewGroup, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    public void d() {
        super.d();
        I(true, 8451657);
        a aVar = this.B;
        if (aVar != null) {
            aVar.e();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f0904e8) {
            d();
        } else if (id == R.id.pdd_res_0x7f0914e9) {
            a aVar = this.B;
            if (aVar != null) {
                aVar.f();
            }
        } else if (id == R.id.pdd_res_0x7f0914e4) {
            EditText editText = this.y;
            if (editText != null) {
                editText.setText(com.pushsdk.a.d);
            }
        } else if (id == R.id.pdd_res_0x7f0914e5) {
            H();
        }
    }

    @Override // android.support.v4.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        com.xunmeng.pinduoduo.wallet.common.keyboard.m.c("DDPay.PaySecurityCodeDialogFragment");
    }

    @Override // android.support.v4.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        com.xunmeng.pinduoduo.wallet.common.keyboard.a aVar = this.C;
        if (aVar != null) {
            aVar.m();
        }
        EditText editText = this.y;
        if (editText != null) {
            editText.removeTextChangedListener(this.f25875a);
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment, android.support.v4.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        TextView textView;
        TextView textView2;
        this.w = view.findViewById(R.id.pdd_res_0x7f0905bc);
        super.onViewCreated(view, bundle);
        this.x = (TextView) view.findViewById(R.id.pdd_res_0x7f0914e6);
        this.y = (EditText) view.findViewById(R.id.pdd_res_0x7f0914e7);
        this.z = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f0914e4);
        com.xunmeng.pinduoduo.wallet.common.keyboard.m.b("DDPay.PaySecurityCodeDialogFragment", new WeakReference(view.findViewById(R.id.pdd_res_0x7f090c91)));
        IconSVGView iconSVGView = this.z;
        if (iconSVGView != null) {
            iconSVGView.setSVG("\ue915", ScreenUtil.dip2px(16.0f), "#E0E0E0", "#9C9C9C");
            this.z.setOnClickListener(this);
            this.z.setContentDescription(ImString.getString((int) R.string.wallet_common_access_delete));
        }
        TextView textView3 = (TextView) view.findViewById(R.id.pdd_res_0x7f0914e5);
        if (textView3 != null) {
            textView3.setOnClickListener(this);
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0914e9);
        if (findViewById != null) {
            findViewById.setOnClickListener(this);
        }
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f0904e8);
        if (findViewById2 != null) {
            findViewById2.setOnClickListener(this);
        }
        Bundle arguments = getArguments();
        UiParams uiParams = null;
        if (arguments != null) {
            Serializable serializable = arguments.getSerializable("extra_ui_param");
            if (serializable instanceof UiParams) {
                uiParams = (UiParams) serializable;
            }
        }
        if (uiParams != null) {
            this.A = uiParams.securityCodePay;
            ForeignCvvPopupDto foreignCvvPopupDto = uiParams.foreignCvvPopupDto;
            this.E = foreignCvvPopupDto;
            if (foreignCvvPopupDto != null) {
                if (!TextUtils.isEmpty(foreignCvvPopupDto.confirmButton) && textView3 != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView3, this.E.confirmButton);
                }
                if (!TextUtils.isEmpty(this.E.inputName) && (textView2 = (TextView) view.findViewById(R.id.pdd_res_0x7f0914e8)) != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, this.E.inputName);
                }
                if (!TextUtils.isEmpty(this.E.title) && (textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0914ea)) != null) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.E.title);
                }
            }
            G(uiParams);
        }
        F();
        I(false, 8451655);
    }

    public void f(a aVar) {
        this.B = aVar;
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.dialog.BaseDialogFragment
    protected View c() {
        return this.w;
    }
}
