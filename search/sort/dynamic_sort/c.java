package com.xunmeng.pinduoduo.search.sort.dynamic_sort;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.entity.sort.a;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import com.xunmeng.pinduoduo.widget.BubbleShadowView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends BaseAdapter {
    private a e;
    private List<a.C0421a> f;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(int i, a.C0421a c0421a);
    }

    @Override // android.widget.Adapter
    /* renamed from: b */
    public a.C0421a getItem(int i) {
        return (a.C0421a) l.y(this.f, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(int i, View view) {
        a aVar = this.e;
        if (aVar != null) {
            aVar.a(i, getItem(i));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return l.u(this.f);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, final ViewGroup viewGroup) {
        b bVar;
        int i2;
        if (view == null) {
            b bVar2 = new b();
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c(), viewGroup, false);
            bVar2.f20444a = (TextView) inflate.findViewById(R.id.name);
            inflate.setTag(bVar2);
            bVar = bVar2;
            view = inflate;
        } else {
            bVar = (b) view.getTag();
        }
        if (i == 0) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700e1);
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.c.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    ViewParent parent = viewGroup.getParent();
                    if (parent instanceof BubbleShadowView) {
                        BubbleShadowView bubbleShadowView = (BubbleShadowView) parent;
                        int action = motionEvent.getAction();
                        if (action != 0) {
                            if (action == 1 || action == 3) {
                                bubbleShadowView.e(-1, false);
                            }
                        } else {
                            bubbleShadowView.e(viewGroup.getContext().getResources().getColor(R.color.pdd_res_0x7f0602c4), false);
                        }
                    }
                    return false;
                }
            });
        } else if (i == getCount() - 1) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d8);
        } else {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700d9);
        }
        MainSearchViewModel c = z.c(view.getContext());
        if (bVar != null && bVar.f20444a != null) {
            if (c.a()) {
                bVar.f20444a.setTextSize(1, 16.0f);
            } else {
                bVar.f20444a.setTextSize(1, 14.0f);
            }
            l.O(bVar.f20444a, ((a.C0421a) l.y(this.f, i)).b);
            TextView textView = bVar.f20444a;
            if (getItem(i).isSelected()) {
                i2 = -2085340;
            } else {
                i2 = -15395562;
            }
            textView.setTextColor(i2);
        }
        view.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.d

            /* renamed from: a  reason: collision with root package name */
            private final c f20445a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20445a.d(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20445a = this;
                this.b = i;
            }
        });
        return view;
    }

    public c(List<a.C0421a> list) {
        this.f = list;
    }

    public void a(a aVar) {
        this.e = aVar;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f20444a;

        private b() {
        }
    }

    protected int c() {
        return R.layout.pdd_res_0x7f0c0468;
    }
}
