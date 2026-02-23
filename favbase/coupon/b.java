package com.xunmeng.pinduoduo.favbase.coupon;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.favbase.FavListAdapter;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.j;
import com.xunmeng.pinduoduo.favbase.entity.k;
import com.xunmeng.pinduoduo.favbase.holder.ae;
import com.xunmeng.pinduoduo.favbase.holder.ah;
import com.xunmeng.pinduoduo.favbase.holder.ao;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
@Deprecated
/* loaded from: classes4.dex */
public class b implements c {
    private final Context p;
    private final RecyclerView q;
    private final FavListAdapter r;
    private int s;
    private String t;
    private boolean u;
    private final a<String, View> v = new a<>();
    private final a<String, Bitmap> w = new a<>();
    private final a<String, View> x = new a<>();
    private final a<String, Bitmap> y = new a<>();
    private final a<String, View> z = new a<>();
    private final a<String, Bitmap> A = new a<>();
    private final Map<String, List<f>> B = new HashMap();
    private HashSet<String> C = new HashSet<>();

    private Bitmap E(int i, String str, int i2) {
        a<String, View> aVar;
        a<String, Bitmap> aVar2;
        if (i == 0) {
            aVar = this.v;
            aVar2 = this.w;
        } else if (i == 10) {
            aVar = this.x;
            aVar2 = this.y;
        } else if (i == 18) {
            aVar = this.z;
            aVar2 = this.A;
        } else {
            aVar = null;
            aVar2 = null;
        }
        if (aVar != null) {
            Bitmap b = aVar2.b(str);
            if (b == null) {
                View b2 = aVar.b(str);
                if (b2 == null) {
                    b2 = F(str, this.q, i2, i);
                    if (b2 == null) {
                        return null;
                    }
                    i(this.q, b2);
                    aVar.a(str, b2);
                }
                if (b2.getHeight() <= 0) {
                    return null;
                }
                b2.buildDrawingCache();
                Bitmap drawingCache = b2.getDrawingCache();
                if (drawingCache != null) {
                    Bitmap createBitmap = Bitmap.createBitmap(drawingCache);
                    aVar2.a(str, createBitmap);
                    return createBitmap;
                }
                return b;
            }
            return b;
        }
        return null;
    }

    private View F(String str, ViewGroup viewGroup, int i, int i2) {
        View view;
        Object obj;
        Object z;
        int i3;
        if (i2 == 0) {
            view = this.v.b(str);
        } else {
            view = null;
        }
        if (view == null) {
            if (i2 == 0) {
                z = L(i);
                if (z != null) {
                    view = f(viewGroup, (j) z);
                    obj = z;
                    i3 = 0;
                }
                obj = z;
                i3 = -1;
            } else if (i2 == 10) {
                z = this.r.z(i);
                if (z instanceof j) {
                    view = g(viewGroup, (j) z);
                    obj = z;
                    i3 = 1;
                }
                obj = z;
                i3 = -1;
            } else if (i2 == 18) {
                z = this.r.z(i);
                if (z instanceof k) {
                    view = h(viewGroup, (k) z);
                    obj = z;
                    i3 = 2;
                }
                obj = z;
                i3 = -1;
            } else {
                obj = null;
                i3 = -1;
            }
            if (view == null) {
                return null;
            }
            i(viewGroup, view);
            G(str, i3, i2, view.getHeight(), obj);
        }
        return view;
    }

    private j L(int i) {
        if (i < 0) {
            return null;
        }
        Object z = this.r.z(i);
        if (z instanceof j) {
            return (j) z;
        }
        return null;
    }

    public void a() {
        this.s = 0;
        this.t = null;
    }

    public void c(MotionEvent motionEvent) {
        boolean z = false;
        if (motionEvent == null) {
            this.u = false;
            return;
        }
        if (motionEvent.getY() > 0.0f && motionEvent.getY() < this.s) {
            z = true;
        }
        this.u = z;
    }

