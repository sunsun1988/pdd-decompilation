package com.xunmeng.pinduoduo.base_pinbridge;

import android.content.Context;
import android.content.pm.Signature;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.base.activity.b;
import com.xunmeng.pinduoduo.basekit.commonutil.MD5Utils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class PDDLaunchInfo {
    @JsInterface
    public void getInfo(BridgeRequest bridgeRequest, ICommonCallBack<JSONObject> iCommonCallBack) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("app_start_time", com.aimi.android.common.build.b.b);
        iCommonCallBack.invoke(0, jSONObject);
    }

    @JsInterface
    public void getSourceApplication(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        JSONObject jSONObject = new JSONObject();
        String e = b.a.e();
        if (!TextUtils.isEmpty(e)) {
            try {
                jSONObject.put("source_application", e);
            } catch (JSONException e2) {
                ThrowableExtension.printStackTrace(e2);
            }
            try {
                Signature[] signatures = getSignatures(NewBaseApplication.getContext(), e);
                if (signatures != null && signatures.length > 0) {
                    String digest = MD5Utils.digest(signatures[0].toByteArray());
                    if (!TextUtils.isEmpty(digest)) {
                        jSONObject.put("MD5", digest);
                    }
                }
            } catch (Exception e3) {
                ThrowableExtension.printStackTrace(e3);
            }
        }
        iCommonCallBack.invoke(0, jSONObject);
    }

    private Signature[] getSignatures(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return com.xunmeng.pinduoduo.aop_defensor.d.a(context.getPackageManager(), str, 64).signatures;
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        }
    }
}
