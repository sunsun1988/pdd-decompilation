package com.xunmeng.pinduoduo.deprecated.chat.holder.shareholder.b;

import android.content.Context;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import java.util.List;

/* loaded from: classes4.dex */
public final /* synthetic */ class l implements com.xunmeng.pinduoduo.lego.service.a {
    static final com.xunmeng.pinduoduo.lego.service.a b = new l();

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List list, Context context) {
        Object valueOf;
        valueOf = Long.valueOf(TimeStamp.getRealLocalTimeV2() / 1000);
        return valueOf;
    }

    private l() {
    }
}
