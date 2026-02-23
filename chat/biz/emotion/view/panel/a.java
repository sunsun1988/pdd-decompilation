package com.xunmeng.pinduoduo.chat.biz.emotion.view.panel;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.chat.biz.emotion.a.c;
import com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.e;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a extends PagerAdapter {

    /* renamed from: a  reason: collision with root package name */
    public c f9183a;
    private com.xunmeng.pinduoduo.chat.biz.emotion.a b;
    private List<com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a> c;
    private View[] d;

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        return l.u(this.c);
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public a(com.xunmeng.pinduoduo.chat.biz.emotion.a aVar, List<com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a> list) {
        this.b = aVar;
        this.c = list;
        this.d = new View[l.u(list)];
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        Context context = viewGroup.getContext();
        View view = this.d[i];
        if (view == null) {
            com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a aVar = (com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a) l.y(this.c, i);
            View b = aVar.b(context);
            if (aVar.e()) {
                ((com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.a) aVar).h = this.b.e;
            } else if (aVar.f()) {
                e eVar = (e) aVar;
                eVar.k(this.b.B());
                eVar.h = this.f9183a;
            }
            this.d[i] = b;
            view = b;
        }
        viewGroup.addView(view);
        return view;
    }
}
