package com.xunmeng.pinduoduo.mall.b;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.b.t;
import com.xunmeng.pinduoduo.mall.entity.GoodsCategoryEntity;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class t extends RecyclerView.Adapter implements ITrack {

    /* renamed from: a  reason: collision with root package name */
    public List<GoodsCategoryEntity> f17425a = new ArrayList();
    public com.xunmeng.pinduoduo.mall.a.n b;
    private LayoutInflater f;
    private Context g;

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    class a extends RecyclerView.ViewHolder {
        private GradientDrawable e;
        private GradientDrawable f;
        private TextView g;

        public a(View view) {
            super(view);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091792);
            this.g = textView;
            textView.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.b.u

                /* renamed from: a  reason: collision with root package name */
                private final t.a f17428a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    return this.f17428a.d(view2, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17428a = this;
                }
            });
            h();
        }

        private void h() {
            if (this.e == null) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                this.e = gradientDrawable;
                gradientDrawable.setCornerRadius(ScreenUtil.dip2px(3.0f));
                this.e.setColor(com.xunmeng.pinduoduo.mall.c.ac.b("#FFFFFF"));
                this.e.setStroke(1, com.xunmeng.pinduoduo.mall.c.ac.b("#C9C9C9"));
            }
            if (this.f == null) {
                GradientDrawable gradientDrawable2 = new GradientDrawable();
                this.f = gradientDrawable2;
                gradientDrawable2.setCornerRadius(ScreenUtil.dip2px(3.0f));
                this.f.setColor(com.xunmeng.pinduoduo.mall.c.ac.b("#F4F4F4"));
                this.f.setStroke(1, com.xunmeng.pinduoduo.mall.c.ac.b("#C9C9C9"));
            }
        }

        public void b(int i) {
            final GoodsCategoryEntity goodsCategoryEntity = (GoodsCategoryEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(t.this.f17425a, i);
            if (goodsCategoryEntity != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, goodsCategoryEntity.getName());
                this.g.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b("#58595B"));
                this.g.setBackgroundDrawable(this.e);
                this.g.setTag(goodsCategoryEntity);
                this.g.setOnClickListener(new View.OnClickListener(this, goodsCategoryEntity) { // from class: com.xunmeng.pinduoduo.mall.b.v

                    /* renamed from: a  reason: collision with root package name */
                    private final t.a f17429a;
                    private final GoodsCategoryEntity b;

                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        this.f17429a.c(this.b, view);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f17429a = this;
                        this.b = goodsCategoryEntity;
                    }
                });
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(GoodsCategoryEntity goodsCategoryEntity, View view) {
            if (t.this.b != null) {
                t.this.b.a(goodsCategoryEntity, 31223, 0);
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean d(View view, MotionEvent motionEvent) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    this.g.setBackgroundDrawable(this.e);
                    return false;
                }
                return false;
            }
            this.g.setBackgroundDrawable(this.f);
            return false;
        }
    }

    public void d(List<GoodsCategoryEntity> list) {
        if (list != null) {
            this.f17425a.clear();
            this.f17425a.addAll(list);
            notifyDataSetChanged();
        }
    }

    public RecyclerView.ItemDecoration e() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.mall.b.t.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                rect.set(ScreenUtil.dip2px(2.5f), ScreenUtil.dip2px(2.5f), ScreenUtil.dip2px(2.5f), ScreenUtil.dip2px(2.5f));
            }
        };
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        ArrayList arrayList = new ArrayList();
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            arrayList.add(new com.xunmeng.pinduoduo.mall.q.k(Integer.valueOf(com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) V.next()))));
        }
        return arrayList;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.f17425a);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof a) {
            ((a) viewHolder).b(i);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(this.f.inflate(R.layout.pdd_res_0x7f0c0349, viewGroup, false));
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                if (((Trackable) V.next()) instanceof com.xunmeng.pinduoduo.mall.q.k) {
                    NewEventTrackerUtils.with(this.g).pageElSn(31223).impr().track();
                }
            }
        }
    }

    public t(Context context) {
        this.g = context;
        this.f = LayoutInflater.from(context);
    }

    public void c(com.xunmeng.pinduoduo.mall.a.n nVar) {
        this.b = nVar;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
