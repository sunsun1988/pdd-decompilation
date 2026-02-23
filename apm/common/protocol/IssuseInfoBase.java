package com.xunmeng.pinduoduo.apm.common.protocol;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import java.io.Serializable;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class IssuseInfoBase implements Serializable {
    public static JSONObject buildIssuseInfoBaseObject(long j, String str) {
        return buildIssuseInfoBaseObject(j, str, 0L);
    }

    public static JSONObject buildIssuseInfoBaseObject(long j, String str, long j2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("startId", com.pushsdk.a.d);
            jSONObject.put("loopId", str);
            jSONObject.put("count", 0);
            jSONObject.put(BaseFragment.EXTRA_KEY_SCENE, com.pushsdk.a.d);
            jSONObject.put("actionName", com.pushsdk.a.d);
            jSONObject.put("loopDuration", 0);
            jSONObject.put("loopStartTime", 0);
            jSONObject.put("reportTime", j);
            jSONObject.put("liveTime", j2);
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        return jSONObject;
    }
}
