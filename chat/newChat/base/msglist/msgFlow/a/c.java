package com.xunmeng.pinduoduo.chat.newChat.base.msglist.msgFlow.a;

import com.xunmeng.pinduoduo.aop_defensor.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c {
    private Map<Integer, a<?, ?, ?>> d = new HashMap();
    private List<a<?, ?, ?>> e = new ArrayList();

    public <T> void a(int i, a<?, T, ?> aVar) {
        if (this.d.containsKey(Integer.valueOf(i))) {
            return;
        }
        l.I(this.d, Integer.valueOf(i), aVar);
        this.e.add(aVar);
    }

    public a<?, ?, ?> b(int i) {
        return (a) l.h(this.d, Integer.valueOf(i));
    }

    public List<a<?, ?, ?>> c() {
        return this.e;
    }
}
