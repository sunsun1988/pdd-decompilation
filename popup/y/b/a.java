package com.xunmeng.pinduoduo.popup.y.b;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.fastjs.api.FastJsWebView;
import com.xunmeng.pinduoduo.popup.container.UniPopupContainer;
import com.xunmeng.pinduoduo.popup.i.e;
import com.xunmeng.pinduoduo.widget.CustomWebView;
import com.xunmeng.pinduoduo.widget.nested.a.c;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public InterfaceC0789a f19517a;
    private e g;
    private Set<WeakReference<View>> h = new HashSet();
    RecyclerView.OnScrollListener b = new RecyclerView.OnScrollListener() { // from class: com.xunmeng.pinduoduo.popup.y.b.a.1
        @Override // android.support.v7.widget.RecyclerView.OnScrollListener
        public void onScrolled(RecyclerView recyclerView, int i, int i2) {
            super.onScrolled(recyclerView, i, i2);
            a.this.f19517a.j(i, i2);
        }
    };
    c c = new c() { // from class: com.xunmeng.pinduoduo.popup.y.b.a.2
        @Override // com.xunmeng.pinduoduo.widget.nested.a.c
        public void onScrollChanged(int i, int i2, int i3, int i4) {
            a.this.f19517a.j(i - i3, i2 - i4);
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.popup.y.b.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0789a {
        void j(int i, int i2);
    }

    private List<View> j(ViewGroup viewGroup) {
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList();
        arrayDeque.add(viewGroup);
        while (!arrayDeque.isEmpty()) {
            ViewGroup viewGroup2 = (ViewGroup) arrayDeque.poll();
            if (viewGroup2 != null && viewGroup2.getChildCount() != 0) {
                for (int i = 0; i < viewGroup2.getChildCount(); i++) {
                    View childAt = viewGroup2.getChildAt(i);
                    if (viewGroup2 == viewGroup && (childAt instanceof UniPopupContainer)) {
                        Logger.logI(com.pushsdk.a.d, "\u0005\u00074wg", "0");
                    } else {
                        if ((childAt instanceof RecyclerView) || (childAt instanceof FastJsWebView)) {
                            arrayList.add(childAt);
                        }
                        if (childAt instanceof ViewGroup) {
                            arrayDeque.add((ViewGroup) childAt);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    private boolean k(View view) {
        Iterator<WeakReference<View>> it = this.h.iterator();
        while (it.hasNext()) {
            View view2 = it.next().get();
            if (view2 == null) {
                it.remove();
            } else if (view == view2) {
                return false;
            }
        }
        return true;
    }

    private void l(View view) {
        if (view instanceof RecyclerView) {
            ((RecyclerView) view).addOnScrollListener(this.b);
        }
        if (view instanceof CustomWebView) {
            ((CustomWebView) view).W(this.c);
        }
    }

    private ViewGroup m() {
        UniPopupContainer uniPopupContainer = this.g.getUniPopupContainer();
        if (uniPopupContainer == null) {
            return null;
        }
        ViewParent parent = uniPopupContainer.getParent();
        if (!(parent instanceof ViewGroup)) {
            return null;
        }
        return (ViewGroup) parent;
    }

    public void f() {
        for (WeakReference<View> weakReference : this.h) {
            View view = weakReference.get();
            if (view instanceof RecyclerView) {
                ((RecyclerView) view).removeOnScrollListener(this.b);
            }
            if (view instanceof CustomWebView) {
                ((CustomWebView) view).aa(this.c);
            }
        }
    }

    public a(e eVar) {
        this.g = eVar;
    }

    private void i(List<View> list) {
        Iterator V = l.V(list);
        while (V.hasNext()) {
            View view = (View) V.next();
            if (view.isShown() && k(view)) {
                this.h.add(new WeakReference<>(view));
                l(view);
            }
        }
    }

    public void d() {
        ViewGroup m = m();
        if (m != null && m.getChildCount() != 0) {
            i(j(m));
        }
    }

    public void e(InterfaceC0789a interfaceC0789a) {
        this.f19517a = interfaceC0789a;
    }
}
