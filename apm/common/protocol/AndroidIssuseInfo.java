package com.xunmeng.pinduoduo.apm.common.protocol;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.Serializable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class AndroidIssuseInfo extends b implements Serializable {
    public static JSONObject buildAndroidIssuseInfoObject(String str, String str2, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONArray jSONArray, JSONArray jSONArray2) {
        JSONObject buildContractInfo = buildContractInfo(str, jSONObject, jSONObject2, new JSONObject(), jSONObject3);
        try {
            buildContractInfo.put("threadBases", jSONArray2);
            buildContractInfo.put("catonItems", jSONArray);
            buildContractInfo.put("type", str2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return buildContractInfo;
    }
}
