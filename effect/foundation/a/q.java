package com.xunmeng.pinduoduo.effect.foundation.a;

import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class q implements com.xunmeng.effect_core_api.a {
    @Override // com.xunmeng.effect_core_api.a
    public <T> T a(String str, Class<T> cls) {
        return (T) JSONFormatUtils.fromJson(str, cls);
    }

    @Override // com.xunmeng.effect_core_api.a
    public <T> List<T> b(String str, Class<T> cls) {
        return JSONFormatUtils.fromJson2List(str, cls);
    }
}
