package com.xunmeng.pinduoduo.wallet.popup;

import android.support.v4.app.Fragment;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.interfaces.n;
import com.xunmeng.pinduoduo.popup.entity.PopupEntity;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.wallet.c.c;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class WalletHomePopup extends com.xunmeng.pinduoduo.popup.template.app.a {
    private void requestPopupStatus() {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075No", "0");
        HttpCall.get().method("POST").tag(getRequestTag()).url(c.b).params("{\"scene\":\"CREATE_PAY_ACCOUNT\"}").header(com.xunmeng.pinduoduo.aj.c.b()).build().execute();
    }

    public void requestBind(a aVar) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075NV", "0");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, "CREATE_PAY_ACCOUNT").put("credit", aVar.b).put("is_force_bind", aVar.c);
        } catch (JSONException e) {
            Logger.e("DDPay.WalletHomePopup", e);
        }
        HttpCall.get().method("POST").tag(getRequestTag()).url(c.f25304a).params(jSONObject.toString()).header(com.xunmeng.pinduoduo.aj.c.b()).callback(new CMTCallback<JSONObject>() { // from class: com.xunmeng.pinduoduo.wallet.popup.WalletHomePopup.3
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i, JSONObject jSONObject2) {
                Fragment fragment = WalletHomePopup.this.getFragment();
                if (fragment != null && fragment.isAdded() && jSONObject2 != null) {
                    boolean optBoolean = jSONObject2.optBoolean("bind_result");
                    Logger.logI("DDPay.WalletHomePopup", "requestBind bind_result" + optBoolean, "0");
                    if (optBoolean) {
                        ToastUtil.showActivityToast(fragment.getActivity(), ImString.get(R.string.app_wallet_wallet_toast_bind_success));
                        WalletHomePopup.this.dismiss(true);
                        return;
                    }
                    WalletHomePopup.this.dismissAndForward(jSONObject2.optString("link_url"));
                    return;
                }
                Logger.logE(com.pushsdk.a.d, "\u0005\u00075NT", "0");
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                Logger.logI("DDPay.WalletHomePopup", "requestBind onResponseError" + httpError, "0");
                WalletHomePopup.this.dismiss(true);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                Logger.logI(com.pushsdk.a.d, "\u0005\u00075O0", "0");
                WalletHomePopup.this.dismiss(true);
            }
        }).build().execute();
    }

    private Object getRequestTag() {
        Fragment fragment = getFragment();
        if (fragment instanceof BaseFragment) {
            return ((BaseFragment) fragment).requestTag();
        }
        return "DDPay.WalletHomePopup";
    }

    @Override // com.xunmeng.pinduoduo.popup.template.app.a
    protected View onCreateView(ViewGroup viewGroup) {
        int i;
        int dip2px;
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c06ee, viewGroup, false);
        final a aVar = (a) this.dataEntity;
        TextView textView = (TextView) inflate.findViewById(R.id.tv_title);
        if (!TextUtils.isEmpty(aVar.e)) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        l.O(textView, aVar.e);
        TextView textView2 = (TextView) inflate.findViewById(R.id.tv_content);
        if (aVar.d != null && l.u(aVar.d) == 1) {
            l.T(inflate.findViewById(R.id.pdd_res_0x7f091d73), 8);
            l.T(inflate.findViewById(R.id.tv_content), 0);
            l.O(textView2, (CharSequence) l.y(aVar.d, 0));
        } else if (aVar.d != null) {
            ViewGroup viewGroup2 = (ViewGroup) inflate.findViewById(R.id.pdd_res_0x7f091d73);
            viewGroup2.setVisibility(0);
            l.T(inflate.findViewById(R.id.tv_content), 8);
            for (int i2 = 0; i2 < l.u(aVar.d); i2++) {
                String str = (String) l.y(aVar.d, i2);
                if (!TextUtils.isEmpty(str)) {
                    LinearLayout linearLayout = new LinearLayout(viewGroup.getContext());
                    linearLayout.setOrientation(0);
                    ImageView imageView = new ImageView(viewGroup.getContext());
                    imageView.setImageDrawable(viewGroup.getResources().getDrawable(R.drawable.pdd_res_0x7f07048c));
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f));
                    marginLayoutParams.rightMargin = ScreenUtil.dip2px(12.0f);
                    marginLayoutParams.topMargin = ScreenUtil.dip2px(8.0f);
                    linearLayout.addView(imageView, marginLayoutParams);
                    TextView textView3 = new TextView(viewGroup.getContext());
                    textView3.setTextColor(-10987173);
                    textView3.setTextSize(1, 14.0f);
                    l.O(textView3, str);
                    if (i2 == l.u(aVar.d) - 1) {
                        dip2px = 0;
                    } else {
                        dip2px = ScreenUtil.dip2px(9.0f);
                    }
                    textView3.setPadding(0, 0, 0, dip2px);
                    l.O(textView3, str);
                    textView3.setCompoundDrawablePadding(ScreenUtil.dip2px(12.0f));
                    textView3.setLineSpacing(ScreenUtil.dip2px(3.0f), 1.0f);
                    linearLayout.addView(textView3);
                    viewGroup2.addView(linearLayout);
                }
            }
        }
        inflate.findViewById(R.id.pdd_res_0x7f090032).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.wallet.popup.WalletHomePopup.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                WalletHomePopup.this.dismiss();
            }
        });
        TextView textView4 = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091754);
        l.O(textView4, aVar.f);
        textView4.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.wallet.popup.WalletHomePopup.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                Logger.logI("DDPay.WalletHomePopup", "[checkStatus]: " + aVar.f25901a, "0");
                if (aa.a()) {
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00075NU", "0");
                } else if (aVar.f25901a == 1) {
                    WalletHomePopup.this.requestBind(aVar);
                } else if (aVar.f25901a == 2) {
                    WalletHomePopup.this.dismissAndForward(aVar.g);
                }
            }
        });
        return inflate;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public void onImpr() {
        super.onImpr();
        requestPopupStatus();
    }

    public WalletHomePopup(PopupEntity popupEntity) {
        super(popupEntity);
    }

    @Override // com.xunmeng.pinduoduo.popup.template.base.a
    public Class<? extends n> getSupportDataEntityClazz() {
        return a.class;
    }
}
