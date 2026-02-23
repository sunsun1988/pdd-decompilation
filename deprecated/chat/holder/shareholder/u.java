package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.Iterator;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u {
    private Context c;
    private TextView d;
    private ImageView e;

    private void g(com.google.gson.g gVar, boolean z) {
        if (gVar == null) {
            return;
        }
        if (z) {
            boolean z2 = false;
            int i = 0;
            while (true) {
                if (i < gVar.f()) {
                    JsonObject asJsonObject = gVar.g(i).getAsJsonObject();
                    if (asJsonObject != null && asJsonObject.has("type") && TextUtils.equals(asJsonObject.get("type").getAsString(), "menu_item")) {
                        z2 = true;
                        break;
                    }
                    i++;
                } else {
                    break;
                }
            }
            if (!z2) {
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("type", "menu_item");
                jsonObject.addProperty(PayChannel.IconContentVO.TYPE_TEXT, " 重新编辑");
                gVar.d(jsonObject);
                return;
            }
            return;
        }
        Iterator<JsonElement> it = gVar.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (next.isJsonObject() && next.getAsJsonObject().has("type") && TextUtils.equals(next.getAsJsonObject().get("type").getAsString(), "menu_item")) {
                it.remove();
            }
        }
    }

    private void f(Message message, boolean z, boolean z2, String str) {
        JsonObject info;
        JsonObject context = message.getLstMessage().getContext();
        if (z && context != null && context.has("update_type") && context.get("update_type").getAsInt() == 3) {
            if (h(message)) {
                if (!z2) {
                    str = com.xunmeng.pinduoduo.chat.mallsdk.impl.node.af.b(com.xunmeng.pinduoduo.chat.mallsdk.impl.node.af.a(com.aimi.android.common.auth.b.g(), message.getMsgId()));
                }
                if (!TextUtils.isEmpty(str)) {
                    LstMessage lstMessage = (LstMessage) com.xunmeng.pinduoduo.chat.api.foundation.f.a(str, LstMessage.class);
                    if (lstMessage.getType() == 0 && lstMessage.getSub_type() == -1 && (info = message.getLstMessage().getInfo()) != null && info.has("item_content")) {
                        g(info.getAsJsonArray("item_content"), true);
                        return;
                    }
                    return;
                }
                return;
            }
            JsonObject info2 = message.getLstMessage().getInfo();
            if (info2 != null && info2.has("item_content")) {
                g(info2.getAsJsonArray("item_content"), false);
            }
        }
    }

    private boolean h(Message message) {
        String ts = message.getLstMessage().getTs();
        if (!TextUtils.isEmpty(ts) && com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) < (com.xunmeng.pinduoduo.aop_defensor.h.d(ts) * 1000) + 300000) {
            return true;
        }
        return false;
    }

    public void a(View view, int i) {
        this.c = view.getContext();
        this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f0918f2);
        this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f0908ba);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.d, com.pushsdk.a.d);
    }

    public void b(Message message, int i, com.xunmeng.pinduoduo.chat.chatBiz.msgCardBiz.a.a aVar, View.OnClickListener onClickListener, boolean z, String str, boolean z2) {
        JsonObject info = message.getLstMessage().getInfo();
        f(message, z2, z, str);
        Map<String, String> e = com.xunmeng.pinduoduo.deprecated.chat.b.b.e(this.d, this.e, info, message, aVar, onClickListener, message.getLstMessage().getSourceId());
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.c).pageElSn(441849);
        for (String str2 : e.keySet()) {
            pageElSn.append(str2, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(e, str2));
        }
        pageElSn.impr().track();
    }
}
