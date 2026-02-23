package com.xunmeng.pinduoduo.lego.v8.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaWrap;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.f;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.parser.Orientation;
import com.xunmeng.pinduoduo.lego.v8.view.LegoHorizontalScrollView;
import com.xunmeng.pinduoduo.lego.v8.view.LegoVerticalScrollerView;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class as extends m<ViewGroup, YogaFlexLayout.a> {
    static a.b c = new a.b("scroll", 298);
    com.xunmeng.pinduoduo.lego.v8.parser.a b;
    private FrameLayout s;
    private YogaLayoutV8 t;
    private f.b u;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public as b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new as(cVar, node);
        }
    }

    private f.b v() {
        if (this.u == null) {
            this.u = new k(this);
        }
        return this.u;
    }

    private FrameLayout w() {
        if (this.s == null) {
            com.xunmeng.pinduoduo.lego.v8.parser.a aVar = this.b;
            if (aVar != null && aVar.aX != null && this.b.aX != Orientation.V) {
                LegoHorizontalScrollView legoHorizontalScrollView = new LegoHorizontalScrollView(this.legoContext.bI());
                this.s = legoHorizontalScrollView;
                legoHorizontalScrollView.setVerticalScrollBarEnabled(false);
                com.xunmeng.pinduoduo.lego.v8.parser.a aVar2 = this.b;
                if (aVar2 != null) {
                    this.s.setHorizontalScrollBarEnabled(aVar2.bp);
                    ((LegoHorizontalScrollView) this.s).setOverFlow(this.b.aa);
                }
                com.xunmeng.pinduoduo.lego.v8.parser.a aVar3 = this.b;
                if (aVar3 != null && aVar3.P != null) {
                    ((LegoHorizontalScrollView) this.s).setOnScrollChangedListener(new com.xunmeng.pinduoduo.lego.v8.view.i() { // from class: com.xunmeng.pinduoduo.lego.v8.component.as.2
                        @Override // com.xunmeng.pinduoduo.lego.v8.view.i
                        public void b(int i, int i2, int i3, int i4) {
                            as.this.q(i, i2);
                        }
                    });
                }
                this.s.addView(this.t, new ViewGroup.LayoutParams(-2, -1));
            } else {
                LegoVerticalScrollerView legoVerticalScrollerView = new LegoVerticalScrollerView(this.legoContext.bI());
                this.s = legoVerticalScrollerView;
                legoVerticalScrollerView.setHorizontalScrollBarEnabled(false);
                com.xunmeng.pinduoduo.lego.v8.parser.a aVar4 = this.b;
                if (aVar4 != null) {
                    this.s.setVerticalScrollBarEnabled(aVar4.bp);
                    ((LegoVerticalScrollerView) this.s).setOverFlow(this.b.aa);
                }
                com.xunmeng.pinduoduo.lego.v8.parser.a aVar5 = this.b;
                if (aVar5 != null && aVar5.P != null) {
                    ((LegoVerticalScrollerView) this.s).setOnScrollChangedListener(new com.xunmeng.pinduoduo.lego.v8.view.i() { // from class: com.xunmeng.pinduoduo.lego.v8.component.as.1
                        @Override // com.xunmeng.pinduoduo.lego.v8.view.i
                        public void b(int i, int i2, int i3, int i4) {
                            as.this.q(i, i2);
                        }
                    });
                }
                this.s.addView(this.t, new ViewGroup.LayoutParams(-1, -2));
            }
        }
        return this.s;
    }

    private void x() {
        ViewGroup.LayoutParams layoutParams;
        YogaLayoutV8 yogaLayoutV8 = this.t;
        for (int i = 0; i < yogaLayoutV8.getChildCount(); i++) {
            View childAt = yogaLayoutV8.getChildAt(i);
            if (!(childAt instanceof YogaFlexLayout) && (layoutParams = childAt.getLayoutParams()) != null && (layoutParams.width < 0 || layoutParams.height < 0)) {
                yogaLayoutV8.P(childAt);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.m, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int[] f;
        this.b = aVar;
        if (aVar == null) {
            return;
        }
        if (this.s == null) {
            w();
            this.mView = this.s;
        }
        super.applyAttribute(aVar, acVar);
        YogaLayoutV8 yogaLayoutV8 = this.t;
        for (int i : acVar.f()) {
            if (i != 48) {
                if (i != 70) {
                    if (i != 97) {
                        if (i != 171) {
                            if (i != 50) {
                                if (i != 51) {
                                    switch (i) {
                                        case TDnsSourceType.kDSourceWhite /* 32 */:
                                            yogaLayoutV8.setFlexDirection(aVar.K);
                                            continue;
                                        case 33:
                                            yogaLayoutV8.setAlignItems(aVar.L);
                                            continue;
                                        case 34:
                                            yogaLayoutV8.setJustifyContent(aVar.M);
                                            continue;
                                    }
                                } else {
                                    yogaLayoutV8.setAlignContent(aVar.ad);
                                }
                            } else {
                                yogaLayoutV8.setWrap(aVar.ac);
                            }
                        } else if (this.mView instanceof LegoVerticalScrollerView) {
                            ((LegoVerticalScrollerView) this.mView).setScrollable(aVar.ct);
                        } else if (this.mView instanceof LegoHorizontalScrollView) {
                            ((LegoHorizontalScrollView) this.mView).setScrollable(aVar.ct);
                        }
                    } else if (aVar.aX == Orientation.V) {
                        yogaLayoutV8.setFlexDirection(YogaFlexDirection.COLUMN);
                    } else if (aVar.aX == Orientation.H) {
                        yogaLayoutV8.setFlexDirection(YogaFlexDirection.ROW);
                    }
                } else {
                    v().a(aVar);
                }
            } else {
                yogaLayoutV8.setOverflow(aVar.aa);
            }
        }
        x();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: f */
    public FrameLayout getView() {
        if (this.s == null) {
            w();
        }
        return this.s;
    }

    public void q(int i, int i2) {
        if (this.legoContext.da() && this.legoContext.aw()) {
            try {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.z(this.legoContext, i, this.legoContext.dc())));
                arrayList.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.z(this.legoContext, i2, this.legoContext.dc())));
                this.legoContext.cf().c.P(this.b.P, arrayList);
                return;
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
                return;
            }
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.x(this.legoContext, i)));
            arrayList2.add(new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.x(this.legoContext, i2)));
            this.legoContext.cf().c.P(this.b.P, arrayList2);
        } catch (Exception e2) {
            ThrowableExtension.printStackTrace(e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: r */
    public FrameLayout createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        this.t = new YogaLayoutV8(cVar.bI());
        return new FrameLayout(cVar.bI());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        int[] f;
        super.clearAttribute(acVar, acVar2);
        FrameLayout frameLayout = this.s;
        if (frameLayout != null) {
            frameLayout.setVerticalScrollBarEnabled(true);
            this.s.setHorizontalScrollBarEnabled(true);
            FrameLayout frameLayout2 = this.s;
            if (frameLayout2 instanceof LegoVerticalScrollerView) {
                ((LegoVerticalScrollerView) frameLayout2).setOverFlow(YogaOverflow.HIDDEN);
            } else if (frameLayout2 instanceof LegoHorizontalScrollView) {
                ((LegoHorizontalScrollView) frameLayout2).setOverFlow(YogaOverflow.HIDDEN);
            }
        }
        YogaLayoutV8 yogaLayoutV8 = this.t;
        for (int i : acVar.f()) {
            if (i != 48) {
                if (i != 70) {
                    if (i != 97) {
                        if (i != 171) {
                            if (i != 50) {
                                if (i != 51) {
                                    switch (i) {
                                        case TDnsSourceType.kDSourceWhite /* 32 */:
                                            yogaLayoutV8.setFlexDirection(YogaFlexDirection.COLUMN);
                                            continue;
                                        case 33:
                                            yogaLayoutV8.setAlignItems(YogaAlign.STRETCH);
                                            continue;
                                        case 34:
                                            yogaLayoutV8.setJustifyContent(YogaJustify.FLEX_START);
                                            continue;
                                    }
                                } else {
                                    yogaLayoutV8.setAlignContent(YogaAlign.FLEX_START);
                                }
                            } else {
                                yogaLayoutV8.setWrap(YogaWrap.NO_WRAP);
                            }
                        } else if (this.mView instanceof LegoVerticalScrollerView) {
                            ((LegoVerticalScrollerView) this.mView).setScrollable(true);
                        } else if (this.mView instanceof LegoHorizontalScrollView) {
                            ((LegoHorizontalScrollView) this.mView).setScrollable(true);
                        }
                    } else {
                        yogaLayoutV8.setFlexDirection(YogaFlexDirection.COLUMN);
                    }
                } else {
                    v().b();
                }
            } else {
                yogaLayoutV8.setOverflow(YogaOverflow.HIDDEN);
            }
        }
        x();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.m
    /* renamed from: d */
    public YogaFlexLayout.a i(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        YogaFlexLayout.a aVar2 = (YogaFlexLayout.a) super.i(aVar);
        aVar2.f(aVar.getCacheLayoutParams());
        return aVar2;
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

    @Override // com.xunmeng.pinduoduo.lego.v8.component.m
    ViewGroup p() {
        return this.t;
    }

    public as(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
