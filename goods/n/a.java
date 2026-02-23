package com.xunmeng.pinduoduo.goods.n;

import android.content.Context;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.goods.entity.GoodsResponse;
import com.xunmeng.pinduoduo.goods.entity.PostcardExt;
import com.xunmeng.pinduoduo.goods.entity.RemotePushMessageBody;
import com.xunmeng.pinduoduo.goods.entity.RemotePushResponse;
import com.xunmeng.pinduoduo.goods.model.m;
import com.xunmeng.pinduoduo.goods.util.ag;
import java.lang.ref.WeakReference;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a {
    private WeakReference<Context> b;

    private Context c() {
        return this.b.get();
    }

    private String e(m mVar) {
        if (mVar == null) {
            return com.pushsdk.a.d;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            PostcardExt postcardExt = mVar.f;
            if (postcardExt != null) {
                jSONObject.put("goodsId", postcardExt.getGoodsId());
                jSONObject.put("spikeType", postcardExt.getOcValue("_oc_spike_type"));
                JSONObject jSONObject2 = new JSONObject();
                Map<String, String> lpMap = postcardExt.getLpMap();
                if (lpMap != null) {
                    for (Map.Entry<String, String> entry : lpMap.entrySet()) {
                        jSONObject2.put(entry.getKey(), entry.getValue());
                    }
                }
                jSONObject.put("parameters", jSONObject2);
            }
            GoodsResponse d = mVar.d();
            jSONObject.put("startTime", ag.o(d));
            if (d != null) {
                jSONObject.put("goodsName", d.getGoods_name());
            }
            jSONObject.put("checkServerPush", "1");
        } catch (JSONException e) {
            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsNotificationModel#getRemoteParams", e);
        }
        return jSONObject.toString();
    }

    public void a(m mVar, final ICommonCallBack<RemotePushMessageBody> iCommonCallBack) {
        if (iCommonCallBack == null) {
            return;
        }
        HttpCall.get().url(com.xunmeng.pinduoduo.goods.d.a.j()).method("POST").header(com.xunmeng.pinduoduo.goods.d.a.d()).params(e(mVar)).tag(d()).callback(new CMTCallback<RemotePushResponse>() { // from class: com.xunmeng.pinduoduo.goods.n.a.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: c */
            public void onResponseSuccess(int i, RemotePushResponse remotePushResponse) {
                if (remotePushResponse != null && remotePushResponse.isSuccess()) {
                    iCommonCallBack.invoke(0, remotePushResponse.getResult());
                    return;
                }
                HttpError httpError = new HttpError();
                if (remotePushResponse != null) {
                    httpError.setError_code(remotePushResponse.getErrorCode());
                    httpError.setError_msg(remotePushResponse.getErrorMsg());
                }
                onResponseError(i, httpError);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                super.onFailure(exc);
                iCommonCallBack.invoke(60000, null);
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i, HttpError httpError) {
                super.onResponseError(i, httpError);
                iCommonCallBack.invoke(60000, null);
            }
        }).build().execute();
    }

    public a(Context context) {
        this.b = new WeakReference<>(context);
    }

    private Object d() {
        if (c() instanceof BaseActivity) {
            return ((BaseActivity) c()).requestTag();
        }
        return StringUtil.get32UUID();
    }
}
