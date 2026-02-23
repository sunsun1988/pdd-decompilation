package com.xunmeng.pinduoduo.order.entity;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddlive.common.messagelist.rich.LiveChatRichSpan;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.ReasonEntity;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class n extends ReasonEntity {

    /* renamed from: a  reason: collision with root package name */
    public JSONObject f18769a;
    public JSONObject b;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {
        @SerializedName("id")

        /* renamed from: a  reason: collision with root package name */
        public String f18770a;
        @SerializedName("redirectUrl")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b {
        @SerializedName("typeValue")

        /* renamed from: a  reason: collision with root package name */
        public String f18771a;
        @SerializedName("type")
        public String b;
        @SerializedName(LiveChatRichSpan.CONTENT_TYPE_CONTENT)
        public String c;
        @SerializedName("extraInfo")
        public a d;
    }

    public n(b bVar) {
        super(bVar.b, bVar.c);
        String str;
        try {
            if (bVar.f18771a != null) {
                str = bVar.f18771a;
            } else {
                str = com.pushsdk.a.d;
            }
            this.f18769a = com.xunmeng.pinduoduo.aop_defensor.k.a(str);
            this.b = com.xunmeng.pinduoduo.aop_defensor.k.a(JSONFormatUtils.toJson(bVar.d));
        } catch (JSONException e) {
            Logger.i("ReasonCellBar", e);
        }
    }

    public n(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        super(str, str2);
        this.f18769a = jSONObject;
        this.b = jSONObject2;
    }
}
