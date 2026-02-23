package com.xunmeng.pinduoduo.lego.v8.core;

import com.aimi.android.common.callback.ICommonCallBack;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class n implements ICommonCallBack {

    /* renamed from: a  reason: collision with root package name */
    private com.xunmeng.el.v8.core.a f16853a;
    private Object b;

    @Override // com.aimi.android.common.callback.ICommonCallBack
    public void invoke(int i, Object obj) {
        Object obj2;
        try {
            com.xunmeng.el.v8.core.a aVar = this.f16853a;
            if (aVar != null && (obj2 = this.b) != null) {
                if (obj2 instanceof Parser.Node) {
                    aVar.s((Parser.Node) obj2, null);
                } else if (obj2 instanceof com.xunmeng.pinduoduo.m2.core.ah) {
                    aVar.x((com.xunmeng.pinduoduo.m2.core.ah) obj2, null);
                }
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    public n(com.xunmeng.el.v8.core.a aVar, Object obj) {
        this.f16853a = aVar;
        this.b = obj;
    }
}
