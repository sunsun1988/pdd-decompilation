package com.xunmeng.pinduoduo.search.voice;

import com.aimi.android.common.callback.ICommonCallBack;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.search.voice.VoiceComponent;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class q implements VoiceComponent.b {

    /* renamed from: a  reason: collision with root package name */
    ICommonCallBack<JSONObject> f20488a;

    @Override // com.xunmeng.pinduoduo.search.voice.VoiceComponent.b
    public void S(CharSequence charSequence, String str, JsonElement jsonElement) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("search_key", charSequence);
            jSONObject.put("source_list_id", str);
            jSONObject.put("voice_search_extra", jsonElement);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        this.f20488a.invoke(0, jSONObject);
    }

    public q(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.f20488a = iCommonCallBack;
    }
}
