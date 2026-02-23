package com.xunmeng.pinduoduo.supplier;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.oaid.interfaces.message.Message0;
import com.xunmeng.pinduoduo.oaid.interfaces.mmkv.IMMKV;
import com.xunmeng.pinduoduo.oaid.proxy.DateUtils;
import com.xunmeng.pinduoduo.oaid.proxy.Logger;
import com.xunmeng.pinduoduo.oaid.proxy.MMKVCompat;
import com.xunmeng.pinduoduo.oaid.proxy.MessageCenter;
import com.xunmeng.pinduoduo.oaid.proxy.RuntimeInfo;
import com.xunmeng.pinduoduo.oaid.proxy.TimeStamp;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public abstract class b implements c {
    protected String e;
    protected volatile boolean f;

    /* JADX INFO: Access modifiers changed from: protected */
    public void g(String str) {
        a("OAID", str);
    }

    private void a(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        IMMKV module = MMKVCompat.module("identifier", true);
        if (RuntimeInfo.instance().isTitanProcess()) {
            module.putString(str, str2);
            Logger.i("Identifier", "get oaid not from main， oaid: %s", str2);
            return;
        }
        String string = module.getString(str);
        long j = module.getLong(str + "_update", 0L);
        long realLocalTimeV2 = TimeStamp.instance().getRealLocalTimeV2();
        if (l.R(str2, string) && DateUtils.instance().isSameDay(j, realLocalTimeV2)) {
            Logger.i("Identifier", "skip notify %s, value: %s", str, str2);
            return;
        }
        module.putString(str, str2);
        module.putLong(str + "_update", realLocalTimeV2);
        MessageCenter.instance().send(new Message0("message_oaid_complete"), true);
        Logger.i("Identifier", "notify %s complete, value: %s", str, str2);
    }

    public boolean h() {
        return this.f;
    }
}
