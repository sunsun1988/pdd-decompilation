package com.xunmeng.pinduoduo.wallet.common.sms;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.wallet.common.card.CardInfo;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class d extends com.xunmeng.pinduoduo.aop_defensor.o {
    private String d;
    private CharSequence e;
    private final int f;
    private TelInputView g;
    private String h;
    private TextView i;
    private TextView j;
    private final Context k;
    private final a l;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public interface a {
        void a();

        void b(String str);
    }

    private void n() {
        String str;
        if (this.i != null && this.j != null) {
            int i = this.f;
            if (i == 3) {
                Context context = getContext();
                TextView textView = this.i;
                String str2 = this.h;
                com.xunmeng.pinduoduo.wallet.common.b.c.d(context, textView, str2, ImString.format(R.string.wallet_common_tel_dialog_content_sms, "#bank-icon#" + ((Object) this.e)), com.pushsdk.a.d);
                return;
            }
            if (i != 1) {
                if (i != 2) {
                    str = "支付";
                } else {
                    str = "提现";
                }
            } else {
                str = "充值";
            }
            Context context2 = getContext();
            TextView textView2 = this.i;
            String str3 = this.h;
            com.xunmeng.pinduoduo.wallet.common.b.c.d(context2, textView2, str3, ImString.format(R.string.wallet_common_tel_dialog_content, this.d, "#bank-icon#" + ((Object) this.e), str), com.pushsdk.a.d);
            int i2 = this.f;
            if (i2 == 1 || i2 == 2) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.j, ImString.format(R.string.wallet_common_tel_dialog_title_recharge_withdraw, str));
            }
        }
    }

    private void p() {
        TelInputView telInputView = this.g;
        if (telInputView == null) {
            return;
        }
        if (telInputView.a()) {
            dismiss();
            this.l.b(this.g.getInputText());
            return;
        }
        Context context = this.k;
        if (context instanceof Activity) {
            ActivityToastUtil.showActivityToastWithWindow(context, getWindow(), (int) R.string.wallet_common_bind_card_error_phone);
        } else {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075HR", "0");
        }
    }

    public void a(CardInfo cardInfo) {
        this.d = cardInfo.tel;
        this.h = cardInfo.getIconUrl();
        this.e = com.xunmeng.pinduoduo.wallet.common.a.a.f(cardInfo.bankShort, com.xunmeng.pinduoduo.wallet.common.a.a.c(cardInfo), cardInfo.cardEnc);
        TelInputView telInputView = this.g;
        if (telInputView != null) {
            telInputView.au();
        }
    }

    public d(Context context, int i, a aVar) {
        super(context, R.style.pdd_res_0x7f110295);
        com.xunmeng.pinduoduo.router.h.a.c("android.app.Dialog");
        this.k = context;
        this.l = aVar;
        this.f = i;
    }

    private void m(Dialog dialog) {
        dialog.findViewById(R.id.pdd_res_0x7f0904e8).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.sms.e

            /* renamed from: a  reason: collision with root package name */
            private final d f25647a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25647a.c(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25647a = this;
            }
        });
        dialog.findViewById(R.id.pdd_res_0x7f090384).setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.wallet.common.sms.f

            /* renamed from: a  reason: collision with root package name */
            private final d f25648a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f25648a.b(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f25648a = this;
            }
        });
        this.i = (TextView) dialog.findViewById(R.id.pdd_res_0x7f091bd7);
        this.g = (TelInputView) dialog.findViewById(R.id.pdd_res_0x7f091d47);
        this.j = (TextView) dialog.findViewById(R.id.pdd_res_0x7f091bd8);
    }

    private void o() {
        dismiss();
        this.l.a();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.pdd_res_0x7f0c0918);
        m(this);
        setCanceledOnTouchOutside(false);
    }

    @Override // com.xunmeng.pinduoduo.aop_defensor.o, android.app.Dialog
    public void show() {
        super.show();
        TelInputView telInputView = this.g;
        if (telInputView != null) {
            telInputView.au();
            this.g.requestFocus();
        }
        n();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void b(View view) {
        p();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(View view) {
        o();
    }
}
