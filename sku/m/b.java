package com.xunmeng.pinduoduo.sku.m;

import android.content.Context;
import android.support.v4.view.PagerAdapter;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.xunmeng.pinduoduo.entity.AreaNewEntity;
import com.xunmeng.pinduoduo.goods.model.aa;
import com.xunmeng.pinduoduo.sku.m.b;
import com.xunmeng.pinduoduo.sku.m.g;
import com.xunmeng.pinduoduo.sku_service.entity.SkuEntity;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends PagerAdapter implements g.b {

    /* renamed from: a  reason: collision with root package name */
    public a f20939a;
    public List<AreaNewEntity> b;
    public List<AreaNewEntity> c;
    public List<i> d;
    public AreaNewEntity e;
    public AreaNewEntity f;
    public AreaNewEntity g;
    public i h;
    private LayoutInflater n;
    private Context o;
    private List<AreaNewEntity> p;
    private f q;
    private String r;
    private Double s;
    private Double t;
    private String u;
    private aa v;
    private SkuEntity w;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.sku.m.b$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.b.d<AreaNewEntity> {
        final /* synthetic */ int f;
        private LayoutInflater j;

        AnonymousClass1(int i) {
            this.f = i;
        }

        @Override // com.xunmeng.pinduoduo.b.d
        public SimpleHolder<AreaNewEntity> e(ViewGroup viewGroup) {
            if (this.j == null) {
                this.j = LayoutInflater.from(viewGroup.getContext());
            }
            View inflate = this.j.inflate(R.layout.pdd_res_0x7f0c0544, viewGroup, false);
            final int i = this.f;
            inflate.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.sku.m.c

                /* renamed from: a  reason: collision with root package name */
                private final b.AnonymousClass1 f20940a;
                private final int b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f20940a.i(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20940a = this;
                    this.b = i;
                }
            });
            return new SimpleHolder<>(inflate);
        }

        @Override // com.xunmeng.pinduoduo.b.d
        /* renamed from: h */
        public void d(SimpleHolder<AreaNewEntity> simpleHolder, AreaNewEntity areaNewEntity) {
            super.d(simpleHolder, areaNewEntity);
            if (areaNewEntity == null) {
                return;
            }
            TextView textView = (TextView) simpleHolder.findById(R.id.pdd_res_0x7f091722);
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, areaNewEntity.getRegion_name());
            textView.setSelected(areaNewEntity.equals(b.this.j(this.f)));
            simpleHolder.itemView.setTag(areaNewEntity);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void i(int i, View view) {
            Object tag = view.getTag();
            if (tag == null) {
                return;
            }
            AreaNewEntity areaNewEntity = (AreaNewEntity) tag;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        b.this.g = areaNewEntity;
                        b.this.h = null;
                        b.this.d = new ArrayList();
                        b.this.notifyDataSetChanged();
                    }
                } else {
                    b.this.f = areaNewEntity;
                    b.this.g = null;
                    b.this.h = null;
                    b.this.c = areaNewEntity.getChildren();
                    b bVar = b.this;
                    bVar.m(bVar.c);
                    b.this.d = null;
                    b.this.notifyDataSetChanged();
                }
            } else {
                b.this.e = areaNewEntity;
                b.this.f = null;
                b.this.g = null;
                b.this.h = null;
                b.this.b = areaNewEntity.getChildren();
                b.this.c = null;
                b.this.d = null;
                b.this.notifyDataSetChanged();
            }
            if (b.this.f20939a != null) {
                b.this.f20939a.a(areaNewEntity, i);
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(AreaNewEntity areaNewEntity, int i);

        void b(int i);
    }

    private void A(RecyclerView recyclerView, int i) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
        anonymousClass1.b(y(i));
        recyclerView.setAdapter(anonymousClass1);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext()));
        List<AreaNewEntity> y = y(i);
        AreaNewEntity j = j(i);
        if (y != null && j != null) {
            recyclerView.scrollToPosition(Math.max(0, y.indexOf(j(i))));
        }
    }

    private void x(List<AreaNewEntity> list, i iVar) {
        AreaNewEntity areaNewEntity;
        if (iVar == null) {
            return;
        }
        if (!list.isEmpty()) {
            AreaNewEntity areaNewEntity2 = (AreaNewEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0);
            this.e = areaNewEntity2;
            List<AreaNewEntity> children = areaNewEntity2.getChildren();
            this.b = children;
            if (!children.isEmpty()) {
                AreaNewEntity areaNewEntity3 = (AreaNewEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, 0);
                this.f = areaNewEntity3;
                List<AreaNewEntity> children2 = areaNewEntity3.getChildren();
                this.c = children2;
                if (!children2.isEmpty()) {
                    m(this.c);
                    AreaNewEntity areaNewEntity4 = (AreaNewEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, 0);
                    this.g = areaNewEntity4;
                    if (areaNewEntity4 != null && com.xunmeng.pinduoduo.aop_defensor.l.R("all_district_id", areaNewEntity4.getId())) {
                        if (com.xunmeng.pinduoduo.aop_defensor.l.u(this.c) >= 2) {
                            areaNewEntity = (AreaNewEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.c, 1);
                        } else {
                            areaNewEntity = this.g;
                        }
                        this.g = areaNewEntity;
                    }
                    if (this.g != null) {
                        this.d = new ArrayList();
                        this.h = iVar;
                    }
                }
            }
        }
        a aVar = this.f20939a;
        if (aVar != null) {
            aVar.b(getCount());
        }
    }

    private List<AreaNewEntity> y(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return this.c;
            }
            return this.b;
        }
        return this.p;
    }

    private String z(AreaNewEntity areaNewEntity) {
        if (areaNewEntity == null) {
            return com.pushsdk.a.d;
        }
        return areaNewEntity.getId();
    }

    @Override // android.support.v4.view.PagerAdapter
    public void destroyItem(ViewGroup viewGroup, int i, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getCount() {
        if (this.d != null) {
            return 4;
        }
        if (this.c != null) {
            return 3;
        }
        if (this.b != null) {
            return 2;
        }
        if (this.p != null) {
        }
        return 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void i(aa aaVar, List<AreaNewEntity> list, String str, Double d, Double d2, String str2, i iVar, SkuEntity skuEntity) {
        this.p = list;
        this.r = str;
        this.s = d;
        this.t = d2;
        this.u = str2;
        this.v = aaVar;
        this.w = skuEntity;
        x(list, iVar);
    }

    @Override // android.support.v4.view.PagerAdapter
    public Object instantiateItem(ViewGroup viewGroup, int i) {
        if (this.n == null) {
            this.n = LayoutInflater.from(viewGroup.getContext());
        }
        if (i == 3) {
            View inflate = this.n.inflate(R.layout.pdd_res_0x7f0c04fb, (ViewGroup) null);
            viewGroup.addView(inflate, -1, -1);
            f fVar = new f(inflate, this);
            this.q = fVar;
            fVar.g(this.v, this.r, this.s, this.t, this.u, z(this.e), z(this.f), z(this.g), this.h, this.w);
            return inflate;
        }
        View inflate2 = this.n.inflate(R.layout.pdd_res_0x7f0c04fc, (ViewGroup) null);
        viewGroup.addView(inflate2, -1, -1);
        A((RecyclerView) inflate2.findViewById(R.id.pdd_res_0x7f091328), i);
        return inflate2;
    }

    @Override // android.support.v4.view.PagerAdapter
    public boolean isViewFromObject(View view, Object obj) {
        if (view == obj) {
            return true;
        }
        return false;
    }

    public AreaNewEntity j(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                return this.g;
            }
            return this.f;
        }
        return this.e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public List<String> k() {
        String string;
        String string2;
        String str;
        String string3;
        String str2;
        String str3;
        String string4;
        ArrayList arrayList = new ArrayList();
        int count = getCount() - 1;
        if (count != 0) {
            String str4 = com.pushsdk.a.d;
            if (count != 1) {
                if (count != 2) {
                    if (count != 3) {
                        arrayList.add(ImString.getString((int) R.string.app_sku_select_area_empty_text));
                    } else {
                        AreaNewEntity areaNewEntity = this.e;
                        if (areaNewEntity != null) {
                            str2 = areaNewEntity.getRegion_name();
                        } else {
                            str2 = com.pushsdk.a.d;
                        }
                        arrayList.add(str2);
                        AreaNewEntity areaNewEntity2 = this.f;
                        if (areaNewEntity2 != null) {
                            str3 = areaNewEntity2.getRegion_name();
                        } else {
                            str3 = com.pushsdk.a.d;
                        }
                        arrayList.add(str3);
                        AreaNewEntity areaNewEntity3 = this.g;
                        if (areaNewEntity3 != null) {
                            str4 = areaNewEntity3.getRegion_name();
                        }
                        arrayList.add(str4);
                        i iVar = this.h;
                        if (iVar != null) {
                            string4 = iVar.d;
                        } else {
                            string4 = ImString.getString((int) R.string.app_sku_select_area_empty_text);
                        }
                        arrayList.add(string4);
                    }
                } else {
                    AreaNewEntity areaNewEntity4 = this.e;
                    if (areaNewEntity4 != null) {
                        str = areaNewEntity4.getRegion_name();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    arrayList.add(str);
                    AreaNewEntity areaNewEntity5 = this.f;
                    if (areaNewEntity5 != null) {
                        str4 = areaNewEntity5.getRegion_name();
                    }
                    arrayList.add(str4);
                    AreaNewEntity areaNewEntity6 = this.g;
                    if (areaNewEntity6 != null) {
                        string3 = areaNewEntity6.getRegion_name();
                    } else {
                        string3 = ImString.getString((int) R.string.app_sku_select_area_empty_text);
                    }
                    arrayList.add(string3);
                }
            } else {
                AreaNewEntity areaNewEntity7 = this.e;
                if (areaNewEntity7 != null) {
                    str4 = areaNewEntity7.getRegion_name();
                }
                arrayList.add(str4);
                AreaNewEntity areaNewEntity8 = this.f;
                if (areaNewEntity8 != null) {
                    string2 = areaNewEntity8.getRegion_name();
                } else {
                    string2 = ImString.getString((int) R.string.app_sku_select_area_empty_text);
                }
                arrayList.add(string2);
            }
        } else {
            AreaNewEntity areaNewEntity9 = this.e;
            if (areaNewEntity9 != null) {
                string = areaNewEntity9.getRegion_name();
            } else {
                string = ImString.getString((int) R.string.app_sku_select_area_empty_text);
            }
            arrayList.add(string);
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.sku.m.g.b
    public void l(i iVar) {
        this.h = iVar;
        a aVar = this.f20939a;
        if (aVar != null) {
            aVar.a(null, 3);
        }
    }

    public void m(List<AreaNewEntity> list) {
        if (list == null) {
            list = new LinkedList<>();
        }
        if (list.isEmpty()) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(list, 0, new AreaNewEntity("all_district_id", ImString.getString((int) R.string.app_sku_all_district_region), null));
        } else if (!com.xunmeng.pinduoduo.aop_defensor.l.R("all_district_id", ((AreaNewEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getId())) {
            com.xunmeng.pinduoduo.aop_defensor.l.C(list, 0, new AreaNewEntity("all_district_id", ImString.getString((int) R.string.app_sku_all_district_region), null));
        }
    }

    public b(Context context) {
        this.o = context;
    }

    @Override // android.support.v4.view.PagerAdapter
    public int getItemPosition(Object obj) {
        return -2;
    }
}
