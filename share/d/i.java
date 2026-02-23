package com.xunmeng.pinduoduo.share.d;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.share.aa;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i implements h {
    private Context b;

    @Override // com.xunmeng.pinduoduo.share.d.h
    public void a(com.xunmeng.pinduoduo.share.b.a aVar, JSONObject jSONObject, aa<Bitmap> aaVar) {
        JSONObject optJSONObject = jSONObject.optJSONObject("image_params");
        if (optJSONObject == null) {
            aaVar.a(null);
            return;
        }
        String optString = optJSONObject.optString("image_url");
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074Se\u0005\u0007%s", "0", optString);
        if (TextUtils.isEmpty(optString)) {
            aaVar.a(null);
        } else {
            com.xunmeng.pinduoduo.share.utils.e.f(this.b, optString, aaVar);
        }
    }

    public i(Context context) {
        this.b = context;
    }
}
