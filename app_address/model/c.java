package com.xunmeng.pinduoduo.app_address.model;

import android.text.TextUtils;
import com.google.gson.reflect.TypeToken;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.entity.AddressEntity;
import com.xunmeng.pinduoduo.interfaces.IRegionService;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class c extends com.xunmeng.pinduoduo.av.a<String, List<Object>> {
    private IRegionService.a d;
    private final String e;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    /* renamed from: a */
    public List<Object> b(String[] strArr) {
        String str;
        boolean z;
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Y0", "0");
        try {
            str = com.aimi.android.common.util.c.f1119a.get(this.e);
        } catch (Exception e) {
            Logger.e("AddressReadTask", "DISK_CACHE get failed !", e);
            str = null;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Y1", "0");
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            try {
                arrayList = (ArrayList) JSONFormatUtils.getGson().fromJson(str, new TypeToken<ArrayList<AddressEntity>>() { // from class: com.xunmeng.pinduoduo.app_address.model.c_0$1
                }.getType());
            } catch (Exception e2) {
                Logger.e("AddressReadTask", "fromJson failed ! response:" + str, e2);
            }
            z = true;
        } else {
            z = false;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00071Y9", "0");
        return Arrays.asList(arrayList, Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.av.a
    /* renamed from: c */
    public void g(List<Object> list) {
        if (list != null && l.u(list) == 2 && this.d != null) {
            Logger.logI(com.pushsdk.a.d, "\u0005\u00071YC", "0");
            this.d.onSuccess((ArrayList) l.y(list, 0), p.g((Boolean) l.y(list, 1)));
            return;
        }
        Logger.logI("AddressReadTask", "onTaskResult callback " + this.d, "0");
    }

    public c(IRegionService.a aVar, String str) {
        super(str);
        this.d = aVar;
        this.e = str;
    }
}
