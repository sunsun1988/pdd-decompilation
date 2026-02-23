package com.xunmeng.pinduoduo.app_favorite_mall.c.d;

import android.content.Context;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b;
import com.xunmeng.pinduoduo.app_favorite_mall.track.k;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends SimpleHolder<com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b> {

    /* renamed from: a  reason: collision with root package name */
    public static int f7358a = 0;
    public static int b = 1;
    public static int c = ScreenUtil.dip2px(8.0f);
    public static int d = ScreenUtil.dip2px(12.0f);
    private Context f;
    private RecyclerView g;
    private a h;
    private ImpressionTracker i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public static class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> implements ITrack {
        private LayoutInflater c;
        private List<b.c> d = new ArrayList();
        private View.OnClickListener e;
        private int f;
        private Context g;

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public List<Trackable> findTrackables(List<Integer> list) {
            if (list == null || l.u(list) == 0) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            Iterator V = l.V(list);
            while (V.hasNext()) {
                int b = p.b((Integer) V.next());
                int itemViewType = getItemViewType(b);
                if (itemViewType != 0) {
                    if (itemViewType == 1) {
                        arrayList.add(new k(null, b.b, this.f, this.g));
                    }
                } else {
                    arrayList.add(new k((b.c) l.y(this.d, b), b.f7358a, this.f, this.g));
                }
            }
            return arrayList;
        }

        public void a(List<b.c> list, int i) {
            if (list != null && !list.isEmpty()) {
                this.d.clear();
                this.d.addAll(list);
                this.f = i;
                notifyDataSetChanged();
            }
        }

        public b.c b(int i) {
            if (i >= 0 && i < getItemCount()) {
                return (b.c) l.y(this.d, i);
            }
            return null;
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            return Math.min(l.u(this.d) + 1, 3);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
            if (viewHolder instanceof com.xunmeng.pinduoduo.app_favorite_mall.c.d.a) {
                ((com.xunmeng.pinduoduo.app_favorite_mall.c.d.a) viewHolder).c(b(i), i);
            }
            RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) viewHolder.itemView.getLayoutParams();
            if (i == 0) {
                layoutParams.leftMargin = b.d;
            } else if (i == getItemCount() - 1) {
                layoutParams.leftMargin = b.c;
                layoutParams.rightMargin = b.d;
            } else {
                layoutParams.leftMargin = b.c;
            }
            viewHolder.itemView.setLayoutParams(layoutParams);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
            if (b.f7358a == i) {
                return com.xunmeng.pinduoduo.app_favorite_mall.c.d.a.a(this.c, viewGroup, this.e);
            }
            return C0404b.a(this.c, viewGroup, this.e);
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void track(List<Trackable> list) {
            if (list != null && l.u(list) != 0) {
                Iterator V = l.V(list);
                while (V.hasNext()) {
                    Trackable trackable = (Trackable) V.next();
                    if (trackable instanceof k) {
                        ((k) trackable).track();
                    }
                }
            }
        }

        public a(Context context, View.OnClickListener onClickListener) {
            this.g = context;
            this.e = onClickListener;
            this.c = LayoutInflater.from(context);
        }

        @Override // android.support.v7.widget.RecyclerView.Adapter
        public int getItemViewType(int i) {
            if (i == getItemCount() - 1) {
                return b.b;
            }
            return b.f7358a;
        }

        @Override // com.xunmeng.pinduoduo.util.impr.ITrack
        public void trackEnd(List list) {
            com.xunmeng.pinduoduo.util.impr.b.a(this, list);
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_favorite_mall.c.d.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    private static class C0404b extends RecyclerView.ViewHolder {
        public C0404b(View view, View.OnClickListener onClickListener) {
            super(view);
            view.setTag(Integer.valueOf(b.b));
            if (onClickListener != null) {
                view.setOnClickListener(onClickListener);
            }
        }

        public static C0404b a(LayoutInflater layoutInflater, ViewGroup viewGroup, View.OnClickListener onClickListener) {
            return new C0404b(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0239, viewGroup, false), onClickListener);
        }
    }

    public b(View.OnClickListener onClickListener, View view) {
        super(view);
        this.i = null;
        this.f = view.getContext();
        RecyclerView recyclerView = (RecyclerView) findById(R.id.pdd_res_0x7f091c8f);
        this.g = recyclerView;
        recyclerView.setFocusableInTouchMode(false);
        this.g.setLayoutManager(new LinearLayoutManager(this.f, 0, false));
        a aVar = new a(this.f, onClickListener);
        this.h = aVar;
        this.g.setAdapter(aVar);
        RecyclerView recyclerView2 = this.g;
        a aVar2 = this.h;
        this.i = new ImpressionTracker(new RecyclerViewTrackableManager(recyclerView2, aVar2, aVar2));
    }

    public void e(com.xunmeng.pinduoduo.app_favorite_mall.entity.a.b bVar, int i) {
        super.bindData(bVar);
        if (bVar == null) {
            return;
        }
        this.h.a(bVar.c(), i);
        this.i.startTracking();
    }
}
