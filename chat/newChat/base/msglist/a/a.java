package com.xunmeng.pinduoduo.chat.newChat.base.msglist.a;

import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.chat.api.foundation.o;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.chat.api.foundation.a {
    private Map<String, String> d = new ConcurrentHashMap();

    public static a a() {
        return (a) o.a(a.class);
    }

    public void b(String str, String str2) {
        if (this.d.containsKey(str)) {
            Message0 message0 = new Message0();
            message0.name = "finish_this_fragment";
            try {
                message0.payload.put("finish_this_fragment_hashcode", l.h(this.d, str));
            } catch (JSONException e) {
                PLog.logE("ChatFragmentStackManager", e.getMessage(), "0");
            }
            MessageCenter.getInstance().send(message0);
            this.d.remove(str);
        }
        l.I(this.d, str, str2);
    }

    public void c(String str) {
        this.d.remove(str);
    }

    private a() {
    }

    @Override // com.xunmeng.pinduoduo.chat.api.foundation.a
    public void l() {
        super.l();
    }
}
