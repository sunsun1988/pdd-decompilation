package com.xunmeng.pinduoduo.chat.chatBiz.conversation.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    private Map<Integer, e<?, ?>> e = new HashMap();
    private List<e<?, ?>> f = new ArrayList();

    public <T> void a(int i, e<T, ?> eVar) {
        l.I(this.e, Integer.valueOf(i), eVar);
        this.f.add(eVar);
    }

    public int b(e<?, ?> eVar) {
        int indexOf = this.f.indexOf(eVar);
        if (indexOf == -1) {
            return -1;
        }
        return indexOf;
    }

    public e<?, ?> c(int i) {
        return (e) l.h(this.e, Integer.valueOf(i));
    }

    public List<e<?, ?>> d() {
        return this.f;
    }
}
