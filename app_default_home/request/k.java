package com.xunmeng.pinduoduo.app_default_home.request;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_dynamic_view.b.c;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class k implements com.xunmeng.pinduoduo.app_dynamic_view.b.c {
    private final PDDFragment d;
    private final List<c.a> e = new ArrayList();

    @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.c
    public JSONObject a(Object obj) {
        PDDFragment pDDFragment = this.d;
        if (pDDFragment instanceof com.xunmeng.pinduoduo.app_default_home.i) {
            return ((com.xunmeng.pinduoduo.app_default_home.i) pDDFragment).S(obj);
        }
        return null;
    }

    @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.c
    public void b(c.a aVar) {
        if (aVar != null && !this.e.contains(aVar)) {
            this.e.add(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_dynamic_view.b.c
    public void c(JSONObject jSONObject) {
        Iterator V = l.V(this.e);
        while (V.hasNext()) {
            c.a aVar = (c.a) V.next();
            if (aVar != null) {
                aVar.a(jSONObject);
            }
        }
    }

    public k(PDDFragment pDDFragment) {
        this.d = pDDFragment;
    }
}
