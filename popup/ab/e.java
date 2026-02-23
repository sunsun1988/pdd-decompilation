package com.xunmeng.pinduoduo.popup.ab;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.support.v4.app.Fragment;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.util.ToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.aop_defensor.k;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.popup.PopupData;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.router.Router;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e {
    private static volatile e f;

    private void j(int i, String str, Context context) {
        if (i != 2) {
            if (i != 3) {
                if (i == 4 && (context instanceof Activity) && !TextUtils.isEmpty(str)) {
                    com.xunmeng.pinduoduo.popup.u.a.a((Activity) context);
                    com.xunmeng.pinduoduo.router.e.a(context, RouterService.getInstance().url2ForwardProps(str), null);
                }
            } else if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.router.e.a(context, RouterService.getInstance().url2ForwardProps(str), null);
            }
        } else if (context instanceof Activity) {
            com.xunmeng.pinduoduo.popup.u.a.a((Activity) context);
        }
    }

    public static e a() {
        if (f == null) {
            synchronized (e.class) {
                if (f == null) {
                    f = new e();
                }
            }
        }
        return f;
    }

    private void i(Context context, PopupData popupData, JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        int optInt = jSONObject.optInt("type", -1);
        if (optInt != -1) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074wO", "0");
            j(optInt, jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL, com.pushsdk.a.d), context);
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wP", "0");
        k(context, popupData, jSONObject);
    }

    private void k(Context context, PopupData popupData, JSONObject jSONObject) {
        boolean z;
        boolean z2 = true;
        if (!jSONObject.optBoolean("confirmed") && jSONObject.optInt("confirmed", 0) != 1 && jSONObject.optInt("confirmed", 0) != -1) {
            z = false;
        } else {
            z = true;
        }
        if (!jSONObject.optBoolean("replace") && jSONObject.optInt("replace", 0) != 1 && jSONObject.optInt("replace", 0) != -1) {
            z2 = false;
        }
        String optString = jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL);
        if (z && !TextUtils.isEmpty(optString)) {
            com.xunmeng.pinduoduo.router.e.a(context, com.xunmeng.pinduoduo.router.e.C(optString), null);
            if (z2 && (context instanceof Activity)) {
                ((Activity) context).finish();
            }
        }
    }

    @Deprecated
    public boolean b(Context context, PopupData popupData, ICommonCallBack<JSONObject> iCommonCallBack) {
        return g("web", context, popupData, iCommonCallBack);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(ICommonCallBack iCommonCallBack, int i, JSONObject jSONObject, String str, Context context, PopupData popupData) {
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(i, jSONObject);
        } else if (com.xunmeng.pinduoduo.popup.base.b.a(i)) {
            h(str, context, popupData, i, jSONObject);
        } else {
            i(context, popupData, jSONObject);
        }
    }

    private boolean g(final String str, final Context context, final PopupData popupData, final ICommonCallBack<JSONObject> iCommonCallBack) {
        if (TextUtils.isEmpty(popupData.getUrl())) {
            PLog.logE(com.pushsdk.a.d, "\u0005\u00074wu", "0");
            return false;
        }
        j.J("弹窗迁移提示", com.xunmeng.pinduoduo.meepo.core.g.b.c(popupData.getUrl()) + "\n请迁移至highlayer享受异常波动、转化率、耗时详情等更多监控告警。\n\n详情联系 弹窗负责人");
        ForwardProps forwardProps = new ForwardProps(popupData.getUrl());
        forwardProps.setType(str);
        String a2 = com.xunmeng.pinduoduo.popup.template.a.a.a();
        com.xunmeng.pinduoduo.popup.template.a.a.b(a2, new ICommonCallBack(this, iCommonCallBack, str, context, popupData) { // from class: com.xunmeng.pinduoduo.popup.ab.f

            /* renamed from: a  reason: collision with root package name */
            private final e f19369a;
            private final ICommonCallBack b;
            private final String c;
            private final Context d;
            private final PopupData e;

            @Override // com.aimi.android.common.callback.ICommonCallBack
            public void invoke(int i, Object obj) {
                this.f19369a.d(this.b, this.c, this.d, this.e, i, (JSONObject) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19369a = this;
                this.b = iCommonCallBack;
                this.c = str;
                this.d = context;
                this.e = popupData;
            }
        });
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity_style_", 1);
            jSONObject.put(BaseFragment.EXTRA_KEY_PUSH_URL, popupData.getUrl());
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("complete", a2);
            jSONObject2.put("stat_data", popupData.getStatData());
            String data = popupData.getData();
            if (!TextUtils.isEmpty(data)) {
                jSONObject2.put(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA, data);
                jSONObject2.put("result", k.a(data));
            }
            jSONObject2.put("ext", popupData.getExt());
            jSONObject.put("extra", jSONObject2);
            jSONObject.put("close_when_error", popupData.isCloseWhenError());
        } catch (JSONException unused) {
        }
        forwardProps.setProps(jSONObject.toString());
        Bundle bundle = new Bundle();
        bundle.putSerializable(BaseFragment.EXTRA_KEY_PROPS, forwardProps);
        HashMap hashMap = new HashMap();
        if (context instanceof com.aimi.android.common.interfaces.c) {
            hashMap.putAll(((com.aimi.android.common.interfaces.c) context).getPageContext());
        }
        bundle.putSerializable(BaseFragment.EXTRA_KEY_REFERER, hashMap);
        Router.build("NewPageMaskActivity").with(bundle).anim(0, 0).go(context);
        return true;
    }

    private void h(String str, Context context, PopupData popupData, int i, JSONObject jSONObject) {
        String str2;
        ToastUtil.showCustomToast(ImString.get(R.string.app_popup_network_timeout));
        if (jSONObject != null) {
            str2 = jSONObject.optString("error");
        } else {
            str2 = com.pushsdk.a.d;
        }
        HashMap hashMap = new HashMap();
        l.I(hashMap, "type", str);
        com.xunmeng.pinduoduo.common.track.a.a().c(context).i(popupData.getUrl()).e(30105).d(i).g(hashMap).f(str2).l();
    }

    @Deprecated
    public boolean c(Fragment fragment, PopupData popupData, ICommonCallBack<JSONObject> iCommonCallBack) {
        return g("web", fragment.getContext(), popupData, iCommonCallBack);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(final ICommonCallBack iCommonCallBack, final String str, final Context context, final PopupData popupData, final int i, final JSONObject jSONObject) {
        com.xunmeng.pinduoduo.popup.template.a.a.c();
        com.xunmeng.pinduoduo.operation.a.b.a().post("ShowPopupHandler#showPopupInternal", new Runnable(this, iCommonCallBack, i, jSONObject, str, context, popupData) { // from class: com.xunmeng.pinduoduo.popup.ab.g

            /* renamed from: a  reason: collision with root package name */
            private final e f19370a;
            private final ICommonCallBack b;
            private final int c;
            private final JSONObject d;
            private final String e;
            private final Context f;
            private final PopupData g;

            @Override // java.lang.Runnable
            public void run() {
                this.f19370a.e(this.b, this.c, this.d, this.e, this.f, this.g);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19370a = this;
                this.b = iCommonCallBack;
                this.c = i;
                this.d = jSONObject;
                this.e = str;
                this.f = context;
                this.g = popupData;
            }
        });
    }

    private e() {
    }
}
