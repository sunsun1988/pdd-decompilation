package com.xunmeng.pinduoduo.search.filter;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.search.filter.e;
import com.xunmeng.pinduoduo.search.s.z;
import com.xunmeng.pinduoduo.search.viewmodel.DrawableCacheViewModel;
import com.xunmeng.pinduoduo.search.viewmodel.MainSearchViewModel;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends RecyclerView.Adapter {

    /* renamed from: a  reason: collision with root package name */
    protected Context f20140a;
    protected final List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> b;
    protected int d;
    protected int e;
    protected boolean f;
    public View.OnClickListener g;
    protected LayoutInflater h;
    public Drawable i;
    public Drawable j;
    protected DrawableCacheViewModel k;
    private a r;
    private final MainSearchViewModel s;
    protected boolean c = false;
    protected View.OnClickListener l = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.filter.e.1
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (e.this.m(view)) {
                return;
            }
            Object tag = view.getTag();
            if (tag instanceof com.xunmeng.pinduoduo.app_search_common.filter.entity.d) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) tag;
                dVar.fromMidHint = false;
                e.this.n(dVar, false);
            }
            if (e.this.g != null) {
                e.this.g.onClick(view);
            }
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    protected class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        public TextView f20142a;
        protected int b;
        private View f;
        private TextView g;
        private ImageView h;
        private int i;

        b(View view, View.OnClickListener onClickListener) {
            super(view);
            this.i = -1;
            this.f = view.findViewById(R.id.pdd_res_0x7f090beb);
            this.f20142a = (TextView) view.findViewById(R.id.pdd_res_0x7f091b1d);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091b1e);
            this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090afe);
            View view2 = this.f;
            if (view2 != null) {
                view2.setBackgroundDrawable(e.this.i);
            }
            view.setOnClickListener(onClickListener);
            view.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.search.filter.f

                /* renamed from: a  reason: collision with root package name */
                private final e.b f20162a;

                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view3, MotionEvent motionEvent) {
                    return this.f20162a.e(view3, motionEvent);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20162a = this;
                }
            });
        }

        private void j(boolean z, float f) {
            int i;
            int i2;
            int i3;
            ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
            if (layoutParams != null && !z) {
                if (f >= (e.this.e * 3) + (this.b * 2)) {
                    i2 = e.this.e * 4;
                    i3 = this.b * 3;
                } else if (f >= (e.this.e * 2) + this.b) {
                    i2 = e.this.e * 3;
                    i3 = this.b * 2;
                } else if (f >= e.this.e) {
                    i2 = e.this.e * 2;
                    i3 = this.b;
                } else {
                    i = e.this.e;
                    layoutParams.width = i;
                    this.itemView.setLayoutParams(layoutParams);
                }
                i = i2 + i3;
                layoutParams.width = i;
                this.itemView.setLayoutParams(layoutParams);
            }
        }

        private void k(final com.xunmeng.pinduoduo.app_search_common.entity.b bVar, final boolean z) {
            String str;
            String str2;
            String str3;
            if (z) {
                str = bVar.d;
            } else {
                str = bVar.c;
            }
            Drawable a2 = e.this.k.a(str);
            if (a2 == null) {
                GlideUtils.Builder with = GlideUtils.with(e.this.f20140a);
                if (!z) {
                    str2 = bVar.d;
                } else {
                    str2 = bVar.c;
                }
                with.load(str2).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.search.filter.e.b.1
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                        String str4;
                        if (obj instanceof Drawable) {
                            Drawable drawable = (Drawable) obj;
                            DrawableCacheViewModel drawableCacheViewModel = e.this.k;
                            if (!z) {
                                str4 = bVar.d;
                            } else {
                                str4 = bVar.c;
                            }
                            drawableCacheViewModel.b(str4, drawable);
                            return false;
                        }
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                        return false;
                    }
                }).into(new EmptyTarget());
                GlideUtils.Builder with2 = GlideUtils.with(e.this.f20140a);
                if (z) {
                    str3 = bVar.d;
                } else {
                    str3 = bVar.c;
                }
                with2.load(str3).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.search.filter.e.b.2
                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z2, boolean z3) {
                        String str4;
                        if (obj instanceof Drawable) {
                            Drawable drawable = (Drawable) obj;
                            DrawableCacheViewModel drawableCacheViewModel = e.this.k;
                            if (z) {
                                str4 = bVar.d;
                            } else {
                                str4 = bVar.c;
                            }
                            drawableCacheViewModel.b(str4, drawable);
                            drawable.setBounds(0, 0, ScreenUtil.dip2px(Math.min(12, bVar.f7786a)), ScreenUtil.dip2px(Math.min(12, bVar.b)));
                            b.this.f20142a.setCompoundDrawables(drawable, null, null, null);
                        }
                        return false;
                    }

                    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                    public boolean onException(Exception exc, Object obj, Target target, boolean z2) {
                        return false;
                    }
                }).into(this.h);
                return;
            }
            a2.setBounds(0, 0, ScreenUtil.dip2px(Math.min(12, bVar.f7786a)), ScreenUtil.dip2px(Math.min(12, bVar.b)));
            this.f20142a.setCompoundDrawables(a2, null, null, null);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean e(View view, MotionEvent motionEvent) {
            View view2 = this.f;
            if (view2 != null || view2.getVisibility() != 0) {
                return false;
            }
            int action = motionEvent.getAction();
            if (action == 0) {
                this.f.setBackgroundDrawable(e.this.j);
            } else if (action == 3 || action == 1) {
                this.f.setBackgroundDrawable(e.this.i);
            }
            return false;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public b(e eVar, View view, View.OnClickListener onClickListener, int i) {
            this(view, onClickListener);
            this.i = i;
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x00a5  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0101  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:23:0x0143  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void d(com.xunmeng.pinduoduo.app_search_common.filter.entity.d r10) {
            /*
                Method dump skipped, instructions count: 329
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.filter.e.b.d(com.xunmeng.pinduoduo.app_search_common.filter.entity.d):void");
        }
    }

    public void q(com.xunmeng.pinduoduo.app_search_common.filter.entity.d[] dVarArr) {
        if (dVarArr == null) {
            if (!this.c) {
                o(true);
            }
        } else if (!this.b.isEmpty()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar = (com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next();
                if (dVar != null && dVar.equals(dVarArr[1])) {
                    if (!dVar.isTemporarySelected()) {
                        n(dVar, true);
                        return;
                    }
                    return;
                }
            }
            if (!this.c) {
                o(true);
            }
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.b);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void n(com.xunmeng.pinduoduo.app_search_common.filter.entity.d dVar, boolean z) {
        a aVar;
        if (!z && (aVar = this.r) != null) {
            aVar.a(dVar);
        }
        if (dVar != null) {
            if (dVar.isTemporarySelected()) {
                dVar.setTemporarySelected(false);
            } else {
                if (!this.c) {
                    o(false);
                }
                dVar.setTemporarySelected(true);
            }
            notifyDataSetChanged();
        }
    }

    protected void o(boolean z) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.b);
        while (V.hasNext()) {
            ((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) V.next()).setTemporarySelected(false);
        }
        if (z) {
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((b) viewHolder).d((com.xunmeng.pinduoduo.app_search_common.filter.entity.d) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate;
        if (this.s.a()) {
            inflate = this.h.inflate(R.layout.pdd_res_0x7f0c04e7, viewGroup, false);
        } else {
            inflate = this.h.inflate(R.layout.pdd_res_0x7f0c04e6, viewGroup, false);
        }
        b bVar = new b(inflate, this.l);
        bVar.b = this.d;
        return bVar;
    }

    public e(Context context, List<com.xunmeng.pinduoduo.app_search_common.filter.entity.d> list, int i, int i2, View.OnClickListener onClickListener, boolean z) {
        this.f20140a = context;
        this.h = LayoutInflater.from(context);
        this.b = list;
        this.d = i;
        this.g = onClickListener;
        this.e = i2;
        this.f = z;
        Resources resources = context.getResources();
        this.i = resources.getDrawable(R.drawable.pdd_res_0x7f0700d4);
        this.j = resources.getDrawable(R.drawable.pdd_res_0x7f0700d5);
        this.k = (DrawableCacheViewModel) ViewModelProviders.of((FragmentActivity) context).get(DrawableCacheViewModel.class);
        this.s = z.c(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public boolean m(View view) {
        return false;
    }

    public void p(a aVar) {
        this.r = aVar;
    }
}
