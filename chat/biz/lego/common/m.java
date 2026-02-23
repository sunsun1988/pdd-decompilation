package com.xunmeng.pinduoduo.chat.biz.lego.common;

import android.content.Context;
import java.util.List;

/* loaded from: classes3.dex */
public final /* synthetic */ class m implements com.xunmeng.pinduoduo.lego.service.a {
    static final com.xunmeng.pinduoduo.lego.service.a b = new m();

    @Override // com.xunmeng.pinduoduo.lego.service.a
    public Object a(List list, Context context) {
        return ChatLegoFunctionRegister.aS(list, context);
    }

    private m() {
    }
}
