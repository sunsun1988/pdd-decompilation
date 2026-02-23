package com.xunmeng.pinduoduo.m2.m2function;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.m2.core.ar;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class v {
    static int e(ViewGroup viewGroup, View view) {
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) == view) {
                return i;
            }
        }
        return -1;
    }

    static com.xunmeng.pinduoduo.m2.core.ah a(com.xunmeng.pinduoduo.m2.core.ah[] ahVarArr) {
        com.xunmeng.pinduoduo.m2.core.ah ahVar = new com.xunmeng.pinduoduo.m2.core.ah();
        ahVar.aF = 5;
        ahVar.ar = 21;
        ahVar.aE = ahVarArr;
        ahVar.aJ = ahVarArr.length;
        return ahVar;
    }

    static View b(View view, int i) {
        if (Integer.valueOf(i).equals(view.getTag())) {
            return view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View b = b(viewGroup.getChildAt(i2), i);
                if (b != null) {
                    return b;
                }
            }
            return null;
        }
        return null;
    }

    public static void c(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (n.aF == 9 && (n.az instanceof View)) {
            View b = b((View) n.az, ar.n(1, fVar).bt());
            if (b == null) {
                ar.k(fVar);
                return;
            } else if (b instanceof com.xunmeng.pinduoduo.lego.service.d) {
                com.xunmeng.pinduoduo.lego.service.d dVar = (com.xunmeng.pinduoduo.lego.service.d) b;
                ar.h(a(new com.xunmeng.pinduoduo.m2.core.ah[]{new com.xunmeng.pinduoduo.m2.core.ah(dVar.getView()), new com.xunmeng.pinduoduo.m2.core.ah(dVar.getInstanceID())}), fVar);
                return;
            } else {
                ar.h(a(new com.xunmeng.pinduoduo.m2.core.ah[]{new com.xunmeng.pinduoduo.m2.core.ah(b), com.xunmeng.pinduoduo.m2.core.ah.bk()}), fVar);
                return;
            }
        }
        ar.k(fVar);
    }

    public static void d(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        View e;
        if (ar.m(fVar) < 1) {
            ar.k(fVar);
            return;
        }
        int bt = ar.n(0, fVar).bt();
        com.xunmeng.pinduoduo.lego.service.g cW = cVar.cW();
        if (cW != null && (e = cW.e(bt)) != null) {
            ar.j(e, fVar);
        } else {
            ar.k(fVar);
        }
    }

    public static void f(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int e;
        if (ar.m(fVar) < 2) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        com.xunmeng.pinduoduo.m2.core.ah n2 = ar.n(1, fVar);
        if ((n.az instanceof ViewGroup) && (n2.az instanceof View)) {
            if (ar.m(fVar) > 2) {
                com.xunmeng.pinduoduo.m2.core.ah n3 = ar.n(2, fVar);
                if ((n3.az instanceof View) && (e = e((ViewGroup) n.az, (View) n3.az)) != -1) {
                    ((ViewGroup) n.az).addView((View) n2.az, e);
                    ar.k(fVar);
                    return;
                }
            }
            ((ViewGroup) n.az).addView((View) n2.az);
            ar.k(fVar);
            return;
        }
        ar.k(fVar);
    }

    public static void g(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 1) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(0, fVar);
        if (!(n.az instanceof View)) {
            ar.k(fVar);
            return;
        }
        ((ViewGroup) ((View) n.az).getParent()).removeView((View) n.az);
        if (n.az instanceof com.xunmeng.pinduoduo.lego.service.d) {
            ((com.xunmeng.pinduoduo.lego.service.d) n.az).o();
        }
        ar.k(fVar);
    }

    public static void h(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        int i;
        int i2;
        int i3;
        int i4;
        if (ar.m(fVar) >= 1) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof View) {
                View view = (View) obj;
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                i3 = p.v(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), iArr[0], cVar);
                i2 = p.v(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), iArr[1], cVar);
                i4 = p.v(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), view.getWidth(), cVar);
                i = p.v(com.xunmeng.pinduoduo.lego.dependency.a.g().l(), view.getHeight(), cVar);
                ar.h(a(new com.xunmeng.pinduoduo.m2.core.ah[]{new com.xunmeng.pinduoduo.m2.core.ah(i3), new com.xunmeng.pinduoduo.m2.core.ah(i2), new com.xunmeng.pinduoduo.m2.core.ah(i4), new com.xunmeng.pinduoduo.m2.core.ah(i)}), fVar);
            }
        }
        i = 0;
        i2 = 0;
        i3 = 0;
        i4 = 0;
        ar.h(a(new com.xunmeng.pinduoduo.m2.core.ah[]{new com.xunmeng.pinduoduo.m2.core.ah(i3), new com.xunmeng.pinduoduo.m2.core.ah(i2), new com.xunmeng.pinduoduo.m2.core.ah(i4), new com.xunmeng.pinduoduo.m2.core.ah(i)}), fVar);
    }

    public static void i(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        ViewGroup.LayoutParams layoutParams;
        if (ar.m(fVar) >= 5) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof View) {
                View view = (View) obj;
                int a2 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(1, fVar).bs(), cVar);
                int a3 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(2, fVar).bs(), cVar);
                int a4 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(3, fVar).bs(), cVar);
                int a5 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(4, fVar).bs(), cVar);
                if (view.getLayoutParams() != null) {
                    layoutParams = view.getLayoutParams();
                } else {
                    layoutParams = new ViewGroup.LayoutParams(-2, -2);
                }
                layoutParams.width = a4;
                layoutParams.height = a5;
                view.setX(a2);
                view.setY(a3);
                view.setLayoutParams(layoutParams);
            }
        }
        ar.k(fVar);
    }

    public static void j(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        float f;
        if (ar.m(fVar) >= 1) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof View) {
                View view = (View) obj;
                if (Build.VERSION.SDK_INT >= 21) {
                    f = view.getZ();
                    ar.h(new com.xunmeng.pinduoduo.m2.core.ah(f), fVar);
                }
            }
        }
        f = 0.0f;
        ar.h(new com.xunmeng.pinduoduo.m2.core.ah(f), fVar);
    }

    public static void k(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) >= 2) {
            Object obj = ar.n(0, fVar).az;
            if (obj instanceof View) {
                View view = (View) obj;
                float bs = ar.n(1, fVar).bs();
                if (Build.VERSION.SDK_INT >= 21) {
                    view.setZ(bs);
                }
            }
        }
        ar.k(fVar);
    }

    public static void l(com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        if (ar.m(fVar) < 4) {
            ar.k(fVar);
            return;
        }
        int bt = ar.n(0, fVar).bt();
        com.xunmeng.pinduoduo.m2.core.ah n = ar.n(1, fVar);
        int a2 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(2, fVar).bs(), cVar);
        int a3 = com.xunmeng.pinduoduo.lego.v8.parser.d.a(ar.n(3, fVar).bs(), cVar);
        com.xunmeng.pinduoduo.lego.service.g cW = cVar.cW();
        if (cW == null) {
            ar.k(fVar);
            return;
        }
        com.xunmeng.pinduoduo.lego.service.d d = cW.d(bt, n, null, a2, a3);
        if (d != null && d.getView() != null) {
            ar.h(a(new com.xunmeng.pinduoduo.m2.core.ah[]{new com.xunmeng.pinduoduo.m2.core.ah(d.getView()), new com.xunmeng.pinduoduo.m2.core.ah(d.getInstanceID())}), fVar);
        } else {
            ar.k(fVar);
        }
    }
}
