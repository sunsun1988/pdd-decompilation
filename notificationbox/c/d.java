package com.xunmeng.pinduoduo.notificationbox.c;

import android.content.Context;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import java.util.List;

/* loaded from: classes5.dex */
public final /* synthetic */ class d implements com.xunmeng.pinduoduo.lego.service.a {
    static final com.xunmeng.pinduoduo.lego.service.a b = new d();

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List list, Context context) {
        Object valueOf;
        valueOf = Boolean.valueOf(DateUtil.is24HourFormat());
        return valueOf;
    }

    private d() {
    }
}