    public boolean l(int i) {
        String str;
        if (i < 0) {
            return true;
        }
        String I = I(i);
        int i2 = i + 1;
        try {
            str = I(i2);
        } catch (Exception unused) {
            str = I;
        }
        if (str == null) {
            Object z = this.r.z(i2);
            return ((z instanceof Integer) && p.b((Integer) z) == 2) ? false : true;
        }
        return !TextUtils.equals(I, str);
    }

    public void m(View view, String str) {
        view.setDrawingCacheEnabled(false);
        this.w.c(str);
        this.v.c(str);
        i(this.q, view);
        this.v.a(str, view);
        this.q.invalidate();
    }

    private List<f> H(String str) {
        List<f> list = (List) l.h(this.B, str);
        if (list == null) {
            ArrayList arrayList = new ArrayList(3);
            l.C(arrayList, 0, new f());
            l.C(arrayList, 1, new f());
            l.C(arrayList, 2, new f());
            return arrayList;
        }
        return list;
    }

    private String I(int i) {
        Object z = this.r.z(i);
        if ((z instanceof Integer) && p.b((Integer) z) == 2) {
            return I(i + 1);
        }
        return K(z);
    }

    private String K(Object obj) {
        if (obj instanceof FavGoodsNew) {
            return ((FavGoodsNew) obj).getMallInfo().getMallId();
        }
        if (obj instanceof j) {
            return ((j) obj).o();
        }
        if (obj instanceof k) {
            return ((k) obj).f15070a;
        }
        return null;
    }

    private int M(int i) {
        if (i <= 0) {
            return 0;
        }
        if (k(i)) {
            return i;
        }
        return M(i - 1);
    }

