package com.xunmeng.pinduoduo.share;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class ax {
    @SerializedName(BaseFragment.EXTRA_KEY_SCENE)

    /* renamed from: a  reason: collision with root package name */
    public int f20720a;
    @SerializedName("template_id")
    public String b;
    @SerializedName("reserved")
    public String c;

    public ax(JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f20720a = jSONObject.optInt(BaseFragment.EXTRA_KEY_SCENE, 1);
            this.b = jSONObject.optString("template_id", com.pushsdk.a.d);
            this.c = jSONObject.optString("reserved", com.pushsdk.a.d);
        }
    }
}
