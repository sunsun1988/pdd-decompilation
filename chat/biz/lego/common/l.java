package com.xunmeng.pinduoduo.chat.biz.lego.common;

import android.content.Context;
import java.util.List;

/* loaded from: classes3.dex */
public final /* synthetic */ class l implements com.xunmeng.pinduoduo.lego.service.a {
    static final com.xunmeng.pinduoduo.lego.service.a b = new l();

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List list, Context context) {
        return ChatLegoFunctionRegister.af(list, context);
    }

    private l() {
    }
}
