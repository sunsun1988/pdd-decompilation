package com.xunmeng.pinduoduo.longlink;

import com.xunmeng.basiccomponent.titan.AbstractTitanInterface;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class TitanInterfaceImpl implements AbstractTitanInterface {
    @Override // com.xunmeng.basiccomponent.titan.AbstractTitanInterface
    public boolean enableCheckIpStackFromJava() {
        if (com.aimi.android.common.build.a.r) {
            return false;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.R("true", com.xunmeng.pinduoduo.e.i.b("ab_enable_pre_enableCheckIpStackFromJava_66400", "true"));
    }
}
