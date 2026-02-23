package com.xunmeng.pinduoduo.favbase.holder;

import android.app.Activity;
import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.android_ui.swipe.SwipeMenuLayout;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.entity.IconTag;
import com.xunmeng.pinduoduo.favbase.SwipeMenuLayoutViewModel;
import com.xunmeng.pinduoduo.favbase.entity.MallInfo;
import com.xunmeng.pinduoduo.favbase.entity.TagNew;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.goodsfav_base.widgets.TagContainerWithoutLine;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ah extends SimpleHolder<com.xunmeng.pinduoduo.favbase.entity.j> {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.favbase.coupon.c f15091a;
    public String b;
    private final ImageView k;
    private final TextView l;
    private final View m;
    private final ImageView n;
    private final View o;
    private final View p;
    private final TagContainerWithoutLine q;
    private final View r;
    private FavListModel.a s;
    private com.xunmeng.pinduoduo.favbase.entity.j t;

    private int B(com.xunmeng.pinduoduo.favbase.entity.j jVar, ImageView imageView) {
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(jVar.n)) {
            return 0;
        }
        IconTag iconTag = (IconTag) com.xunmeng.pinduoduo.aop_defensor.l.y(jVar.n, 0);
        if (TextUtils.isEmpty(iconTag.getUrl()) || iconTag.getWidth() <= 0 || iconTag.getHeight() <= 0) {
            return 0;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
        GlideUtils.with(this.itemView.getContext()).load(iconTag.getUrl()).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.favbase.holder.ah.1
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if (ah.this.f15091a != null && !TextUtils.isEmpty(ah.this.b)) {
                    ah.this.f15091a.o(ah.this.itemView, ah.this.b);
                    return false;
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).diskCacheStrategy(DiskCacheStrategy.RESULT).build().into(imageView);
        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
        layoutParams.width = ScreenUtil.dip2px(iconTag.getWidthInDp());
        imageView.setLayoutParams(layoutParams);
        return iconTag.getWidthInDp();
    }

    private void v(boolean z) {
        View view = this.r;
        if (view == null) {
            return;
        }
        view.setPressed(z);
    }

    private void w(int i) {
        TagContainerWithoutLine tagContainerWithoutLine = this.q;
        if (tagContainerWithoutLine == null) {
            return;
        }
        int childCount = tagContainerWithoutLine.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            android.support.v4.widget.q.c((TextView) this.q.getChildAt(i2), i);
        }
    }

    private void x() {
        this.itemView.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.aj

            /* renamed from: a  reason: collision with root package name */
            private final ah f15095a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15095a.i(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15095a = this;
            }
        });
        this.o.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.ak

            /* renamed from: a  reason: collision with root package name */
            private final ah f15096a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f15096a.h(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15096a = this;
            }
        });
        View view = this.p;
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.al

                /* renamed from: a  reason: collision with root package name */
                private final ah f15097a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15097a.g(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15097a = this;
                }
            });
        }
    }

    private boolean z(int i) {
        TextView textView = this.l;
        if (((int) com.xunmeng.pinduoduo.util.ak.b(textView, textView.getText().toString())) < i) {
            return true;
        }
        return false;
    }

    public void d(com.xunmeng.pinduoduo.favbase.entity.j jVar, FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.coupon.c cVar) {
        this.f15091a = cVar;
        e(jVar, aVar);
    }

    public void e(com.xunmeng.pinduoduo.favbase.entity.j jVar, FavListModel.a aVar) {
        this.s = aVar;
        this.t = jVar;
        this.b = jVar.o();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.m, 0);
        C(jVar, this.k);
        this.l.requestLayout();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, jVar.b);
        final int B = B(jVar, this.n);
        if (!com.xunmeng.pinduoduo.favbase.n.a.S()) {
            this.itemView.post(new Runnable(this, B) { // from class: com.xunmeng.pinduoduo.favbase.holder.am

                /* renamed from: a  reason: collision with root package name */
                private final ah f15098a;
                private final int b;

                @Override // java.lang.Runnable
                public void run() {
                    this.f15098a.f(this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15098a = this;
                    this.b = B;
                }
            });
        }
        y(jVar, aVar, ScreenUtil.dip2px(B));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(int i) {
        this.l.setMaxWidth(this.itemView.getWidth() - ScreenUtil.dip2px(i + 71));
    }

    private ah(View view) {
        super(view);
        this.o = findById(R.id.pdd_res_0x7f090465);
        this.k = (ImageView) findById(R.id.pdd_res_0x7f090b28);
        this.l = (TextView) findById(R.id.pdd_res_0x7f09197f);
        this.m = findById(R.id.pdd_res_0x7f091379);
        this.n = (ImageView) findById(R.id.pdd_res_0x7f09268c);
        this.p = findById(R.id.pdd_res_0x7f090cbe);
        this.q = (TagContainerWithoutLine) findById(R.id.pdd_res_0x7f09052e);
        this.r = findById(R.id.pdd_res_0x7f09137a);
        u();
        x();
    }

    private int A(List<MallInfo.MergePayTag> list, TagContainerWithoutLine tagContainerWithoutLine, int i) {
        int gap;
        int displayWidth = ScreenUtil.getDisplayWidth();
        int s = com.xunmeng.android_ui.util.c.s(this.itemView);
        int dip2px = ScreenUtil.dip2px(18.0f);
        int dip2px2 = dip2px + i + ScreenUtil.dip2px(11.0f) + ((int) com.xunmeng.android_ui.util.c.h(this.o, this.k, this.l, this.n, this.m));
        int i2 = 0;
        for (int i3 = 0; i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list); i3++) {
            TagNew tagNew = new TagNew();
            tagNew.setDesc(((MallInfo.MergePayTag) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3)).desc());
            float g = com.xunmeng.pinduoduo.favbase.n.n.g(tagNew, tagContainerWithoutLine);
            TagContainerWithoutLine tagContainerWithoutLine2 = this.q;
            if (tagContainerWithoutLine2 != null) {
                if (i3 == 0) {
                    gap = 0;
                } else {
                    gap = tagContainerWithoutLine2.getGap();
                }
                i2 += gap;
            }
            i2 = (int) (i2 + g);
        }
        int dip2px3 = ScreenUtil.dip2px(11.0f);
        View view = this.p;
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 0);
        }
        int h = (int) com.xunmeng.android_ui.util.c.h(this.p, this.q, this.r);
        View view2 = this.p;
        if (view2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 8);
        }
        return ((displayWidth - s) - ((i2 + dip2px3) + h)) - dip2px2;
    }

    private void C(com.xunmeng.pinduoduo.favbase.entity.j jVar, ImageView imageView) {
        GlideUtils.with(imageView.getContext()).hd(true).isWebp(true).load(jVar.p()).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.favbase.holder.ah.2
            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                if (ah.this.f15091a != null && !TextUtils.isEmpty(ah.this.b)) {
                    ah.this.f15091a.o(ah.this.itemView, ah.this.b);
                    return false;
                }
                return false;
            }

            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                return false;
            }
        }).build().into(imageView);
    }

    private void D(Context context, FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.entity.j jVar) {
        if (!F(context) && aVar != null && jVar != null) {
            aVar.i(jVar);
        }
    }

    private void E(Context context, FavListModel.a aVar, com.xunmeng.pinduoduo.favbase.entity.j jVar) {
        if (!F(context) && aVar != null && jVar != null) {
            aVar.q(jVar.o());
        }
    }

    private boolean F(Context context) {
        SwipeMenuLayout a2;
        Activity d = com.xunmeng.pinduoduo.util.x.d(context);
        if ((d instanceof FragmentActivity) && (a2 = ((SwipeMenuLayoutViewModel) ViewModelProviders.of((FragmentActivity) d).get(SwipeMenuLayoutViewModel.class)).a()) != null) {
            a2.b();
            return true;
        }
        return false;
    }

    public static ah c(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        if (com.xunmeng.pinduoduo.favbase.n.a.S()) {
            return new ah(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0253, viewGroup, false));
        }
        return new ah(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0252, viewGroup, false));
    }

    private void u() {
        View view;
        if (!com.xunmeng.pinduoduo.favbase.n.a.S() || (view = this.p) == null) {
            return;
        }
        view.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.favbase.holder.ai

            /* renamed from: a  reason: collision with root package name */
            private final ah f15094a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f15094a.j(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15094a = this;
            }
        });
    }

    private void y(com.xunmeng.pinduoduo.favbase.entity.j jVar, FavListModel.a aVar, int i) {
        View view;
        if (com.xunmeng.pinduoduo.favbase.n.a.S() && (view = this.p) != null && this.q != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
            List<MallInfo.MergePayTag> list = jVar.c;
            List<MallInfo.MergePayTag> list2 = jVar.d;
            List<MallInfo.MergePayTag> arrayList = new ArrayList<>();
            if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                arrayList.addAll(list);
            }
            if (list2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list2) > 0) {
                arrayList.addAll(list2);
            }
            int i2 = 1;
            if (!com.xunmeng.pinduoduo.fastjs.utils.b.a(arrayList)) {
                if (z(A(arrayList, this.q, i))) {
                    TagContainerWithoutLine tagContainerWithoutLine = this.q;
                    com.xunmeng.pinduoduo.favbase.n.n.f(tagContainerWithoutLine, arrayList, tagContainerWithoutLine.getGap(), ScreenUtil.getDisplayWidth());
                    com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
                } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList) > 2) {
                    List<MallInfo.MergePayTag> subList = arrayList.subList(0, 2);
                    String h = com.xunmeng.pinduoduo.favbase.n.n.h(StringUtil.getNonNullString(jVar.b), this.l, A(subList, this.q, i));
                    if (!TextUtils.isEmpty(h)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, h);
                        TagContainerWithoutLine tagContainerWithoutLine2 = this.q;
                        com.xunmeng.pinduoduo.favbase.n.n.f(tagContainerWithoutLine2, subList, tagContainerWithoutLine2.getGap(), ScreenUtil.getDisplayWidth());
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
                    }
                } else {
                    String h2 = com.xunmeng.pinduoduo.favbase.n.n.h(StringUtil.getNonNullString(jVar.b), this.l, A(arrayList, this.q, i));
                    if (!TextUtils.isEmpty(h2)) {
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.l, h2);
                        TagContainerWithoutLine tagContainerWithoutLine3 = this.q;
                        com.xunmeng.pinduoduo.favbase.n.n.f(tagContainerWithoutLine3, arrayList, tagContainerWithoutLine3.getGap(), ScreenUtil.getDisplayWidth());
                        com.xunmeng.pinduoduo.aop_defensor.l.T(this.p, 0);
                    }
                }
                NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(500817).append("discountstype", i2).impr().track();
            }
            i2 = 0;
            NewEventTrackerUtils.with(this.itemView.getContext()).pageElSn(500817).append("discountstype", i2).impr().track();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(View view) {
        E(view.getContext(), this.s, this.t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(View view) {
        D(view.getContext(), this.s, this.t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(View view) {
        D(view.getContext(), this.s, this.t);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean j(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                w(R.style.pdd_res_0x7f110238);
                v(false);
            }
        } else {
            w(R.style.pdd_res_0x7f110239);
            v(true);
        }
        return false;
    }
}
