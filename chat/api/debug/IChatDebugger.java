package com.xunmeng.pinduoduo.chat.api.debug;

import android.content.Context;
import com.google.gson.JsonObject;
import com.xunmeng.router.ModuleService;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public interface IChatDebugger extends ModuleService {
    boolean debuggable();

    JsonObject getBuiltInTemplate(String str);

    JsonObject getCardTemplateAndMockData(String str);

    JsonObject getFunctionTemplateAndMockData(String str);

    JsonObject getMsgBoxTemplateAndMockData(String str);

    void showContent(Context context, String str);

    void showDataBase(Context context);

    void showJson(Context context, JsonObject jsonObject);

    void showJson(Context context, JSONObject jSONObject);
}
