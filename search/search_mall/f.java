package com.xunmeng.pinduoduo.search.search_mall;

import android.content.Context;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.MallHeaderTagManager;
import com.xunmeng.pinduoduo.search.search_mall.j;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends SimpleHolder<j.a> implements com.xunmeng.pinduoduo.search.k.e {
    private static int l;
    private static int m;
    private static int n;
    private String A;
    private String B;
    private String C;
    private j.a D;
    private a E;
    private LinearLayout F;
    private ImageView G;
    private TextView H;
    private IconSVGView I;
    private View J;
    private ViewGroup K;
    private TextView L;
    private int M;
    private d N;
    private boolean O;
    private String P;
    private View.OnClickListener Q;

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.search.search_mall.c f20421a;
    public j.a b;
    public Context c;
    public int d;
    private final IconSVGView o;
    private final View p;
    private ImageView q;
    private LinearLayout r;
    private LinearLayout s;
    private ImageView t;
    private View u;
    private final LinearLayout v;
    private final View w;
    private ViewGroup x;
    private RecyclerView y;
    private TextView z;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends com.xunmeng.pinduoduo.app_search_common.a.a<Goods, c> implements ITrack {
        private String r;
        private int s;
        private String t;
        private String u;

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public List<Trackable> findTrackables(List<Integer> list) {
            if (list != null && l.u(list) != 0) {
                ArrayList arrayList = new ArrayList();
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    int b = p.b((Integer) V.next());
                    Goods goods = (Goods) l.y(g(), b);
                    if (goods != null) {
                        arrayList.add(new com.xunmeng.pinduoduo.search.r.h(goods, this.u, b));
                    }
                }
                return arrayList;
            }
            return null;
        }

        public void n(String str, int i, String str2, String str3, List<Goods> list) {
            this.r = str;
            this.s = i;
            this.t = str2;
            this.u = str3;
            super.h(list);
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void track(List<Trackable> list) {
            if (list != null) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    Trackable trackable = (Trackable) V.next();
                    if (trackable instanceof com.xunmeng.pinduoduo.search.r.h) {
                        com.xunmeng.pinduoduo.search.r.h hVar = (com.xunmeng.pinduoduo.search.r.h) trackable;
                        Goods goods = (Goods) hVar.t;
                        EventTrackSafetyUtils.with(this.b).impr().pageElSn(373287).append("mall_id", this.r).append("mall_type", this.t).append("mall_idx", this.s).append("idx", hVar.f20371a).appendSafely("p_search", (Object) goods.p_search).append("goods_id", goods.getGoodsId()).track();
                    }
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a
        /* renamed from: o */
        public c k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
            return c.a(layoutInflater, viewGroup);
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
        /* renamed from: p */
        public void onBindViewHolder(c cVar, int i) {
            super.onBindViewHolder(cVar, i);
            cVar.bindData(f(i));
        }

        @Override // com.xunmeng.pinduoduo.app_search_common.a.a
        /* renamed from: q */
        public void l(int i, Goods goods) {
            super.l(i, goods);
            Map<String, String> track = EventTrackSafetyUtils.with(this.b).pageElSn(373287).append("mall_id", this.r).append("mall_type", this.t).append("mall_idx", this.s).append("idx", i).append("goods_id", goods.getGoodsId()).appendSafely("p_search", (Object) goods.p_search).click().track();
            com.xunmeng.pinduoduo.search.s.j.d(this.b, goods, new Postcard().setPage_from("23"), track);
        }

        a(Context context) {
            super(context);
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void trackEnd(List list) {
            com.xunmeng.pinduoduo.util.impr.b.a(this, list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class c extends SimpleHolder<Goods> {
        private Context c;
        private ImageView d;
        private TextView e;
        private View f;

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: b */
        public void bindData(Goods goods) {
            if (goods == null) {
                l.T(this.itemView, 8);
                return;
            }
            l.T(this.itemView, 0);
            if (goods.getPriceType() != 0 && !TextUtils.isEmpty(goods.getPriceInfo())) {
                l.O(this.e, ImString.getStringForAop(this.c.getResources(), R.string.app_search_result_adverse_goods_text_symbol).concat(goods.getPriceInfo()));
            } else {
                l.O(this.e, SourceReFormat.formatPriceWithRMBSign(goods.price, 9L, false));
            }
            String str = goods.thumb_url;
            if (TextUtils.isEmpty(str)) {
                str = goods.hd_thumb_url;
            }
            GlideUtils.with(this.c).load(str).build().placeHolder(R.drawable.pdd_res_0x7f0703c6).into(this.d);
        }

        c(View view) {
            super(view);
            this.c = view.getContext();
            this.f = findById(R.id.pdd_res_0x7f090b37);
            this.d = (ImageView) findById(R.id.iv_goods_img);
            this.e = (TextView) findById(R.id.pdd_res_0x7f091a6f);
            int displayWidth = ScreenUtil.getDisplayWidth();
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.f.getLayoutParams();
            double d = displayWidth;
            Double.isNaN(d);
            int i = (int) (d * 0.288d);
            layoutParams.width = i;
            layoutParams.height = i;
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.d.getLayoutParams();
            layoutParams2.width = i;
            layoutParams2.height = i;
        }

        static c a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0498, viewGroup, false));
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface d {
        void b(int i, j.a aVar);

        void c();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class b extends RecyclerView.ItemDecoration {

        /* renamed from: a  reason: collision with root package name */
        private static final int f20423a = com.xunmeng.pinduoduo.app_search_common.b.a.m;
        private static final int b = com.xunmeng.pinduoduo.app_search_common.b.a.p;

        @Override // android.support.v7.widget.RecyclerView.ItemDecoration
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
            int i;
            int i2;
            int i3;
            super.getItemOffsets(rect, view, recyclerView, state);
            int viewLayoutPosition = ((RecyclerView.LayoutParams) view.getLayoutParams()).getViewLayoutPosition();
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            if (adapter != null) {
                i = adapter.getItemCount();
            } else {
                i = 0;
            }
            if (viewLayoutPosition == 0) {
                i3 = b;
                i2 = f20423a;
            } else {
                if (viewLayoutPosition == i - 1) {
                    i2 = b;
                } else {
                    i2 = f20423a;
                }
                i3 = 0;
            }
            rect.set(i3, 0, i2, 0);
        }

        private b() {
        }
    }

    private void S(k kVar, MallHeaderTagManager mallHeaderTagManager) {
        if (kVar == null) {
            this.v.setVisibility(8);
            l.T(this.w, 8);
            return;
        }
        l.T(this.w, 0);
        this.v.setVisibility(0);
        mallHeaderTagManager.c(this.b, this.v, m, kVar.a(), this.d, com.xunmeng.pinduoduo.app_search_common.b.a.j);
    }

    private void T(com.xunmeng.pinduoduo.search.search_mall.c cVar) {
        this.f20421a = cVar;
        if (cVar != null && !TextUtils.isEmpty(cVar.e())) {
            this.F.setVisibility(0);
            l.T(this.J, 0);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.H.getLayoutParams();
            IconTag c2 = cVar.c();
            if (IconTag.validIconTag(c2)) {
                l.U(this.G, 0);
                marginLayoutParams.leftMargin = com.xunmeng.pinduoduo.search.d.b.g;
                com.xunmeng.pinduoduo.search.s.i.a(c2, this.G, com.xunmeng.pinduoduo.search.d.b.ai);
            } else {
                l.U(this.G, 8);
                marginLayoutParams.leftMargin = com.xunmeng.pinduoduo.search.d.b.m;
            }
            this.H.setLayoutParams(marginLayoutParams);
            this.H.setTextColor(r.b(cVar.f(), -10987173));
            l.O(this.H, cVar.e());
            int b2 = r.b(cVar.g(), -6513508);
            if (this.M != b2) {
                this.I.setTextColor(b2);
            }
            this.M = b2;
            return;
        }
        l.T(this.J, 8);
        this.F.setVisibility(8);
    }

    public void g(MallHeaderTagManager mallHeaderTagManager, j.a aVar, String str, boolean z, int i, String str2) {
        this.P = str2;
        this.b = aVar;
        int i2 = 8;
        if (aVar == null) {
            l.T(this.itemView, 8);
            return;
        }
        String s = aVar.s();
        if (TextUtils.isEmpty(s)) {
            s = ImString.get(R.string.app_search_super_star_mall_enter_forward);
        }
        boolean z2 = true;
        if (l.u(aVar.p()) > 0 && l.y(aVar.p(), 0) != null) {
            l.O(this.L, TextUtils.ellipsize(ImString.format(R.string.app_search_mall_see_more_samaname, ((com.xunmeng.pinduoduo.search.common_mall.ui_tag.g) l.y(aVar.p(), 0)).g()), this.L.getPaint(), (ScreenUtil.getDisplayWidth(this.c) - (com.xunmeng.pinduoduo.app_search_common.b.a.y * 2)) - 1, TextUtils.TruncateAt.MIDDLE).toString());
        }
        this.d = i;
        l.O(this.z, s);
        int measureText = l - ((int) this.z.getPaint().measureText(s));
        this.C = str;
        this.B = aVar.g();
        this.A = aVar.e();
        String f = aVar.f();
        if (f != null && !TextUtils.isEmpty(f)) {
            GlideUtils.with(this.itemView.getContext()).load(f).build().into(this.q);
        }
        boolean R = l.R("4", aVar.j());
        String d2 = aVar.d();
        if (R) {
            if (!aVar.a()) {
                l.T(this.p, 0);
                ImageView imageView = this.q;
                if (imageView instanceof RoundedImageView) {
                    ((RoundedImageView) imageView).setBorderColor(-1610612736);
                }
                if (d2 != null && !TextUtils.isEmpty(d2)) {
                    GlideUtils.with(this.itemView.getContext()).load(d2).build().gaussRadius(30).gaussSigma(15).into(this.t);
                }
            } else {
                ImageView imageView2 = this.q;
                if (imageView2 instanceof RoundedImageView) {
                    ((RoundedImageView) imageView2).setBorderColor(335544320);
                }
                l.T(this.p, 8);
                if (d2 != null && !TextUtils.isEmpty(d2)) {
                    GlideUtils.with(this.itemView.getContext()).load(d2).build().into(this.t);
                }
            }
            this.z.setTextColor(-1694498817);
            this.o.setTextColor(-1694498817);
            l.T(this.u, 0);
            l.U(this.t, 0);
        } else {
            l.T(this.u, 8);
            l.T(this.p, 8);
            ImageView imageView3 = this.q;
            if (imageView3 instanceof RoundedImageView) {
                ((RoundedImageView) imageView3).setBorderColor(335544320);
            }
            l.U(this.t, 8);
            this.z.setTextColor(-10987173);
            this.o.setTextColor(10263708);
        }
        if (!aVar.equals(this.D)) {
            mallHeaderTagManager.a(this);
            mallHeaderTagManager.e(this.r, measureText, aVar.p(), com.xunmeng.pinduoduo.app_search_common.b.a.g, true);
            mallHeaderTagManager.d(this.s, n, aVar.q(), com.xunmeng.pinduoduo.app_search_common.b.a.j);
        } else {
            j.a aVar2 = this.D;
            aVar.t((aVar2 == null || !aVar2.u()) ? false : false);
        }
        this.D = aVar;
        l.T(this.itemView, 0);
        R(aVar);
        T(aVar.k());
        S(aVar.r(), mallHeaderTagManager);
        ViewGroup viewGroup = this.K;
        if (aVar.l()) {
            i2 = 0;
        }
        viewGroup.setVisibility(i2);
        if (aVar.l()) {
            EventTrackSafetyUtils.with(this.c).pageElSn(3769721).impr().track();
        }
        this.O = aVar.b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(View view, View view2) {
        String str;
        if (!TextUtils.isEmpty(this.A) && !TextUtils.isEmpty(this.B)) {
            String str2 = this.B;
            String str3 = "?";
            if (str2.contains("?")) {
                str3 = "&";
            }
            ForwardProps url2ForwardProps = RouterService.getInstance().url2ForwardProps(str2.concat(str3).concat("page_from=").concat("23").concat("&_x_query=").concat(this.P));
            Map<String, String> map = null;
            if (this.D != null) {
                EventTrackSafetyUtils.Builder append = NewEventTrackerUtils.with(view.getContext()).pageElSn(373286).click().appendSafely("p_search", (Object) this.D.o()).append("mall_id", this.D.e()).append("mall_type", this.D.j());
                if (this.D.u()) {
                    str = "1";
                } else {
                    str = "0";
                }
                map = append.append("mallname_overlength", str).append("mall_idx", getLayoutPosition() - 2).track();
            }
            com.xunmeng.pinduoduo.search.s.j.c(view2.getContext(), url2ForwardProps, map);
            d dVar = this.N;
            if (dVar != null) {
                dVar.c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void k(View view) {
        j.a aVar;
        EventTrackSafetyUtils.with(this.c).pageElSn(3769721).click().track();
        d dVar = this.N;
        if (dVar != null && (aVar = this.b) != null) {
            dVar.b(this.d, aVar);
            this.b.m(false);
        }
    }

    private f(final View view, RecyclerView.j jVar, RecyclerView recyclerView, PDDFragment pDDFragment, d dVar) {
        super(view);
        this.d = -1;
        this.O = true;
        this.Q = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.search_mall.f.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                int i;
                if (f.this.b != null && f.this.f20421a != null) {
                    EventTrackSafetyUtils.Builder click = EventTrackSafetyUtils.with(f.this.c).click();
                    if (f.this.f20421a.a() == 0) {
                        i = 2948651;
                    } else {
                        i = 4368737;
                    }
                    Map<String, String> track = click.pageElSn(i).appendSafely("mall_id", f.this.b.e()).append("mall_idx", f.this.d).appendSafely("mall_type", f.this.b.j()).appendSafely("board_id", f.this.f20421a.h()).appendTrans("track_data", f.this.f20421a.b()).track();
                    com.xunmeng.pinduoduo.search.s.j.g(f.this.c, f.this.f20421a.d(), track);
                }
            }
        };
        this.c = view.getContext();
        this.F = (LinearLayout) findById(R.id.pdd_res_0x7f091007);
        this.G = (ImageView) findById(R.id.pdd_res_0x7f091006);
        this.H = (TextView) findById(R.id.pdd_res_0x7f091009);
        this.I = (IconSVGView) findById(R.id.pdd_res_0x7f091005);
        this.J = findById(R.id.pdd_res_0x7f091008);
        this.F.setOnClickListener(this.Q);
        ViewGroup viewGroup = (ViewGroup) findById(R.id.pdd_res_0x7f090864);
        this.K = viewGroup;
        viewGroup.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.search.search_mall.g

            /* renamed from: a  reason: collision with root package name */
            private final f f20424a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20424a.k(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20424a = this;
            }
        });
        this.N = dVar;
        TextView textView = (TextView) findById(R.id.pdd_res_0x7f091b2b);
        this.L = textView;
        textView.setMaxWidth((ScreenUtil.getDisplayWidth(this.c) - (com.xunmeng.pinduoduo.app_search_common.b.a.y * 2)) - 1);
        this.o = (IconSVGView) findById(R.id.ic_arrow);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f091979);
        this.q = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b31);
        this.t = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ff9);
        this.u = view.findViewById(R.id.pdd_res_0x7f090857);
        this.p = view.findViewById(R.id.pdd_res_0x7f09033e);
        this.x = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f0914ba);
        this.y = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f09132f);
        this.r = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091054);
        this.s = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091056);
        this.v = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091051);
        this.w = view.findViewById(R.id.pdd_res_0x7f0915c3);
        a aVar = new a(view.getContext());
        this.E = aVar;
        this.y.setAdapter(aVar);
        this.y.addItemDecoration(new b());
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(view.getContext(), 0, false);
        this.y.setLayoutManager(linearLayoutManager);
        linearLayoutManager.setInitialPrefetchItemCount(3);
        this.y.setRecycledViewPool(jVar);
        this.y.setHasFixedSize(true);
        this.x.setDescendantFocusability(393216);
        RecyclerView recyclerView2 = this.y;
        a aVar2 = this.E;
        ChildRecyclerViewTrackableManager childRecyclerViewTrackableManager = new ChildRecyclerViewTrackableManager(recyclerView2, aVar2, aVar2);
        childRecyclerViewTrackableManager.setMinVisibleRatio(0.75f);
        new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(childRecyclerViewTrackableManager), this.y, recyclerView, pDDFragment);
        if (l == 0) {
            l = ScreenUtil.getDisplayWidth(view.getContext()) - ((((com.xunmeng.pinduoduo.app_search_common.b.a.p + com.xunmeng.pinduoduo.app_search_common.b.a.I) + (com.xunmeng.pinduoduo.app_search_common.b.a.m * 2)) + com.xunmeng.pinduoduo.app_search_common.b.a.p) + ScreenUtil.dip2px(24.0f));
        }
        if (n == 0) {
            n = ((ScreenUtil.getDisplayWidth(view.getContext()) - (com.xunmeng.pinduoduo.search.d.b.p * 2)) - com.xunmeng.pinduoduo.search.d.b.m) - com.xunmeng.pinduoduo.search.d.b.ao;
        }
        if (m == 0) {
            m = ScreenUtil.getDisplayWidth(view.getContext()) - com.xunmeng.pinduoduo.app_search_common.b.a.p;
        }
        view.setOnClickListener(new View.OnClickListener(this, view) { // from class: com.xunmeng.pinduoduo.search.search_mall.h

            /* renamed from: a  reason: collision with root package name */
            private final f f20425a;
            private final View b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f20425a.j(this.b, view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20425a = this;
                this.b = view;
            }
        });
    }

    private void R(j.a aVar) {
        List<Goods> i = aVar.i();
        if (i == null) {
            this.x.setVisibility(8);
            return;
        }
        if (!i.equals(this.E.g())) {
            this.y.scrollToPosition(0);
        }
        this.x.setVisibility(0);
        this.E.n(aVar.e(), getLayoutPosition() - 2, aVar.j(), this.C, i);
    }

    public static f f(LayoutInflater layoutInflater, ViewGroup viewGroup, RecyclerView.j jVar, RecyclerView recyclerView, PDDFragment pDDFragment, d dVar) {
        return new f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0497, viewGroup, false), jVar, recyclerView, pDDFragment, dVar);
    }

    public boolean e() {
        return this.O;
    }

    @Override // com.xunmeng.pinduoduo.search.k.e
    public LinearLayout h() {
        return this.r;
    }

    @Override // com.xunmeng.pinduoduo.search.k.e
    public LinearLayout i() {
        return this.s;
    }
}
