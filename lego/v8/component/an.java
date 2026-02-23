package com.xunmeng.pinduoduo.lego.v8.component;

import android.support.v4.view.ViewPager;
import android.view.View;
import com.facebook.yoga.YogaOverflow;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.viewPager.LegoViewPager;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class an extends com.xunmeng.pinduoduo.lego.v8.component.a<LegoViewPager> implements com.xunmeng.pinduoduo.lego.v8.view.c.a {
    static a.b d = new a.b("tabs", 82);
    com.xunmeng.pinduoduo.lego.v8.view.viewPager.a b;
    b c;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        /* renamed from: a */
        public an b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new an(cVar, node);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b implements ViewPager.OnPageChangeListener {

        /* renamed from: a  reason: collision with root package name */
        Parser.Node f16800a;
        Parser.Node b;
        Parser.Node c;
        com.xunmeng.pinduoduo.lego.v8.core.c d;
        View e;

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrollStateChanged(int i) {
            if (this.b != null) {
                try {
                    this.d.cf().q(this.b, new Parser.Node(i));
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageScrolled(int i, float f, int i2) {
            if (this.c != null) {
                int measuredWidth = (this.e.getMeasuredWidth() * i) + i2;
                try {
                    this.d.cf().q(this.c, new Parser.Node(com.xunmeng.pinduoduo.lego.v8.utils.b.z(this.d, measuredWidth, this.d.dc())));
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }

        @Override // android.support.v4.view.ViewPager.OnPageChangeListener
        public void onPageSelected(int i) {
            if (this.f16800a != null) {
                try {
                    this.d.cf().q(this.f16800a, new Parser.Node(i));
                } catch (Exception e) {
                    ThrowableExtension.printStackTrace(e);
                }
            }
        }

        public b(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
            this.d = cVar;
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.c.a
    public void e(int i, boolean z) {
        ((LegoViewPager) this.mView).setCurrentItem(i, z);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.view.c.a
    public void f(int i) {
        this.b.f(i);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: g */
    public LegoViewPager createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        LegoViewPager legoViewPager = new LegoViewPager(cVar.bI());
        this.b = new com.xunmeng.pinduoduo.lego.v8.view.viewPager.a(cVar);
        b bVar = new b(cVar);
        this.c = bVar;
        bVar.e = legoViewPager;
        legoViewPager.addOnPageChangeListener(this.c);
        legoViewPager.setAdapter(this.b);
        return legoViewPager;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int[] f;
        boolean z;
        super.applyAttribute(aVar, acVar);
        for (int i : acVar.f()) {
            if (i != 37) {
                if (i != 48) {
                    if (i != 118) {
                        if (i != 329) {
                            switch (i) {
                                case 227:
                                    this.b.d(aVar.dx);
                                    continue;
                                case 228:
                                    this.b.b(aVar.dy);
                                    continue;
                                case 229:
                                    this.c.f16800a = aVar.dz;
                                    continue;
                                case 230:
                                    ((LegoViewPager) this.mView).setDisableScroll(aVar.dA);
                                    continue;
                                case 231:
                                    ((LegoViewPager) this.mView).setCurrentItem(aVar.dB);
                                    continue;
                            }
                        } else {
                            this.b.c(aVar.fu);
                        }
                    } else {
                        this.c.b = aVar.bs;
                    }
                } else {
                    LegoViewPager legoViewPager = (LegoViewPager) this.mView;
                    if (aVar.aa == YogaOverflow.HIDDEN) {
                        z = true;
                    } else {
                        z = false;
                    }
                    legoViewPager.setClipChildren(z);
                }
            } else {
                this.c.c = aVar.P;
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
                    if (i != 118) {
                        if (i != 329) {
                            switch (i) {
                                case 227:
                                    this.b.d(0);
                                    continue;
                                case 228:
                                    this.b.b(null);
                                    continue;
                                case 229:
                                    this.c.f16800a = null;
                                    continue;
                                case 230:
                                    ((LegoViewPager) this.mView).setDisableScroll(false);
                                    continue;
                                case 231:
                                    ((LegoViewPager) this.mView).setCurrentItem(0);
                                    continue;
                            }
                        } else {
                            this.b.c(null);
                        }
                    } else {
                        this.c.b = null;
                    }
                } else {
                    ((LegoViewPager) this.mView).setClipChildren(true);
                }
            } else {
                this.c.c = null;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return d;
    }

    public an(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
    }
}
