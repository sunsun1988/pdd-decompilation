package com.xunmeng.pinduoduo.pisces.model;

import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d implements b {
    c b = new c();
    i c;

    @Override // com.xunmeng.pinduoduo.pisces.model.b
    public List<MediaEntity> a(int i) {
        return com.xunmeng.pinduoduo.pisces.d.g.c(this.b.a(i), this.c.a(i));
    }

    public d(long j) {
        this.c = new i(j);
    }
}
