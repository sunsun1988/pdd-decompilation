package com.xunmeng.pinduoduo.chat.titan;

import android.text.TextUtils;
import com.google.gson.JsonObject;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.push.TitanPushMessage;
import com.xunmeng.basiccomponent.titan.push.b;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.basekit.util.l;
import com.xunmeng.pinduoduo.chat.api.foundation.f;
import com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.d.t;
import com.xunmeng.pinduoduo.chat.foundation.utils.d;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.titan_annotations.TitanHandler;
import com.xunmeng.pinduoduo.titan_annotations.TitanPushProcess;

/* compiled from: Pdd */
@TitanHandler(biztypes = {10039}, pushMsgReceiveProc = {TitanPushProcess.MAIN}, pushProcBackUp = true)
/* loaded from: classes.dex */
public class ChatPushSyncHandler implements b {
    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void a(JsonObject jsonObject) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733O", "0");
        t.c(TimeStamp.getRealLocalTimeV2());
        t.a(f.e(jsonObject));
    }

    @Override // com.xunmeng.basiccomponent.titan.push.b
    public boolean handleMessage(TitanPushMessage titanPushMessage) {
        final JsonObject g;
        int q;
        String str = titanPushMessage.msgBody;
        PLog.logI(com.pushsdk.a.d, "\u0005\u000733f\u0005\u0007%d\u0005\u0007%d", "0", Integer.valueOf(titanPushMessage.bizType), Integer.valueOf(titanPushMessage.subBizType));
        if (!d.o()) {
            if (titanPushMessage.bizType == 10039) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000733g", "0");
                if (!TextUtils.isEmpty(str)) {
                    JsonObject jsonObject = (JsonObject) f.a(str, JsonObject.class);
                    if (l.q(jsonObject, "push_type") == 3 && ((q = l.q((g = l.g(jsonObject, "push_data")), "type")) == 93 || q == 94)) {
                        ThreadPool.getInstance().ioTask(ThreadBiz.Chat, "ChatPushSyncHandler#putIncoming", new Runnable(g) { // from class: com.xunmeng.pinduoduo.chat.titan.a

                            /* renamed from: a  reason: collision with root package name */
                            private final JsonObject f13024a;

                            @Override // java.lang.Runnable
                            public void run() {
                                ChatPushSyncHandler.a(this.f13024a);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f13024a = g;
                            }
                        });
                    }
                }
            }
        } else {
            com.xunmeng.pinduoduo.chat.api.foundation.t.a(90465, 21, 1);
            if (titanPushMessage.bizType == 10039) {
                com.xunmeng.pinduoduo.chat.chatBiz.voiceChat.c.a.a();
            }
            if (!TextUtils.isEmpty(str)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u000733i", "0");
                com.xunmeng.pinduoduo.chat.sync.messagesynchandler.a.b().i(str);
            }
        }
        return false;
    }
}
