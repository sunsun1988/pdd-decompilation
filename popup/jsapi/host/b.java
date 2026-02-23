package com.xunmeng.pinduoduo.popup.jsapi.host;

import com.aimi.android.common.callback.ICommonCallBack;
import com.xunmeng.pinduoduo.popup.container.c;
import com.xunmeng.pinduoduo.popup.container.m;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b implements c.a {
    private ICommonCallBack<JSONObject> d;

    @Override // com.xunmeng.pinduoduo.popup.container.c.a
    public void a(c cVar, com.xunmeng.pinduoduo.popup.container.b bVar) {
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("type", "add");
        aVar.e("layer", m.a(bVar));
        this.d.invoke(0, aVar.f());
    }

    @Override // com.xunmeng.pinduoduo.popup.container.c.a
    public void b(c cVar, com.xunmeng.pinduoduo.popup.container.b bVar) {
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("type", "remove");
        aVar.e("layer", m.a(bVar));
        this.d.invoke(0, aVar.f());
    }

    @Override // com.xunmeng.pinduoduo.popup.container.c.a
    public void c(c cVar, com.xunmeng.pinduoduo.popup.container.b bVar) {
        com.xunmeng.pinduoduo.m.a aVar = new com.xunmeng.pinduoduo.m.a();
        aVar.a("type", "update");
        aVar.e("layer", m.a(bVar));
        this.d.invoke(0, aVar.f());
    }

    public b(ICommonCallBack<JSONObject> iCommonCallBack) {
        this.d = iCommonCallBack;
    }
}
