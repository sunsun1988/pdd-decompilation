package com.xunmeng.pinduoduo.home.base.e;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends b {
    private MessageReceiver g;

    public a() {
        super("HomePageReadyIdleTaskHandler", false);
        this.g = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.home.base.e.a.1
            @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
            public void onReceive(Message0 message0) {
                String str = message0.name;
                PLog.logI("HomePageReadyIdleTaskHandler", "onReceive:" + str, "0");
                a.this.d();
                a.this.b();
            }
        };
        if (com.xunmeng.pinduoduo.home.base.f.a.b().c()) {
            d();
        } else {
            MessageCenter.getInstance().register(this.g, "msg_home_page_ready");
        }
    }
}
