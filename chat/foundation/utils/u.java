package com.xunmeng.pinduoduo.chat.foundation.utils;

import android.content.Context;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.LstMessage;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.model.Message;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.model.MConversation;
import com.xunmeng.pinduoduo.deprecated.chat.entity.LogisticsMessage;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class u {
    public static void a(final Context context, final Message message, final boolean z, final boolean z2) {
        final boolean z3;
        final String content = message.getLstMessage().getContent();
        LstMessage lstMessage = message.getLstMessage();
        if (!(lstMessage instanceof LogisticsMessage) && !com.xunmeng.pinduoduo.aop_defensor.l.R(MConversation.getOfficialMallId(), lstMessage.getMallId())) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (content != null) {
            final HashMap<String, String> hashMap = new HashMap<String, String>(content, message, z2, z3, z) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.DoubleClickHelper$1
                final /* synthetic */ boolean val$enableLogistics;
                final /* synthetic */ boolean val$isUnSupportMsg;
                final /* synthetic */ Message val$item;
                final /* synthetic */ boolean val$matchOutSideLink;
                final /* synthetic */ String val$text;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.val$text = content;
                    this.val$item = message;
                    this.val$matchOutSideLink = z2;
                    this.val$enableLogistics = z3;
                    this.val$isUnSupportMsg = z;
                    put(PayChannel.IconContentVO.TYPE_TEXT, content);
                    put("item", com.xunmeng.pinduoduo.chat.api.foundation.f.e(message));
                    put("matchOutSideLink", String.valueOf(z2));
                    put("enableLogistics", String.valueOf(z3));
                    put("isUnSupportMsg", String.valueOf(z));
                }
            };
            ThreadPool.getInstance().getMainHandler(ThreadBiz.Chat).postDelayed("DoubleClickHelper#messageZoomIn", new Runnable(context, hashMap) { // from class: com.xunmeng.pinduoduo.chat.foundation.utils.v

                /* renamed from: a  reason: collision with root package name */
                private final Context f11386a;
                private final Map b;

                @Override // java.lang.Runnable
                public void run() {
                    RouterService.getInstance().go(new com.xunmeng.pinduoduo.api_router.interfaces.d(this.f11386a, "pdd_chat_message_zoom_in.html").s(new JSONObject(this.b)));
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f11386a = context;
                    this.b = hashMap;
                }
            }, 50L);
        }
    }
}
