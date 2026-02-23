package com.xunmeng.pinduoduo.search.f;

import com.xunmeng.pinduoduo.app_search_common.entity.MidHintEntity;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private MidHintEntity g;
    private com.xunmeng.pinduoduo.search.f.a.a h;

    public int e() {
        MidHintEntity midHintEntity = this.g;
        if (midHintEntity != null) {
            return midHintEntity.getPos();
        }
        com.xunmeng.pinduoduo.search.f.a.a aVar = this.h;
        if (aVar != null) {
            return aVar.d();
        }
        return 0;
    }

    public boolean f() {
        MidHintEntity midHintEntity = this.g;
        if (midHintEntity != null) {
            return midHintEntity.needCalculateRemixPos();
        }
        com.xunmeng.pinduoduo.search.f.a.a aVar = this.h;
        if (aVar != null) {
            return aVar.i();
        }
        return true;
    }

    public void b(com.xunmeng.pinduoduo.search.f.a.a aVar) {
        this.h = aVar;
    }

    public void d(MidHintEntity midHintEntity) {
        this.g = midHintEntity;
    }

    public com.xunmeng.pinduoduo.search.f.a.a a() {
        return this.h;
    }

    public MidHintEntity c() {
        return this.g;
    }
}
