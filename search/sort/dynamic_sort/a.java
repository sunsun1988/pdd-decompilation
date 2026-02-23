package com.xunmeng.pinduoduo.search.sort.dynamic_sort;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_search_common.entity.sort.a;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.k;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.app_search_common.a.a<com.xunmeng.pinduoduo.app_search_common.entity.sort.a, SimpleHolder<com.xunmeng.pinduoduo.app_search_common.entity.sort.a>> {
    private RecyclerView A;
    private Map<Integer, List<SimpleHolder>> B;
    private int o;
    private int p;
    private int q;
    private int r;
    private int s;
    private List<Integer> t;
    private com.xunmeng.pinduoduo.app_search_common.filter.c u;
    private e v;
    private int w;
    private boolean x;
    private boolean y;
    private TextPaint z;

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    public SimpleHolder<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 6) {
                            return com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.g.b(layoutInflater, viewGroup);
                        }
                        return com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.b.e(layoutInflater, viewGroup);
                    }
                    SimpleHolder<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> C = C(i);
                    if (C == null) {
                        return com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.a.c(this.u, layoutInflater, viewGroup);
                    }
                    return C;
                }
                return k.c(layoutInflater, viewGroup);
            }
            SimpleHolder<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> C2 = C(i);
            if (C2 == null) {
                return com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h.k(layoutInflater, viewGroup);
            }
            return C2;
        }
        SimpleHolder<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> C3 = C(i);
        if (C3 == null) {
            return com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.b(layoutInflater, viewGroup);
        }
        return C3;
    }

    private SimpleHolder C(int i) {
        Map<Integer, List<SimpleHolder>> map;
        List list;
        if (!this.x || !u.w() || (map = this.B) == null || (list = (List) l.h(map, Integer.valueOf(i))) == null || list.isEmpty()) {
            return null;
        }
        return (SimpleHolder) list.remove(l.u(list) - 1);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    public void h(List<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> list) {
        int i;
        if (list != null && !list.isEmpty()) {
            this.r = 0;
            this.s = l.u(list) - 1;
            this.t.clear();
            Iterator V = l.V(list);
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar = (com.xunmeng.pinduoduo.app_search_common.entity.sort.a) V.next();
                if (aVar != null) {
                    if (5 == aVar.o()) {
                        i4 += com.xunmeng.pinduoduo.app_search_common.b.a.b;
                    } else {
                        i3++;
                    }
                    int o = aVar.o();
                    if (this.x) {
                        if (2 == o) {
                            Iterator V2 = l.V(aVar.p());
                            String str = com.pushsdk.a.d;
                            while (true) {
                                if (!V2.hasNext()) {
                                    break;
                                }
                                a.C0421a c0421a = (a.C0421a) V2.next();
                                String searchFilterParam = c0421a.getSearchFilterParam();
                                if (searchFilterParam != null && l.R(searchFilterParam, "default") && TextUtils.isEmpty(str)) {
                                    str = StringUtil.getNonNullString(c0421a.getDisplayText());
                                }
                                if (c0421a.isSelected()) {
                                    str = StringUtil.getNonNullString(c0421a.getDisplayText());
                                    break;
                                }
                            }
                            i2 += ((int) this.z.measureText(str)) + ScreenUtil.dip2px(11.0f);
                            this.p = ((int) this.z.measureText(str)) + com.xunmeng.pinduoduo.app_search_common.b.a.K;
                            this.t.add(Integer.valueOf(((int) this.z.measureText(str)) + ScreenUtil.dip2px(11.0f)));
                        } else if (6 == o) {
                            String searchFilterParam2 = aVar.getSearchFilterParam();
                            if (searchFilterParam2 != null && l.R(searchFilterParam2, "_social")) {
                                this.y = true;
                            }
                            String nonNullString = StringUtil.getNonNullString(aVar.getDisplayText());
                            i2 += ((int) this.z.measureText(nonNullString)) + ScreenUtil.dip2px(16.4f);
                            this.t.add(Integer.valueOf(((int) this.z.measureText(nonNullString)) + ScreenUtil.dip2px(16.4f)));
                        } else if (1 != o && 8 != o) {
                            if (4 == o) {
                                String nonNullString2 = StringUtil.getNonNullString(aVar.getDisplayText());
                                i2 += ((int) this.z.measureText(nonNullString2)) + ScreenUtil.dip2px(14.0f);
                                this.t.add(Integer.valueOf(((int) this.z.measureText(nonNullString2)) + ScreenUtil.dip2px(14.0f)));
                            } else if (3 == o) {
                                String nonNullString3 = StringUtil.getNonNullString(aVar.getDisplayText());
                                i2 += ((int) this.z.measureText(nonNullString3)) + ScreenUtil.dip2px(11.0f);
                                this.t.add(Integer.valueOf(((int) this.z.measureText(nonNullString3)) + ScreenUtil.dip2px(11.0f)));
                            } else if (5 == o) {
                                this.t.add(Integer.valueOf(com.xunmeng.pinduoduo.app_search_common.b.a.b));
                            }
                        } else {
                            String nonNullString4 = StringUtil.getNonNullString(aVar.getDisplayText());
                            i2 += (int) this.z.measureText(nonNullString4);
                            this.t.add(Integer.valueOf((int) this.z.measureText(nonNullString4)));
                        }
                    }
                }
            }
            this.r = ((this.q - com.xunmeng.pinduoduo.app_search_common.b.a.A) - i2) / ((i3 - 1) * 2);
            int i5 = this.w;
            if (i5 != -1) {
                i3 = i5;
            }
            if (i3 > 0) {
                if (this.x && (i = this.p) > 0) {
                    this.o = ((this.q - i4) - i) / (i3 - 1);
                } else {
                    this.o = (this.q - i4) / i3;
                }
            } else {
                this.o = 0;
            }
            super.h(list);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    public void m(View view) {
        RecyclerView.ViewHolder childViewHolder = this.A.getChildViewHolder(view);
        if (childViewHolder instanceof com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h) {
            ((com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h) childViewHolder).q();
        }
    }

    public a(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, e eVar, Context context, int i, RecyclerView recyclerView) {
        super(context);
        boolean z;
        this.q = ScreenUtil.getDisplayWidth();
        this.s = 0;
        this.t = new ArrayList();
        this.w = -1;
        this.y = false;
        TextPaint textPaint = new TextPaint();
        this.z = textPaint;
        this.u = cVar;
        this.v = eVar;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        this.x = z;
        textPaint.setTextSize(com.xunmeng.pinduoduo.app_search_common.b.a.q);
        this.A = recyclerView;
        if (this.x && u.w()) {
            this.B = new HashMap(4);
            ArrayList arrayList = new ArrayList(1);
            LayoutInflater from = LayoutInflater.from(context);
            arrayList.add(com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.b(from, recyclerView));
            l.I(this.B, 1, arrayList);
            ArrayList arrayList2 = new ArrayList(2);
            for (int i2 = 0; i2 < 2; i2++) {
                arrayList2.add(com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h.k(from, recyclerView));
            }
            l.I(this.B, 2, arrayList2);
            ArrayList arrayList3 = new ArrayList(1);
            arrayList3.add(com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.a.c(this.u, from, recyclerView));
            l.I(this.B, 4, arrayList3);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(SimpleHolder<com.xunmeng.pinduoduo.app_search_common.entity.sort.a> simpleHolder, int i) {
        boolean z;
        int i2;
        int i3;
        super.onBindViewHolder(simpleHolder, i);
        com.xunmeng.pinduoduo.app_search_common.entity.sort.a f = f(i);
        if (f == null) {
            return;
        }
        if (simpleHolder instanceof com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h) {
            com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h hVar = (com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h) simpleHolder;
            boolean z2 = this.x;
            if (z2 && this.y) {
                if (i == 0) {
                    i2 = com.xunmeng.pinduoduo.app_search_common.b.a.q;
                    i3 = this.r;
                    hVar.o(i2, i3);
                } else if (i == this.s) {
                    i2 = this.r;
                    i3 = com.xunmeng.pinduoduo.app_search_common.b.a.q;
                    hVar.o(i2, i3);
                } else {
                    i2 = this.r;
                    i3 = i2;
                }
                hVar.n(p.b((Integer) l.y(this.t, i)) + i2 + i3);
            } else if (z2 && (simpleHolder instanceof com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c)) {
                hVar.n(this.p);
            } else {
                hVar.n(this.o);
            }
            com.xunmeng.pinduoduo.app_search_common.filter.c cVar = this.u;
            if ((cVar instanceof com.xunmeng.pinduoduo.search.filter.g) && ((com.xunmeng.pinduoduo.search.filter.g) cVar).ax()) {
                z = true;
            } else {
                z = false;
            }
            hVar.l(z);
            hVar.p(!TextUtils.isEmpty(f.m));
        } else if (simpleHolder instanceof com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.g) {
            ((com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.g) simpleHolder).d();
        }
        simpleHolder.bindData(f);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        int o = f(i).o();
        if (o == 1) {
            return 2;
        }
        if (o == 2) {
            return 1;
        }
        int i2 = 3;
        if (o != 3) {
            i2 = 4;
            if (o != 4) {
                i2 = 6;
                if (o != 6) {
                    return 5;
                }
            }
        }
        return i2;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: n */
    public void l(int i, com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        super.l(i, aVar);
        this.v.a(i, getItemViewType(i), aVar);
    }
}
