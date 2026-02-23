package com.xunmeng.pinduoduo.lego.v8.component;

import com.facebook.yoga.YogaOverflow;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.component.f;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.LegoAbsoluteLayout;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class g extends m<LegoAbsoluteLayout, YogaFlexLayout.a> {
    private f.b e;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        public com.xunmeng.pinduoduo.lego.v8.component.a b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new g(cVar, node);
        }
    }

    private f.b f() {
        if (this.e == null) {
            this.e = new k(this);
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: b */
    public LegoAbsoluteLayout createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        return new LegoAbsoluteLayout(cVar.bI());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.m
    /* renamed from: c */
    public YogaFlexLayout.a g() {
        return new YogaFlexLayout.a(-2, -2);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return new a.b("View", 116);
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
                                if (i != 248) {
                                    if (i != 249) {
                                        switch (i) {
                                            case 215:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadow(aVar.dl);
                                                continue;
                                            case 216:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowOffsetX(aVar.dm);
                                                continue;
                                            case 217:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowOffsetY(aVar.dn);
                                                continue;
                                            case 218:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowBlurRadius(aVar.f8do);
                                                continue;
                                            case 219:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowColor(aVar.dp);
                                                continue;
                                        }
                                    }
                                } else {
                                    try {
                                        ((LegoAbsoluteLayout) this.mView).setMaskView(aVar.dS);
                                    } catch (Exception e) {
                                        ThrowableExtension.printStackTrace(e);
                                    }
                                }
                            } else {
                                ((LegoAbsoluteLayout) this.mView).setFilter(aVar.eT);
                            }
                        } else if (this.attr.ev != null && this.attr.ev.t != 7) {
                            ((LegoAbsoluteLayout) this.mView).setYogaScrollDelegate(new com.xunmeng.pinduoduo.lego.v8.yoga.c() { // from class: com.xunmeng.pinduoduo.lego.v8.component.g.1
                                @Override // com.xunmeng.pinduoduo.lego.v8.yoga.c
                                public boolean b(int i2) {
                                    try {
                                        return g.this.legoContext.cf().q(g.this.attr.ev, new Parser.Node(i2)).toBool();
                                    } catch (Exception e2) {
                                        ThrowableExtension.printStackTrace(e2);
                                        return false;
                                    }
                                }
                            });
                        } else {
                            ((LegoAbsoluteLayout) this.mView).setYogaScrollDelegate(null);
                        }
                    } else {
                        ((LegoAbsoluteLayout) this.mView).setClipPath(com.xunmeng.el.v8.function.m.c(aVar.dY, this.legoContext));
                    }
                } else {
                    f().a(aVar);
                }
            } else {
                ((LegoAbsoluteLayout) this.mView).setOverflow(aVar.aa);
            }
        }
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
                                if (i != 248) {
                                    if (i != 249) {
                                        switch (i) {
                                            case 215:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadow(null);
                                                continue;
                                            case 216:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowOffsetX(0);
                                                continue;
                                            case 217:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowOffsetY(0);
                                                continue;
                                            case 218:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowBlurRadius(0);
                                                continue;
                                            case 219:
                                                ((LegoAbsoluteLayout) this.mView).setBoxShadowColor(0);
                                                continue;
                                        }
                                    }
                                } else {
                                    ((LegoAbsoluteLayout) this.mView).setMaskView(null);
                                }
                            } else {
                                ((LegoAbsoluteLayout) this.mView).setFilter(null);
                            }
                        } else {
                            ((LegoAbsoluteLayout) this.mView).setYogaScrollDelegate(null);
                        }
                    } else {
                        ((LegoAbsoluteLayout) this.mView).setClipPath(null);
                    }
                } else {
                    f().b();
                }
            } else {
                ((LegoAbsoluteLayout) this.mView).setOverflow(YogaOverflow.VISIBLE);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.m
    /* renamed from: d */
    public YogaFlexLayout.a i(com.xunmeng.pinduoduo.lego.v8.component.a aVar) {
        if (aVar.getCacheLayoutParams() != null) {
            return aVar.getCacheLayoutParams();
        }
        return (YogaFlexLayout.a) super.i(aVar);
    }

    public g(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
