package com.xunmeng.pinduoduo.social.common.j;

import android.support.v4.util.Pair;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.a.b;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.social.common.j.a;
import com.xunmeng.pinduoduo.social.common.view.SquareFrameLayout;
import com.xunmeng.pinduoduo.util.ItemFlex;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class a extends RecyclerView.Adapter<C0879a> {
    private ItemFlex B;
    protected Review.ReviewVideo d;
    protected Review e;
    protected String f;
    protected int g;

    /* renamed from: a  reason: collision with root package name */
    protected boolean f21830a = false;
    public List<ReviewPicInfo> b = new ArrayList();
    public float c = 1.0f;
    protected WeakHashMap<Integer, View> h = new WeakHashMap<>();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.social.common.j.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0879a extends RecyclerView.ViewHolder implements PDDRecyclerView.IRecycleHolder {

        /* renamed from: a  reason: collision with root package name */
        public ImageView f21831a;

        public C0879a(View view) {
            super(view);
            this.f21831a = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a4b);
            ((SquareFrameLayout) view).setRatio(a.this.c);
        }

        public void c(final List<ReviewPicInfo> list, final int i) {
            if (list == null) {
                return;
            }
            ((SquareFrameLayout) this.itemView).setRatio(a.this.c);
            a aVar = a.this;
            Pair<Integer, Integer> l = aVar.l(aVar.f21830a, list, i);
            GlideUtils.Builder c = com.xunmeng.pinduoduo.social.common.util.e.c(this.itemView.getContext());
            a aVar2 = a.this;
            final GlideUtils.Builder diskCacheStrategy = c.load(aVar2.m(aVar2.f21830a, list, i)).diskCacheStrategy(DiskCacheStrategy.SOURCE);
            b.C0342b.a(new com.xunmeng.pinduoduo.amui.a.c(this, list, diskCacheStrategy, i) { // from class: com.xunmeng.pinduoduo.social.common.j.q
                private final a.C0879a b;
                private final List c;
                private final GlideUtils.Builder d;
                private final int e;

                @Override // com.xunmeng.pinduoduo.amui.a.c
                public void a() {
                    this.b.e(this.c, this.d, this.e);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = list;
                    this.d = diskCacheStrategy;
                    this.e = i;
                }
            }).c("Timeline.ImageHolder");
            if (l.first != null && l.second != null) {
                diskCacheStrategy.override(com.xunmeng.pinduoduo.aop_defensor.p.b(l.first), com.xunmeng.pinduoduo.aop_defensor.p.b(l.second));
            }
            diskCacheStrategy.build().into(this.f21831a);
            ImageView imageView = this.f21831a;
            if (imageView != null) {
                imageView.setOnClickListener(new View.OnClickListener(this, i) { // from class: com.xunmeng.pinduoduo.social.common.j.r

                    /* renamed from: a  reason: collision with root package name */
                    private final a.C0879a f21846a;
                    private final int b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f21846a.d(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f21846a = this;
                        this.b = i;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(int i, View view) {
            a.this.q(i, view);
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
        public void onRecycle() {
            ImageView imageView = this.f21831a;
            if (imageView != null) {
                GlideUtils.clear(imageView);
                this.f21831a.setImageDrawable(null);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void e(List list, GlideUtils.Builder builder, int i) {
            boolean z;
            GlideUtils.ImageCDNParams imageCDNParams;
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                imageCDNParams = GlideUtils.ImageCDNParams.FULL_SCREEN;
            } else {
                imageCDNParams = GlideUtils.ImageCDNParams.HALF_SCREEN;
            }
            builder.imageCDNParams(imageCDNParams);
            String realLoadUrl = builder.getRealLoadUrl();
            PLog.logD("Timeline.ImageHolder", "builder.getRealLoadUrl() = " + builder.getRealLoadUrl(), "0");
            if (a.this.d != null && i == 0) {
                a.this.d.setThumbnailUrl(realLoadUrl);
            }
            a aVar = a.this;
            ReviewPicInfo n = aVar.n(aVar.f21830a, list, i);
            if (n != null) {
                n.setThumbnailUrl(realLoadUrl);
                PLog.logD(com.pushsdk.a.d, "\u0005\u00074Yx\u0005\u0007%s", "0", n);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: j */
    public C0879a onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            return p(viewGroup);
        }
        return new C0879a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c066e, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public ReviewPicInfo n(boolean z, List<ReviewPicInfo> list, int i) {
        if (z && i == 0) {
            return null;
        }
        try {
            if (z) {
                return list.get(i - 1);
            }
            return list.get(i);
        } catch (Exception unused) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Yy", "0");
            return null;
        }
    }

    protected abstract boolean o(Review.ReviewVideo reviewVideo);

    protected abstract C0879a p(ViewGroup viewGroup);

    protected abstract void q(int i, View view);

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo v(int i, List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i - 1);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo x(int i, List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i - 1);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.B.getCount();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return this.B.getItemViewType(i);
    }

    public void i(Map<String, Object> map) {
        Review review;
        float f;
        int i;
        Object h = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "moment_review");
        String str = null;
        if (h instanceof Review) {
            review = (Review) h;
        } else {
            review = null;
        }
        this.e = review;
        this.d = (Review.ReviewVideo) com.xunmeng.pinduoduo.arch.foundation.b.f.c(review).h(i.f21838a).j(null);
        Object h2 = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "ratio");
        if (h2 instanceof Float) {
            f = com.xunmeng.pinduoduo.aop_defensor.p.d((Float) h2);
        } else {
            f = 1.0f;
        }
        this.c = f;
        this.b.clear();
        this.h.clear();
        Review review2 = this.e;
        if (review2 != null && !review2.getReviewPicInfos().isEmpty()) {
            this.b.addAll(this.e.getReviewPicInfos());
        }
        Object h3 = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "track_mark");
        if (h3 instanceof String) {
            str = (String) h3;
        }
        this.f = str;
        Object h4 = com.xunmeng.pinduoduo.aop_defensor.l.h(map, "photo_browser_nav_type");
        if (h4 instanceof Integer) {
            i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) h4);
        } else {
            i = 2;
        }
        this.g = i;
        this.f21830a = o(this.d);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: k */
    public void onBindViewHolder(C0879a c0879a, int i) {
        c0879a.c(this.b, i);
        this.h.put(Integer.valueOf(i), c0879a.f21831a);
    }

    protected Pair<Integer, Integer> l(boolean z, List<ReviewPicInfo> list, final int i) {
        int b;
        int b2;
        if (z && i == 0) {
            return new Pair<>(Integer.valueOf(this.d.getOverrideWidth()), Integer.valueOf(this.d.getOverrideHeight()));
        }
        if (z) {
            b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(j.f21839a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.social.common.j.k

                /* renamed from: a  reason: collision with root package name */
                private final int f21840a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return a.x(this.f21840a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21840a = i;
                }
            }).h(l.f21841a).j(0));
            b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(m.f21842a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.social.common.j.n

                /* renamed from: a  reason: collision with root package name */
                private final int f21843a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return a.v(this.f21843a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21843a = i;
                }
            }).h(o.f21844a).j(0));
        } else {
            b = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(p.f21845a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.social.common.j.d

                /* renamed from: a  reason: collision with root package name */
                private final int f21833a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return a.t(this.f21833a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21833a = i;
                }
            }).h(e.f21834a).j(0));
            b2 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) com.xunmeng.pinduoduo.arch.foundation.b.f.c(list).g(f.f21835a).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(i) { // from class: com.xunmeng.pinduoduo.social.common.j.g

                /* renamed from: a  reason: collision with root package name */
                private final int f21836a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return a.r(this.f21836a, (List) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f21836a = i;
                }
            }).h(h.f21837a).j(0));
        }
        return new Pair<>(Integer.valueOf(b), Integer.valueOf(b2));
    }

    protected String m(boolean z, List<ReviewPicInfo> list, int i) {
        try {
            if (z && i == 0) {
                return this.d.getCoverImageUrl();
            }
            if (z) {
                return list.get(i - 1).getUrl();
            }
            return list.get(i).getUrl();
        } catch (Exception unused) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074Yy", "0");
            return com.pushsdk.a.d;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int z() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.b);
    }

    public a() {
        ItemFlex itemFlex = new ItemFlex();
        this.B = itemFlex;
        itemFlex.add(1, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.common.j.b

            /* renamed from: a  reason: collision with root package name */
            private final a f21832a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f21832a.A();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f21832a = this;
            }
        }).add(2, new ItemFlex.b(this) { // from class: com.xunmeng.pinduoduo.social.common.j.c
            private final a b;

            @Override // com.xunmeng.pinduoduo.util.ItemFlex.b
            public int a() {
                return this.b.z();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).build();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo r(int i, List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean s(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ ReviewPicInfo t(int i, List list) {
        return (ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean u(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean w(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean y(List list) {
        return !list.isEmpty();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean A() {
        return this.f21830a;
    }
}
