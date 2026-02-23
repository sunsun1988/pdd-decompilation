package com.xunmeng.pinduoduo.lego.v8.list.recycler;

import android.content.Context;
import android.util.AttributeSet;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView;
import com.xunmeng.pinduoduo.lego.v8.list.l;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class LegoRecyclerListView extends LegoV8ListView {
    @Override // com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView
    protected l g(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        return new b(cVar);
    }

    public void setDisableNativeCache(boolean z) {
        if (this.f16909a instanceof b) {
            ((b) this.f16909a).D(z);
        }
    }

    public LegoRecyclerListView(Context context) {
        super(context);
    }

    public LegoRecyclerListView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public LegoRecyclerListView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
