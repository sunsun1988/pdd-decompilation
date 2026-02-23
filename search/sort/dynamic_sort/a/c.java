package com.xunmeng.pinduoduo.search.sort.dynamic_sort.a;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class c extends h {
    private static Boolean v;

    /* renamed from: a  reason: collision with root package name */
    protected ImageView f20433a;
    private com.xunmeng.pinduoduo.amui.popupwindow.a s;
    private final Runnable t;
    private final Runnable u;
    private Drawable w;
    private Drawable x;
    private Drawable y;
    private Drawable z;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.amui.popupwindow.a {
        AnonymousClass1(View view, int i) {
            super(view, i);
            com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.amui.popupwindow.AdaptivePopupWindow");
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.xunmeng.pinduoduo.amui.popupwindow.a
        public void x(View view) {
            super.x(view);
            TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f090072);
            if (textView != null) {
                l.O(textView, ImString.getString((int) R.string.app_search_result_list_item_title));
            }
            view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.f

                /* renamed from: a  reason: collision with root package name */
                private final c.AnonymousClass1 f20436a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f20436a.E(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f20436a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void E(View view) {
            dismiss();
        }
    }

    protected Drawable c(boolean z, boolean z2) {
        if (z) {
            if (z2) {
                return this.x;
            }
            return this.z;
        } else if (z2) {
            return this.w;
        } else {
            return this.y;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001d  */
    @Override // com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void bindData(com.xunmeng.pinduoduo.app_search_common.entity.sort.a r8) {
        /*
            r7 = this;
            if (r8 != 0) goto L3
            return
        L3:
            java.util.List r0 = r8.p()
            java.lang.Boolean r1 = com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.v
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L13
            boolean r1 = com.xunmeng.pinduoduo.aop_defensor.p.g(r1)
            if (r1 != 0) goto L41
        L13:
            java.util.Iterator r1 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
        L17:
            boolean r4 = r1.hasNext()
            if (r4 == 0) goto L41
            java.lang.Object r4 = r1.next()
            com.xunmeng.pinduoduo.app_search_common.entity.sort.a$a r4 = (com.xunmeng.pinduoduo.app_search_common.entity.sort.a.C0421a) r4
            java.lang.String r4 = r4.getSearchFilterParam()
            com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType r5 = com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType.PRICE
            java.lang.String r5 = r5.sort()
            boolean r5 = com.xunmeng.pinduoduo.aop_defensor.l.R(r5, r4)
            if (r5 != 0) goto L3f
            com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType r5 = com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType.PRICE_
            java.lang.String r5 = r5.sort()
            boolean r4 = com.xunmeng.pinduoduo.aop_defensor.l.R(r5, r4)
            if (r4 == 0) goto L17
        L3f:
            r1 = 1
            goto L42
        L41:
            r1 = 0
        L42:
            java.util.Iterator r0 = com.xunmeng.pinduoduo.aop_defensor.l.V(r0)
            java.lang.String r4 = ""
        L48:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L69
            java.lang.Object r5 = r0.next()
            com.xunmeng.pinduoduo.app_search_common.entity.sort.a$a r5 = (com.xunmeng.pinduoduo.app_search_common.entity.sort.a.C0421a) r5
            boolean r6 = android.text.TextUtils.isEmpty(r4)
            if (r6 == 0) goto L5e
            java.lang.String r4 = r5.getDisplayText()
        L5e:
            boolean r6 = r5.isTemporarySelected()
            if (r6 == 0) goto L48
            java.lang.String r4 = r5.getDisplayText()
            r2 = 1
        L69:
            r7.m(r4, r2)
            android.widget.ImageView r0 = r7.f20433a
            boolean r8 = r8.f7788a
            android.graphics.drawable.Drawable r8 = r7.c(r2, r8)
            r0.setBackgroundDrawable(r8)
            if (r1 == 0) goto Lba
            java.lang.Boolean r8 = com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.v
            if (r8 != 0) goto L87
            boolean r8 = com.xunmeng.pinduoduo.app_search_common.g.i.a()
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r8)
            com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.v = r8
        L87:
            java.lang.Boolean r8 = com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.v
            boolean r8 = com.xunmeng.pinduoduo.aop_defensor.p.g(r8)
            if (r8 != 0) goto Lba
            java.lang.Boolean r8 = java.lang.Boolean.valueOf(r3)
            com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.v = r8
            com.xunmeng.pinduoduo.app_search_common.g.i.b(r3)
            com.xunmeng.pinduoduo.threadpool.ThreadPool r8 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
            com.xunmeng.pinduoduo.threadpool.ThreadBiz r0 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Search
            com.xunmeng.pinduoduo.threadpool.PddHandler r8 = r8.getMainHandler(r0)
            java.lang.Runnable r0 = r7.u
            r8.removeCallbacks(r0)
            com.xunmeng.pinduoduo.threadpool.ThreadPool r8 = com.xunmeng.pinduoduo.threadpool.ThreadPool.getInstance()
            com.xunmeng.pinduoduo.threadpool.ThreadBiz r0 = com.xunmeng.pinduoduo.threadpool.ThreadBiz.Search
            com.xunmeng.pinduoduo.threadpool.PddHandler r8 = r8.getMainHandler(r0)
            java.lang.Runnable r0 = r7.u
            r1 = 50
            java.lang.String r3 = "ListItemViewHolder#showWindow"
            r8.postDelayed(r3, r0, r1)
        Lba:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c.bindData(com.xunmeng.pinduoduo.app_search_common.entity.sort.a):void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f() {
        com.xunmeng.pinduoduo.amui.popupwindow.a aVar = this.s;
        if (aVar != null) {
            aVar.dismiss();
        }
    }

    public c(View view) {
        super(view);
        this.t = new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.d

            /* renamed from: a  reason: collision with root package name */
            private final c f20434a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20434a.f();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20434a = this;
            }
        };
        this.u = new Runnable(this) { // from class: com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.e

            /* renamed from: a  reason: collision with root package name */
            private final c f20435a;

            @Override // java.lang.Runnable
            public void run() {
                this.f20435a.e();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f20435a = this;
            }
        };
        this.f20433a = (ImageView) findById(R.id.image);
        Resources resources = view.getContext().getResources();
        this.w = resources.getDrawable(R.drawable.pdd_res_0x7f0703a4);
        this.x = com.xunmeng.pinduoduo.app_search_common.g.b.a(resources.getDrawable(R.drawable.pdd_res_0x7f0703a4), -2085340);
        this.y = resources.getDrawable(R.drawable.pdd_res_0x7f0703a3);
        this.z = com.xunmeng.pinduoduo.app_search_common.g.b.a(resources.getDrawable(R.drawable.pdd_res_0x7f0703a3), -2085340);
    }

    public static c b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new c(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0476, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e() {
        int i;
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).removeCallbacks(this.t);
        if (this.g != null) {
            i = ((this.g.getLeft() + (this.g.getMeasuredWidth() / 2)) - ScreenUtil.dip2px(8)) - ScreenUtil.dip2px(4);
        } else {
            i = 0;
        }
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.itemView, R.layout.pdd_res_0x7f0c04d8);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.c_0$1");
        com.xunmeng.pinduoduo.amui.popupwindow.a s = anonymousClass1.e(-872415232).n(0).h(4).f(855638016).i(80).g(5).k(i).l(0).m(2).o(65).p(8).q(10).r(false).s(true);
        this.s = s;
        s.t();
        ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("ListItemViewHolder#dismissWindow", this.t, 3000L);
    }
}
