package com.xunmeng.pinduoduo.chat.foundation.legoFunction;

import android.content.Context;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import java.util.List;

/* loaded from: classes4.dex */
public final /* synthetic */ class cx implements com.xunmeng.pinduoduo.lego.service.a {
    static final com.xunmeng.pinduoduo.lego.service.a b = new cx();

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List list, Context context) {
        Object valueOf;
        valueOf = Boolean.valueOf(DateUtil.is24HourFormat());
        return valueOf;
    }

    private cx() {
    }
}
