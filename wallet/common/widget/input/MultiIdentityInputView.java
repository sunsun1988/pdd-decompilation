package com.xunmeng.pinduoduo.wallet.common.widget.input;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.v4.app.Fragment;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MultiIdentityInputView extends IdentityInputView implements com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<IdTypeItem> {
    private IdTypeItem s;
    private boolean t;
    private com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<IdTypeItem> u;
    private View v;
    private boolean w;

    public void m(InputView... inputViewArr) {
        this.w = true;
        if (inputViewArr != null && inputViewArr.length > 0) {
            y(this);
            for (InputView inputView : inputViewArr) {
                y(inputView);
            }
        }
    }

    private void y(InputView inputView) {
        if (inputView != null) {
            View findViewById = inputView.findViewById(R.id.pdd_res_0x7f090fb6);
            ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(-2, -2);
            }
            layoutParams.width = ScreenUtil.dip2px(89.0f);
            findViewById.setLayoutParams(layoutParams);
        }
    }

    private void z(Activity activity, IdTypeItem idTypeItem) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075JE", "0");
        if (activity == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075JT", "0");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        if (idTypeItem != null) {
            try {
                jSONObject.put("id_type", idTypeItem.idType);
            } catch (JSONException e) {
                Logger.w("DDPay.MultiIdentityInputView", e);
            }
        }
        com.xunmeng.pinduoduo.popup.j.w().c("wallet_lego_certificate_type_select").b(com.xunmeng.pinduoduo.wallet.common.util.a.a("certificate_type_select")).l().e(jSONObject).r(new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.j
            private final MultiIdentityInputView b;

            @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
            public void a(JSONObject jSONObject2) {
                this.b.q(jSONObject2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).A(activity);
    }

    public int getIdType() {
        IdTypeItem idTypeItem = this.s;
        if (idTypeItem != null && idTypeItem.idType != 0) {
            return this.s.idType;
        }
        return 1;
    }

    public void l(boolean z) {
        if (z) {
            IconSVGView iconSVGView = (IconSVGView) this.ao;
            if (iconSVGView != null) {
                iconSVGView.edit().b("e6e3").f(ScreenUtil.dip2px(7.0f)).d(-10987173).g();
                iconSVGView.setVisibility(0);
                iconSVGView.setClickable(false);
            }
        } else if (this.ao != null) {
            l.T(this.ao, 8);
        }
    }

    public void n(IdTypeItem idTypeItem, final Fragment fragment) {
        if (!this.w) {
            Logger.logW(com.pushsdk.a.d, "\u0005\u00075J5", "0");
        }
        View view = this.v;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener(this, fragment) { // from class: com.xunmeng.pinduoduo.wallet.common.widget.input.i

                /* renamed from: a  reason: collision with root package name */
                private final MultiIdentityInputView f25697a;
                private final Fragment b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f25697a.r(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f25697a = this;
                    this.b = fragment;
                }
            });
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Jm", "0");
        }
        p(idTypeItem);
    }

    public void p(IdTypeItem idTypeItem) {
        String str;
        int i;
        this.s = idTypeItem;
        com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<IdTypeItem> cVar = this.u;
        if (cVar != null) {
            cVar.a(idTypeItem);
        }
        this.an.removeTextChangedListener(this.U);
        boolean z = true;
        if (x()) {
            this.an.addTextChangedListener(this.U);
            this.t = true;
            setTextHint(ImString.getString((int) R.string.wallet_common_identity_hint));
        } else {
            this.t = false;
            setTextHint(" 请输入" + idTypeItem.idTypeShowMsg);
        }
        if (this.am != null) {
            String str2 = idTypeItem.idTypeShowMsg;
            if (str2 != null && l.m(str2) > 7) {
                if (l.m(str2) != 8) {
                    z = false;
                }
                if (z) {
                    str = "\n";
                } else {
                    str = "\n...";
                }
                if (z) {
                    i = 4;
                } else {
                    i = 3;
                }
                str2 = com.xunmeng.pinduoduo.aop_defensor.i.b(str2, 0, 4) + str + com.xunmeng.pinduoduo.aop_defensor.i.a(str2, l.m(str2) - i);
            }
            l.O(this.am, str2);
        } else {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ka", "0");
        }
        setText(com.pushsdk.a.d);
        ac();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void q(JSONObject jSONObject) {
        if (jSONObject == null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Kr", "0");
        } else if (jSONObject.optInt("close_type", 0) == 0) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00075Ks", "0");
        } else {
            IdTypeItem idTypeItem = (IdTypeItem) JSONFormatUtils.fromJson(jSONObject, IdTypeItem.class);
            if (idTypeItem != null) {
                a(idTypeItem);
            } else {
                Logger.logW(com.pushsdk.a.d, "\u0005\u00075KL\u0005\u0007%s", "0", jSONObject);
            }
        }
    }

    public MultiIdentityInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean z = true;
        this.t = true;
        this.u = null;
        this.w = false;
        if (attributeSet != null) {
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, com.xunmeng.pinduoduo.a.bK);
            z = obtainStyledAttributes.getBoolean(0, true);
            obtainStyledAttributes.recycle();
        }
        l(z);
        if (this.am != null) {
            this.am.setMaxLines(2);
        }
        this.v = findViewById(R.id.pdd_res_0x7f090fb6);
    }

    private boolean x() {
        if (1 == getIdType()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdentityInputView, com.xunmeng.pinduoduo.wallet.common.widget.input.IdInputView
    public boolean C() {
        if (super.C() && this.t) {
            return true;
        }
        return false;
    }

    public String getIllegalMsg() {
        if (x()) {
            return ImString.getString((int) R.string.wallet_common_bind_card_error_identity);
        }
        if (getIdType() == 11) {
            return ImString.getString((int) R.string.wallet_common_bind_card_error_foreign_identity);
        }
        return ImString.getString((int) R.string.wallet_common_bind_card_error_other_identity);
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.widget.input.IdentityInputView
    public boolean h() {
        if (x()) {
            return super.h();
        }
        int m = l.m(l.l(getInputText()));
        if (getIdType() == 11) {
            if (m == 15 || m == 18) {
                return true;
            }
            return false;
        } else if (m > 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override // com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c
    /* renamed from: o */
    public void a(IdTypeItem idTypeItem) {
        if (getIdType() != idTypeItem.idType) {
            p(idTypeItem);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void r(Fragment fragment, View view) {
        if (aa.a()) {
            return;
        }
        z(fragment.getActivity(), this.s);
    }

    public void setTypeChangeListener(com.xunmeng.pinduoduo.wallet.common.accountbiz.b.c<IdTypeItem> cVar) {
        this.u = cVar;
    }
}
