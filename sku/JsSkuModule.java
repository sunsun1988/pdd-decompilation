package com.xunmeng.pinduoduo.sku;

import android.app.Activity;
import android.text.TextUtils;
import com.aimi.android.common.callback.ICommonCallBack;
import com.aimi.android.hybrid.bridge.BridgeRequest;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.fastjs.annotation.JsInterface;
import com.xunmeng.pinduoduo.fastjs.annotation.JsThreadMode;
import com.xunmeng.pinduoduo.pay_core.error.ErrorPayload;
import com.xunmeng.pinduoduo.sku_service.helper.INewSkuHelper;
import com.xunmeng.pinduoduo.sku_service.util.ISkuManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class JsSkuModule {
    public static com.android.efix.a efixTag;
    public boolean dispatchForward = true;
    private ICommonCallBack failCallBack = null;
    private ICommonCallBack startLoadingCallBack = null;
    private ICommonCallBack stopLoadingCallBack = null;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    class a extends ISkuManager.b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f20839a;
        private final INewSkuHelper i;
        private final ICommonCallBack j;
        private final ICommonCallBack m;
        private final ICommonCallBack n;
        private final ICommonCallBack o;

        /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public boolean b(com.xunmeng.pinduoduo.sku_service.util.ISkuManager.c r14) {
            /*
                Method dump skipped, instructions count: 262
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.sku.JsSkuModule.a.b(com.xunmeng.pinduoduo.sku_service.util.ISkuManager$c):boolean");
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void f(boolean z) {
            ICommonCallBack iCommonCallBack;
            if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f20839a, false, 12054).f1422a) {
                return;
            }
            ICommonCallBack iCommonCallBack2 = this.o;
            if (iCommonCallBack2 != null) {
                iCommonCallBack2.invoke(0, null);
            }
            if (!z && (iCommonCallBack = this.m) != null) {
                iCommonCallBack.invoke(60000, null);
            }
        }

        @Override // com.xunmeng.pinduoduo.sku_service.util.ISkuManager.b, com.xunmeng.pinduoduo.sku_service.util.ISkuManager.d
        public void g() {
            ICommonCallBack iCommonCallBack;
            if (!com.android.efix.d.c(new Object[0], this, f20839a, false, 12053).f1422a && (iCommonCallBack = this.n) != null) {
                iCommonCallBack.invoke(0, null);
            }
        }

        a(INewSkuHelper iNewSkuHelper, ICommonCallBack iCommonCallBack, ICommonCallBack iCommonCallBack2, ICommonCallBack iCommonCallBack3, ICommonCallBack iCommonCallBack4) {
            this.i = iNewSkuHelper;
            this.j = iCommonCallBack;
            this.m = iCommonCallBack2;
            this.n = iCommonCallBack3;
            this.o = iCommonCallBack4;
        }
    }

    @JsInterface(threadMode = JsThreadMode.UI)
    public void startSkuPopupWindow(BridgeRequest bridgeRequest, ICommonCallBack iCommonCallBack) {
        String str;
        ICommonCallBack<JSONObject> iCommonCallBack2;
        ICommonCallBack<JSONObject> iCommonCallBack3;
        ICommonCallBack<JSONObject> iCommonCallBack4;
        ICommonCallBack<JSONObject> iCommonCallBack5;
        String str2;
        if (com.android.efix.d.c(new Object[]{bridgeRequest, iCommonCallBack}, this, efixTag, false, 12056).f1422a) {
            return;
        }
        JSONObject data = bridgeRequest.getData();
        StringBuilder sb = new StringBuilder();
        sb.append("JSSku参数: ");
        if (data != null) {
            str = data.toString();
        } else {
            str = com.pushsdk.a.d;
        }
        sb.append(str);
        com.xunmeng.pinduoduo.sku.n.r.b("JsSkuModule", sb.toString());
        String optString = bridgeRequest.optString("_oak_stage");
        String optString2 = bridgeRequest.optString("cancel_load_sku_identifier", com.pushsdk.a.d);
        if (bridgeRequest.optBoolean("cancel_load_sku", false)) {
            com.xunmeng.pinduoduo.sku.n.r.a("JsSkuModule", com.xunmeng.pinduoduo.aop_defensor.h.h("取消拉起sku面板 cancelLoadSkuIdentifier %s", optString2));
            com.xunmeng.pinduoduo.sku.cache.a.c().f(optString2);
            Message0 message0 = new Message0("msg_out_sku_dismiss");
            message0.put("cancelLoadSkuIdentifier", optString2);
            MessageCenter.getInstance().send(message0);
            return;
        }
        if (data != null && data.has(ErrorPayload.STYLE_CONFIRM)) {
            iCommonCallBack2 = com.aimi.android.hybrid.c.a.k(bridgeRequest.getJsCore(), data, ErrorPayload.STYLE_CONFIRM);
        } else {
            iCommonCallBack2 = null;
        }
        if (data != null && data.has("fail")) {
            iCommonCallBack3 = com.aimi.android.hybrid.c.a.k(bridgeRequest.getJsCore(), data, "fail");
        } else {
            iCommonCallBack3 = null;
        }
        this.failCallBack = iCommonCallBack3;
        if (data != null && data.has("start_loading")) {
            iCommonCallBack4 = com.aimi.android.hybrid.c.a.k(bridgeRequest.getJsCore(), data, "start_loading");
        } else {
            iCommonCallBack4 = null;
        }
        this.startLoadingCallBack = iCommonCallBack4;
        if (data != null && data.has("stop_loading")) {
            iCommonCallBack5 = com.aimi.android.hybrid.c.a.k(bridgeRequest.getJsCore(), data, "stop_loading");
        } else {
            iCommonCallBack5 = null;
        }
        this.stopLoadingCallBack = iCommonCallBack5;
        Activity activity = (Activity) bridgeRequest.getContext();
        String optString3 = bridgeRequest.optString("goods_id");
        if (com.xunmeng.pinduoduo.util.x.a(activity) && !TextUtils.isEmpty(optString3) && !TextUtils.isEmpty(optString)) {
            JSONArray optJSONArray = bridgeRequest.optJSONArray("forbidden_sku_list");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null && optJSONArray.length() > 0) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    String optString4 = optJSONArray.optString(i);
                    if (!TextUtils.isEmpty(optString4)) {
                        arrayList.add(optString4);
                    }
                }
            }
            HashMap<String, String> json2Map = JSONFormatUtils.json2Map(bridgeRequest.optJSONObject("_oc"));
            if (json2Map != null) {
                Iterator<Map.Entry<String, String>> it = json2Map.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry<String, String> next = it.next();
                    String key = next.getKey();
                    String value = next.getValue();
                    if (TextUtils.isEmpty(key) || TextUtils.isEmpty(value) || !key.startsWith("_oc_")) {
                        it.remove();
                    }
                }
            }
            HashMap<String, String> json2Map2 = JSONFormatUtils.json2Map(bridgeRequest.optJSONObject("pass_map"));
            if (json2Map2 == null) {
                json2Map2 = new HashMap<>();
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(json2Map2, "source_channel", bridgeRequest.optString("source_channel"));
            com.xunmeng.pinduoduo.sku_service.helper.a Y = new com.xunmeng.pinduoduo.sku_service.helper.a(activity, optString3, optString).J(bridgeRequest.optString("source_channel")).K(JSONFormatUtils.json2Map(bridgeRequest.optJSONObject("extra_parameters"))).L(json2Map).M(json2Map2).V(optString2).O(bridgeRequest.optString("page_from")).W(bridgeRequest.optBoolean("keep_current", true)).S(bridgeRequest.optString("sku_id")).T(bridgeRequest.optLong("goods_number")).R(arrayList, bridgeRequest.optString("forbidden_sku_choose_toast")).X(bridgeRequest.optBoolean("popup_single_sku", true)).Y(bridgeRequest.optBoolean("loading_and_ban_click_event", true));
            if (com.xunmeng.pinduoduo.sku.a.b.b()) {
                str2 = bridgeRequest.optString("group_order_id", null);
            } else {
                str2 = null;
            }
            INewSkuHelper ac = Y.N(str2).aa(bridgeRequest.optBoolean("force_use_def_sku", false)).Z(bridgeRequest.optBoolean("forbidden_multi_choose", false)).ac();
            ac.setListener(new a(ac, iCommonCallBack2, this.failCallBack, this.startLoadingCallBack, this.stopLoadingCallBack));
            this.dispatchForward = bridgeRequest.optBoolean("dispatch_forward", true);
            ac.exec(true);
            iCommonCallBack.invoke(0, null);
            return;
        }
        com.xunmeng.pinduoduo.sku.n.r.c("JsSkuModule", com.xunmeng.pinduoduo.aop_defensor.h.h("JSSku参数错误,无法拉起sku面板,回调failCallBack：isContextValid %b,goodsId %s,oakStage %s", Boolean.valueOf(com.xunmeng.pinduoduo.util.x.a(activity)), optString3, optString));
        ICommonCallBack iCommonCallBack6 = this.failCallBack;
        if (iCommonCallBack6 != null) {
            iCommonCallBack6.invoke(60000, null);
        }
    }
}
