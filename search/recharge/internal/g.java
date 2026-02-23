package com.xunmeng.pinduoduo.search.recharge.internal;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.monitor.Consts;
import com.xunmeng.pinduoduo.app_base_ui.helper.AlertDialogHelper;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.upload.task.GalerieService;
import com.xunmeng.pinduoduo.popup.PopupData;
import com.xunmeng.pinduoduo.popup.local.HighLayerData;
import com.xunmeng.pinduoduo.search.fragment.NewSearchFragment;
import com.xunmeng.pinduoduo.search.recharge.internal.RechargeInfoResponse;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import java.lang.ref.WeakReference;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends RecyclerView.ViewHolder implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public boolean f20391a;
    private WeakReference<Fragment> f;
    private TextView g;
    private RechargeInfoResponse.RechargeInfo h;
    private boolean i;
    private String j;
    private String k;

    private void m(Activity activity, String str, ICommonCallBack iCommonCallBack) {
        HighLayerData highLayerData = new HighLayerData();
        highLayerData.setUrl(l());
        highLayerData.setName("search_phone_bill");
        highLayerData.setRenderId(8);
        highLayerData.setDisplayType(0);
        highLayerData.setData(str);
        highLayerData.setBlockLoading(1);
        highLayerData.setCompleteCallback(iCommonCallBack);
        com.xunmeng.pinduoduo.popup.j.C(activity, highLayerData);
    }

    private String n(RechargeInfoResponse.RechargeInfo rechargeInfo) {
        JSONObject jSONObject = new JSONObject();
        String valueOf = String.valueOf(rechargeInfo.getGoodsPrice());
        String valueOf2 = String.valueOf(rechargeInfo.getParPrice());
        JSONObject jsonElementToJSONObject = JSONFormatUtils.jsonElementToJSONObject(rechargeInfo.getTransferPayInfo());
        String str = this.k;
        String token = rechargeInfo.getToken();
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("goods_price", valueOf);
            jSONObject2.put("par_price", valueOf2);
            jSONObject2.put("token", token);
            jSONObject2.put("mobile", str);
            jSONObject2.put(Consts.PAGE_SOURCE, "onesearch");
            jSONObject2.put("page_id", this.j);
        } catch (Exception unused) {
            PLog.logE("RechargeGridHolder", "#getH5RequestParams() createPayParams = " + jSONObject2, "0");
        }
        String valueOf3 = String.valueOf(rechargeInfo.getChargeType());
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put("order_amount", valueOf);
            jSONObject3.put("order_type", valueOf3);
        } catch (Exception unused2) {
            PLog.logE("RechargeGridHolder", "#getH5RequestParams() orderParams = " + jSONObject3, "0");
        }
        try {
            jSONObject.put("params", jSONObject2);
            jSONObject.put("orderParams", jSONObject3);
            jSONObject.put("orderApiPath", "/api/virginia/mobile_charge_create_order_v2");
            if (jsonElementToJSONObject != null) {
                jSONObject.put("transfer_pay_info", jsonElementToJSONObject);
            }
        } catch (Exception unused3) {
            PLog.logE("RechargeGridHolder", "#getH5RequestParams() orderParams = " + jSONObject3, "0");
        }
        return jSONObject.toString();
    }

    public void b(RechargeInfoResponse.RechargeInfo rechargeInfo, boolean z, String str, Fragment fragment, boolean z2) {
        String str2;
        TextView textView;
        TextView textView2 = this.g;
        if (textView2 != null) {
            if (z) {
                textView2.setEnabled(false);
                this.g.setTextSize(18.0f);
            } else {
                textView2.setEnabled(true);
            }
        }
        this.f = new WeakReference<>(fragment);
        if (fragment == null) {
            return;
        }
        Fragment parentFragment = fragment.getParentFragment();
        if (parentFragment != null) {
            Fragment parentFragment2 = parentFragment.getParentFragment();
            if (parentFragment2 instanceof NewSearchFragment) {
                this.j = ((NewSearchFragment) parentFragment2).getPageId();
            } else if (parentFragment2 != null) {
                Fragment parentFragment3 = parentFragment2.getParentFragment();
                if (parentFragment3 instanceof NewSearchFragment) {
                    this.j = ((NewSearchFragment) parentFragment3).getPageId();
                }
            }
        }
        this.k = str;
        this.i = z2;
        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 11 && !com.aimi.android.common.auth.b.K() && (textView = this.g) != null) {
            textView.setEnabled(true);
        }
        if (rechargeInfo == null) {
            return;
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setEnabled(rechargeInfo.isValid());
        }
        this.h = rechargeInfo;
        long parPrice = rechargeInfo.getParPrice();
        long goodsPrice = rechargeInfo.getGoodsPrice();
        if (parPrice > 0 && goodsPrice > 0 && this.g != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, m.b(this.g.getContext(), ImString.format(R.string.app_search_recharge_item_price_text, SourceReFormat.regularReFormatPrice(parPrice)), ImString.format(R.string.app_search_preferential_price, SourceReFormat.regularReFormatPrice(goodsPrice))));
        } else if (parPrice > 0 && this.g != null) {
            String format = ImString.format(R.string.app_search_recharge_item_normal_price_text, SourceReFormat.regularReFormatPrice(parPrice));
            Context context = this.g.getContext();
            if (!this.h.isValid() && !z) {
                str2 = ImString.getString((int) R.string.app_search_recharge_no_goods);
            } else {
                str2 = null;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, m.b(context, format, str2));
        }
    }

    public void d(final View view) {
        RechargeInfoResponse.RechargeInfo rechargeInfo = this.h;
        if (rechargeInfo != null && rechargeInfo.isValid() && !TextUtils.isEmpty(this.k)) {
            view.setSelected(true);
            PopupData popupData = new PopupData();
            popupData.setUrl(l());
            String n = n(this.h);
            popupData.setData(n);
            ICommonCallBack<JSONObject> iCommonCallBack = new ICommonCallBack<JSONObject>() { // from class: com.xunmeng.pinduoduo.search.recharge.internal.g.3
                @Override // com.aimi.android.common.callback.ICommonCallBack
                /* renamed from: c */
                public void invoke(int i, JSONObject jSONObject) {
                    g.this.c(view, i, jSONObject);
                }
            };
            if (!TextUtils.isEmpty(n)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Lz", "0");
                m((Activity) view.getContext(), n, iCommonCallBack);
            }
            NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(383419).append("amount", (Object) Long.valueOf(this.h.getParPrice())).click().track();
            return;
        }
        PLog.logE("RechargeGridHolder", "onClick call H5 pay data error : mRechargeInfo " + this.h, "0");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(JSONObject jSONObject, View view) {
        Fragment fragment;
        WeakReference<Fragment> weakReference = this.f;
        if (weakReference != null && (fragment = weakReference.get()) != null && fragment.isAdded() && jSONObject != null && view != null) {
            try {
                PLog.logI("RechargeGridHolder", "payResultInvoke(), response = " + jSONObject.toString(), "0");
                String string = jSONObject.getString("type");
                String str = com.pushsdk.a.d;
                if ("1".equals(string)) {
                    try {
                        str = jSONObject.getString("errorMsg");
                    } catch (Exception unused) {
                    }
                    if (!TextUtils.isEmpty(str)) {
                        ToastUtil.showCustomToast(str);
                    } else {
                        ToastUtil.showCustomToast(ImString.getString((int) R.string.app_search_create_pay_error));
                    }
                } else if ("2".equals(string)) {
                    String string2 = jSONObject.getString("orderSn");
                    String string3 = jSONObject.getString("orderType");
                    if (!TextUtils.isEmpty(string2) && !TextUtils.isEmpty(string3)) {
                        com.xunmeng.pinduoduo.search.s.j.b(view.getContext(), "/deposit_success.html?order_sn=" + string2 + "&order_type=" + string3 + "&source_from=onesearch", null);
                    } else {
                        PLog.logE("RechargeGridHolder", "showH5Popup #callback completeType.paySuccess， orderSn = " + string2 + "， orderType = " + string3, "0");
                    }
                } else if (GalerieService.APPID_C.equals(string)) {
                    String string4 = jSONObject.getString("orderSn");
                    if (!TextUtils.isEmpty(string4)) {
                        com.xunmeng.pinduoduo.search.s.j.b(view.getContext(), "/order.html?order_sn=" + string4, null);
                    } else {
                        PLog.logE("RechargeGridHolder", "showH5Popup #callback completeType.payFail， orderSn = " + string4, "0");
                    }
                } else {
                    "4".equals(string);
                }
            } catch (Exception e) {
                PLog.logE("RechargeGridHolder", "showH5Popup #callback response = " + jSONObject + "; errorMessage = " + com.xunmeng.pinduoduo.aop_defensor.l.s(e), "0");
            }
            view.setSelected(false);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(final View view) {
        if (m.h(1000) || TextUtils.isEmpty(this.k)) {
            return;
        }
        if (com.aimi.android.common.auth.b.K()) {
            if (this.i) {
                d(view);
                return;
            }
            view.setSelected(true);
            this.f20391a = false;
            AlertDialogHelper.build(view.getContext()).title(ImString.getString((int) R.string.app_search_result_recharge_holder_dialog_title)).showCloseBtn(true).content(ImString.format(R.string.app_search_sure_recharge_text, this.k)).cancel().confirm(ImString.getString((int) R.string.app_search_sure_recharge_confirm)).onConfirm(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.recharge.internal.g.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    g.this.f20391a = true;
                    g.this.d(view);
                }
            }).onDismiss(new DialogInterface.OnDismissListener() { // from class: com.xunmeng.pinduoduo.search.recharge.internal.g.1
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (!g.this.f20391a) {
                        view.setSelected(false);
                    }
                }
            }).canceledOnTouchOutside(false).show();
            return;
        }
        com.xunmeng.pinduoduo.api_login.a.a.a(view.getContext());
    }

    public g(View view) {
        super(view);
        this.f20391a = false;
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f0916e4);
        this.g = textView;
        if (textView != null) {
            textView.getLayoutParams().width = (ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(48.0f)) / 3;
            this.g.setOnClickListener(this);
        }
    }

    public void c(final View view, int i, final JSONObject jSONObject) {
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).post("RechargeGridHolder#payResultInvoke", new Runnable(this, jSONObject, view) { // from class: com.xunmeng.pinduoduo.search.recharge.internal.h

            /* renamed from: a  reason: collision with root package name */
            private final g f20395a;
            private final JSONObject b;
            private final View c;

            @Override // java.lang.Runnable
            public void run() {
                this.f20395a.e(this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20395a = this;
                this.b = jSONObject;
                this.c = view;
            }
        });
    }

    private String l() {
        return "lego_pay_dialog_m2.html?lego_minversion=6.79.0&lego_type=v8&lego_ssr_api=%2Fapi%2Flego_pay_dialog_m2%2Fget_config";
    }
}
