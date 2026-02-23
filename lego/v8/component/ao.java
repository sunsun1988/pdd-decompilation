package com.xunmeng.pinduoduo.lego.v8.component;

import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.list.LegoV8ListView;
import com.xunmeng.pinduoduo.lego.v8.list.recycler.LegoRecyclerListView;
import com.xunmeng.pinduoduo.lego.v8.node.Node;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ao extends am {
    static a.b y = new a.b("list", 86);

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public ao b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new ao(cVar, node);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.am, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        if (aVar == null) {
            return;
        }
        if (acVar.d(299) && (this.mView instanceof LegoRecyclerListView)) {
            ((LegoRecyclerListView) this.mView).setDisableNativeCache(aVar.eQ);
        }
        super.applyAttribute(aVar, acVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.am, com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: j */
    public LegoV8ListView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        LegoRecyclerListView legoRecyclerListView = new LegoRecyclerListView(cVar.bI());
        legoRecyclerListView.e(cVar, node);
        return legoRecyclerListView;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.am, com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        super.clearAttribute(acVar, acVar2);
        for (int i : acVar.f()) {
            if (i == 299 && (this.mView instanceof LegoRecyclerListView)) {
                ((LegoRecyclerListView) this.mView).setDisableNativeCache(false);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.am, com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return y;
    }

    public ao(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
