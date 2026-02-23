package com.xunmeng.pinduoduo.floatwindow.a;

import android.content.Context;
import com.aimi.android.common.callback.ICommonCallBack;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements com.xunmeng.pinduoduo.floatwindow.b.a {
    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public void a(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public void d(JSONObject jSONObject, ICommonCallBack iCommonCallBack) {
        if (iCommonCallBack != null) {
            iCommonCallBack.invoke(60000, null);
        }
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public boolean b(Context context) {
        return false;
    }

    @Override // com.xunmeng.pinduoduo.floatwindow.b.a
    public void c(Context context) {
    }
}
