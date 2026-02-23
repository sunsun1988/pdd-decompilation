package com.xunmeng.pinduoduo.chat.biz.lego;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.chat.api.d.c<HashMap<String, String>, JSONObject> {
    private final String e;

    @Override // com.xunmeng.pinduoduo.chat.api.d.c
    /* renamed from: c */
    public Bundle a(HashMap<String, String> hashMap) {
        Bundle bundle = new Bundle();
        bundle.putString(BaseFragment.EXTRA_KEY_PUSH_URL, this.e);
        bundle.putSerializable("addition", hashMap);
        return bundle;
    }

    @Override // com.xunmeng.pinduoduo.chat.api.d.c
    /* renamed from: d */
    public JSONObject b(int i, Intent intent) {
        JSONObject jSONObject = new JSONObject();
        if (intent == null) {
            return jSONObject;
        }
        Bundle n = com.xunmeng.pinduoduo.aop_defensor.j.n(intent);
        if (n == null) {
            return jSONObject;
        }
        Object obj = n.get("result");
        try {
            if (obj == null) {
                jSONObject.put("result", com.pushsdk.a.d);
            } else {
                jSONObject.put("result", JSONFormatUtils.toJson(obj));
            }
            jSONObject.put("result_code", i);
        } catch (JSONException e) {
            PLog.logE("LegoFloatLayerActivityResultContract", "startActivityForResult : json error is " + e.getMessage(), "0");
        }
        return jSONObject;
    }

    public b(String str) {
        this.e = str;
    }
}
