package com.xunmeng.pinduoduo.search.common_mall.ui_tag;

import android.arch.lifecycle.ViewModel;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.search.search_mall.j;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallHeaderTagManager extends ViewModel {
    private h f;
    private i g;

    private void h(LinearLayout linearLayout, int i, List<g> list, int i2) {
        i(linearLayout, i, list, i2, false);
    }

    private void i(LinearLayout linearLayout, int i, List<g> list, int i2, boolean z) {
        boolean z2;
        ViewGroup.LayoutParams layoutParams;
        View view;
        int i3;
        double d;
        Context context = linearLayout.getContext();
        this.f.b(linearLayout);
        if (list != null && !list.isEmpty() && i >= 0) {
            ArrayList arrayList = new ArrayList(list);
            CollectionUtils.removeNull(arrayList);
            HashMap hashMap = new HashMap(l.u(arrayList));
            ArrayList arrayList2 = new ArrayList();
            Iterator V = l.V(arrayList);
            int i4 = 0;
            int i5 = 0;
            while (V.hasNext()) {
                g gVar = (g) V.next();
                Context context2 = context;
                int i6 = i4;
                View a2 = this.g.a(context, linearLayout, gVar, i5, i2, z, i);
                if (a2 == null) {
                    context = context2;
                    i4 = i6;
                } else {
                    int i7 = i5 + 1;
                    Object tag = a2.getTag(R.id.pdd_res_0x7f090297);
                    if (tag instanceof Integer) {
                        i4 = i6 + p.b((Integer) tag);
                        gVar.d(i7);
                        arrayList2.add(gVar);
                        l.T(a2, 0);
                        l.I(hashMap, gVar, a2);
                    } else {
                        i4 = i6;
                    }
                    i5 = i7;
                    context = context2;
                }
            }
            int i8 = i4;
            int i9 = R.id.pdd_res_0x7f090297;
            int i10 = 1;
            if (i8 > i) {
                Collections.sort(arrayList);
                int u = l.u(arrayList) - 1;
                int i11 = i8;
                boolean z3 = false;
                while (u >= 0) {
                    g gVar2 = (g) l.y(arrayList, u);
                    if (l.M(hashMap) == i10) {
                        break;
                    }
                    View view2 = (View) l.h(hashMap, gVar2);
                    if (view2 == null) {
                        hashMap.remove(gVar2);
                        arrayList2.remove(gVar2);
                        i3 = u;
                    } else {
                        int b = p.b((Integer) view2.getTag(i9));
                        if (gVar2.n()) {
                            double d2 = b;
                            double d3 = this.g.d(gVar2.e());
                            boolean z4 = z3;
                            double d4 = i;
                            Double.isNaN(d4);
                            Double.isNaN(d2);
                            i3 = u;
                            double max = Math.max(d2 - (d3 * d4), 0.0d);
                            boolean z5 = z4;
                            int i12 = i3;
                            while (true) {
                                double d5 = i11;
                                Double.isNaN(d5);
                                d = d5 - max;
                                if (d <= d4 || i12 - 1 < 0) {
                                    break;
                                }
                                g gVar3 = (g) l.y(arrayList, i12);
                                double d6 = max;
                                if (gVar3.o() != gVar2.o() || gVar3.c() <= gVar2.c()) {
                                    break;
                                }
                                hashMap.remove(gVar2);
                                arrayList2.remove(gVar2);
                                i11 -= b;
                                max = d6;
                                z5 = true;
                            }
                            if (d <= d4) {
                                this.g.c(view2, gVar2.e(), i11 - i, i);
                                z2 = z5;
                                break;
                            }
                            hashMap.remove(gVar2);
                            arrayList2.remove(gVar2);
                            i11 -= b;
                            if (i11 <= i) {
                                z2 = true;
                                break;
                            }
                        } else {
                            i3 = u;
                            hashMap.remove(gVar2);
                            arrayList2.remove(gVar2);
                            i11 -= b;
                            if (i11 <= i) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    u = i3 - 1;
                    i10 = 1;
                    z3 = true;
                    i9 = R.id.pdd_res_0x7f090297;
                }
                z2 = z3;
            } else {
                z2 = false;
            }
            Iterator V2 = l.V(arrayList2);
            int i13 = 0;
            loop3: while (true) {
                boolean z6 = false;
                while (V2.hasNext()) {
                    g gVar4 = (g) V2.next();
                    if (gVar4.f()) {
                        if (i13 != 0 && V2.hasNext()) {
                            if (z6) {
                                V2.remove();
                            }
                            z6 = true;
                        } else {
                            V2.remove();
                        }
                    } else {
                        if (z2 && i13 == 0 && (view = (View) l.h(hashMap, gVar4)) != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                            marginLayoutParams.leftMargin = 0;
                            view.setLayoutParams(marginLayoutParams);
                        }
                        i13++;
                    }
                }
                break loop3;
            }
            if (arrayList2.isEmpty()) {
                linearLayout.setVisibility(8);
                return;
            }
            if (((g) l.y(arrayList2, l.u(arrayList2) - 1)).f()) {
                arrayList2.remove(l.u(arrayList2) - 1);
            }
            Iterator V3 = l.V(arrayList2);
            while (V3.hasNext()) {
                g gVar5 = (g) V3.next();
                View view3 = (View) l.h(hashMap, gVar5);
                if ((view3 instanceof TextView) && (layoutParams = view3.getLayoutParams()) != null) {
                    gVar5.f20108a = layoutParams.width;
                }
                if (view3 != null) {
                    linearLayout.addView(view3);
                }
            }
            linearLayout.setVisibility(linearLayout.getChildCount() > 0 ? 0 : 8);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public void a(com.xunmeng.pinduoduo.search.k.e eVar) {
        this.f.b(eVar.h());
        this.f.b(eVar.i());
    }

    public void b(LinearLayout linearLayout) {
        this.f.b(linearLayout);
    }

    public void c(j.a aVar, LinearLayout linearLayout, int i, List<com.xunmeng.pinduoduo.search.search_mall.d> list, int i2, int i3) {
        int i4;
        MallHeaderTagManager mallHeaderTagManager = this;
        Context context = linearLayout.getContext();
        mallHeaderTagManager.f.b(linearLayout);
        if (list != null && !list.isEmpty() && i >= 0) {
            ArrayList arrayList = new ArrayList(list);
            CollectionUtils.removeNull(arrayList);
            HashMap hashMap = new HashMap(l.u(arrayList));
            ArrayList arrayList2 = new ArrayList();
            Iterator V = l.V(arrayList);
            int i5 = 0;
            int i6 = 0;
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.search.search_mall.d dVar = (com.xunmeng.pinduoduo.search.search_mall.d) V.next();
                View b = mallHeaderTagManager.g.b(context, linearLayout, aVar, dVar, i5, i2, i3, i);
                if (b != null) {
                    i5++;
                    Object tag = b.getTag(R.id.pdd_res_0x7f090297);
                    if (tag instanceof Integer) {
                        Integer num = (Integer) tag;
                        if (i6 + p.b(num) > i) {
                            break;
                        }
                        i6 += p.b(num);
                        arrayList2.add(dVar);
                        l.T(b, 0);
                        l.I(hashMap, dVar, b);
                    } else {
                        continue;
                    }
                }
                mallHeaderTagManager = this;
            }
            if (arrayList2.isEmpty()) {
                linearLayout.setVisibility(8);
                return;
            }
            Iterator V2 = l.V(arrayList2);
            while (V2.hasNext()) {
                View view = (View) l.h(hashMap, (com.xunmeng.pinduoduo.search.search_mall.d) V2.next());
                if (view != null) {
                    linearLayout.addView(view);
                }
            }
            if (linearLayout.getChildCount() > 0) {
                i4 = 0;
            } else {
                i4 = 8;
            }
            linearLayout.setVisibility(i4);
            return;
        }
        linearLayout.setVisibility(8);
    }

    public MallHeaderTagManager() {
        h hVar = new h();
        this.f = hVar;
        this.g = new i(hVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.arch.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.f.c();
    }

    public void d(LinearLayout linearLayout, int i, List<g> list, int i2) {
        h(linearLayout, i, list, i2);
    }

    public void e(LinearLayout linearLayout, int i, List<g> list, int i2, boolean z) {
        i(linearLayout, i, list, i2, z);
    }
}
