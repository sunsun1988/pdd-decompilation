package com.xunmeng.pinduoduo.social.common.util;

import android.content.Context;
import com.aimi.android.common.cmt.CMTCallback;
import com.aimi.android.common.http.HttpCall;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.http.entity.HttpError;
import com.xunmeng.pinduoduo.social.common.entity.BatchQueryRecFriendData;
import com.xunmeng.pinduoduo.timeline.extension.interfaces.ModuleServiceCallback;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ab {
    public static void b(Context context, String str, String str2, int i, String str3, final ModuleServiceCallback<BatchQueryRecFriendData> moduleServiceCallback) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rec_frnd_scene", str2);
            jSONObject.put("rec_frnd_limit", i);
            jSONObject.put("rec_frnd_list_id", str);
            jSONObject.put("last_scid", str3);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        HttpCall.Builder method = HttpCall.get().method("post");
        if (context instanceof BaseActivity) {
            obj = ((BaseActivity) context).requestTag();
        } else {
            obj = null;
        }
        method.tag(obj).url(com.xunmeng.pinduoduo.social.common.constant.a.o()).header(com.xunmeng.pinduoduo.aj.c.b()).params(jSONObject.toString()).callback(new CMTCallback<BatchQueryRecFriendData>() { // from class: com.xunmeng.pinduoduo.social.common.util.ab.1
            @Override // com.xunmeng.pinduoduo.basekit.http.callback.CommonCallback
            /* renamed from: b */
            public void onResponseSuccess(int i2, BatchQueryRecFriendData batchQueryRecFriendData) {
                ModuleServiceCallback moduleServiceCallback2 = ModuleServiceCallback.this;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(batchQueryRecFriendData);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onFailure(Exception exc) {
                ModuleServiceCallback moduleServiceCallback2 = ModuleServiceCallback.this;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }

            @Override // com.xunmeng.pinduoduo.basekit.http.callback.BaseCallback
            public void onResponseError(int i2, HttpError httpError) {
                ModuleServiceCallback moduleServiceCallback2 = ModuleServiceCallback.this;
                if (moduleServiceCallback2 != null) {
                    moduleServiceCallback2.onAction(null);
                }
            }
        }).build().execute();
    }

    public static void a(Object obj, String str, CMTCallback<JSONObject> cMTCallback) {
        HttpCall.get().method("post").tag(obj).url(com.xunmeng.pinduoduo.social.common.constant.a.n()).header(com.xunmeng.pinduoduo.aj.c.b()).params(str).callback(cMTCallback).build().execute();
    }
}
