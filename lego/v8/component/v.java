package com.xunmeng.pinduoduo.lego.v8.component;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.LegoNestedScrollContainer;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v extends f implements com.xunmeng.pinduoduo.m2.m2function.l {
    static a.b q = new a.b("nestScroll", 120);
    private static String u = "NestedScrollComponent";
    private Parser.Node v;
    private com.xunmeng.pinduoduo.widget.nested.a.c w;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public v b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new v(cVar, node);
        }
    }

    private void x() {
        WeakReference<com.xunmeng.pinduoduo.lego.v8.component.a> aD = this.legoContext.aD();
        if (aD != null && aD.get() == this) {
            this.legoContext.bF();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.f
    /* renamed from: r */
    public LegoNestedScrollContainer f(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        return new LegoNestedScrollContainer(cVar.bI());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void t(int i, int i2, int i3, int i4) {
        if (this.v == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.z(this.legoContext, i, this.legoContext.dc())));
        arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.z(this.legoContext, i2, this.legoContext.dc())));
        try {
            this.legoContext.cf().c.P(this.v, arrayList);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.f, com.xunmeng.pinduoduo.lego.v8.component.m, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int[] f;
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        for (int i : acVar.f()) {
            if (i != 37) {
                if (i == 125) {
                    if (aVar.bz) {
                        this.legoContext.bE(this);
                    } else {
                        x();
                    }
                }
            } else {
                T view = getView();
                if (view instanceof LegoNestedScrollContainer) {
                    LegoNestedScrollContainer legoNestedScrollContainer = (LegoNestedScrollContainer) view;
                    this.v = this.attr.P;
                    if (this.w == null) {
                        com.xunmeng.pinduoduo.widget.nested.a.c cVar = new com.xunmeng.pinduoduo.widget.nested.a.c(this) { // from class: com.xunmeng.pinduoduo.lego.v8.component.w

                            /* renamed from: a  reason: collision with root package name */
                            private final v f16824a;

                            @Override // com.xunmeng.pinduoduo.widget.nested.a.c
                            public void onScrollChanged(int i2, int i3, int i4, int i5) {
                                this.f16824a.t(i2, i3, i4, i5);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f16824a = this;
                            }
                        };
                        this.w = cVar;
                        legoNestedScrollContainer.G(cVar);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.f, com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        int[] f;
        super.clearAttribute(acVar, acVar2);
        for (int i : acVar.f()) {
            if (i != 37) {
                if (i == 125) {
                    x();
                }
            } else {
                this.v = null;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.f, com.xunmeng.pinduoduo.lego.v8.component.m
    /* renamed from: d */
    public YogaFlexLayout.a g() {
        return e();
    }

    @Override // com.xunmeng.pinduoduo.m2.m2function.l
    public void s(int i, int i2, boolean z) {
        ((YogaFlexLayout) getView()).scrollTo(i, i2);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.f, com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return q;
    }

    public v(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
