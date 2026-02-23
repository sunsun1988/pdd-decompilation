package com.xunmeng.pinduoduo.app_favorite_mall.e;

import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.aimi.android.common.util.ToastUtil;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_favorite_mall.adapter.u;
import com.xunmeng.pinduoduo.app_favorite_mall.f.g;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.HashMap;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class f {
    public void a(final u uVar, final BaseFragment baseFragment, final String str, Object obj) {
        HashMap<String, String> hashMap = new HashMap<>();
        l.K(hashMap, "feeds_id", str);
        HttpCall.get().method("POST").tag(obj).url(com.xunmeng.pinduoduo.aj.b.a(NewBaseApplication.getContext()) + "/api/tim/red_packet_remind/open").header(com.xunmeng.pinduoduo.aj.c.b()).params(hashMap).callback(new CMTCallback<JsonElement>() { // from class: com.xunmeng.pinduoduo.app_favorite_mall.e.f.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: e */
            public void onResponseSuccess(int i, JsonElement jsonElement) {
                JSONObject jsonElementToJSONObject;
                JSONObject optJSONObject;
                BaseFragment baseFragment2 = baseFragment;
                if (baseFragment2 != null && baseFragment2.isAdded() && (jsonElementToJSONObject = JSONFormatUtils.jsonElementToJSONObject(jsonElement)) != null && (optJSONObject = jsonElementToJSONObject.optJSONObject("result")) != null) {
                    if (optJSONObject.optBoolean("open_result", false)) {
                        g.e();
                        uVar.E(str, 8);
                        ToastUtil.showActivityToast(baseFragment.getActivity(), ImString.getString((int) R.string.app_favorite_mall_open_success));
                        return;
                    }
                    ToastUtil.showActivityToast(baseFragment.getActivity(), ImString.getString((int) R.string.app_favorite_mall_open_faile));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                BaseFragment baseFragment2 = baseFragment;
                if (baseFragment2 != null && baseFragment2.isAdded()) {
                    ToastUtil.showActivityToast(baseFragment.getActivity(), ImString.getString((int) R.string.app_favorite_mall_open_faile));
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                BaseFragment baseFragment2 = baseFragment;
                if (baseFragment2 != null && baseFragment2.isAdded()) {
                    ToastUtil.showActivityToast(baseFragment.getActivity(), ImString.getString((int) R.string.app_favorite_mall_open_faile));
                }
            }
        }).build().execute();
    }
}
