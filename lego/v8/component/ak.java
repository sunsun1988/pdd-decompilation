package com.xunmeng.pinduoduo.lego.v8.component;

import com.facebook.yoga.YogaOverflow;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.f;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.LegoVerticalScrollerView;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ak extends m<LegoVerticalScrollerView, YogaFlexLayout.a> {
    static a.b c = new a.b("NativeScrollView", 117);
    com.xunmeng.pinduoduo.lego.v8.parser.a b;
    private f.b q;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        public com.xunmeng.pinduoduo.lego.v8.component.a b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new ak(cVar, node);
        }
    }

    private f.b r() {
        if (this.q == null) {
            this.q = new k(this);
        }
        return this.q;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: d */
    public LegoVerticalScrollerView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        return new LegoVerticalScrollerView(cVar.bI());
    }

    public void f(int i, int i2) {
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.z(this.legoContext, i, this.legoContext.dc())));
            arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.z(this.legoContext, i2, this.legoContext.dc())));
            this.legoContext.cf().c.P(this.b.P, arrayList);
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.m, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int[] f;
        super.applyAttribute(aVar, acVar);
        this.b = aVar;
        if (aVar == null) {
            return;
        }
        for (int i : acVar.f()) {
            if (i != 37) {
                if (i != 48) {
                    if (i != 70) {
                        if (i == 115) {
                            ((LegoVerticalScrollerView) this.mView).setVerticalScrollBarEnabled(aVar.bp);
                        }
                    } else {
                        r().a(aVar);
                    }
                } else {
                    ((LegoVerticalScrollerView) this.mView).setOverFlow(aVar.aa);
                }
            } else {
                ((LegoVerticalScrollerView) this.mView).setOnScrollChangedListener(new com.xunmeng.pinduoduo.lego.v8.view.i() { // from class: com.xunmeng.pinduoduo.lego.v8.component.ak.1
                    @Override // com.xunmeng.pinduoduo.lego.v8.view.i
                    public void b(int i2, int i3, int i4, int i5) {
                        ak.this.f(i2, i3);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        int[] f;
        super.clearAttribute(acVar, acVar2);
        for (int i : acVar.f()) {
            if (i != 37) {
                if (i != 48) {
                    if (i != 70) {
                        if (i == 115) {
                            ((LegoVerticalScrollerView) this.mView).setVerticalScrollBarEnabled(true);
                        }
                    } else {
                        r().b();
                    }
                } else {
                    ((LegoVerticalScrollerView) this.mView).setOverFlow(YogaOverflow.HIDDEN);
                }
            } else {
                ((LegoVerticalScrollerView) this.mView).setOnScrollChangedListener(null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.m
    /* renamed from: e */
    public YogaFlexLayout.a g() {
        return f.e();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return c;
    }

    public ak(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
