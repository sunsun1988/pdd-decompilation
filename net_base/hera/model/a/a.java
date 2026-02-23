package com.xunmeng.pinduoduo.net_base.hera.model.a;

import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public String f18287a = com.pushsdk.a.d;
    public String b = com.pushsdk.a.d;
    public String c = com.pushsdk.a.d;
    public List<String> d = new ArrayList();
    public List<String> e = new ArrayList();
    public String f = com.pushsdk.a.d;

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer("MultiActiveInfo{");
        stringBuffer.append("shardKey='");
        stringBuffer.append(this.f18287a);
        stringBuffer.append('\'');
        stringBuffer.append(", shardValue='");
        stringBuffer.append(this.b);
        stringBuffer.append('\'');
        stringBuffer.append(", BizUnit='");
        stringBuffer.append(this.c);
        stringBuffer.append('\'');
        stringBuffer.append(", preLoadBizList='");
        stringBuffer.append(this.d);
        stringBuffer.append('\'');
        stringBuffer.append('}');
        return stringBuffer.toString();
    }
}
