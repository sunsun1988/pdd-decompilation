package com.xunmeng.pinduoduo.wallet.common.e;

import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.popup.j;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    public static com.xunmeng.pinduoduo.popup.highlayer.a.b a(JSONObject jSONObject) {
        return j.w().c("app_ddpay_retain").b(jSONObject.optString(BaseFragment.EXTRA_KEY_PUSH_URL)).e(jSONObject).l();
    }
}
