package com.xunmeng.pinduoduo.lego.v8;

import android.content.Context;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.ILegoViewService;
import com.xunmeng.pinduoduo.lego.service.m;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoViewServiceImpl implements ILegoViewService {
    @Override // com.xunmeng.pinduoduo.lego.service.ILegoViewService
    public m ofBusiness(Context context, ILegoModuleService.Biz biz, String str) {
        return com.xunmeng.pinduoduo.lego.v8.view.c.b().c(context, biz, str);
    }
}
