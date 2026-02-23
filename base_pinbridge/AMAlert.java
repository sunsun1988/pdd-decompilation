package com.xunmeng.pinduoduo.base_pinbridge;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.support.v4.app.Fragment;
import android.view.View;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.util.ToastUtil;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.ui.widget.PICCDialog;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AMAlert extends com.aimi.android.hybrid.f.c {
    public boolean isClickBtn = false;

    private boolean check(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return true;
        }
        return false;
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void showAlert(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) throws JSONException {
        String str;
        Boolean bool = null;
        if (com.xunmeng.pinduoduo.util.a.d(getActivity())) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00072Ig", "0");
            iCommonCallBack.invoke(60000, null);
            return;
        }
        this.isClickBtn = false;
        String optString = bridgeRequest.optString("title");
        String optString2 = bridgeRequest.optString(PayChannel.IconContentVO.TYPE_TEXT);
        String optString3 = bridgeRequest.optString("ok_label");
        if (bridgeRequest.has("cancel_label")) {
            str = bridgeRequest.optString("cancel_label");
        } else {
            str = com.pushsdk.a.d;
        }
        if (bridgeRequest.has("canceled_on_touch_outside")) {
            bool = Boolean.valueOf(bridgeRequest.optBoolean("canceled_on_touch_outside"));
            PLog.logI("Hybrid.JSAlert", "canceledOnTouchOutside: " + bool, "0");
        }
        Boolean bool2 = bool;
        boolean optBoolean = bridgeRequest.optBoolean("show_close_button");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00072IG\u0005\u0007%s", "0", Boolean.valueOf(optBoolean));
        if (AbTest.instance().isFlowControl("ab_am_alert_show_close_btn_65600", true)) {
            optBoolean = true;
        }
        final JSONObject jSONObject = new JSONObject();
        if (optBoolean) {
            AlertDialogHelper.showStandardDialog(bridgeRequest.getJsCore().getContext(), true, optString, optString2, optString3, str, 0, false, true, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMAlert.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        AMAlert.this.isClickBtn = true;
                        jSONObject.put("index", 0);
                        jSONObject.put("click_type", 0);
                        iCommonCallBack.invoke(0, jSONObject);
                    } catch (JSONException e) {
                        Logger.i("Hybrid.JSAlert", e);
                    }
                }
            }, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMAlert.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        AMAlert.this.isClickBtn = true;
                        jSONObject.put("index", 1);
                        jSONObject.put("click_type", 1);
                        iCommonCallBack.invoke(0, jSONObject);
                    } catch (JSONException e) {
                        Logger.i("Hybrid.JSAlert", e);
                    }
                }
            }, new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMAlert.3
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (!AMAlert.this.isClickBtn) {
                        try {
                            jSONObject.put("index", 1);
                            jSONObject.put("click_type", 2);
                            iCommonCallBack.invoke(0, jSONObject);
                        } catch (JSONException e) {
                            Logger.i("Hybrid.JSAlert", e);
                        }
                    }
                }
            }, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMAlert.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        AMAlert.this.isClickBtn = true;
                        jSONObject.put("index", 1);
                        jSONObject.put("click_type", 2);
                        iCommonCallBack.invoke(0, jSONObject);
                    } catch (JSONException e) {
                        Logger.i("Hybrid.JSAlert", e);
                    }
                }
            });
        } else {
            AlertDialogHelper.showStandardDialog(bridgeRequest.getJsCore().getContext(), optString, optString2, optString3, str, 0, bool2, bool2, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMAlert.5
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        AMAlert.this.isClickBtn = true;
                        jSONObject.put("index", 0);
                        jSONObject.put("click_type", 0);
                        iCommonCallBack.invoke(0, jSONObject);
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }, new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMAlert.6
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    try {
                        AMAlert.this.isClickBtn = true;
                        jSONObject.put("index", 1);
                        jSONObject.put("click_type", 1);
                        iCommonCallBack.invoke(0, jSONObject);
                    } catch (JSONException e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }, new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.base_pinbridge.AMAlert.7
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (!AMAlert.this.isClickBtn) {
                        try {
                            jSONObject.put("index", 1);
                            jSONObject.put("click_type", 2);
                            iCommonCallBack.invoke(0, jSONObject);
                        } catch (JSONException e) {
                            ThrowableExtension.printStackTrace(e);
                        }
                    }
                }
            });
        }
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void toast(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) throws JSONException {
        String optString = bridgeRequest.optString("message");
        int optInt = bridgeRequest.optInt("type", 0);
        if (optInt == 0) {
            ToastUtil.showCustomToast(optString);
            iCommonCallBack.invoke(0, null);
        } else if (optInt == 1) {
            Context context = bridgeRequest.getContext();
            if (context instanceof Activity) {
                ToastUtil.showActivityToast((Activity) context, optString);
                iCommonCallBack.invoke(0, null);
                return;
            }
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072HE\u0005\u0007%s", "0", context);
            iCommonCallBack.invoke(60000, null);
        } else {
            PLog.logW(com.pushsdk.a.d, "\u0005\u00072I1", "0");
            iCommonCallBack.invoke(60003, null);
        }
    }

    @JsInterface(interruptWhenDestroyed = true, threadMode = JsThreadMode.UI)
    public void showPICCDialog(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        Activity activity = getActivity();
        if (activity == null) {
            iCommonCallBack.invoke(60000, null);
            return;
        }
        PICCDialog pICCDialog = new PICCDialog(activity, R.style.pdd_res_0x7f11028a);
        com.xunmeng.pinduoduo.router.h.a.c("com.xunmeng.pinduoduo.ui.widget.PICCDialog");
        if (!activity.isFinishing()) {
            pICCDialog.show();
            iCommonCallBack.invoke(0, null);
            return;
        }
        iCommonCallBack.invoke(60000, null);
    }
}
