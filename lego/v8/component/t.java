package com.xunmeng.pinduoduo.lego.v8.component;

import android.animation.Animator;
import android.text.TextUtils;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.airbnb.lottie.RenderMode;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.lego.v8.component.a;
import com.xunmeng.pinduoduo.lego.v8.node.Node;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class t extends com.xunmeng.pinduoduo.lego.v8.component.a<LottieAnimationView> implements q {
    public static String m = "LegoV8.Lottie";
    static a.b n = new a.b("lottie", 80);
    private b p;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a implements a.InterfaceC0700a {
        @Override // com.xunmeng.pinduoduo.lego.v8.component.a.InterfaceC0700a
        public com.xunmeng.pinduoduo.lego.v8.component.a b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
            return new t(cVar, node);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b implements Animator.AnimatorListener {
        private com.xunmeng.pinduoduo.lego.v8.core.c b;
        private Object c;

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            try {
                if (this.c == null) {
                    com.xunmeng.pinduoduo.lego.log.d.f(t.m, "onAnimationEnd node is null");
                    return;
                }
                com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.b;
                if (cVar != null && cVar.cf() != null) {
                    if (this.c instanceof Parser.Node) {
                        this.b.cf().r((Parser.Node) this.c);
                    } else {
                        this.b.cf().p((com.xunmeng.pinduoduo.m2.core.ah) this.c);
                    }
                }
                com.xunmeng.pinduoduo.lego.log.d.f(t.m, "onAnimationEnd");
            } catch (Exception e) {
                ThrowableExtension.printStackTrace(e);
            }
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            com.xunmeng.pinduoduo.lego.log.d.f(t.m, "onAnimationStart");
        }

        public b(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
            this.b = cVar;
        }

        public void a(Object obj) {
            this.c = obj;
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c extends b {
        private final LottieAnimationView b;

        public c(com.xunmeng.pinduoduo.lego.v8.core.c cVar, LottieAnimationView lottieAnimationView) {
            super(cVar);
            this.b = lottieAnimationView;
        }

        @Override // com.xunmeng.pinduoduo.lego.v8.component.t.b, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            super.onAnimationEnd(animator);
            LottieAnimationView lottieAnimationView = this.b;
            if (lottieAnimationView != null) {
                lottieAnimationView.removeAnimatorListener(this);
            }
        }
    }

    private void q(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        String str = m;
        com.xunmeng.pinduoduo.lego.log.d.f(str, "repeatMode: " + aVar.dL);
        int i = aVar.dL;
        if (i == 0) {
            ((LottieAnimationView) this.mView).setRepeatMode(1);
        } else if (i == 1) {
            ((LottieAnimationView) this.mView).setRepeatMode(2);
        }
    }

    private void r(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        String str = m;
        com.xunmeng.pinduoduo.lego.log.d.f(str, "renderMode: " + aVar.dM);
        int i = aVar.dM;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ((LottieAnimationView) this.mView).setRenderMode(RenderMode.SOFTWARE);
                    return;
                }
                return;
            }
            ((LottieAnimationView) this.mView).setRenderMode(RenderMode.HARDWARE);
            return;
        }
        ((LottieAnimationView) this.mView).setRenderMode(RenderMode.AUTOMATIC);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void a() {
        if (this.mView != 0) {
            ((LottieAnimationView) this.mView).playAnimation();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void b() {
        if (this.mView != 0) {
            ((LottieAnimationView) this.mView).pauseAnimation();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void c() {
        PLog.logI(m, "\u0005\u00073Nr", "0");
        if (this.mView != 0) {
            ((LottieAnimationView) this.mView).cancelAnimation();
            ((LottieAnimationView) this.mView).setFrame(0);
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void d() {
        if (this.mView != 0) {
            ((LottieAnimationView) this.mView).resumeAnimation();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public boolean e() {
        if (this.mView != 0) {
            return ((LottieAnimationView) this.mView).isAnimating();
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void f(String str) {
        PLog.logI(m, "\u0005\u00073N0", "0");
        s(str);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void g(int i, int i2, Object obj) {
        if (this.mView == 0) {
            return;
        }
        String str = m;
        com.xunmeng.pinduoduo.lego.log.d.f(str, "playWithFrameRange, startFrame=" + i + ", endFrame=" + i2);
        ((LottieAnimationView) this.mView).setMaxFrame(i2);
        ((LottieAnimationView) this.mView).setMinFrame(i);
        ((LottieAnimationView) this.mView).playAnimation();
        c cVar = new c(this.legoContext, (LottieAnimationView) this.mView);
        cVar.a(obj);
        ((LottieAnimationView) this.mView).addAnimatorListener(cVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void h(float f, float f2, Object obj) {
        if (this.mView == 0) {
            return;
        }
        String str = m;
        com.xunmeng.pinduoduo.lego.log.d.f(str, "playWithProgressRange, startProgress=" + f + ", endProgress=" + f2);
        ((LottieAnimationView) this.mView).setMaxProgress(f2 / 100.0f);
        ((LottieAnimationView) this.mView).setMinProgress(f / 100.0f);
        ((LottieAnimationView) this.mView).playAnimation();
        c cVar = new c(this.legoContext, (LottieAnimationView) this.mView);
        cVar.a(obj);
        ((LottieAnimationView) this.mView).addAnimatorListener(cVar);
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public float i() {
        if (this.mView != 0) {
            return ((LottieAnimationView) this.mView).getProgress() * 100.0f;
        }
        return 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public float j() {
        if (this.mView != 0) {
            return ((LottieAnimationView) this.mView).getMaxFrame();
        }
        return 0.0f;
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public void k() {
        PLog.logI(m, "\u0005\u00073Ns", "0");
        if (this.mView != 0) {
            ((LottieAnimationView) this.mView).invalidate();
        }
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.q
    public long l() {
        if (this.mView != 0) {
            return ((LottieAnimationView) this.mView).getDuration();
        }
        return 0L;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    /* renamed from: o */
    public LottieAnimationView createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        return new LottieAnimationView(cVar.bI());
    }

    public t(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        super(cVar, node);
        this.p = null;
    }

    private void s(String str) {
        boolean z;
        if (!TextUtils.isEmpty(str) && this.mView != 0) {
            try {
                if (str.startsWith("http")) {
                    ((LottieAnimationView) this.mView).setAnimationFromUrl(str);
                } else {
                    ((LottieAnimationView) this.mView).setAnimationFromJson(str, null);
                }
                return;
            } catch (Exception unused) {
                com.xunmeng.pinduoduo.lego.v8.utils.d bw = this.legoContext.bw();
                String str2 = m;
                bw.e(str2, "lego lottie animation data parse error: " + str);
                return;
            }
        }
        com.xunmeng.pinduoduo.lego.v8.utils.d bw2 = this.legoContext.bw();
        String str3 = m;
        StringBuilder sb = new StringBuilder();
        sb.append("animation data, urlOrData is null or mView is null: ");
        boolean z2 = true;
        if (str == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(", view=");
        if (this.mView != 0) {
            z2 = false;
        }
        sb.append(z2);
        bw2.e(str3, sb.toString());
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int i;
        super.applyAttribute(aVar, acVar);
        int[] f = acVar.f();
        int length = f.length;
        String str = null;
        boolean z = false;
        for (int i2 = 0; i2 < length; i2++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i2);
            if (b2 != 103) {
                if (b2 != 156) {
                    if (b2 != 202) {
                        if (b2 != 234) {
                            if (b2 != 238) {
                                if (b2 != 224) {
                                    if (b2 != 225) {
                                        switch (b2) {
                                            case 241:
                                                q(aVar);
                                                continue;
                                            case 242:
                                                r(aVar);
                                                continue;
                                            case 243:
                                                ((LottieAnimationView) this.mView).setScaleType(aVar.dN);
                                                String str2 = m;
                                                PLog.logI(str2, "set content mode: " + aVar.dN, "0");
                                                continue;
                                        }
                                    } else {
                                        ((LottieAnimationView) this.mView).setSpeed(aVar.dv);
                                    }
                                } else {
                                    str = aVar.du;
                                }
                            } else {
                                if (this.p == null) {
                                    this.p = new b(this.legoContext);
                                }
                                this.p.a(aVar.dI);
                            }
                        } else {
                            ((LottieAnimationView) this.mView).setImageAssetsFolder(aVar.dE);
                        }
                    } else {
                        LottieAnimationView lottieAnimationView = (LottieAnimationView) this.mView;
                        if (aVar.cY) {
                            i = Integer.MAX_VALUE;
                        } else {
                            i = 0;
                        }
                        lottieAnimationView.setRepeatCount(i);
                    }
                } else {
                    z = aVar.ce;
                }
            } else {
                ((LottieAnimationView) this.mView).setProgress((float) (com.xunmeng.pinduoduo.aop_defensor.p.e(aVar.bd) / 100.0d));
            }
        }
        ((LottieAnimationView) this.mView).removeAllAnimatorListeners();
        if (this.p != null) {
            ((LottieAnimationView) this.mView).addAnimatorListener(this.p);
        }
        if (!TextUtils.isEmpty(str)) {
            s(str);
        }
        if (z) {
            ((LottieAnimationView) this.mView).playAnimation();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2) {
        super.clearAttribute(acVar, acVar2);
        int[] f = acVar.f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            if (b2 != 103) {
                if (b2 != 202) {
                    if (b2 != 225) {
                        if (b2 != 234) {
                            if (b2 != 238) {
                                switch (b2) {
                                    case 241:
                                        ((LottieAnimationView) this.mView).setRepeatMode(1);
                                        continue;
                                    case 242:
                                        ((LottieAnimationView) this.mView).setRenderMode(RenderMode.AUTOMATIC);
                                        continue;
                                    case 243:
                                        ((LottieAnimationView) this.mView).setScaleType(ImageView.ScaleType.FIT_CENTER);
                                        continue;
                                }
                            } else {
                                b bVar = this.p;
                                if (bVar != null) {
                                    bVar.a(null);
                                }
                            }
                        } else {
                            ((LottieAnimationView) this.mView).setImageAssetsFolder(null);
                        }
                    } else {
                        ((LottieAnimationView) this.mView).setSpeed(1.0f);
                    }
                } else {
                    ((LottieAnimationView) this.mView).setRepeatCount(Integer.MAX_VALUE);
                }
            } else {
                ((LottieAnimationView) this.mView).setProgress(0.0f);
            }
        }
        ((LottieAnimationView) this.mView).removeAllAnimatorListeners();
    }

    @Override // com.xunmeng.pinduoduo.lego.v8.component.a
    protected a.b getNodeDescription() {
        return n;
    }
}