    public boolean d(MotionEvent motionEvent) {
        boolean z;
        if (this.u) {
            float y = motionEvent.getY();
            if (y > 0.0f && y < this.s) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                return D(motionEvent);
            }
        }
        return false;
    }

    public void e(String str, k kVar) {
        View h;
        List list = (List) l.h(this.B, str);
        if (list != null) {
            if (kVar != null && kVar.b != null) {
                if (((f) l.y(list, 0)) == null || (h = h(this.q, kVar)) == null) {
                    return;
                }
                i(this.q, h);
                this.z.a(str, h);
                h.buildDrawingCache();
                Bitmap drawingCache = h.getDrawingCache();
                if (drawingCache != null) {
                    drawingCache = Bitmap.createBitmap(drawingCache);
                }
                if (drawingCache != null) {
                    this.A.a(str, drawingCache);
                }
                G(str, 2, 18, h.getHeight(), kVar);
                return;
            }
            f fVar = (f) l.y(list, 2);
            if (fVar != null) {
                fVar.c = null;
                fVar.b = 0;
            }
            l.C(list, 2, fVar);
            this.z.c(str);
            this.A.c(str);
        }
    }

    public View f(ViewGroup viewGroup, j jVar) {
        ah c = ah.c(LayoutInflater.from(this.p), viewGroup);
        c.d(jVar, this.r.c, this);
        return c.itemView;
    }

    public View g(ViewGroup viewGroup, j jVar) {
        ae b = ae.b(LayoutInflater.from(this.p), viewGroup);
        b.c(jVar, this.r.c);
        return b.itemView;
    }

    public View h(ViewGroup viewGroup, k kVar) {
        ao c = ao.c(LayoutInflater.from(this.p), viewGroup);
        c.d(kVar);
        return c.itemView;
    }

    public void i(ViewGroup viewGroup, View view) {
        if (view == null) {
            return;
        }
        view.setDrawingCacheEnabled(true);
        view.measure(ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getWidth(), 1073741824), viewGroup.getPaddingLeft() + viewGroup.getPaddingRight(), view.getLayoutParams().width), ViewGroup.getChildMeasureSpec(View.MeasureSpec.makeMeasureSpec(viewGroup.getHeight(), 0), viewGroup.getPaddingTop() + viewGroup.getPaddingBottom(), view.getLayoutParams().height));
        view.layout(0, 0, view.getMeasuredWidth(), view.getMeasuredHeight());
    }

    public boolean j(int i) {
        Object z = this.r.z(i);
        if ((z instanceof FavGoodsNew) && !((FavGoodsNew) z).isGoodsOnSale()) {
            return false;
        }
        String K = K(z);
        if (K != null && this.C.contains(K)) {
            return true;
        }
        return J(i, K);
    }

    public boolean k(int i) {
        Object z = this.r.z(i);
        if (!(z instanceof j) || ((j) z).m != 0) {
            return false;
        }
        return true;
    }

    public void n() {
        this.v.d();
        this.w.d();
        this.x.d();
        this.y.d();
        this.z.d();
        this.A.d();
        this.B.clear();
    }

    public b(RecyclerView recyclerView, FavListAdapter favListAdapter) {
        this.p = recyclerView.getContext();
        this.q = recyclerView;
        this.r = favListAdapter;
    }

    private boolean D(MotionEvent motionEvent) {
        f fVar;
        float y = motionEvent.getY();
        List list = (List) l.h(this.B, this.t);
        if (list != null) {
            int i = 0;
            Iterator V = l.V(list);
            while (V.hasNext()) {
                fVar = (f) V.next();
                if (fVar != null && fVar.c != null) {
                    i += fVar.b;
                    if (y < i) {
                        break;
                    }
                }
            }
        }
        fVar = null;
        if (fVar != null) {
            if (fVar.f15034a == 0) {
                if (fVar.c instanceof j) {
                    this.r.c.i((j) fVar.c);
                    return true;
                }
                return true;
            } else if (fVar.f15034a == 10) {
                if (fVar.c instanceof j) {
                    this.r.c.q(((j) fVar.c).o());
                    return true;
                }
                return true;
            } else if (fVar.f15034a == 18 && (fVar.c instanceof k)) {
                ao.e(this.p, (k) fVar.c);
                return true;
            } else {
                return true;
            }
        }
        return true;
    }

    private void G(String str, int i, int i2, int i3, Object obj) {
        f fVar;
        List<f> H = H(str);
        if (l.u(H) > i) {
            fVar = (f) l.y(H, i);
        } else {
            fVar = null;
        }
        if (fVar == null) {
            fVar = new f();
        }
        H.remove(i);
        fVar.f15034a = i2;
        fVar.b = i3;
        fVar.c = obj;
        l.C(H, i, fVar);
        l.I(this.B, str, H);
    }

    private boolean J(int i, String str) {
        Object z = this.r.z(M(i));
        if ((z instanceof j) && str != null) {
            if (((j) z).l) {
                this.C.add(str);
                return true;
            }
            this.C.remove(str);
            return false;
        }
        return false;
    }

    public void b(View view, Canvas canvas, int i, int i2) {
        int i3;
        int M = M(i);
        String I = I(M);
        if (I == null) {
            return;
        }
        int i4 = 0;
        Bitmap E = E(0, I, M);
        if (E != null && E.getHeight() > 0) {
            this.t = I;
            Bitmap E2 = E(10, I, M + 1);
            Bitmap E3 = E(18, I, M + 2);
            int height = E.getHeight();
            if (E2 != null) {
                i3 = E2.getHeight();
            } else {
                i3 = 0;
            }
            if (E3 != null) {
                i4 = E3.getHeight();
            }
            int i5 = height + i3 + i4;
            this.s = i5;
            int max = Math.max(i5, view.getTop() + this.q.getPaddingTop());
            if (i + 1 < i2 && l(i) && view.getBottom() < max) {
                max = view.getBottom();
            }
            int i6 = max - i5;
            int i7 = height + i6;
            if (i7 > 0) {
                canvas.drawBitmap(E, this.q.getLeft(), i6, (Paint) null);
            }
            if (i3 > 0 && i7 + i3 > 0) {
                canvas.drawBitmap(E2, this.q.getLeft(), i7, (Paint) null);
            }
            int i8 = i7 + i3;
            if (i4 > 0 && i4 + i8 > 0) {
                canvas.drawBitmap(E3, this.q.getLeft(), i8, (Paint) null);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.favbase.coupon.c
    public void o(View view, String str) {
        m(view, str);
    }
}
