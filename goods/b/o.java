package com.xunmeng.pinduoduo.goods.b;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bumptech.glide.Priority;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.f;
import com.xunmeng.pinduoduo.goods.util.aq;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.widget.HorizontalRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class o extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    private static final Object f15672a = new Object();
    public static com.android.efix.a j;
    private LayoutInflater b;
    private boolean e;
    protected HorizontalRecyclerView k;
    protected f.a l;
    protected aq m;
    protected c n;
    protected b o;
    protected Context p;
    protected List<f.a> q;
    protected String r;
    protected int s;
    public float t;
    public int u;
    protected boolean v;
    public boolean w;
    public int x;
    public int y;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(int i, int i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d extends RecyclerView.ViewHolder {
        private TextView c;
        private View d;

        public void a(int i) {
            this.d.getLayoutParams().height = i;
            this.d.getLayoutParams().width = i;
        }

        public void b(String str) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, str);
            ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
            if (TextUtils.isEmpty(str)) {
                layoutParams.width = com.xunmeng.pinduoduo.goods.utils.a.e;
            }
        }

        public d(View view) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.tv_title);
            this.d = view.findViewById(R.id.pdd_res_0x7f091bee);
        }
    }

    public o(Context context, f.a aVar, aq aqVar, HorizontalRecyclerView horizontalRecyclerView, int i) {
        this(context, aVar, aqVar, horizontalRecyclerView, i, false);
    }

    private void f(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, j, false, 7091).f1422a) {
            return;
        }
        this.k.smoothScrollToPosition(i);
    }

    public int C() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, j, false, 7099);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        aq aqVar = this.m;
        if (aqVar == null || aqVar.b == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.m.b);
    }

    public void c() {
        aq aqVar;
        if (com.android.efix.d.c(new Object[0], this, j, false, 7088).f1422a || (aqVar = this.m) == null) {
            return;
        }
        String str = aqVar.g;
        this.r = str;
        if (TextUtils.isEmpty(str)) {
            this.r = ImString.getString((int) R.string.goods_detail_preview_sku_name);
        }
        this.q = this.m.o();
        this.o = new b(this) { // from class: com.xunmeng.pinduoduo.goods.b.p
            private final o b;

            @Override // com.xunmeng.pinduoduo.goods.b.o.b
            public void a(int i, int i2) {
                this.b.D(i, i2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        };
    }

    public void d(int i) {
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, j, false, 7089).f1422a) {
            return;
        }
        if (this.e) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.p).b(8114627).n().p();
        } else if (i >= 2) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.p).b(3719589).f("pic_num", i - 2).n().p();
        } else if (i == 0) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.p).b(3719588).n().p();
        }
    }

    public List<Trackable> findTrackables(List<Integer> list) {
        aq aqVar;
        int i;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{list}, this, j, false, 7100);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        if (this.e || list == null || com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 0 || (aqVar = this.m) == null || aqVar.c == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            int b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next());
            if (b2 == 0) {
                arrayList.add(new com.xunmeng.pinduoduo.goods.z.z(com.pushsdk.a.d, -1));
            } else if (b2 >= 2 && b2 - 2 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.m.c)) {
                arrayList.add(new com.xunmeng.pinduoduo.goods.z.z((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.m.c, i), i));
            }
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[0], this, j, false, 7098);
        if (c2.f1422a) {
            return ((Integer) c2.b).intValue();
        }
        return C() + 2;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        List<f.a> list;
        int i2;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i)}, this, j, false, 7096).f1422a) {
            return;
        }
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType == 2 && (list = this.q) != null && i - 2 >= 0 && i2 < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && this.n != null) {
                    a aVar = (a) viewHolder;
                    f.a aVar2 = (f.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.q, i2);
                    if (this.n.f15675a == 2 && i == this.n.b) {
                        z = true;
                    }
                    aVar.d(aVar2, z, this.e);
                    return;
                }
                return;
            }
            ((d) viewHolder).b(this.r);
            return;
        }
        a aVar3 = (a) viewHolder;
        f.a aVar4 = this.l;
        if (this.n.f15675a == 0) {
            z = true;
        }
        aVar3.d(aVar4, z, this.e);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List<Object> list) {
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{viewHolder, new Integer(i), list}, this, j, false, 7094).f1422a) {
            return;
        }
        if (list != null && !list.isEmpty()) {
            if (f15672a == com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)) {
                int itemViewType = getItemViewType(i);
                if (itemViewType != 0) {
                    if (itemViewType == 2) {
                        a aVar = (a) viewHolder;
                        if (this.n.f15675a == 2 && i == this.n.b) {
                            z = true;
                        }
                        aVar.e(z);
                        return;
                    }
                    return;
                }
                a aVar2 = (a) viewHolder;
                if (this.n.f15675a == 0) {
                    z = true;
                }
                aVar2.e(z);
                return;
            }
            return;
        }
        onBindViewHolder(viewHolder, i);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        ProductDetailFragment d2;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{viewGroup, new Integer(i)}, this, j, false, 7092);
        if (c2.f1422a) {
            return (RecyclerView.ViewHolder) c2.b;
        }
        if (this.b == null) {
            this.b = LayoutInflater.from(viewGroup.getContext());
        }
        int itemViewType = getItemViewType(i);
        if (itemViewType != 0) {
            if (itemViewType != 1) {
                if (itemViewType != 2) {
                    return new EmptyHolder(viewGroup);
                }
                a aVar = new a(this.b.inflate(R.layout.pdd_res_0x7f0c077a, viewGroup, false), 2, this.o);
                aVar.b(this.s, this.u, this.v);
                aVar.c(this.t);
                return aVar;
            }
            d dVar = new d(this.b.inflate(R.layout.pdd_res_0x7f0c077b, viewGroup, false));
            dVar.a(this.s);
            if (com.xunmeng.pinduoduo.goods.util.j.cc() && (d2 = com.xunmeng.pinduoduo.goods.util.n.d(this.p)) != null && d2.e != null) {
                d2.e.G = true;
            }
            return dVar;
        }
        a aVar2 = new a(this.b.inflate(R.layout.pdd_res_0x7f0c077a, viewGroup, false), 0, this.o);
        aVar2.b(this.s, this.u, this.v);
        aVar2.c(this.t);
        if (aVar2.itemView.getLayoutParams() instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) aVar2.itemView.getLayoutParams()).rightMargin = 0;
        }
        return aVar2;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (!com.android.efix.d.c(new Object[]{list}, this, j, false, 7102).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Trackable trackable = (Trackable) V.next();
                if (trackable instanceof com.xunmeng.pinduoduo.goods.z.l) {
                    ((com.xunmeng.pinduoduo.goods.z.l) trackable).d(this.p);
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        if (com.android.efix.d.c(new Object[]{list}, this, j, false, 7103).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }

    public void z(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, j, false, 7090).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.ci() && !this.k.isAttachedToWindow()) {
            this.w = true;
            this.x = i;
            this.y = i2;
            return;
        }
        int i3 = this.n.b;
        int i4 = this.n.f15675a;
        if (i3 == i2 && i == i4) {
            return;
        }
        if (i == 0) {
            this.n.c();
            Object obj = f15672a;
            notifyItemChanged(i2, obj);
            notifyItemChanged(i3, obj);
        } else if (i == 2) {
            this.n.d(i2);
            Object obj2 = f15672a;
            notifyItemChanged(i2, obj2);
            notifyItemChanged(i3, obj2);
        }
        f(i2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends RecyclerView.ViewHolder implements View.OnClickListener {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15674a;
        private View f;
        private FlexibleImageView g;
        private FlexibleImageView h;
        private FlexibleView i;
        private FlexibleConstraintLayout j;
        private ConstraintLayout k;
        private TextView l;
        private TextView m;
        private int n;
        private b o;

        public void b(int i, int i2, boolean z) {
            if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2), new Byte(z ? (byte) 1 : (byte) 0)}, this, f15674a, false, 7080).f1422a) {
                return;
            }
            this.j.getLayoutParams().height = i;
            this.g.getLayoutParams().height = i;
            this.g.getLayoutParams().width = i;
        }

        public void c(float f) {
            if (com.android.efix.d.c(new Object[]{new Float(f)}, this, f15674a, false, 7082).f1422a) {
                return;
            }
            this.i.getRender().ae(ScreenUtil.dip2px(f));
        }

        public void d(f.a aVar, boolean z, boolean z2) {
            if (com.android.efix.d.c(new Object[]{aVar, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f15674a, false, 7085).f1422a) {
                return;
            }
            int dip2px = ScreenUtil.dip2px(38.0f);
            if (aVar == null) {
                return;
            }
            GlideUtils.with(this.itemView.getContext()).load(aVar.b).error(R.drawable.pdd_res_0x7f070570).pageSn(10014L).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).isWebp(true).override(dip2px, dip2px).priority(Priority.IMMEDIATE).into(this.g);
            boolean z3 = aVar.d;
            if (TextUtils.equals("true", com.xunmeng.pinduoduo.goods.util.j.bb()) && z3 && !z2) {
                this.h.setVisibility(0);
                GlideUtils.with(this.itemView.getContext()).load(ImString.getString((int) R.string.goods_detail_sku_preview_hot_sale_icon_url)).error(R.drawable.pdd_res_0x7f070570).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).decodeDesiredSize(ScreenUtil.dip2px(14.0f), ScreenUtil.dip2px(14.0f)).priority(Priority.IMMEDIATE).into(this.h);
            } else {
                this.h.setVisibility(4);
            }
            this.j.setOnClickListener(this);
            e(z);
            List<String> f = aVar.f();
            Context context = this.itemView.getContext();
            if (f != null && com.xunmeng.pinduoduo.aop_defensor.l.u(f) > 0 && context != null) {
                this.k.setVisibility(0);
                this.g.g(0.0f);
                this.g.e(0.0f);
                this.g.f(com.xunmeng.pinduoduo.goods.utils.a.e);
                this.g.d(com.xunmeng.pinduoduo.goods.utils.a.e);
                com.xunmeng.pinduoduo.amui.flexibleview.a.a render = this.j.getRender();
                render.T(context.getResources().getColor(R.color.pdd_res_0x7f0602fb));
                render.X(context.getResources().getColor(R.color.pdd_res_0x7f0602fc));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(f, 0));
                if (com.xunmeng.pinduoduo.aop_defensor.l.u(f) > 1) {
                    this.m.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, (CharSequence) com.xunmeng.pinduoduo.aop_defensor.l.y(f, 1));
                    return;
                }
                this.m.setVisibility(8);
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.m, com.pushsdk.a.d);
                return;
            }
            com.xunmeng.pinduoduo.amui.flexibleview.a.a render2 = this.j.getRender();
            render2.T(0);
            render2.X(0);
            this.k.setVisibility(8);
        }

        public void e(boolean z) {
            if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f15674a, false, 7086).f1422a && this.j.isSelected() != z) {
                this.j.setSelected(z);
            }
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (com.android.efix.d.c(new Object[]{view}, this, f15674a, false, 7087).f1422a) {
                return;
            }
            if (this.j.isSelected()) {
                Logger.logI(com.pushsdk.a.d, "\u0005\u00073zk", "0");
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073zl", "0");
            this.o.a(this.n, getLayoutPosition());
        }

        public a(View view, int i, b bVar) {
            super(view);
            this.n = i;
            this.o = bVar;
            this.f = view.findViewById(R.id.pdd_res_0x7f09065d);
            this.g = (FlexibleImageView) view.findViewById(R.id.pdd_res_0x7f090b9e);
            this.h = (FlexibleImageView) view.findViewById(R.id.pdd_res_0x7f090678);
            this.i = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091245);
            this.k = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f09124b);
            this.l = (TextView) view.findViewById(R.id.pdd_res_0x7f091249);
            this.m = (TextView) view.findViewById(R.id.pdd_res_0x7f09124a);
            FlexibleConstraintLayout flexibleConstraintLayout = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090334);
            this.j = flexibleConstraintLayout;
            flexibleConstraintLayout.setSelected(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {

        /* renamed from: a  reason: collision with root package name */
        int f15675a = 0;
        int b;

        public void c() {
            this.f15675a = 0;
            this.b = 0;
        }

        public void d(int i) {
            this.f15675a = 2;
            this.b = i;
        }

        c() {
        }
    }

    public o(Context context, f.a aVar, aq aqVar, HorizontalRecyclerView horizontalRecyclerView) {
        this(context, aVar, aqVar, horizontalRecyclerView, com.xunmeng.pinduoduo.goods.utils.a.P);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i != 0) {
            if (i == 1) {
                return 1;
            }
            return 2;
        }
        return 0;
    }

    public o(Context context, f.a aVar, aq aqVar, HorizontalRecyclerView horizontalRecyclerView, int i, boolean z) {
        this.q = null;
        this.s = com.xunmeng.pinduoduo.goods.utils.a.P;
        this.t = 1.0f;
        this.e = false;
        this.u = com.xunmeng.pinduoduo.goods.utils.a.e;
        this.v = false;
        this.w = false;
        this.x = 0;
        this.y = 0;
        this.p = context;
        this.l = aVar;
        this.m = aqVar;
        this.k = horizontalRecyclerView;
        if (com.xunmeng.pinduoduo.goods.util.j.ci()) {
            this.k.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.goods.b.o.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(View view) {
                    if (o.this.w) {
                        o.this.w = false;
                        o oVar = o.this;
                        oVar.z(oVar.x, o.this.y);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(View view) {
                }
            });
        }
        this.n = new c();
        this.s = i;
        this.e = z;
        c();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(int i, int i2) {
        boolean z;
        d(i2);
        z(i, i2);
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        com.xunmeng.pinduoduo.goods.util.w.a("goods_preview_sku_selected_changed_v2", z, A(i2), this.m);
    }

    public static int A(int i) {
        return i - 2;
    }

    public static int B(int i) {
        return i + 2;
    }
}
