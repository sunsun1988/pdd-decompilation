package com.xunmeng.pinduoduo.oaid.a;

import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.oaid.interfaces.IDateUtils;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c implements IDateUtils {
    @Override // com.xunmeng.pinduoduo.oaid.interfaces.IDateUtils
    public boolean isSameDay(long j, long j2) {
        return DateUtil.isSameDay(j, j2);
    }
}
