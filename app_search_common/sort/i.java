package com.xunmeng.pinduoduo.app_search_common.sort;

import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.widget.BubbleShadowView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class i extends BaseAdapter {

    /* renamed from: a  reason: collision with root package name */
    public a f7834a;
    private final List<SearchSortType> e;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void a(SearchSortType searchSortType);
    }

    @Override // android.widget.Adapter
    /* renamed from: b */
    public SearchSortType getItem(int i) {
        return (SearchSortType) l.y(this.e, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(int i, View view) {
        a aVar = this.f7834a;
        if (aVar != null) {
            aVar.a(getItem(i));
        }
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return l.u(this.e);
    }

    @Override // android.widget.Adapter
    public View getView(final int i, View view, final ViewGroup viewGroup) {
        b bVar;
        if (view == null) {
            b bVar2 = new b();
            View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(c(), viewGroup, false);
            bVar2.f7836a = (TextView) inflate.findViewById(R.id.name);
            inflate.setTag(bVar2);
            bVar = bVar2;
            view = inflate;
        } else {
            bVar = (b) view.getTag();
        }
        if (i == 0) {
            view.setBackgroundResource(R.drawable.pdd_res_0x7f0700e1);
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.app_search_common.sort.i.1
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
        if (bVar.f7836a != null) {
            l.O(bVar.f7836a, ((SearchSortType) l.y(this.e, i)).getOrderTypeName());
            bVar.f7836a.setTextColor(com.xunmeng.pinduoduo.aop_defensor.h.a("#58595b"));
        }
        view.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.app_search_common.sort.j

            /* renamed from: a  reason: collision with root package name */
            private final i f7837a;
            private final int b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f7837a.d(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f7837a = this;
                this.b = i;
            }
        });
        return view;
    }

    public i(List<SearchSortType> list) {
        this.e = list;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        TextView f7836a;

        private b() {
        }
    }

    protected int c() {
        return R.layout.pdd_res_0x7f0c0468;
    }
}
