package com.xunmeng.pinduoduo.floatwindow.external;

import android.content.Context;
import com.aimi.android.common.callback.ICommonCallBack;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface IPDDFloatWindowService {
    void action(JSONObject jSONObject, ICommonCallBack iCommonCallBack);

    boolean checkFloatPermission(Context context);

    void executeAction(String str);

    void openFloatPermission(Context context);

    void queryFloatReminder(JSONObject jSONObject, ICommonCallBack iCommonCallBack);

    void resetFloat(JSONObject jSONObject, ICommonCallBack iCommonCallBack);
}
