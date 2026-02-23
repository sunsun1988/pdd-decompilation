package com.xunmeng.pinduoduo.lego.v8.component;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.yoga.YogaAlign;
import com.facebook.yoga.YogaFlexDirection;
import com.facebook.yoga.YogaJustify;
import com.facebook.yoga.YogaOverflow;
import com.facebook.yoga.YogaWrap;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends m<YogaFlexLayout, YogaFlexLayout.a> {
    static a.b b = new a.b("yoga", 4);
    private b q;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        public com.xunmeng.pinduoduo.lego.v8.component.a b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new f(cVar, node);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(com.xunmeng.pinduoduo.lego.v8.parser.a aVar);

        void b();
    }

    private void s() {
        ViewGroup.LayoutParams layoutParams;
        for (int i = 0; i < ((YogaFlexLayout) this.mView).getChildCount(); i++) {
            View childAt = ((YogaFlexLayout) this.mView).getChildAt(i);
            if (!(childAt instanceof YogaFlexLayout) && (layoutParams = childAt.getLayoutParams()) != null && (layoutParams.width < 0 || layoutParams.height < 0)) {
                ((YogaFlexLayout) this.mView).P(childAt);
            }
        }
    }

    public static YogaFlexLayout.a e() {
        return new YogaFlexLayout.a(-2, -2);
    }

    private b r() {
        if (this.q == null) {
            this.q = new k(this);
        }
        return this.q;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.m, com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int[] f;
        super.applyAttribute(aVar, acVar);
        if (aVar == null) {
            return;
        }
        for (int i : acVar.f()) {
            if (i != 48) {
                if (i != 70) {
                    if (i != 254) {
                        if (i != 277) {
                            if (i != 302) {
                                if (i != 50) {
                                    if (i != 51) {
                                        if (i != 248) {
                                            if (i != 249) {
                                                switch (i) {
                                                    case TDnsSourceType.kDSourceWhite /* 32 */:
                                                        ((YogaFlexLayout) this.mView).setFlexDirection(aVar.K);
                                                        continue;
                                                    case 33:
                                                        ((YogaFlexLayout) this.mView).setAlignItems(aVar.L);
                                                        continue;
                                                    case 34:
                                                        ((YogaFlexLayout) this.mView).setJustifyContent(aVar.M);
                                                        continue;
                                                    default:
                                                        switch (i) {
                                                            case 215:
                                                                ((YogaFlexLayout) this.mView).setBoxShadow(aVar.dl);
                                                                continue;
                                                            case 216:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowOffsetX(aVar.dm);
                                                                continue;
                                                            case 217:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowOffsetY(aVar.dn);
                                                                continue;
                                                            case 218:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowBlurRadius(aVar.f8do);
                                                                continue;
                                                            case 219:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowColor(aVar.dp);
                                                                continue;
                                                                continue;
                                                        }
                                                }
                                            }
                                        } else {
                                            try {
                                                ((YogaFlexLayout) this.mView).setMaskView(aVar.dS);
                                            } catch (Exception e) {
                                                ThrowableExtension.printStackTrace(e);
                                            }
                                        }
                                    } else {
                                        ((YogaFlexLayout) this.mView).setAlignContent(aVar.ad);
                                    }
                                } else {
                                    ((YogaFlexLayout) this.mView).setWrap(aVar.ac);
                                }
                            } else {
                                ((YogaFlexLayout) this.mView).setFilter(aVar.eT);
                            }
                        } else if (this.attr.ev != null && this.attr.ev.t != 7) {
                            ((YogaFlexLayout) this.mView).setYogaScrollDelegate(new com.xunmeng.pinduoduo.lego.v8.yoga.c() { // from class: com.xunmeng.pinduoduo.lego.v8.component.f.1
                                @Override // com.xunmeng.pinduoduo.lego.v8.yoga.c
                                public boolean b(int i2) {
                                    try {
                                        return f.this.legoContext.cf().q(f.this.attr.ev, new Parser.Node(i2)).toBool();
                                    } catch (Exception e2) {
                                        ThrowableExtension.printStackTrace(e2);
                                        return false;
                                    }
                                }
                            });
                        } else {
                            ((YogaFlexLayout) this.mView).setYogaScrollDelegate(null);
                        }
                    } else {
                        ((YogaFlexLayout) this.mView).setClipPath(com.xunmeng.el.v8.function.m.c(aVar.dY, this.legoContext));
                    }
                } else {
                    r().a(aVar);
                }
            } else {
                ((YogaFlexLayout) this.mView).setOverflow(aVar.aa);
            }
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.m
    /* renamed from: c */
    public YogaFlexLayout.a i(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        if (aVar.getCacheLayoutParams() != null) {
            return aVar.getCacheLayoutParams();
        }
        return (YogaFlexLayout.a) super.i(aVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        int[] f;
        super.clearAttribute(acVar, acVar2);
        for (int i : acVar.f()) {
            if (i != 48) {
                if (i != 70) {
                    if (i != 254) {
                        if (i != 277) {
                            if (i != 302) {
                                if (i != 50) {
                                    if (i != 51) {
                                        if (i != 248) {
                                            if (i != 249) {
                                                switch (i) {
                                                    case TDnsSourceType.kDSourceWhite /* 32 */:
                                                        ((YogaFlexLayout) this.mView).setFlexDirection(YogaFlexDirection.ROW);
                                                        continue;
                                                    case 33:
                                                        ((YogaFlexLayout) this.mView).setAlignItems(YogaAlign.STRETCH);
                                                        continue;
                                                    case 34:
                                                        ((YogaFlexLayout) this.mView).setJustifyContent(YogaJustify.FLEX_START);
                                                        continue;
                                                    default:
                                                        switch (i) {
                                                            case 215:
                                                                ((YogaFlexLayout) this.mView).setBoxShadow(null);
                                                                continue;
                                                            case 216:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowOffsetX(0);
                                                                continue;
                                                            case 217:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowOffsetY(0);
                                                                continue;
                                                            case 218:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowBlurRadius(0);
                                                                continue;
                                                            case 219:
                                                                ((YogaFlexLayout) this.mView).setBoxShadowColor(0);
                                                                continue;
                                                                continue;
                                                        }
                                                }
                                            }
                                        } else {
                                            ((YogaFlexLayout) this.mView).setMaskView(null);
                                        }
                                    } else {
                                        ((YogaFlexLayout) this.mView).setAlignContent(YogaAlign.STRETCH);
                                    }
                                } else {
                                    ((YogaFlexLayout) this.mView).setWrap(YogaWrap.NO_WRAP);
                                }
                            } else {
                                ((YogaFlexLayout) this.mView).setFilter(null);
                            }
                        } else {
                            ((YogaFlexLayout) this.mView).setYogaScrollDelegate(null);
                        }
                    } else {
                        ((YogaFlexLayout) this.mView).setClipPath(null);
                    }
                } else {
                    r().b();
                }
            } else {
                ((YogaFlexLayout) this.mView).setOverflow(YogaOverflow.VISIBLE);
            }
        }
        s();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.m
    /* renamed from: d */
    public YogaFlexLayout.a g() {
        return e();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: f */
    public YogaFlexLayout createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        if (isEnableUseComponentViewPool()) {
            return com.xunmeng.pinduoduo.lego.v8.c.b.p().z(cVar);
        }
        return new YogaLayoutV8(cVar.bI());
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return b;
    }

    public f(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
