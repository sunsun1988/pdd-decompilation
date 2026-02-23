package com.xunmeng.pinduoduo.goods.q.a;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.PropertyValuesHolder;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.graphics.Rect;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.SourceReFormat;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.rich.g;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.x;
import com.xunmeng.pinduoduo.widget.ScrollingWrapperView;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends com.xunmeng.pinduoduo.b.d<Goods> {
    private static final int y = ScreenUtil.dip2px(54.0f);
    private static final int z = ScreenUtil.dip2px(236.0f);
    private View A;
    private c C;
    private boolean D;
    public a f;
    public View g;
    public View h;
    public View i;
    private LayoutInflater p;
    private List<Goods> q;
    private ImpressionTracker s;
    private View t;
    private View u;
    private View v;
    private ScrollingWrapperView w;
    private RecyclerView x;
    private final int n = 0;
    private final int o = 1;
    private boolean r = false;
    private boolean B = false;

    private void E(boolean z2) {
        int i;
        this.D = true;
        int i2 = 0;
        l.T(this.A, 0);
        l.T(this.i, 0);
        ay.q(this.g, 0);
        if (z2) {
            l.T(this.v, 0);
        } else {
            l.T(this.v, 8);
        }
        ValueAnimator valueAnimator = new ValueAnimator();
        valueAnimator.setDuration(300L);
        valueAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
        PropertyValuesHolder[] propertyValuesHolderArr = new PropertyValuesHolder[2];
        int[] iArr = new int[2];
        iArr[0] = this.h.getHeight();
        if (z2) {
            i = z;
        } else {
            i = 0;
        }
        iArr[1] = i;
        propertyValuesHolderArr[0] = PropertyValuesHolder.ofInt("recommend_height", iArr);
        int[] iArr2 = new int[2];
        iArr2[0] = this.i.getHeight();
        if (!z2) {
            i2 = y;
        }
        iArr2[1] = i2;
        propertyValuesHolderArr[1] = PropertyValuesHolder.ofInt("bottom_height", iArr2);
        valueAnimator.setValues(propertyValuesHolderArr);
        valueAnimator.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.xunmeng.pinduoduo.goods.q.a.d.1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator2) {
                if (!x.a(d.this.g.getContext())) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = d.this.h.getLayoutParams();
                layoutParams.height = p.b((Integer) valueAnimator2.getAnimatedValue("recommend_height"));
                d.this.h.setLayoutParams(layoutParams);
                ViewGroup.LayoutParams layoutParams2 = d.this.i.getLayoutParams();
                layoutParams2.height = p.b((Integer) valueAnimator2.getAnimatedValue("bottom_height"));
                d.this.i.setLayoutParams(layoutParams2);
            }
        });
        valueAnimator.addListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.goods.q.a.d.2
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                if (!x.a(d.this.g.getContext())) {
                    return;
                }
                super.onAnimationCancel(animator);
                d.this.l();
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                if (!x.a(d.this.g.getContext())) {
                    return;
                }
                super.onAnimationEnd(animator);
                d.this.l();
            }
        });
        valueAnimator.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void k() {
        this.B = true;
        l.T(this.v, 0);
        l.T(this.u, 0);
        E(false);
        this.s.stopTracking();
    }

    public void l() {
        this.D = false;
        l.T(this.A, 8);
        if (this.B) {
            l.T(this.i, 8);
            ay.q(this.g, com.xunmeng.pinduoduo.goods.utils.a.ae);
        }
    }

    @Override // com.xunmeng.pinduoduo.b.d, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int u;
        List<Goods> list = this.q;
        if (list == null) {
            u = 0;
        } else {
            u = l.u(list);
        }
        return u + 1;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void j(List<Goods> list) {
        if (this.x.getContext() == null) {
            return;
        }
        if ((!(this.x.getContext() instanceof Activity) || !((Activity) this.x.getContext()).isFinishing()) && list != null && !list.isEmpty()) {
            if (!this.B) {
                ViewGroup.LayoutParams layoutParams = this.h.getLayoutParams();
                layoutParams.height = 0;
                this.h.setLayoutParams(layoutParams);
                this.g.bringToFront();
                l.T(this.u, 0);
                l.T(this.g, 0);
                this.x.setVisibility(0);
                this.w.setVisibility(0);
                l.T(this.t, 0);
                E(true);
            } else {
                E(true);
            }
            this.B = false;
            this.q = list;
            if (!this.r) {
                RecyclerView recyclerView = this.x;
                recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 0, false));
                this.x.setAdapter(this);
                this.r = true;
            } else {
                notifyDataSetChanged();
            }
            this.s.startTracking();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean m() {
        List<Goods> list;
        if (!this.B && (list = this.q) != null && !list.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (!(viewHolder instanceof SimpleHolder)) {
            return;
        }
        int itemViewType = viewHolder.getItemViewType();
        SimpleHolder simpleHolder = (SimpleHolder) viewHolder;
        if (itemViewType == 0) {
            List<Goods> list = this.q;
            if (list != null && !list.isEmpty() && i < l.u(this.q)) {
                final Goods goods = (Goods) l.y(this.q, i);
                ImageView imageView = (ImageView) simpleHolder.findById(R.id.pdd_res_0x7f090034);
                String str = goods.hd_thumb_url;
                String str2 = goods.hd_thumb_wm;
                if (TextUtils.isEmpty(str)) {
                    str = goods.thumb_url;
                    str2 = goods.thumb_wm;
                }
                GlideUtils.Builder load = GlideUtils.with(this.x.getContext()).load(str);
                if (str2 == null) {
                    str2 = com.pushsdk.a.d;
                }
                load.watermark(str2).placeHolder(R.drawable.pdd_res_0x7f0706b3).error(R.drawable.pdd_res_0x7f0706b3).build().into(imageView);
                simpleHolder.setText(R.id.pdd_res_0x7f0919bc, goods.goods_name);
                g.a("¥" + SourceReFormat.regularFormatPrice(goods.price)).h(0, 1, 10).q((TextView) simpleHolder.findById(R.id.pdd_res_0x7f091a6f));
                l.O((TextView) simpleHolder.findById(R.id.pdd_res_0x7f0918da), goods.sales_tip);
                simpleHolder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.q.a.d.3
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (d.this.f != null) {
                            d.this.f.a(view.getContext(), goods);
                        }
                    }
                });
            }
        } else if (itemViewType == 1) {
            simpleHolder.findById(R.id.pdd_res_0x7f091dc0).setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.goods.q.a.d.4
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (d.this.f != null) {
                        d.this.f.a(view.getContext(), null);
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter, android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2;
        if (i == 0) {
            i2 = R.layout.pdd_res_0x7f0c07bb;
        } else {
            i2 = R.layout.pdd_res_0x7f0c07ba;
        }
        if (this.p == null) {
            this.p = LayoutInflater.from(viewGroup.getContext());
        }
        return new SimpleHolder(this.p.inflate(i2, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public d(c cVar, View view, int i) {
        this.C = cVar;
        this.g = view;
        this.v = view.findViewById(R.id.pdd_res_0x7f09076d);
        this.u = view.findViewById(R.id.pdd_res_0x7f090ef6);
        this.t = view.findViewById(R.id.pdd_res_0x7f0918b6);
        this.x = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091328);
        this.w = (ScrollingWrapperView) view.findViewById(R.id.pdd_res_0x7f091331);
        this.h = view.findViewById(R.id.pdd_res_0x7f090eaf);
        this.i = view.findViewById(R.id.pdd_res_0x7f090322);
        this.A = view.findViewById(R.id.pdd_res_0x7f091d3c);
        this.s = new ImpressionTracker(new RecyclerViewTrackableManager(this.x, this, cVar));
    }

    @Override // com.xunmeng.pinduoduo.b.d, android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i >= getItemCount() - 1) {
            return 1;
        }
        return 0;
    }

    @Override // com.xunmeng.pinduoduo.b.d, android.support.v7.widget.RecyclerView.Adapter
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        super.onAttachedToRecyclerView(recyclerView);
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.goods.q.a.d.5

            /* renamed from: a  reason: collision with root package name */
            final int f16131a = ScreenUtil.dip2px(4.0f);

            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView2, RecyclerView.State state) {
                int i;
                int adapterPosition = recyclerView2.getChildViewHolder(view).getAdapterPosition();
                int i2 = this.f16131a;
                if (adapterPosition != 0) {
                    i2 = -i2;
                }
                if (adapterPosition == d.this.getItemCount() - 1) {
                    i = this.f16131a;
                } else {
                    i = -this.f16131a;
                }
                rect.set(i2, 0, i, 0);
            }
        });
    }
}
