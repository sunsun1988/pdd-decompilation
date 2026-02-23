package com.xunmeng.pinduoduo.order.utils;

import android.content.Context;
import android.text.TextUtils;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.service.EditAndPublishJsService;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class OrderMsgDispatchHandler implements com.xunmeng.basiccomponent.titan.push.b {
    private String c;
    private int d;
    private Context e;

    public void a() {
        Logger.logI("Order.MsgDispatchHandler", "registerTitanPushHandler:" + this.c, "0");
        this.d = com.xunmeng.basiccomponent.titan.i.o(10078, this);
    }

    public void b() {
        Logger.logI("Order.MsgDispatchHandler", "unregisterTitanPushHandler:" + this.c, "0");
        com.xunmeng.basiccomponent.titan.i.v(10078, this.d);
    }

    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        JSONArray jSONArray;
        List arrayList;
        if (titanPushMessage != null && !TextUtils.isEmpty(titanPushMessage.msgBody)) {
            Object[] objArr = {this.c, titanPushMessage.msgBody};
            String str = com.pushsdk.a.d;
            Logger.logI(com.pushsdk.a.d, "\u0005\u00074h9\u0005\u0007%s\u0005\u0007%s", "0", objArr);
            try {
                JSONObject optJSONObject = com.xunmeng.pinduoduo.aop_defensor.k.a(titanPushMessage.msgBody).optJSONObject("message");
                if (optJSONObject != null && a.av(a.at(optJSONObject, "support_version"), this.e)) {
                    if (optJSONObject.optInt("type") == 1) {
                        Message0 message0 = new Message0("message_constant_order_titan_update_" + this.c);
                        JSONObject optJSONObject2 = optJSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                        if (optJSONObject2 != null) {
                            str = a.at(optJSONObject2, "order_sn");
                        }
                        message0.payload.put("order_sn", str);
                        MessageCenter.getInstance().send(message0);
                    } else if (optJSONObject.optInt("type") == 3) {
                        Message0 message02 = new Message0("message_constant_order_titan_update_" + this.c);
                        JSONObject optJSONObject3 = optJSONObject.optJSONObject(EditAndPublishJsService.LEGO_REQUEST_NAME_DATA);
                        if (optJSONObject3 != null) {
                            jSONArray = optJSONObject3.optJSONArray("order_sn_list");
                        } else {
                            jSONArray = null;
                        }
                        if (jSONArray != null) {
                            arrayList = JSONFormatUtils.fromJson2List(jSONArray.toString(), String.class);
                        } else {
                            arrayList = new ArrayList();
                        }
                        StringBuilder sb = new StringBuilder();
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(arrayList);
                        while (V.hasNext()) {
                            sb.append((String) V.next());
                            sb.append(',');
                        }
                        message02.payload.put("order_sn", sb);
                        MessageCenter.getInstance().send(message02);
                    }
                }
            } catch (JSONException e) {
                Logger.i("Order.MsgDispatchHandler", e);
            }
            return true;
        }
        Logger.logI("Order.MsgDispatchHandler", "msg empty, titanPushMessage:" + titanPushMessage, "0");
        return false;
    }

    public OrderMsgDispatchHandler(String str, Context context) {
        this.c = str;
        this.e = context;
    }
}
