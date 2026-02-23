package com.xunmeng.pinduoduo.search.q;

import android.arch.lifecycle.LifecycleOwner;
import android.arch.lifecycle.MutableLiveData;
import android.arch.lifecycle.Observer;
import android.arch.lifecycle.ViewModelProviders;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.Editable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.search.holder.o;
import com.xunmeng.pinduoduo.search.r.af;
import com.xunmeng.pinduoduo.search.s.u;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends com.xunmeng.pinduoduo.app_search_common.e.c implements c {
    public static com.android.efix.a y;
    private d H;
    private final g I;
    private final MutableLiveData<List<com.xunmeng.pinduoduo.search.q.a.d>> J;
    private String K;
    private String L;
    private List<String> M;
    private List<com.xunmeng.pinduoduo.search.q.a.d> N;
    private final BaseFragment O;

    private void P(String str, String str2, List<com.xunmeng.pinduoduo.search.q.a.d> list, List<String> list2) {
        String str3;
        int i = 0;
        if (com.android.efix.d.c(new Object[]{str, str2, list, list2}, this, y, false, 11687).f1422a) {
            return;
        }
        this.K = str;
        this.L = str2;
        this.N = list;
        if (list != null && !list.isEmpty() && this.b.getText() != null && !TextUtils.isEmpty(this.b.getText().toString())) {
            String str4 = null;
            if (this.e instanceof FragmentActivity) {
                MainSearchViewModel mainSearchViewModel = (MainSearchViewModel) ViewModelProviders.of((FragmentActivity) this.e).get(MainSearchViewModel.class);
                str4 = mainSearchViewModel.C().b();
                String f = mainSearchViewModel.C().f();
                i = mainSearchViewModel.m();
                str3 = f;
            } else {
                str3 = null;
            }
            n().r(str, str2, list);
            n().p(list2);
            this.J.postValue(list);
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                String d = ((com.xunmeng.pinduoduo.search.q.a.d) V.next()).d();
                if (!TextUtils.isEmpty(d)) {
                    arrayList.add(d);
                }
            }
            this.M = arrayList;
            af.f(this.O).pageElSn(97687).pageSection("rec_query_list").appendSafely("sug_sn", str2).appendSafely("suggest", (Object) new JSONArray((Collection) arrayList)).appendSafely("req_id", str4).appendSafely("query", str).appendSafely("origin_query", str).appendSafely("sug_srch_type", (Object) Integer.valueOf(i)).appendSafely("button_query_list", Q(list)).appendSafely("q_search", str3).impr().track();
            f.a(this.O, this.e, this.I.l(), list, str4);
            return;
        }
        n().j();
        this.J.postValue(list);
    }

    private String Q(List<com.xunmeng.pinduoduo.search.q.a.d> list) {
        List<String> f;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{list}, this, y, false, 11693);
        if (c.f1422a) {
            return (String) c.b;
        }
        StringBuilder sb = new StringBuilder();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            com.xunmeng.pinduoduo.search.q.a.d dVar = (com.xunmeng.pinduoduo.search.q.a.d) V.next();
            String d = dVar.d();
            if (d != null && !d.isEmpty() && (f = dVar.f()) != null && !f.isEmpty()) {
                sb.append(d);
                sb.append(":");
                Iterator V2 = l.V(f);
                boolean z = false;
                while (V2.hasNext()) {
                    String str = (String) V2.next();
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                        sb.append(",");
                        z = true;
                    }
                }
                int length = sb.length();
                if (z) {
                    if (length > 1) {
                        sb.delete(length - 1, length);
                    }
                    sb.append(";");
                } else if (length > l.m(d) + 1) {
                    sb.delete(length - (l.m(d) + 1), length);
                }
            }
        }
        return sb.toString();
    }

    private void R(String str, String str2, List<com.xunmeng.pinduoduo.search.q.a.d> list, List<String> list2) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{str, str2, list, list2}, this, y, false, 11699).f1422a) {
            return;
        }
        LinkedList linkedList = new LinkedList(list);
        linkedList.removeAll(Collections.singletonList(null));
        boolean isEmpty = linkedList.isEmpty();
        if (isEmpty) {
            HashMap hashMap = new HashMap(1);
            l.I(hashMap, "origin_query", str);
            af.c(this.O, 8500622, hashMap);
            u.J();
        }
        Editable text = this.b.getText();
        g gVar = this.I;
        if (!isEmpty && text != null && !TextUtils.isEmpty(text.toString())) {
            z = true;
        }
        gVar.n(z);
        P(str, str2, linkedList, list2);
        r();
    }

    public void B() {
        List<com.xunmeng.pinduoduo.search.q.a.d> list;
        String str;
        int i = 0;
        if (!com.android.efix.d.c(new Object[0], this, y, false, 11690).f1422a && (list = this.N) != null && !list.isEmpty() && this.b.getText() != null && !TextUtils.isEmpty(this.b.getText().toString())) {
            String str2 = null;
            if (this.e instanceof FragmentActivity) {
                MainSearchViewModel mainSearchViewModel = (MainSearchViewModel) ViewModelProviders.of((FragmentActivity) this.e).get(MainSearchViewModel.class);
                str2 = mainSearchViewModel.C().b();
                str = mainSearchViewModel.C().f();
                i = mainSearchViewModel.m();
            } else {
                str = null;
            }
            af.f(this.O).pageElSn(97687).pageSection("rec_query_list").appendSafely("sug_sn", this.L).appendSafely("suggest", (Object) new JSONArray((Collection) this.M)).appendSafely("req_id", str2).appendSafely("query", this.K).appendSafely("origin_query", this.K).appendSafely("sug_srch_type", (Object) Integer.valueOf(i)).appendSafely("button_query_list", Q(this.N)).appendSafely("q_search", str).impr().track();
            f.a(this.O, this.e, this.I.l(), this.N, str2);
        }
    }

    public void C(String str, com.xunmeng.pinduoduo.search.q.a.f fVar) {
        List<com.xunmeng.pinduoduo.search.q.a.d> emptyList;
        List<String> list;
        if (com.android.efix.d.c(new Object[]{str, fVar}, this, y, false, 11698).f1422a) {
            return;
        }
        String str2 = null;
        if (fVar != null) {
            str2 = fVar.b();
            emptyList = fVar.d();
            list = fVar.a();
        } else {
            emptyList = Collections.emptyList();
            list = null;
        }
        R(str, str2, emptyList, list);
    }

    public void D(LifecycleOwner lifecycleOwner, Observer<List<com.xunmeng.pinduoduo.search.q.a.d>> observer) {
        if (com.android.efix.d.c(new Object[]{lifecycleOwner, observer}, this, y, false, 11701).f1422a) {
            return;
        }
        this.J.observe(lifecycleOwner, observer);
    }

    public void E(Observer<List<com.xunmeng.pinduoduo.search.q.a.d>> observer) {
        if (com.android.efix.d.c(new Object[]{observer}, this, y, false, 11703).f1422a) {
            return;
        }
        this.J.removeObserver(observer);
    }

    public void F() {
        this.j = null;
    }

    public void G(a aVar) {
        g gVar;
        if (!com.android.efix.d.c(new Object[]{aVar}, this, y, false, 11704).f1422a && (gVar = this.I) != null) {
            gVar.p(aVar);
        }
    }

    @Override // com.xunmeng.pinduoduo.search.q.c
    public void a(boolean z, int i) {
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Integer(i)}, this, y, false, 11706).f1422a && this.d != null) {
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (!z) {
                    i = 0;
                }
                marginLayoutParams.bottomMargin = i;
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.e.c
    public void m() {
        if (com.android.efix.d.c(new Object[0], this, y, false, 11684).f1422a || this.c == null) {
            return;
        }
        this.c.setAdapter(n());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.e);
        linearLayoutManager.setOrientation(1);
        this.c.setLayoutManager(linearLayoutManager);
        this.c.setFocusable(false);
        com.xunmeng.pinduoduo.app_search_common.widgets.a aVar = new com.xunmeng.pinduoduo.app_search_common.widgets.a() { // from class: com.xunmeng.pinduoduo.search.q.h.1
            public static com.android.efix.a j;

            @Override // com.xunmeng.pinduoduo.app_search_common.widgets.a
            public boolean i(RecyclerView recyclerView, View view) {
                com.android.efix.e c = com.android.efix.d.c(new Object[]{recyclerView, view}, this, j, false, 11660);
                if (c.f1422a) {
                    return ((Boolean) c.b).booleanValue();
                }
                RecyclerView.ViewHolder findContainingViewHolder = recyclerView.findContainingViewHolder(view);
                if (findContainingViewHolder != null && (findContainingViewHolder instanceof o)) {
                    return false;
                }
                return super.i(recyclerView, view);
            }
        };
        aVar.g(com.xunmeng.pinduoduo.app_search_common.b.a.q);
        aVar.f(w());
        this.c.addItemDecoration(aVar);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.e.c
    public void u() {
        if (com.android.efix.d.c(new Object[0], this, y, false, 11696).f1422a) {
            return;
        }
        P(null, null, null, null);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.e.c
    /* renamed from: z */
    public d n() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, y, false, 11685);
        if (c.f1422a) {
            return (d) c.b;
        }
        if (this.H == null) {
            this.H = new d(this.e);
        }
        return this.H;
    }

    public h(BaseFragment baseFragment, View view, EditText editText, boolean z) {
        super(view, editText);
        this.J = new MutableLiveData<>();
        this.O = baseFragment;
        g gVar = new g(this, baseFragment);
        this.I = gVar;
        gVar.k(z);
        if (this.c != null) {
            this.c.setItemAnimator(null);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.e.c
    /* renamed from: A */
    public g o() {
        return this.I;
    }
}
