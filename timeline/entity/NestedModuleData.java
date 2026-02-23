package com.xunmeng.pinduoduo.timeline.entity;

import com.xunmeng.pinduoduo.arch.foundation.a.c;
import com.xunmeng.pinduoduo.social.common.r.a;
import java.util.ArrayList;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class NestedModuleData {
    private List<NestedItem> item;
    private int modulePos;
    private int moduleType;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ NestedItem lambda$new$0$NestedModuleData(int i, Object obj) {
        return new NestedItem(i, obj);
    }

    public void clearItem() {
        List<NestedItem> list = this.item;
        if (list != null) {
            list.clear();
        }
    }

    public <T> NestedModuleData(int i, final int i2, List<T> list) {
        ArrayList arrayList = new ArrayList();
        this.item = arrayList;
        this.modulePos = i;
        this.moduleType = i2;
        arrayList.addAll(a.b.h(list).m(new c(i2) { // from class: com.xunmeng.pinduoduo.timeline.entity.NestedModuleData$$Lambda$0
            private final int arg$1;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
            public Object apply(Object obj) {
                return NestedModuleData.lambda$new$0$NestedModuleData(this.arg$1, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.arg$1 = i2;
            }
        }).j());
    }

    public void setItem(List<NestedItem> list) {
        this.item = list;
    }

    public void setModulePos(int i) {
        this.modulePos = i;
    }

    public void setModuleType(int i) {
        this.moduleType = i;
    }

    public List<NestedItem> getItem() {
        return this.item;
    }

    public int getModulePos() {
        return this.modulePos;
    }

    public int getModuleType() {
        return this.moduleType;
    }
}
