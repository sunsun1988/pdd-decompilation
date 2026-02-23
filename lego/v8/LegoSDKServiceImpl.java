package com.xunmeng.pinduoduo.lego.v8;

import android.content.Context;
import com.xunmeng.pinduoduo.lego.service.ILegoModuleService;
import com.xunmeng.pinduoduo.lego.service.l;
import com.xunmeng.pinduoduo.lego.v8.utils.k;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoSDKServiceImpl implements ILegoModuleService {
    @Override // com.xunmeng.pinduoduo.lego.service.ILegoModuleService
    public boolean isM1Template(String str) {
        if (str != null && str.startsWith("(")) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoModuleService
    public boolean checkAvailable() {
        return com.xunmeng.pinduoduo.lego.v8.yoga.b.a();
    }

    @Override // com.xunmeng.pinduoduo.lego.service.ILegoModuleService
    public l ofBusiness(Context context, ILegoModuleService.Biz biz, String str) {
        long a2 = k.a();
        c cVar = new c(context, biz, str);
        cVar.o(k.a() - a2);
        return cVar;
    }
}
