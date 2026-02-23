package com.xunmeng.pinduoduo.goods.model;

import android.app.Activity;
import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.goods.entity.GoodsMessageDto;
import com.xunmeng.pinduoduo.goods.entity.IntegrationRenderResponse;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class y {
    public static void a(Activity activity, IntegrationRenderResponse integrationRenderResponse) {
        if (integrationRenderResponse != null && integrationRenderResponse.getMessage() != null) {
            List<GoodsMessageDto> message = integrationRenderResponse.getMessage();
            CollectionUtils.removeNull(message);
            if (message == null || !com.xunmeng.pinduoduo.util.x.a(activity)) {
                return;
            }
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(message);
            while (V.hasNext()) {
                GoodsMessageDto goodsMessageDto = (GoodsMessageDto) V.next();
                if (goodsMessageDto != null) {
                    String name = goodsMessageDto.getName();
                    JSONObject payloadAsJson = goodsMessageDto.getPayloadAsJson();
                    if (!TextUtils.isEmpty(name) && payloadAsJson != null) {
                        Message0 message0 = new Message0(name);
                        try {
                            payloadAsJson.put("page_hash", String.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.q(activity)));
                        } catch (JSONException e) {
                            com.xunmeng.pinduoduo.goods.m.a.c.f("GoodsDetail.GoodsTransModel#checkMessage", e);
                        }
                        message0.payload = payloadAsJson;
                        MessageCenter.getInstance().send(message0);
                    }
                }
            }
        }
    }
}
