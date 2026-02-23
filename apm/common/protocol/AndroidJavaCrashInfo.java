package com.xunmeng.pinduoduo.apm.common.protocol;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AndroidJavaCrashInfo extends b implements Serializable {
    public static JSONObject buildAndroidJavaCrashInfo(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONArray jSONArray, JSONArray jSONArray2) {
        JSONObject buildContractInfo = buildContractInfo(str, jSONObject, jSONObject2, jSONObject3, new JSONObject());
        try {
            buildContractInfo.put("threadBases", jSONArray);
            buildContractInfo.put("threadInfos", jSONArray2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return buildContractInfo;
    }
}
