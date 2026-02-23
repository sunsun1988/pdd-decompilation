package com.xunmeng.pinduoduo.address.lbs.a;

import android.text.TextUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static int f6083a = 1;
    public static int b = 2;
    private static volatile a h;
    public b c;
    public int d;
    public MessageReceiver e = new MessageReceiver() { // from class: com.xunmeng.pinduoduo.address.lbs.a.a.1
        @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
        public void onReceive(Message0 message0) {
            if (TextUtils.equals(message0.name, BotMessageConstants.APP_GO_TO_FRONT)) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00071NB\u0005\u0007%s", "0", Integer.valueOf(a.this.d));
                if (a.this.c != null) {
                    a.this.c.F(a.this.d);
                }
                a.this.c = null;
                MessageCenter.getInstance().unregister(a.this.e);
            }
        }
    };

    public static a f() {
        if (h == null) {
            synchronized (a.class) {
                if (h == null) {
                    h = new a();
                }
            }
        }
        return h;
    }

    public void g(b bVar, int i, String str) {
        this.c = bVar;
        this.d = i;
        MessageCenter.getInstance().register(this.e, BotMessageConstants.APP_GO_TO_FRONT);
    }
}
