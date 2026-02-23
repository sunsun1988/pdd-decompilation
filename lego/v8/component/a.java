package com.xunmeng.pinduoduo.lego.v8.component;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.basiccomponent.titan.jni.DataStructure.TDnsSourceType;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pdd_av_foundation.pddvideocapturekitapi.base.VideoShootType;
import com.xunmeng.pinduoduo.chat.api.entity.chat.ImageAction;
import com.xunmeng.pinduoduo.lego.v8.node.Node;
import com.xunmeng.pinduoduo.lego.v8.view.LegoAbsoluteLayout;
import com.xunmeng.pinduoduo.lego.v8.view.yoga.YogaFlexLayout;
import com.xunmeng.pinduoduo.lego.v8.yoga.YogaLayoutV8;
import com.xunmeng.pinduoduo.social.common.SocialConsts;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Properties;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.json.JSONObject;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a<T extends View> {

    /* renamed from: a  reason: collision with root package name */
    private static final float f16778a = (float) (Math.pow(2.0d, 53.0d) - 1.0d);
    private static final float b = (float) Math.sqrt(5.0d);
    protected com.xunmeng.pinduoduo.lego.v8.parser.a attr;
    private String d;
    protected JSONObject data;
    private JSONObject e;
    private String f;
    public Drawable fgBak;
    private int g;
    public boolean h;
    private c j;
    protected com.xunmeng.pinduoduo.lego.v8.core.c legoContext;
    protected YogaFlexLayout.a mCacheForCreate;
    m mParent;
    protected T mView;
    protected Node originNode;
    protected View.OnLayoutChangeListener pivotXSetter;
    protected View.OnLayoutChangeListener pivotYSetter;
    List<a> mChildren = new ArrayList();
    private boolean i = false;
    private boolean l = true;
    public final af k = new af(this);

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.lego.v8.component.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0700a {
        a b(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c implements ViewTreeObserver.OnDrawListener {

        /* renamed from: a  reason: collision with root package name */
        public Parser.Node f16781a;
        public boolean b;
        private WeakReference<com.xunmeng.pinduoduo.lego.v8.core.c> c;

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            WeakReference<com.xunmeng.pinduoduo.lego.v8.core.c> weakReference;
            com.xunmeng.pinduoduo.lego.v8.core.c cVar;
            if (!this.b) {
                this.b = true;
                if (this.f16781a != null && (weakReference = this.c) != null && (cVar = weakReference.get()) != null) {
                    try {
                        cVar.cf().k(this.f16781a, new JSONObject());
                    } catch (Exception e) {
                        ThrowableExtension.printStackTrace(e);
                    }
                }
            }
        }

        public c(com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
            this.c = new WeakReference<>(cVar);
        }
    }

    protected boolean clearTrack() {
        this.e = null;
        this.f = null;
        this.g = 0;
        return true;
    }

    protected boolean clearZIndex() {
        this.h = false;
        if (getParent() != null) {
            getParent().m();
            return true;
        }
        return true;
    }

    protected abstract T createView(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node);

    protected int getChildComponentIndex(a aVar) {
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.mChildren); i++) {
            if (((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.mChildren, i)) == aVar) {
                return i;
            }
        }
        return -1;
    }

    protected abstract b getNodeDescription();

    protected boolean handleZIndex(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        this.h = true;
        if (getParent() != null) {
            getParent().m();
        }
        return true;
    }

    public void replaceWith(List<a> list) {
        before(list, false);
        removeSelfFromParent();
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        String f16780a;
        int b;

        public b(String str, int i) {
            this.f16780a = str;
            this.b = i;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    static class d {

        /* renamed from: a  reason: collision with root package name */
        float f16782a;
        float b;

        public static boolean c(d dVar, d dVar2, int i) {
            if (dVar != null && dVar2 != null) {
                float f = i;
                if (Math.abs(dVar.f16782a - dVar2.f16782a) >= f && Math.abs(dVar.b - dVar2.b) >= f) {
                    return false;
                }
            }
            return true;
        }

        public d(float f, float f2) {
            this.f16782a = f;
            this.b = f2;
        }
    }

    private static float a(float[] fArr, int i, float f) {
        if (fArr != null && fArr.length > i) {
            return com.xunmeng.pinduoduo.aop_defensor.l.d(fArr, i);
        }
        return f;
    }

    private Drawable a(Drawable drawable, com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        int i;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        int i2;
        float[] fArr = new float[8];
        float f17 = 0.0f;
        if (aVar.fO.d(57)) {
            f = aVar.aj;
        } else {
            f = 0.0f;
        }
        int i3 = 0;
        fArr[0] = f;
        if (aVar.fO.d(57)) {
            f2 = aVar.aj;
        } else {
            f2 = 0.0f;
        }
        boolean z = true;
        fArr[1] = f2;
        if (aVar.fO.d(58)) {
            f3 = aVar.ak;
        } else {
            f3 = 0.0f;
        }
        fArr[2] = f3;
        if (aVar.fO.d(58)) {
            f4 = aVar.ak;
        } else {
            f4 = 0.0f;
        }
        fArr[3] = f4;
        if (aVar.fO.d(60)) {
            f5 = aVar.am;
        } else {
            f5 = 0.0f;
        }
        fArr[4] = f5;
        if (aVar.fO.d(60)) {
            f6 = aVar.am;
        } else {
            f6 = 0.0f;
        }
        fArr[5] = f6;
        if (aVar.fO.d(59)) {
            f7 = aVar.al;
        } else {
            f7 = 0.0f;
        }
        fArr[6] = f7;
        if (aVar.fO.d(59)) {
            f8 = aVar.al;
        } else {
            f8 = 0.0f;
        }
        fArr[7] = f8;
        z = (aVar.fO.d(330) && aVar.fv == 1) ? false : false;
        if (z && aVar.fO.d(331)) {
            f9 = aVar.fw;
        } else {
            f9 = 0.0f;
        }
        if (z && aVar.fO.d(332)) {
            f10 = aVar.fx;
        } else {
            f10 = 0.0f;
        }
        if (drawable instanceof GradientDrawable) {
            GradientDrawable gradientDrawable = (GradientDrawable) drawable;
            gradientDrawable.setCornerRadii(fArr);
            if (aVar.fO.d(56)) {
                i2 = aVar.ai;
            } else {
                i2 = 0;
            }
            if (aVar.fO.d(55)) {
                i3 = aVar.ah;
            }
            gradientDrawable.setStroke(i2, i3, f9, f10);
        } else if (drawable instanceof com.xunmeng.pinduoduo.lego.v8.view.g) {
            com.xunmeng.pinduoduo.lego.v8.view.g gVar = (com.xunmeng.pinduoduo.lego.v8.view.g) drawable;
            gVar.e(fArr);
            if (aVar.fO.d(56)) {
                i = aVar.ai;
            } else {
                i = 0;
            }
            if (aVar.fO.d(55)) {
                i3 = aVar.ah;
            }
            gVar.d(i, i3, f9, f10);
        }
        T t = this.mView;
        if (t instanceof YogaLayoutV8) {
            YogaLayoutV8 yogaLayoutV8 = (YogaLayoutV8) t;
            if (aVar.fO.d(57)) {
                f14 = aVar.aj;
            } else {
                f14 = 0.0f;
            }
            if (aVar.fO.d(58)) {
                f15 = aVar.ak;
            } else {
                f15 = 0.0f;
            }
            if (aVar.fO.d(59)) {
                f16 = aVar.al;
            } else {
                f16 = 0.0f;
            }
            if (aVar.fO.d(60)) {
                f17 = aVar.am;
            }
            yogaLayoutV8.ai(f14, f15, f16, f17);
        } else if (t instanceof LegoAbsoluteLayout) {
            LegoAbsoluteLayout legoAbsoluteLayout = (LegoAbsoluteLayout) t;
            if (aVar.fO.d(57)) {
                f11 = aVar.aj;
            } else {
                f11 = 0.0f;
            }
            if (aVar.fO.d(58)) {
                f12 = aVar.ak;
            } else {
                f12 = 0.0f;
            }
            if (aVar.fO.d(59)) {
                f13 = aVar.al;
            } else {
                f13 = 0.0f;
            }
            if (aVar.fO.d(60)) {
                f17 = aVar.am;
            }
            legoAbsoluteLayout.f(f11, f12, f13, f17);
        }
        return drawable;
    }

    private GradientDrawable.Orientation a(int i) {
        if (i != 0) {
            if (i != 45) {
                if (i != 90) {
                    if (i != 135) {
                        if (i != 180) {
                            if (i != 225) {
                                if (i != 270) {
                                    if (i != 315) {
                                        return GradientDrawable.Orientation.BOTTOM_TOP;
                                    }
                                    return GradientDrawable.Orientation.BR_TL;
                                }
                                return GradientDrawable.Orientation.RIGHT_LEFT;
                            }
                            return GradientDrawable.Orientation.TR_BL;
                        }
                        return GradientDrawable.Orientation.TOP_BOTTOM;
                    }
                    return GradientDrawable.Orientation.TL_BR;
                }
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            return GradientDrawable.Orientation.BL_TR;
        }
        return GradientDrawable.Orientation.BOTTOM_TOP;
    }

    private String a(String str, JSONObject jSONObject) {
        if (str == null) {
            if (jSONObject != null) {
                return jSONObject.toString();
            }
            return null;
        }
        return str;
    }

    private void a() {
        if (Build.VERSION.SDK_INT >= 16 && this.j != null) {
            this.mView.getViewTreeObserver().removeOnDrawListener(this.j);
            this.j = null;
        }
    }

    private void a(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (Build.VERSION.SDK_INT >= 16) {
            if (this.j == null) {
                this.j = new c(this.legoContext);
                this.mView.getViewTreeObserver().addOnDrawListener(this.j);
            }
            this.j.f16781a = aVar.fd;
            this.j.b = false;
        }
    }

    private boolean a(Parser.Node node, Parser.Node node2, Parser.Node node3, Parser.Node node4) {
        if (node == null && node2 == null && node3 == null && node4 == null) {
            return false;
        }
        return true;
    }

    private void b(int i) {
        View.OnLayoutChangeListener onLayoutChangeListener;
        View.OnLayoutChangeListener onLayoutChangeListener2;
        if ((i & 1) != 0 && (onLayoutChangeListener2 = this.pivotXSetter) != null) {
            this.mView.removeOnLayoutChangeListener(onLayoutChangeListener2);
        }
        if ((i & 2) != 0 && (onLayoutChangeListener = this.pivotYSetter) != null) {
            this.mView.removeOnLayoutChangeListener(onLayoutChangeListener);
        }
    }

    private boolean b() {
        if (Build.VERSION.SDK_INT >= 16) {
            this.mView.setBackground(null);
        } else {
            this.mView.setBackgroundDrawable(null);
        }
        clearPadding();
        return true;
    }

    private boolean b(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (aVar.fO.d(221) && aVar.fO.d(222)) {
            com.xunmeng.pinduoduo.lego.v8.view.g gVar = new com.xunmeng.pinduoduo.lego.v8.view.g();
            gVar.c(aVar.dq);
            gVar.a(aVar.dr);
            gVar.b(aVar.ds);
            a(gVar, aVar);
            setBackgroundDrawable(gVar);
            return true;
        }
        return true;
    }

    private void c() {
        JSONObject jSONObject;
        if (this.e == null) {
            try {
                if (this.f != null) {
                    jSONObject = new JSONObject(this.f);
                } else {
                    jSONObject = null;
                }
                this.e = jSONObject;
            } catch (Exception unused) {
            }
        }
    }

    private void c(int i) {
        if ((i & 1) != 0) {
            if (this.pivotXSetter == null) {
                this.pivotXSetter = new View.OnLayoutChangeListener(this) { // from class: com.xunmeng.pinduoduo.lego.v8.component.c

                    /* renamed from: a  reason: collision with root package name */
                    private final a f16809a;

                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        this.f16809a.lambda$addPivotSetter$1$BaseComponent(view, i2, i3, i4, i5, i6, i7, i8, i9);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16809a = this;
                    }
                };
            }
            this.mView.addOnLayoutChangeListener(this.pivotXSetter);
        }
        if ((i & 2) != 0) {
            if (this.pivotYSetter == null) {
                this.pivotYSetter = new View.OnLayoutChangeListener(this) { // from class: com.xunmeng.pinduoduo.lego.v8.component.d

                    /* renamed from: a  reason: collision with root package name */
                    private final a f16810a;

                    @Override // android.view.View.OnLayoutChangeListener
                    public void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        this.f16810a.lambda$addPivotSetter$2$BaseComponent(view, i2, i3, i4, i5, i6, i7, i8, i9);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f16810a = this;
                    }
                };
            }
            this.mView.addOnLayoutChangeListener(this.pivotYSetter);
        }
    }

    private void d() {
        com.xunmeng.pinduoduo.lego.log.d.f("BaseComponent", "不支持声明式动画");
    }

    protected static boolean hasBackgroundColor(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        return acVar.d(16);
    }

    protected static boolean hasBorder(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        if (!acVar.d(55) && !acVar.d(56) && !acVar.d(57) && !acVar.d(58) && !acVar.d(59) && !acVar.d(60)) {
            return false;
        }
        return true;
    }

    protected static boolean hasGradient(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        if (!acVar.d(67) && !acVar.d(68) && !acVar.d(69)) {
            return false;
        }
        return true;
    }

    protected static boolean hasLinearGradient(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        if (!acVar.d(220) && !acVar.d(221) && !acVar.d(222)) {
            return false;
        }
        return true;
    }

    public void applyAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        boolean z;
        YogaFlexLayout.a e;
        boolean z2;
        int[] iArr;
        int i;
        if (aVar == null) {
            return;
        }
        if (this.mView.getLayoutParams() != null) {
            z = true;
        } else {
            z = false;
        }
        if (z && (this.mView.getLayoutParams() instanceof YogaFlexLayout.a)) {
            e = (YogaFlexLayout.a) this.mView.getLayoutParams();
        } else {
            e = f.e();
            this.mCacheForCreate = e;
        }
        int[] f = acVar.f();
        int length = f.length;
        int i2 = 0;
        boolean z3 = false;
        boolean z4 = false;
        boolean z5 = false;
        boolean z6 = false;
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        boolean z10 = false;
        boolean z11 = false;
        while (i2 < length) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i2);
            if (b2 != 35) {
                if (b2 == 206) {
                    iArr = f;
                    i = length;
                    if (!z9) {
                        z9 = handleOnClick(aVar);
                    }
                } else if (b2 == 271) {
                    iArr = f;
                    i = length;
                    this.mView.setContentDescription(aVar.ep);
                } else if (b2 != 308) {
                    if (b2 != 312) {
                        if (b2 != 64) {
                            if (b2 != 65) {
                                iArr = f;
                                if (b2 != 239) {
                                    if (b2 == 240) {
                                        i = length;
                                        this.mView.setTag(Integer.valueOf(aVar.dK));
                                        this.mView.setTag(com.xunmeng.pinduoduo.lego.dependency.a.g().A(), String.valueOf(aVar.dK));
                                    } else {
                                        switch (b2) {
                                            case 0:
                                            case 1:
                                                i = length;
                                                if (!z3) {
                                                    z3 = handleTrack(aVar);
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 2:
                                                i = length;
                                                e.c(55, aVar.g);
                                                e.width = (int) aVar.g;
                                                z11 = true;
                                                break;
                                            case 3:
                                                i = length;
                                                e.e(55, aVar.h + "%");
                                                z11 = true;
                                                break;
                                            case 4:
                                                i = length;
                                                e.c(32, aVar.i);
                                                z11 = true;
                                                break;
                                            case 5:
                                                i = length;
                                                if (aVar.j == Float.MAX_VALUE) {
                                                    break;
                                                } else {
                                                    e.e(32, aVar.j + "%");
                                                    z11 = true;
                                                    break;
                                                }
                                            case 6:
                                                i = length;
                                                this.mView.setMinimumWidth((int) aVar.k);
                                                e.c(34, aVar.k);
                                                z11 = true;
                                                break;
                                            case 7:
                                                i = length;
                                                if (aVar.l == Float.MIN_VALUE) {
                                                    break;
                                                } else {
                                                    e.e(34, aVar.l + "%");
                                                    z11 = true;
                                                    break;
                                                }
                                            case 8:
                                                i = length;
                                                e.c(20, aVar.m);
                                                e.height = (int) aVar.m;
                                                z11 = true;
                                                break;
                                            case 9:
                                                i = length;
                                                e.e(20, aVar.n + "%");
                                                z11 = true;
                                                break;
                                            case 10:
                                                i = length;
                                                e.c(31, aVar.o);
                                                z11 = true;
                                                break;
                                            case 11:
                                                i = length;
                                                if (aVar.p == Float.MAX_VALUE) {
                                                    break;
                                                } else {
                                                    e.e(31, aVar.p + "%");
                                                    z11 = true;
                                                    break;
                                                }
                                            case 12:
                                                i = length;
                                                e.c(33, aVar.q);
                                                z11 = true;
                                                break;
                                            case 13:
                                                i = length;
                                                if (aVar.r == Float.MIN_VALUE) {
                                                    break;
                                                } else {
                                                    e.e(33, aVar.r + "%");
                                                    z11 = true;
                                                    break;
                                                }
                                            case 14:
                                                i = length;
                                                com.xunmeng.pinduoduo.aop_defensor.l.T(this.mView, aVar.s);
                                                z11 = true;
                                                break;
                                            case 15:
                                                i = length;
                                                this.mView.setAlpha(aVar.t);
                                                break;
                                            case 16:
                                                i = length;
                                                z4 |= handleBackground(aVar);
                                                break;
                                            case 17:
                                                i = length;
                                                e.c(26, aVar.v);
                                                z11 = true;
                                                break;
                                            case 18:
                                                i = length;
                                                e.c(29, aVar.w);
                                                z11 = true;
                                                break;
                                            case 19:
                                                i = length;
                                                e.c(27, aVar.x);
                                                z11 = true;
                                                break;
                                            case 20:
                                                i = length;
                                                e.c(23, aVar.y);
                                                z11 = true;
                                                break;
                                            case VideoShootType.GenerateOncePublishVideoByNative /* 21 */:
                                            case VideoShootType.VideoShootTypeMixVideoAndPhoto /* 22 */:
                                            case VideoShootType.VideoRecordMealByLego /* 23 */:
                                            case VideoShootType.VideoShootTypeMusicAlbum /* 24 */:
                                                i = length;
                                                if (!z5) {
                                                    z5 = handlePadding(aVar);
                                                    z11 = true;
                                                    break;
                                                } else {
                                                    break;
                                                }
                                            case 25:
                                                i = length;
                                                e.c(53, aVar.D.intValue());
                                                z11 = true;
                                                break;
                                            case 26:
                                                i = length;
                                                if (aVar.E == -2.14748365E9f) {
                                                    break;
                                                } else {
                                                    e.c(52, aVar.E);
                                                    z11 = true;
                                                    break;
                                                }
                                            case ImageAction.TYPE_SERVICE_PROGRESS /* 27 */:
                                                i = length;
                                                if (aVar.F == -2.14748365E9f) {
                                                    break;
                                                } else {
                                                    e.c(49, aVar.F);
                                                    z11 = true;
                                                    break;
                                                }
                                            case 28:
                                                i = length;
                                                if (aVar.G == -2.14748365E9f) {
                                                    break;
                                                } else {
                                                    e.c(46, aVar.G);
                                                    z11 = true;
                                                    break;
                                                }
                                            case 29:
                                                i = length;
                                                if (aVar.H == -2.14748365E9f) {
                                                    break;
                                                } else {
                                                    e.c(50, aVar.H);
                                                    z11 = true;
                                                    break;
                                                }
                                            case SocialConsts.IUgcType.MOOD /* 30 */:
                                                i = length;
                                                e.c(18, a(aVar.I, 0, 0.0f));
                                                e.c(19, a(aVar.I, 1, 1.0f));
                                                float a2 = a(aVar.I, 2, -1.0f);
                                                if (a2 != -1.0f) {
                                                    e.c(16, a2);
                                                }
                                                z11 = true;
                                                break;
                                            case 31:
                                                e.c(2, aVar.J.intValue());
                                                i = length;
                                                z11 = true;
                                                break;
                                            default:
                                                switch (b2) {
                                                    case SocialConsts.IUgcType.TOPIC /* 55 */:
                                                    case 56:
                                                    case 57:
                                                    case 58:
                                                    case 59:
                                                    case 60:
                                                        if (!z4) {
                                                            z4 = handleBorder(aVar);
                                                        }
                                                        i = length;
                                                        break;
                                                    default:
                                                        switch (b2) {
                                                            case 67:
                                                            case 68:
                                                            case 69:
                                                                if (!z7) {
                                                                    z7 = handleGradient(aVar);
                                                                    z4 |= z7;
                                                                }
                                                                i = length;
                                                                break;
                                                            default:
                                                                switch (b2) {
                                                                    case 71:
                                                                        if (!com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.ax)) {
                                                                            e.e(26, aVar.ax + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 72:
                                                                        if (!com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.ay)) {
                                                                            e.e(29, aVar.ay + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 73:
                                                                        if (!com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.az)) {
                                                                            e.e(27, aVar.az + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 74:
                                                                        if (!com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.aA)) {
                                                                            e.e(23, aVar.aA + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 75:
                                                                        if ((this instanceof f) && !com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.aB)) {
                                                                            e.e(40, aVar.aB + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 76:
                                                                        if ((this instanceof f) && !com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.aC)) {
                                                                            e.e(43, aVar.aC + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case SocialConsts.IUgcType.FRIEND_ASSIST_COUPON /* 77 */:
                                                                        if ((this instanceof f) && !com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.aD)) {
                                                                            e.e(41, aVar.aD + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 78:
                                                                        if ((this instanceof f) && !com.xunmeng.pinduoduo.lego.v8.utils.g.a(aVar.aE)) {
                                                                            e.e(37, aVar.aE + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 79:
                                                                        if (aVar.aF != Float.MIN_VALUE) {
                                                                            e.e(52, aVar.aF + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 80:
                                                                        if (aVar.aG != Float.MIN_VALUE) {
                                                                            e.e(49, aVar.aG + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 81:
                                                                        if (aVar.aH != Float.MIN_VALUE) {
                                                                            e.e(46, aVar.aH + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 82:
                                                                        if (aVar.aI != Float.MIN_VALUE) {
                                                                            e.e(50, aVar.aI + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case 83:
                                                                        if (aVar.aJ > 0.0f) {
                                                                            e.c(3, aVar.aJ);
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    case SocialConsts.IUgcType.COLLECT_LIKES /* 84 */:
                                                                        setTransform(aVar);
                                                                        i = length;
                                                                        break;
                                                                    case 85:
                                                                        if (aVar.aL != Float.MIN_VALUE) {
                                                                            e.e(16, aVar.aL + "%");
                                                                            i = length;
                                                                            z11 = true;
                                                                            break;
                                                                        }
                                                                        i = length;
                                                                        break;
                                                                    default:
                                                                        switch (b2) {
                                                                            case 93:
                                                                            case 94:
                                                                            case 95:
                                                                            case 96:
                                                                                if (!z8) {
                                                                                    z8 = handleTouch(aVar);
                                                                                }
                                                                                i = length;
                                                                                break;
                                                                            default:
                                                                                switch (b2) {
                                                                                    case 191:
                                                                                    case 192:
                                                                                    case 193:
                                                                                    case 194:
                                                                                        if (!z6) {
                                                                                            applyLayoutAnimation(aVar);
                                                                                            i = length;
                                                                                            z6 = true;
                                                                                            break;
                                                                                        }
                                                                                        i = length;
                                                                                        break;
                                                                                    default:
                                                                                        switch (b2) {
                                                                                            case 220:
                                                                                            case 221:
                                                                                            case 222:
                                                                                                if (!z10) {
                                                                                                    z10 = b(aVar);
                                                                                                    z4 |= z10;
                                                                                                    break;
                                                                                                }
                                                                                                break;
                                                                                            case 223:
                                                                                                handleZIndex(aVar);
                                                                                                break;
                                                                                        }
                                                                                        i = length;
                                                                                        break;
                                                                                }
                                                                        }
                                                                }
                                                        }
                                                }
                                        }
                                    }
                                } else {
                                    i = length;
                                    this.mView.setCameraDistance(aVar.dJ > 0.0f ? aVar.dJ * this.legoContext.bI().getResources().getDisplayMetrics().density * b : f16778a);
                                }
                            } else {
                                iArr = f;
                                i = length;
                                setupRef(aVar);
                            }
                        } else {
                            iArr = f;
                            i = length;
                            if (!z6) {
                                applyLayoutAnimation(aVar);
                                z6 = true;
                            }
                        }
                    } else {
                        iArr = f;
                        i = length;
                        a(aVar);
                    }
                } else {
                    iArr = f;
                    i = length;
                    this.mView.setTag(aVar.eZ);
                    this.mView.setTag(com.xunmeng.pinduoduo.lego.dependency.a.g().A(), aVar.eZ);
                }
            } else {
                iArr = f;
                i = length;
                if (aVar.N.t != 7 && !z9) {
                    z9 = handleOnClick(aVar);
                }
            }
            i2++;
            f = iArr;
            length = i;
        }
        if (((getParent() instanceof ak) || (getParent() instanceof ai)) && z && z11) {
            ViewGroup.LayoutParams layoutParams = this.mView.getLayoutParams();
            if (layoutParams != null) {
                if (acVar.d(2)) {
                    layoutParams.width = (int) aVar.g;
                } else if (acVar.d(8)) {
                    layoutParams.height = (int) aVar.m;
                }
                this.mView.setLayoutParams(layoutParams);
            }
            z2 = false;
        } else {
            z2 = z11;
        }
        if (z2) {
            this.mView.setLayoutParams(e);
            applyYogaPara();
        }
    }

    public void applyTransform(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (aVar == null) {
            return;
        }
        if (this.l) {
            this.l = false;
            this.mView.setCameraDistance(f16778a);
        }
        int[] f = aVar.fO.f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            switch (b2) {
                case 183:
                    this.mView.setTranslationX(aVar.cF);
                    break;
                case 184:
                    this.mView.setTranslationY(aVar.cG);
                    break;
                case 185:
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.mView.setTranslationZ(aVar.cH);
                        break;
                    } else {
                        break;
                    }
                case 186:
                    this.mView.setScaleX(aVar.cI);
                    break;
                case 187:
                    this.mView.setScaleY(aVar.cJ);
                    break;
                case 188:
                    this.mView.setRotationX(aVar.cK);
                    break;
                case 189:
                    this.mView.setRotationY(aVar.cL);
                    break;
                case 190:
                    this.mView.setRotation(aVar.cM);
                    break;
                default:
                    switch (b2) {
                        case TDnsSourceType.kDSourceProxy /* 256 */:
                            this.mView.setPivotX(aVar.ea);
                            b(1);
                            continue;
                        case 257:
                            this.mView.setPivotY(aVar.eb);
                            b(2);
                            continue;
                        case 258:
                            T t = this.mView;
                            if (t instanceof YogaLayoutV8) {
                                ((YogaLayoutV8) t).setSkewX(aVar.ec);
                                continue;
                            } else if (t instanceof LegoAbsoluteLayout) {
                                ((LegoAbsoluteLayout) t).setSkewX(aVar.ec);
                                break;
                            } else {
                                break;
                            }
                        case 259:
                            T t2 = this.mView;
                            if (t2 instanceof YogaLayoutV8) {
                                ((YogaLayoutV8) t2).setSkewY(aVar.ed);
                                continue;
                            } else if (t2 instanceof LegoAbsoluteLayout) {
                                ((LegoAbsoluteLayout) t2).setSkewY(aVar.ed);
                                break;
                            } else {
                                break;
                            }
                    }
            }
        }
    }

    protected void applyYogaPara() {
        if (this.mView.getParent() != null && (this.mView.getParent() instanceof YogaFlexLayout)) {
            ((YogaFlexLayout) this.mView.getParent()).R((YogaFlexLayout.a) this.mView.getLayoutParams(), this.mView);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0298, code lost:
        if (b() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00a5, code lost:
        if (b() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00a8, code lost:
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0186, code lost:
        if (b() == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x01a2, code lost:
        if (b() == false) goto L48;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac r21, com.xunmeng.pinduoduo.lego.v8.parser.ac r22) {
        /*
            Method dump skipped, instructions count: 1138
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.component.a.clearAttribute(com.xunmeng.pinduoduo.lego.v8.parser.ac, com.xunmeng.pinduoduo.lego.v8.parser.ac):void");
    }

    protected boolean clearOnClick() {
        if (this.mView.isClickable() || this.mView.hasOnClickListeners()) {
            this.mView.setOnClickListener(null);
            this.mView.setClickable(false);
            return true;
        }
        return true;
    }

    protected boolean clearPadding() {
        T t = this.mView;
        if (t instanceof YogaFlexLayout) {
            ((YogaFlexLayout) t).Q(0.0f, 0.0f, 0.0f, 0.0f);
            return true;
        }
        t.setPadding(0, 0, 0, 0);
        return true;
    }

    protected void clearRef() {
        this.legoContext.bG(this.d, this);
        this.d = null;
    }

    protected void clearYogaPara(List<Integer> list) {
        if (this.mView.getParent() != null && (this.mView.getParent() instanceof YogaFlexLayout)) {
            ((YogaFlexLayout) this.mView.getParent()).S(list, this.mView);
        }
    }

    public final void diffAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, Node node) {
        if (aVar == null) {
            PLog.logD(com.pushsdk.a.d, "\u0005\u00073N1", "0");
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.parser.ac acVar = new com.xunmeng.pinduoduo.lego.v8.parser.ac(347);
        int[] f = this.attr.fO.f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            Integer valueOf = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(f, i));
            if (!aVar.fO.d(com.xunmeng.pinduoduo.aop_defensor.p.b(valueOf))) {
                acVar.b(com.xunmeng.pinduoduo.aop_defensor.p.b(valueOf));
            }
        }
        com.xunmeng.pinduoduo.lego.v8.parser.ac acVar2 = new com.xunmeng.pinduoduo.lego.v8.parser.ac(347);
        if (this.attr.fO.d(84)) {
            if (!aVar.fO.d(84)) {
                acVar2.c(this.attr.aK.fO);
            } else {
                int[] f2 = this.attr.aK.fO.f();
                int length2 = f2.length;
                for (int i2 = 0; i2 < length2; i2++) {
                    Integer valueOf2 = Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.l.b(f2, i2));
                    if (!aVar.aK.fO.d(com.xunmeng.pinduoduo.aop_defensor.p.b(valueOf2))) {
                        acVar2.b(com.xunmeng.pinduoduo.aop_defensor.p.b(valueOf2));
                    }
                }
            }
        }
        if (!acVar2.e()) {
            clearTransform(acVar2);
        }
        if (!acVar.e()) {
            clearAttribute(acVar, aVar.fO);
        }
        setAttribute(aVar, node);
    }

    public a firstChild() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.mChildren) > 0) {
            return (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.mChildren, 0);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public int getZIndex() {
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar;
        if (this.h && (aVar = this.attr) != null && aVar.fW(223)) {
            return this.attr.dt;
        }
        return 0;
    }

    protected boolean handleBackground(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(aVar.u);
        a(gradientDrawable, aVar);
        setBackgroundDrawable(gradientDrawable);
        return true;
    }

    protected boolean handleBorder(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor(0);
        a(gradientDrawable, aVar);
        setBackgroundDrawable(gradientDrawable);
        return true;
    }

    protected boolean handleGradient(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        int i;
        if (aVar.fO.d(67) && aVar.fO.d(68)) {
            GradientDrawable gradientDrawable = new GradientDrawable();
            int i2 = aVar.at;
            int i3 = aVar.au;
            if (aVar.fO.d(69)) {
                i = aVar.av;
            } else {
                i = 0;
            }
            if (i2 != 0 || i3 != 0) {
                if (Build.VERSION.SDK_INT >= 16) {
                    gradientDrawable.setColors(new int[]{i2, i3});
                    gradientDrawable.setOrientation(a(i));
                } else {
                    gradientDrawable = new GradientDrawable(a(i), new int[]{i2, i3});
                }
                a(gradientDrawable, aVar);
                setBackgroundDrawable(gradientDrawable);
            }
        }
        return true;
    }

    protected boolean handleOnClick(final com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        this.mView.setOnClickListener(new View.OnClickListener(this, aVar) { // from class: com.xunmeng.pinduoduo.lego.v8.component.b

            /* renamed from: a  reason: collision with root package name */
            private final a f16808a;
            private final com.xunmeng.pinduoduo.lego.v8.parser.a b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f16808a.lambda$handleOnClick$0$BaseComponent(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16808a = this;
                this.b = aVar;
            }
        });
        return true;
    }

    protected boolean handlePadding(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        float f;
        float f2;
        float f3;
        float f4 = 0.0f;
        if (aVar.fO.d(21)) {
            f = aVar.z;
        } else {
            f = 0.0f;
        }
        if (aVar.fO.d(22)) {
            f2 = aVar.A;
        } else {
            f2 = 0.0f;
        }
        if (aVar.fO.d(23)) {
            f3 = aVar.B;
        } else {
            f3 = 0.0f;
        }
        if (aVar.fO.d(24)) {
            f4 = aVar.C;
        }
        T t = this.mView;
        if (t instanceof YogaFlexLayout) {
            ((YogaFlexLayout) t).Q(f, f2, f3, f4);
            return true;
        }
        t.setPadding((int) f, (int) f2, (int) f3, (int) f4);
        return true;
    }

    protected boolean handleTouch(final com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        final Parser.Node node;
        final Parser.Node node2;
        final Parser.Node node3;
        Parser.Node node4 = null;
        if (aVar.fO.d(93)) {
            node = aVar.aT;
        } else {
            node = null;
        }
        if (aVar.fO.d(96)) {
            node2 = aVar.aW;
        } else {
            node2 = null;
        }
        if (aVar.fO.d(94)) {
            node3 = aVar.aU;
        } else {
            node3 = null;
        }
        if (aVar.fO.d(95)) {
            node4 = aVar.aV;
        }
        final Parser.Node node5 = node4;
        final int scaledTouchSlop = ViewConfiguration.get(this.legoContext.bI()).getScaledTouchSlop();
        if (a(node, node2, node3, node5)) {
            getTouchHostView().setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.lego.v8.component.a.1

                /* renamed from: a  reason: collision with root package name */
                d f16779a = null;
                d b = null;

                /* JADX WARN: Removed duplicated region for block: B:56:0x0194  */
                /* JADX WARN: Removed duplicated region for block: B:59:0x01a3  */
                @Override // android.view.View.OnTouchListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct code enable 'Show inconsistent code' option in preferences
                */
                public boolean onTouch(android.view.View r13, android.view.MotionEvent r14) {
                    /*
                        Method dump skipped, instructions count: 493
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.component.a.AnonymousClass1.onTouch(android.view.View, android.view.MotionEvent):boolean");
                }
            });
            return true;
        }
        return true;
    }

    protected boolean handleTrack(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        JSONObject jSONObject;
        int i;
        int i2;
        String a2;
        boolean z = false;
        String str = null;
        if (aVar.fO.d(0)) {
            jSONObject = aVar.d;
        } else {
            jSONObject = null;
        }
        this.e = jSONObject;
        if (aVar.fO.d(1)) {
            i = aVar.f;
        } else {
            i = 0;
        }
        this.g = i;
        if (aVar.fO.d(0)) {
            str = aVar.e;
        }
        this.f = str;
        if (this.legoContext.Q != null && !this.legoContext.Q.j()) {
            z = true;
        }
        if (!z && (((i2 = this.g) == 3 || i2 == 4) && (a2 = a(this.f, this.e)) != null)) {
            this.legoContext.bN().b(a2);
        }
        return true;
    }

    public boolean hasChildNodes() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.mChildren) > 0) {
            return true;
        }
        return false;
    }

    public boolean isAttachedToWindow() {
        return android.support.v4.view.u.ai(this.mView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$addPivotSetter$1$BaseComponent(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.mView.setPivotX((i3 - i) / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$addPivotSetter$2$BaseComponent(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        this.mView.setPivotY((i4 - i2) / 2.0f);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$handleOnClick$0$BaseComponent(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, View view) {
        try {
            if (!aVar.dD) {
                this.legoContext.by().J();
            }
            if (!TextUtils.isEmpty(aVar.dc)) {
                com.xunmeng.pinduoduo.lego.dependency.a.g().k(this.legoContext, aVar.dc);
            } else {
                this.legoContext.cf().k(aVar.N, null);
            }
            trackClick();
            if (aVar.fi) {
                this.k.a();
            }
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            com.xunmeng.pinduoduo.lego.v8.core.a bz = this.legoContext.bz();
            com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.legoContext;
            Context bI = cVar.bI();
            bz.f(cVar, bI, 1002, "BaseComponent handleOnClick, onClick callback exception: " + com.xunmeng.pinduoduo.aop_defensor.l.s(e));
        }
    }

    public a lastChild() {
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.mChildren) > 0) {
            List<a> list = this.mChildren;
            return (a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1);
        }
        return null;
    }

    public final void mergeAttribute(Parser.Node node, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (node == null) {
            return;
        }
        applyAttribute(this.attr, this.attr.fZ(node, cVar));
    }

    public final void mergeAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        if (aVar == null) {
            return;
        }
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar2 = this.attr;
        if (aVar2 == null) {
            this.attr = aVar;
        } else {
            aVar2.fY(aVar);
        }
        applyAttribute(this.attr, aVar.fO);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onBubbleClick() {
        this.k.b();
        if (this.attr.fi) {
            this.k.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onBubbleTouchEvent(MotionEvent motionEvent) {
        this.k.d(motionEvent);
        if (this.attr.fi) {
            this.k.c(motionEvent);
        }
    }

    public void removeSelfFromParent() {
        m mVar = this.mParent;
        if (mVar == null) {
            return;
        }
        mVar.n(this);
        this.mParent = null;
    }

    public final void setAttribute(com.xunmeng.pinduoduo.lego.v8.parser.a aVar, Node node) {
        if (aVar == null) {
            return;
        }
        this.attr = aVar;
        this.originNode = node;
        applyAttribute(aVar, aVar.fO);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void setBackgroundDrawable(Drawable drawable) {
        if (Build.VERSION.SDK_INT >= 16) {
            this.mView.setBackground(drawable);
        } else {
            this.mView.setBackgroundDrawable(drawable);
        }
    }

    protected void setTransform(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        applyTransform(aVar.aK);
    }

    public a(com.xunmeng.pinduoduo.lego.v8.core.c cVar, Node node) {
        this.legoContext = cVar;
        this.mView = createView(cVar, node);
    }

    public Parser.Node a(JSONObject jSONObject, Object obj) {
        Parser.Node d2 = com.xunmeng.el.v8.c.a.d(jSONObject);
        com.xunmeng.pinduoduo.aop_defensor.l.K(d2.getHashMap(), new Parser.Node("PropagationContainer"), Parser.Node.a(obj));
        return d2;
    }

    public void after(List<a> list) {
        int childComponentIndex;
        m parent = getParent();
        if (parent == null || (childComponentIndex = parent.getChildComponentIndex(this)) < 0) {
            return;
        }
        if (childComponentIndex == com.xunmeng.pinduoduo.aop_defensor.l.u(parent.getChildren()) - 1) {
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i++) {
                parent.addChildComponent((a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i), true);
            }
            return;
        }
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1; u >= 0; u--) {
            parent.l((a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u), childComponentIndex + 1, true);
        }
    }

    public void applyLayoutAnimation(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        d();
        com.xunmeng.pinduoduo.lego.log.d.f("BaseComponent", "不支持声明式动画");
        com.xunmeng.pinduoduo.lego.v8.core.a bz = this.legoContext.bz();
        com.xunmeng.pinduoduo.lego.v8.core.c cVar = this.legoContext;
        bz.f(cVar, cVar.bI(), 1002, "不支持声明式动画");
    }

    public void before(List<a> list, boolean z) {
        int childComponentIndex;
        m parent = getParent();
        if (parent == null || (childComponentIndex = parent.getChildComponentIndex(this)) < 0) {
            return;
        }
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1; u >= 0; u--) {
            parent.l((a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u), childComponentIndex, z);
        }
    }

    protected boolean clearTouch() {
        getTouchHostView().setOnTouchListener(null);
        return true;
    }

    protected void clearTransform(com.xunmeng.pinduoduo.lego.v8.parser.ac acVar) {
        int[] f = acVar.f();
        int length = f.length;
        for (int i = 0; i < length; i++) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.l.b(f, i);
            switch (b2) {
                case 183:
                    this.mView.setTranslationX(0.0f);
                    break;
                case 184:
                    this.mView.setTranslationY(0.0f);
                    break;
                case 185:
                    if (Build.VERSION.SDK_INT >= 21) {
                        this.mView.setTranslationZ(0.0f);
                        break;
                    } else {
                        break;
                    }
                case 186:
                    this.mView.setScaleX(1.0f);
                    break;
                case 187:
                    this.mView.setScaleY(1.0f);
                    break;
                case 188:
                    this.mView.setRotationX(0.0f);
                    break;
                case 189:
                    this.mView.setRotationY(0.0f);
                    break;
                case 190:
                    this.mView.setRotation(0.0f);
                    break;
                default:
                    switch (b2) {
                        case TDnsSourceType.kDSourceProxy /* 256 */:
                            if (Build.VERSION.SDK_INT >= 28) {
                                this.mView.resetPivot();
                            } else {
                                c(1);
                            }
                        case 257:
                            if (Build.VERSION.SDK_INT >= 28) {
                                this.mView.resetPivot();
                                break;
                            } else {
                                c(2);
                                break;
                            }
                        case 258:
                            T t = this.mView;
                            if (t instanceof YogaLayoutV8) {
                                ((YogaLayoutV8) t).setSkewX(0.0f);
                                break;
                            } else if (t instanceof LegoAbsoluteLayout) {
                                ((LegoAbsoluteLayout) t).setSkewX(0.0f);
                                break;
                            } else {
                                break;
                            }
                        case 259:
                            T t2 = this.mView;
                            if (t2 instanceof YogaLayoutV8) {
                                ((YogaLayoutV8) t2).setSkewY(0.0f);
                                break;
                            } else if (t2 instanceof LegoAbsoluteLayout) {
                                ((LegoAbsoluteLayout) t2).setSkewY(0.0f);
                                break;
                            } else {
                                break;
                            }
                    }
                    break;
            }
        }
    }

    protected Element createElement(Document document) {
        Element createElement = document.createElement(getNodeDescription().f16780a);
        com.xunmeng.pinduoduo.lego.v8.parser.a aVar = this.attr;
        if (aVar != null && aVar.fO.d(65)) {
            createElement.setAttribute("ref", this.attr.ar);
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.mChildren);
        while (V.hasNext()) {
            createElement.appendChild(((a) V.next()).createElement(document));
        }
        return createElement;
    }

    public String innerHTML() {
        try {
            Document newDocument = DocumentBuilderFactory.newInstance().newDocumentBuilder().newDocument();
            newDocument.appendChild(createElement(newDocument));
            Transformer newTransformer = TransformerFactory.newInstance().newTransformer();
            Properties properties = new Properties();
            properties.setProperty("omit-xml-declaration", "yes");
            newTransformer.setOutputProperties(properties);
            DOMSource dOMSource = new DOMSource(newDocument);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            newTransformer.transform(dOMSource, new StreamResult(byteArrayOutputStream));
            return byteArrayOutputStream.toString("UTF-8");
        } catch (Exception e) {
            ThrowableExtension.printStackTrace(e);
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean isEnableUseComponentViewPool() {
        return com.xunmeng.pinduoduo.m2.core.a.o();
    }

    public a nextSibling() {
        m parent = getParent();
        if (parent != null) {
            List<a> childNodes = parent.childNodes();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(childNodes); i++) {
                if (((a) com.xunmeng.pinduoduo.aop_defensor.l.y(childNodes, i)) == this && i < com.xunmeng.pinduoduo.aop_defensor.l.u(childNodes) - 1) {
                    return (a) com.xunmeng.pinduoduo.aop_defensor.l.y(childNodes, i + 1);
                }
            }
            return null;
        }
        return null;
    }

    public String nodeName() {
        return getNodeDescription().f16780a;
    }

    public a previousSibling() {
        m parent = getParent();
        if (parent != null) {
            List<a> childNodes = parent.childNodes();
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(childNodes); i++) {
                if (((a) com.xunmeng.pinduoduo.aop_defensor.l.y(childNodes, i)) == this && i > 0) {
                    return (a) com.xunmeng.pinduoduo.aop_defensor.l.y(childNodes, i - 1);
                }
            }
            return null;
        }
        return null;
    }

    protected void setupRef(com.xunmeng.pinduoduo.lego.v8.parser.a aVar) {
        clearRef();
        if (aVar.ar != null && !TextUtils.isEmpty(aVar.ar)) {
            String str = aVar.ar;
            this.d = str;
            this.legoContext.bD(str, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void trackClick() {
        int i;
        boolean z;
        c();
        if (this.e != null && (i = this.g) != 2 && i != 3) {
            if (this.legoContext.Q != null && !this.legoContext.Q.j()) {
                z = true;
            } else {
                z = false;
            }
            if (!z && com.xunmeng.pinduoduo.lego.dependency.a.g().y(this.legoContext, this.e) && com.xunmeng.pinduoduo.lego.dependency.a.g().e()) {
                Log.d("LegoTrackClick", this.e.toString());
            }
        }
    }

    public void addChildComponentBatch(a<?>[] aVarArr) {
    }

    public void append(List<a> list) {
    }

    public void prepend(List<a> list) {
    }

    public a removeChild(a aVar) {
        return null;
    }

    public void removeDetachedCom(a aVar) {
    }

    public void setParent(m mVar) {
        this.mParent = mVar;
    }

    public void setReused(boolean z) {
        this.i = z;
    }

    public List<a> childNodes() {
        return this.mChildren;
    }

    public void detachAllComFromParent() {
    }

    public void finish() {
    }

    public com.xunmeng.pinduoduo.lego.v8.parser.a getAttribute() {
        return this.attr;
    }

    public final YogaFlexLayout.a getCacheLayoutParams() {
        return this.mCacheForCreate;
    }

    public List<a> getChildren() {
        return this.mChildren;
    }

    public Node getOriginNode() {
        return this.originNode;
    }

    public m getParent() {
        return this.mParent;
    }

    public String getRef() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public View getTouchHostView() {
        return this.mView;
    }

    public T getView() {
        return this.mView;
    }

    public boolean isReused() {
        return this.i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void onComRemoved() {
    }

    public void removeAllComponent() {
    }

    public void addChildComponent(a aVar, boolean z) {
    }

    public void attachComToParent(a aVar, int i) {
    }

    public a insertBefore(a aVar, a aVar2) {
        return null;
    }
}
