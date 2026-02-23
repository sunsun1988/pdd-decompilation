package com.xunmeng.pinduoduo.search.filter.exposed_filter;

import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.s.ab;
import com.xunmeng.pinduoduo.search.widgets.NoPressStateDelayRecyclerView;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e implements View.OnClickListener {
    private final ViewGroup h;
    private final NoPressStateDelayRecyclerView i;
    private final LinearLayoutManager j;
    private final d k;
    private final View l;
    private final View m;
    private TextView n;
    private IconSVGView o;
    private final View p;
    private final ViewGroup q;
    private TextView r;
    private TextView s;
    private View t;
    private int u;
    private boolean v;
    private com.xunmeng.pinduoduo.app_search_common.filter.g w;
    private final RecyclerView.ItemDecoration x;

    public void b() {
        this.v = false;
    }

    private void y(boolean z) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        this.v = z;
        ViewGroup viewGroup = this.h;
        int i7 = 0;
        if (viewGroup != null) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z) {
                    i5 = 0;
                } else {
                    i5 = com.xunmeng.pinduoduo.search.d.b.S;
                }
                marginLayoutParams.rightMargin = i5;
                if (z) {
                    i6 = com.xunmeng.pinduoduo.search.d.b.N;
                } else {
                    i6 = 0;
                }
                marginLayoutParams.bottomMargin = i6;
            }
        }
        if (this.i != null) {
            this.j.setOrientation(z ? 1 : 0);
            int itemDecorationCount = this.i.getItemDecorationCount();
            if (z) {
                this.i.setPadding(0, 0, 0, com.xunmeng.pinduoduo.search.d.b.m);
                if (itemDecorationCount > 0) {
                    this.i.removeItemDecoration(this.x);
                }
            } else {
                this.i.setPadding(0, 0, 0, 0);
                if (itemDecorationCount <= 0) {
                    this.i.addItemDecoration(this.x);
                }
            }
        }
        View view = this.l;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        ab.f(view, i);
        View view2 = this.m;
        if (z) {
            i2 = 8;
        } else {
            i2 = 0;
        }
        ab.f(view2, i2);
        View view3 = this.p;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        ab.f(view3, i3);
        ViewGroup viewGroup2 = this.q;
        if (z) {
            i4 = 0;
        } else {
            i4 = 8;
        }
        ab.f(viewGroup2, i4);
        View view4 = this.t;
        if (!z) {
            i7 = 8;
        }
        ab.f(view4, i7);
    }

    public void a(int i, com.xunmeng.pinduoduo.app_search_common.filter.outside.a aVar, boolean z) {
        this.u = i;
        if (!z) {
            y(false);
        }
        this.k.i(aVar, this.v);
    }

    public void d(boolean z) {
        int i;
        TextView textView = this.n;
        int i2 = -2085340;
        if (textView != null) {
            if (z) {
                i = -2085340;
            } else {
                i = -10987173;
            }
            textView.setTextColor(i);
        }
        IconSVGView iconSVGView = this.o;
        if (iconSVGView != null) {
            if (!z) {
                i2 = -3355444;
            }
            iconSVGView.setTextColor(i2);
        }
    }

    public void f(View.OnClickListener onClickListener) {
        this.k.k(onClickListener);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view == this.m) {
            com.xunmeng.pinduoduo.app_search_common.filter.g gVar = this.w;
            if (gVar != null) {
                gVar.c(this.u, this.k.h());
            }
            c(true);
        } else if (view == this.s) {
            c(false);
            View view2 = this.t;
            if (view2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
            }
        } else if (view == this.r) {
            this.k.f(view);
        }
    }

    public e(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, View view) {
        RecyclerView.ItemDecoration itemDecoration = new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.search.filter.exposed_filter.e.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView, RecyclerView.State state) {
                super.getItemOffsets(rect, view2, recyclerView, state);
                if (recyclerView.getChildAdapterPosition(view2) == 0) {
                    rect.left = com.xunmeng.android_ui.a.a.j;
                }
                rect.right = com.xunmeng.android_ui.a.a.j;
            }
        };
        this.x = itemDecoration;
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091459);
        this.h = viewGroup;
        NoPressStateDelayRecyclerView noPressStateDelayRecyclerView = (NoPressStateDelayRecyclerView) view.findViewById(R.id.pdd_res_0x7f09145b);
        this.i = noPressStateDelayRecyclerView;
        View findViewById = view.findViewById(R.id.pdd_res_0x7f091e19);
        this.l = findViewById;
        View findViewById2 = view.findViewById(R.id.pdd_res_0x7f090cbf);
        this.m = findViewById2;
        this.n = (TextView) findViewById2.findViewById(R.id.pdd_res_0x7f0919aa);
        this.o = (IconSVGView) findViewById2.findViewById(R.id.pdd_res_0x7f090979);
        ViewGroup viewGroup2 = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f090385);
        this.q = viewGroup2;
        this.p = view.findViewById(R.id.pdd_res_0x7f091e1a);
        if (viewGroup2 != null) {
            TextView textView = (TextView) viewGroup2.findViewById(R.id.pdd_res_0x7f091aea);
            this.r = textView;
            ab.g(textView, this);
            TextView textView2 = (TextView) viewGroup2.findViewById(R.id.pdd_res_0x7f09187d);
            this.s = textView2;
            ab.g(textView2, this);
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext(), 0, false);
        this.j = linearLayoutManager;
        noPressStateDelayRecyclerView.setLayoutManager(linearLayoutManager);
        noPressStateDelayRecyclerView.addItemDecoration(itemDecoration);
        d dVar = new d(cVar, viewGroup, noPressStateDelayRecyclerView, findViewById, findViewById2);
        this.k = dVar;
        dVar.l(this);
        double displayHeight = ScreenUtil.getDisplayHeight();
        Double.isNaN(displayHeight);
        double d = com.xunmeng.pinduoduo.search.d.b.N;
        Double.isNaN(d);
        noPressStateDelayRecyclerView.setMaxHeight((int) ((displayHeight * 0.6d) - d));
        noPressStateDelayRecyclerView.setAdapter(dVar);
        noPressStateDelayRecyclerView.setClipToPadding(false);
        ab.g(findViewById2, this);
    }

    public void c(boolean z) {
        y(z);
        this.k.g(z);
    }

    public void e(View view) {
        this.t = view;
    }

    public void g(com.xunmeng.pinduoduo.app_search_common.filter.g gVar) {
        this.w = gVar;
    }
}
