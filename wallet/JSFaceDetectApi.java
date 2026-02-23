package com.xunmeng.pinduoduo.wallet;

import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.util.SparseArray;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.b;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.meepo.core.base.Page;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JSFaceDetectApi {
    private BaseFragment mFragment;
    private final SparseArray<Integer> sparseArray = new SparseArray<>();

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        String f25262a;
        ICommonCallBack b;

        boolean c(boolean z, String str) {
            if (z) {
                Logger.logW(this.f25262a, str, "0");
                this.b.invoke(60000, null);
            }
            return z;
        }

        private a() {
        }
    }

    private void initCodeMap() {
        this.sparseArray.put(10010, 661600);
        this.sparseArray.put(10100, 661603);
        this.sparseArray.put(10050, 661604);
        this.sparseArray.put(10090, 661606);
        this.sparseArray.put(10091, 661612);
        this.sparseArray.put(10070, 661610);
        this.sparseArray.put(10061, 661607);
        this.sparseArray.put(10051, 661608);
        this.sparseArray.put(10050, 661609);
        this.sparseArray.put(10031, 661605);
        this.sparseArray.put(10032, 661605);
        this.sparseArray.put(10101, 661613);
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void detectFaceLive(BridgeRequest bridgeRequest, final ICommonCallBack iCommonCallBack) {
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00075zh", "0");
        JSONObject jSONObject = null;
        final a aVar = new a();
        aVar.f25262a = "DDPay.JSFaceDetectApi";
        aVar.b = iCommonCallBack;
        if (bridgeRequest != null) {
            jSONObject = bridgeRequest.getData();
        }
        boolean z2 = false;
        if (jSONObject == null) {
            z = true;
        } else {
            z = false;
        }
        if (aVar.c(z, "data is null")) {
            return;
        }
        Logger.logI("DDPay.JSFaceDetectApi", jSONObject.toString(), "0");
        String optString = jSONObject.optString("face_app_id");
        boolean optBoolean = jSONObject.optBoolean("is_show_name", true);
        boolean optBoolean2 = jSONObject.optBoolean("is_auth_prompt");
        JSONObject optJSONObject = jSONObject.optJSONObject("extra_info");
        HashMap hashMap = new HashMap();
        if (optJSONObject != null) {
            Iterator<String> keys = optJSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, next, optJSONObject.optString(next));
            }
        }
        String optString2 = jSONObject.optString("biz_type", "wallet");
        FragmentActivity activity = this.mFragment.getActivity();
        if (activity == null) {
            z2 = true;
        }
        if (aVar.c(z2, "activity is null") || aVar.c(activity.isFinishing(), "activity isFinishing")) {
            return;
        }
        com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.c.a().b(activity, new b.a().k(optString).l(optBoolean).m(optString2).o(hashMap).p(optBoolean2).n(new com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a() { // from class: com.xunmeng.pinduoduo.wallet.JSFaceDetectApi.1
            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void a(int i, String str) {
                boolean z3;
                a aVar2 = aVar;
                if (i == 0 && !TextUtils.isEmpty(str)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (aVar2.c(z3, "FaceAntiSpoofingSDK onSuccess but code = " + i + ",verifyTicket = " + str)) {
                    return;
                }
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("ticket", str);
                    iCommonCallBack.invoke(0, jSONObject2);
                } catch (JSONException e) {
                    aVar.c(true, e.toString());
                    ThrowableExtension.printStackTrace(e);
                }
            }

            @Override // com.xunmeng.pinduoduo.face_anti_spoofing_ui.d.a
            public void b(int i, String str, boolean z3) {
                int mappedCode = JSFaceDetectApi.this.getMappedCode(i);
                Logger.logW("DDPay.JSFaceDetectApi", "face identify fail , code is " + i + " reason:" + str, "0");
                try {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("errorMsg", str);
                    iCommonCallBack.invoke(mappedCode, jSONObject2);
                } catch (JSONException e) {
                    aVar.c(true, e.toString());
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }).q());
    }

    public int getMappedCode(int i) {
        Integer num = this.sparseArray.get(i);
        if (num != null) {
            return com.xunmeng.pinduoduo.aop_defensor.p.b(num);
        }
        Logger.logW("DDPay.JSFaceDetectApi", com.xunmeng.pinduoduo.aop_defensor.h.h("getMappedCode not found ,origin code is %d", Integer.valueOf(i)), "0");
        return 661611;
    }

    public JSFaceDetectApi(Page page) {
        this.mFragment = (BaseFragment) page.l();
        initCodeMap();
    }
}
