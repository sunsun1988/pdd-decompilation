package com.xunmeng.pinduoduo.lego.v8.component;

import com.facebook.yoga.YogaOverflow;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.f;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.LegoHorizontalScrollView;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ai extends m<LegoHorizontalScrollView, YogaFlexLayout.a> {
    static a.b c = new a.b("NativeHorizontalScrollView", 117);
    com.xunmeng.pinduoduo.lego.v8.parser.a b;
    private f.b q;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        public com.xunmeng.pinduoduo.lego.v8.component.a b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new ai(cVar, node);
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
    public LegoHorizontalScrollView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        return new LegoHorizontalScrollView(cVar.bI());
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
                            ((LegoHorizontalScrollView) this.mView).setHorizontalScrollBarEnabled(aVar.bp);
                        }
                    } else {
                        r().a(aVar);
                    }
                } else {
                    ((LegoHorizontalScrollView) this.mView).setOverFlow(aVar.aa);
                }
            } else {
                ((LegoHorizontalScrollView) this.mView).setOnScrollChangedListener(new com.xunmeng.pinduoduo.lego.v8.view.i() { // from class: com.xunmeng.pinduoduo.lego.v8.component.ai.1
                    @Override // com.xunmeng.pinduoduo.lego.v8.view.i
                    public void b(int i2, int i3, int i4, int i5) {
                        ai.this.f(i2, i3);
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
                            ((LegoHorizontalScrollView) this.mView).setHorizontalScrollBarEnabled(true);
                        }
                    } else {
                        r().b();
                    }
                } else {
                    ((LegoHorizontalScrollView) this.mView).setOverFlow(YogaOverflow.HIDDEN);
                }
            } else {
                ((LegoHorizontalScrollView) this.mView).setOnScrollChangedListener(null);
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

    public ai(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
