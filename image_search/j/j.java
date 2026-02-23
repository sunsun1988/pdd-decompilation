package com.xunmeng.pinduoduo.image_search.j;

import android.text.TextUtils;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.image_search.entity.ImageSearchResultEntity;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j extends com.xunmeng.pinduoduo.app_search_common.viewmodel.a<ImageSearchResultEntity> {
    private final com.xunmeng.pinduoduo.image_search.c.d G;
    private WeakReference<a> K;
    private int L;
    private int M;
    private boolean O;
    private int E = -1;
    private int F = -1;
    @Deprecated
    private i H = new i();
    private final Map<String, i> I = new HashMap();
    private boolean J = false;
    private ItemFlex N = new ItemFlex();

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void k(List<ImageSearchResultEntity> list, boolean z, int i, int i2);
    }

    private void P(List<ImageSearchResultEntity> list, boolean z, int i, int i2) {
        a aVar;
        WeakReference<a> weakReference = this.K;
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            aVar.k(list, z, i, i2);
        }
    }

    public void h(com.xunmeng.pinduoduo.image_search.entity.b bVar, boolean z, boolean z2, int i) {
        if (!z2) {
            x(bVar);
        }
        if (this.E != i || z) {
            this.E = i;
            this.b = bVar.getFlip();
            i(bVar.getItems(), z2);
        }
        this.J = false;
    }

    public void j() {
        this.f7838a++;
    }

    public String k() {
        String str = this.b;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        int indexOf = str.indexOf("#");
        if (indexOf < 0) {
            return str;
        }
        int e = com.xunmeng.pinduoduo.basekit.commonutil.b.e(com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, indexOf), this.f7838a);
        return (e + 1) + com.xunmeng.pinduoduo.aop_defensor.i.a(str, indexOf);
    }

    public void l() {
        this.F++;
    }

    public boolean o(int i) {
        if (this.E == i) {
            return true;
        }
        return false;
    }

    public String p() {
        return this.E + "_" + this.F;
    }

    public int q(int i) {
        return i - this.N.getPositionStart(1);
    }

    public int r() {
        return this.N.getCount();
    }

    public int s(int i) {
        return this.N.getItemViewType(i);
    }

    public i t() {
        if (this.O) {
            i iVar = (i) com.xunmeng.pinduoduo.aop_defensor.l.h(this.I, this.G.c());
            if (iVar == null) {
                iVar = new i();
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.I, this.G.c(), iVar);
            }
            this.H = iVar;
        }
        return this.H;
    }

    public void v(a aVar) {
        this.K = new WeakReference<>(aVar);
    }

    public void w() {
        WeakReference<a> weakReference = this.K;
        if (weakReference != null) {
            weakReference.clear();
        }
        this.K = null;
    }

    public boolean z() {
        if (this.M == 2) {
            return true;
        }
        return false;
    }

    public j(com.xunmeng.pinduoduo.image_search.c.d dVar) {
        boolean e = com.xunmeng.pinduoduo.image_search.h.k.e();
        this.O = e;
        if (e) {
            this.N.add(101, new ICondition(this) { // from class: com.xunmeng.pinduoduo.image_search.j.k

                /* renamed from: a  reason: collision with root package name */
                private final j f16494a;

                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return this.f16494a.D();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16494a = this;
                }
            });
            this.N.add(103, new ICondition(this) { // from class: com.xunmeng.pinduoduo.image_search.j.l

                /* renamed from: a  reason: collision with root package name */
                private final j f16495a;

                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return this.f16495a.C();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16495a = this;
                }
            });
        } else {
            this.N.add(101, new ICondition(this) { // from class: com.xunmeng.pinduoduo.image_search.j.m

                /* renamed from: a  reason: collision with root package name */
                private final j f16496a;

                @Override // com.xunmeng.pinduoduo.interfaces.ICondition
                public boolean accept() {
                    return this.f16496a.B();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f16496a = this;
                }
            });
        }
        this.N.add(102, new ICondition(this) { // from class: com.xunmeng.pinduoduo.image_search.j.n

            /* renamed from: a  reason: collision with root package name */
            private final j f16497a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f16497a.A();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f16497a = this;
            }
        });
        ItemFlex itemFlex = this.N;
        List<T> list = this.c;
        list.getClass();
        itemFlex.add(1, o.b(list));
        this.N.add(9998);
        this.N.build();
        this.G = dVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean A() {
        return t().Q();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean B() {
        return t().M();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean C() {
        if (t().M() && !t().L()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean D() {
        if (t().M() && t().L()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.viewmodel.a
    public int g(int i) {
        return q(i);
    }

    public void i(List<ImageSearchResultEntity> list, boolean z) {
        CollectionUtils.removeNull(list);
        if (!z) {
            f();
        } else {
            CollectionUtils.removeDuplicate(this.c, list);
        }
        int r = r();
        this.c.addAll(list);
        P(list, z, r, com.xunmeng.pinduoduo.aop_defensor.l.u(list));
    }

    public void u(JSONObject jSONObject) throws JSONException {
        if (t().M()) {
            jSONObject.put("promotion_list", t().N());
        }
    }

    public void x(com.xunmeng.pinduoduo.image_search.entity.b bVar) {
        this.L = bVar.getMinPriceAb();
        t().H(bVar, false);
        this.M = bVar.getStyle();
    }

    public void n(boolean z) {
        this.J = z;
    }

    public boolean m() {
        return this.J;
    }

    public int y() {
        return this.L;
    }
}
