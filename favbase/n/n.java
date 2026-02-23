package com.xunmeng.pinduoduo.favbase.n;

import android.arch.lifecycle.Lifecycle;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.AppCompatTextView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.xunmeng.android_ui.DoubleColumnCommonProductViewHolder;
import com.xunmeng.android_ui.util.DoubleHolderDefaultHelper;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.router.Postcard;
import com.xunmeng.pinduoduo.entity.FavorMoreData;
import com.xunmeng.pinduoduo.entity.Goods;
import com.xunmeng.pinduoduo.favbase.entity.FavGoodsNew;
import com.xunmeng.pinduoduo.favbase.entity.SkuInfo;
import com.xunmeng.pinduoduo.favbase.entity.TagNew;
import com.xunmeng.pinduoduo.favbase.n.n;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15204a;
    public static final int b = com.xunmeng.pinduoduo.favbase.f.a.o;
    public static final int c = com.xunmeng.pinduoduo.favbase.f.a.d;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends BaseAdapter {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15205a;
        public InterfaceC0646a b;
        private List<FavorMoreData> e = new ArrayList();

        /* compiled from: Pdd */
        /* renamed from: com.xunmeng.pinduoduo.favbase.n.n$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public interface InterfaceC0646a {
            void a(int i);
        }

        public void c(List<FavorMoreData> list) {
            if (!com.android.efix.d.c(new Object[]{list}, this, f15205a, false, 6715).f1422a && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
                this.e.clear();
                this.e.addAll(list);
                notifyDataSetChanged();
            }
        }

        @Override // android.widget.Adapter
        public int getCount() {
            com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f15205a, false, 6716);
            if (c.f1422a) {
                return ((Integer) c.b).intValue();
            }
            return com.xunmeng.pinduoduo.aop_defensor.l.u(this.e);
        }

        @Override // android.widget.Adapter
        public Object getItem(int i) {
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, f15205a, false, 6717);
            if (c.f1422a) {
                return c.b;
            }
            return com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i);
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            b bVar;
            com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i), view, viewGroup}, this, f15205a, false, 6718);
            if (c.f1422a) {
                return (View) c.b;
            }
            if (view == null) {
                b bVar2 = new b();
                View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c01fa, viewGroup, false);
                bVar2.f15206a = (TextView) inflate.findViewById(R.id.name);
                inflate.setTag(bVar2);
                bVar = bVar2;
                view = inflate;
            } else {
                bVar = (b) view.getTag();
            }
            Context context = view.getContext();
            if ((view instanceof FlexibleTextView) && context != null) {
                com.xunmeng.pinduoduo.amui.flexibleview.a.b render = ((FlexibleTextView) view).getRender();
                if (getCount() > 1) {
                    if (i == 0) {
                        render.T(context.getResources().getColor(R.color.pdd_res_0x7f060086)).V(context.getResources().getColor(R.color.pdd_res_0x7f0602c4)).an(ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f), 0.0f, 0.0f);
                    } else if (i == getCount() - 1) {
                        render.T(context.getResources().getColor(R.color.pdd_res_0x7f060086)).V(context.getResources().getColor(R.color.pdd_res_0x7f0602c4)).an(0.0f, 0.0f, ScreenUtil.dip2px(4.0f), ScreenUtil.dip2px(4.0f));
                    } else {
                        render.T(context.getResources().getColor(R.color.pdd_res_0x7f060086)).V(context.getResources().getColor(R.color.pdd_res_0x7f0602c4)).ai(0.0f);
                    }
                } else {
                    render.T(context.getResources().getColor(R.color.pdd_res_0x7f060086)).V(context.getResources().getColor(R.color.pdd_res_0x7f0602c4)).ai(ScreenUtil.dip2px(4.0f));
                }
            }
            final FavorMoreData favorMoreData = (FavorMoreData) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e, i);
            com.xunmeng.pinduoduo.aop_defensor.l.O(bVar.f15206a, favorMoreData.getName());
            view.setOnClickListener(new View.OnClickListener(this, favorMoreData) { // from class: com.xunmeng.pinduoduo.favbase.n.s

                /* renamed from: a  reason: collision with root package name */
                private final n.a f15210a;
                private final FavorMoreData b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f15210a.d(this.b, view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15210a = this;
                    this.b = favorMoreData;
                }
            });
            return view;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void d(FavorMoreData favorMoreData, View view) {
            InterfaceC0646a interfaceC0646a = this.b;
            if (interfaceC0646a != null) {
                interfaceC0646a.a(favorMoreData.getFavor());
            }
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        /* compiled from: Pdd */
        /* loaded from: classes4.dex */
        private static class b {

            /* renamed from: a  reason: collision with root package name */
            TextView f15206a;

            private b() {
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(PopupWindow popupWindow, int i);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface c {
        String desc();

        String getBackgroundColor();

        int getDisplayType();

        int getIconHeight();

        String getIconUrl();

        int getIconWidth();

        String getLink();

        int getTagType();

        String getTextClickColor();

        String getTextColor();
    }

    private static String A(String str, long j) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, new Long(j)}, null, f15204a, true, 6753);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        i.d(j);
        return com.xunmeng.pinduoduo.aop_defensor.r.a(str).buildUpon().appendQueryParameter("show_sku_selector", "1").toString();
    }

    public static void d(Context context, String str, boolean z, Map<String, String> map, Postcard postcard) {
        if (com.android.efix.d.c(new Object[]{context, str, new Byte(z ? (byte) 1 : (byte) 0), map, postcard}, null, f15204a, true, 6728).f1422a) {
            return;
        }
        if (postcard == null) {
            postcard = new Postcard();
        }
        postcard.setGoods_id(str);
        postcard.setShow_sku_selector(z ? 1 : 0);
        com.xunmeng.pinduoduo.router.e.p(context, String.valueOf(str), postcard, map);
    }

    public static void e(ViewGroup viewGroup, List<? extends c> list, int i) {
        if (com.android.efix.d.c(new Object[]{viewGroup, list, new Integer(i)}, null, f15204a, true, 6729).f1422a) {
            return;
        }
        f(viewGroup, list, i, viewGroup.getWidth());
    }

    public static void f(ViewGroup viewGroup, List<? extends c> list, int i, float f) {
        int i2;
        if (com.android.efix.d.c(new Object[]{viewGroup, list, new Integer(i), new Float(f)}, null, f15204a, true, 6730).f1422a) {
            return;
        }
        viewGroup.removeAllViews();
        if (list != null) {
            float f2 = 0.0f;
            int i3 = 0;
            while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(list)) {
                TagNew tagNew = new TagNew();
                tagNew.setDesc(((c) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i3)).desc());
                float g = g(tagNew, viewGroup);
                if (i3 == 0) {
                    i2 = 0;
                } else {
                    i2 = i;
                }
                float f3 = g + i2 + f2;
                if (f3 <= f) {
                    y(tagNew, viewGroup, viewGroup.getContext());
                    i3++;
                    f2 = f3;
                } else if (com.xunmeng.pinduoduo.favbase.n.a.k()) {
                    float f4 = f - f2;
                    if (i3 == 0) {
                        i = 0;
                    }
                    String x = x(tagNew, viewGroup, f4 - i);
                    if (x != null) {
                        tagNew.setDesc(x);
                        y(tagNew, viewGroup, viewGroup.getContext());
                        return;
                    }
                    return;
                } else {
                    return;
                }
            }
        }
    }

    public static float g(c cVar, ViewGroup viewGroup) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{cVar, viewGroup}, null, f15204a, true, 6732);
        if (c2.f1422a) {
            return ((Float) c2.b).floatValue();
        }
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c025e, viewGroup, false);
        if (textView != null && !TextUtils.isEmpty(cVar.desc())) {
            return textView.getPaint().measureText(cVar.desc()) + textView.getPaddingLeft() + textView.getPaddingRight();
        }
        return 0.0f;
    }

    public static String h(String str, TextView textView, float f) {
        int b2;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, textView, new Float(f)}, null, f15204a, true, 6736);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        TextPaint paint = textView.getPaint();
        float b3 = f - com.xunmeng.pinduoduo.aop_defensor.h.b(paint, "...");
        if (b3 < 0.0f || str == null || com.xunmeng.pinduoduo.aop_defensor.l.m(str) == 0 || (b2 = (int) (b3 / (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, str) / com.xunmeng.pinduoduo.aop_defensor.l.m(str)))) < 1 || b2 >= com.xunmeng.pinduoduo.aop_defensor.l.m(str) || com.xunmeng.pinduoduo.aop_defensor.h.b(paint, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, 1)) > b3) {
            return null;
        }
        for (int i = b2 + 1; i < com.xunmeng.pinduoduo.aop_defensor.l.m(str) && com.xunmeng.pinduoduo.aop_defensor.h.b(paint, com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, i)) <= b3; i++) {
            b2++;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(str, 0, b2) + "...";
    }

    public static void i(ViewGroup viewGroup, FavGoodsNew favGoodsNew, boolean z) {
        int i = 0;
        int i2 = 2;
        if (com.android.efix.d.c(new Object[]{viewGroup, favGoodsNew, new Byte(z ? (byte) 1 : (byte) 0)}, null, f15204a, true, 6741).f1422a || viewGroup == null) {
            return;
        }
        viewGroup.removeAllViews();
        if (!favGoodsNew.isGoodsOnSale()) {
            return;
        }
        List<TagNew> redLabels = favGoodsNew.getRedLabels();
        if (!z) {
            i2 = Integer.MAX_VALUE;
        }
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(redLabels)) {
            return;
        }
        for (int i3 = 0; i < i2 && i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(redLabels); i3++) {
            if (com.xunmeng.pinduoduo.aop_defensor.l.y(redLabels, i3) != null) {
                j(viewGroup, (c) com.xunmeng.pinduoduo.aop_defensor.l.y(redLabels, i3));
                i++;
            }
        }
    }

    public static void j(final ViewGroup viewGroup, final c cVar) {
        if (com.android.efix.d.c(new Object[]{viewGroup, cVar}, null, f15204a, true, 6742).f1422a) {
            return;
        }
        if (cVar.getDisplayType() == 1 && !TextUtils.isEmpty(cVar.getLink())) {
            FlexibleConstraintLayout flexibleConstraintLayout = (FlexibleConstraintLayout) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c025f, viewGroup, false);
            TextView textView = (TextView) flexibleConstraintLayout.findViewById(R.id.pdd_res_0x7f091bd5);
            flexibleConstraintLayout.getRender().T(com.xunmeng.pinduoduo.util.r.b(cVar.getBackgroundColor(), 0)).ai(ScreenUtil.dip2px(2.0f));
            textView.setTextColor(new ColorStateList(new int[][]{new int[]{16842919}, new int[]{-16842919}}, new int[]{com.xunmeng.pinduoduo.util.r.b(cVar.getTextClickColor(), -3858924), com.xunmeng.pinduoduo.util.r.b(cVar.getTextColor(), -2085340)}));
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, cVar.desc());
            ((IconSVGView) flexibleConstraintLayout.findViewById(R.id.pdd_res_0x7f090976)).setTextColor(cVar.getTextColor(), cVar.getTextClickColor());
            flexibleConstraintLayout.setOnClickListener(new View.OnClickListener(viewGroup, cVar) { // from class: com.xunmeng.pinduoduo.favbase.n.o

                /* renamed from: a  reason: collision with root package name */
                private final ViewGroup f15207a;
                private final n.c b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    n.w(this.f15207a, this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15207a = viewGroup;
                    this.b = cVar;
                }
            });
            viewGroup.addView(flexibleConstraintLayout);
            return;
        }
        FlexibleTextView flexibleTextView = (FlexibleTextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c025d, viewGroup, false);
        flexibleTextView.setTextColor(com.xunmeng.pinduoduo.util.r.b(cVar.getTextColor(), -43258));
        flexibleTextView.getRender().T(com.xunmeng.pinduoduo.util.r.b(cVar.getBackgroundColor(), 0)).ai(com.xunmeng.pinduoduo.favbase.f.a.f);
        flexibleTextView.setText(cVar.desc());
        z(flexibleTextView, cVar.getIconUrl(), cVar.getIconWidth(), cVar.getIconHeight());
        viewGroup.addView(flexibleTextView);
    }

    public static void k(TextView textView, Drawable drawable, int i) {
        if (com.android.efix.d.c(new Object[]{textView, drawable, new Integer(i)}, null, f15204a, true, 6744).f1422a) {
            return;
        }
        textView.setCompoundDrawables(drawable, null, null, null);
        textView.setCompoundDrawablePadding(i);
    }

    public static void l(final View view, int i, int i2, int i3, List<FavorMoreData> list, final b bVar) {
        if (!com.android.efix.d.c(new Object[]{view, new Integer(i), new Integer(i2), new Integer(i3), list, bVar}, null, f15204a, true, 6745).f1422a && view != null && list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) != 0) {
            Context context = view.getContext();
            if (context instanceof FragmentActivity) {
                FragmentActivity fragmentActivity = (FragmentActivity) context;
                if (fragmentActivity.isFinishing() || !fragmentActivity.getLifecycle().c().isAtLeast(Lifecycle.State.RESUMED)) {
                    return;
                }
            }
            final PopupWindow popupWindow = new PopupWindow(view.getContext());
            com.xunmeng.pinduoduo.router.h.a.d("android.widget.PopupWindow");
            popupWindow.setWidth(com.xunmeng.pinduoduo.favbase.f.a.X);
            popupWindow.setClippingEnabled(false);
            popupWindow.setHeight(-2);
            View inflate = LayoutInflater.from(view.getContext()).inflate(R.layout.pdd_res_0x7f0c0260, (ViewGroup) null);
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 != 4) {
                            inflate.setBackgroundResource(R.drawable.pdd_res_0x7f0701ff);
                        } else {
                            inflate.setBackgroundResource(R.drawable.pdd_res_0x7f0701fe);
                        }
                    } else {
                        inflate.setBackgroundResource(R.drawable.pdd_res_0x7f0701fc);
                    }
                } else {
                    inflate.setBackgroundResource(R.drawable.pdd_res_0x7f0701fd);
                }
            } else {
                inflate.setBackgroundResource(R.drawable.pdd_res_0x7f0701fb);
            }
            ListView listView = (ListView) inflate.findViewById(R.id.pdd_res_0x7f091116);
            a aVar = new a();
            aVar.c(list);
            popupWindow.setOnDismissListener(new PopupWindow.OnDismissListener(view) { // from class: com.xunmeng.pinduoduo.favbase.n.p

                /* renamed from: a  reason: collision with root package name */
                private final View f15208a;

                @Override // android.widget.PopupWindow.OnDismissListener
                public void onDismiss() {
                    ThreadPool.getInstance().getMainHandler(ThreadBiz.Search).postDelayed("FavoriteGoodsUtil#showFavoriteWindow", new Runnable(this.f15208a) { // from class: com.xunmeng.pinduoduo.favbase.n.r

                        /* renamed from: a  reason: collision with root package name */
                        private final View f15209a;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f15209a.setClickable(true);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f15209a = r1;
                        }
                    }, 100L);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f15208a = view;
                }
            });
            aVar.b = new a.InterfaceC0646a(bVar, popupWindow) { // from class: com.xunmeng.pinduoduo.favbase.n.q
                private final n.b b;
                private final PopupWindow c;

                @Override // com.xunmeng.pinduoduo.favbase.n.n.a.InterfaceC0646a
                public void a(int i4) {
                    n.t(this.b, this.c, i4);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = bVar;
                    this.c = popupWindow;
                }
            };
            if (listView != null) {
                listView.setAdapter((ListAdapter) aVar);
            }
            popupWindow.setContentView(inflate);
            popupWindow.setBackgroundDrawable(new ColorDrawable(0));
            popupWindow.setOutsideTouchable(true);
            popupWindow.setFocusable(true);
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int b2 = (int) (((com.xunmeng.pinduoduo.aop_defensor.l.b(iArr, 0) + popupWindow.getWidth()) - ScreenUtil.getDisplayWidth()) + (ScreenUtil.getDisplayDensity() * 0.0f));
            if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
                popupWindow.showAsDropDown(view, (-b2) - com.xunmeng.pinduoduo.favbase.f.a.G, -(view.getHeight() + com.xunmeng.pinduoduo.favbase.f.a.P));
            } else {
                popupWindow.showAsDropDown(view, (-b2) - i, -i2);
            }
            view.setClickable(false);
        }
    }

    public static void m(Goods goods, DoubleColumnCommonProductViewHolder doubleColumnCommonProductViewHolder) {
        if (com.android.efix.d.c(new Object[]{goods, doubleColumnCommonProductViewHolder}, null, f15204a, true, 6746).f1422a) {
            return;
        }
        DoubleHolderDefaultHelper.bindHolderData(doubleColumnCommonProductViewHolder, goods, 0, true, true, false, false);
    }

    public static void n(View view, int i) {
        if (com.android.efix.d.c(new Object[]{view, new Integer(i)}, null, f15204a, true, 6747).f1422a || view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    public static List<FavorMoreData> o(boolean z, boolean z2) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f15204a, true, 6748);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        return p(z, z2, true);
    }

    public static List<FavorMoreData> p(boolean z, boolean z2, boolean z3) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0), new Byte(z3 ? (byte) 1 : (byte) 0)}, null, f15204a, true, 6749);
        if (c2.f1422a) {
            return (List) c2.b;
        }
        if (z2) {
            ArrayList arrayList = new ArrayList();
            FavorMoreData favorMoreData = new FavorMoreData();
            favorMoreData.setName(ImString.get(R.string.app_favorite_enter_mall));
            favorMoreData.setFavor(2);
            arrayList.add(favorMoreData);
            if (!z) {
                FavorMoreData favorMoreData2 = new FavorMoreData();
                favorMoreData2.setName(ImString.get(R.string.app_favorite_find_similar));
                favorMoreData2.setFavor(3);
                arrayList.add(favorMoreData2);
            }
            if (z3) {
                FavorMoreData favorMoreData3 = new FavorMoreData();
                if (z) {
                    favorMoreData3.setName(ImString.getString((int) R.string.app_favorite_confirm_delete));
                } else {
                    favorMoreData3.setName(ImString.get(R.string.app_favorite_cancel_fav));
                }
                favorMoreData3.setFavor(1);
                arrayList.add(favorMoreData3);
            }
            return arrayList;
        }
        return com.xunmeng.pinduoduo.model.a.a(z);
    }

    public static String q(FavGoodsNew favGoodsNew, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{favGoodsNew, fVar}, null, f15204a, true, 6750);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        String hdUrl = favGoodsNew.getHdUrl();
        if (TextUtils.isEmpty(hdUrl)) {
            hdUrl = favGoodsNew.getThumbUrl();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(fVar.O()) > 0) {
            String skuThumbUrl = ((SkuInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(fVar.O(), 0)).getSkuThumbUrl();
            if (!TextUtils.isEmpty(skuThumbUrl)) {
                return skuThumbUrl;
            }
            return hdUrl;
        }
        return hdUrl;
    }

    public static String r(String str) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str}, null, f15204a, true, 6751);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (com.xunmeng.pinduoduo.favbase.n.a.K() && !TextUtils.isEmpty(str)) {
            return com.xunmeng.pinduoduo.aop_defensor.r.a(str).buildUpon().appendQueryParameter("card_style", "1").appendQueryParameter("card_anim", "0").appendQueryParameter("goods_card_scene", "fav_list").appendQueryParameter("activity_style_", "1").appendQueryParameter("support_slide", "true").appendQueryParameter("can_swipe_top_to_bottom", "true").appendQueryParameter("height_ratio", com.xunmeng.pinduoduo.favbase.n.a.L()).toString();
        }
        return str;
    }

    public static String s(String str, com.xunmeng.pinduoduo.favbase.model.f fVar) {
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{str, fVar}, null, f15204a, true, 6752);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        if (!com.xunmeng.pinduoduo.favbase.n.a.U()) {
            return str;
        }
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (!i.e(currentTimeMillis, 3)) {
            return str;
        }
        int T = com.xunmeng.pinduoduo.favbase.n.a.T();
        if (T == 1) {
            return A(str, currentTimeMillis);
        }
        if (T == 2 && fVar.B) {
            return A(str, currentTimeMillis);
        }
        return str;
    }

    private static String x(c cVar, ViewGroup viewGroup, float f) {
        String desc;
        int b2;
        com.android.efix.e c2 = com.android.efix.d.c(new Object[]{cVar, viewGroup, new Float(f)}, null, f15204a, true, 6734);
        if (c2.f1422a) {
            return (String) c2.b;
        }
        TextView textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c025e, viewGroup, false);
        if (textView == null) {
            return null;
        }
        TextPaint paint = textView.getPaint();
        float b3 = f - ((com.xunmeng.pinduoduo.aop_defensor.h.b(paint, "...") + textView.getPaddingLeft()) + textView.getPaddingRight());
        if (b3 < 0.0f || (desc = cVar.desc()) == null || com.xunmeng.pinduoduo.aop_defensor.l.m(desc) == 0 || (b2 = (int) (b3 / (com.xunmeng.pinduoduo.aop_defensor.h.b(paint, desc) / com.xunmeng.pinduoduo.aop_defensor.l.m(desc)))) < 1 || b2 >= com.xunmeng.pinduoduo.aop_defensor.l.m(desc) || com.xunmeng.pinduoduo.aop_defensor.h.b(paint, com.xunmeng.pinduoduo.aop_defensor.i.b(desc, 0, 1)) > b3) {
            return null;
        }
        for (int i = b2 + 1; i < com.xunmeng.pinduoduo.aop_defensor.l.m(desc) && com.xunmeng.pinduoduo.aop_defensor.h.b(paint, com.xunmeng.pinduoduo.aop_defensor.i.b(desc, 0, i)) <= b3; i++) {
            b2++;
        }
        return com.xunmeng.pinduoduo.aop_defensor.i.b(desc, 0, b2) + "...";
    }

    private static void y(c cVar, ViewGroup viewGroup, Context context) {
        TextView textView;
        if (!com.android.efix.d.c(new Object[]{cVar, viewGroup, context}, null, f15204a, true, 6739).f1422a && (textView = (TextView) LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c025e, viewGroup, false)) != null && !TextUtils.isEmpty(cVar.desc())) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, cVar.desc());
            viewGroup.addView(textView);
        }
    }

    private static void z(final AppCompatTextView appCompatTextView, final String str, final int i, final int i2) {
        if (com.android.efix.d.c(new Object[]{appCompatTextView, str, new Integer(i), new Integer(i2)}, null, f15204a, true, 6743).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str) && i > 0 && i2 > 0) {
            appCompatTextView.setTag(R.id.pdd_res_0x7f09018b, str);
            int i3 = b;
            ColorDrawable colorDrawable = new ColorDrawable();
            colorDrawable.setBounds(0, 0, (int) ((i3 * (i * 1.0f)) / i2), i3);
            k(appCompatTextView, colorDrawable, com.xunmeng.pinduoduo.favbase.f.a.d);
            GlideUtils.with(appCompatTextView.getContext()).load(str).build().into(new com.xunmeng.pinduoduo.glide.target.b<View, Drawable>(appCompatTextView) { // from class: com.xunmeng.pinduoduo.favbase.n.n.1
                public static com.android.efix.a b;

                @Override // com.xunmeng.pinduoduo.glide.target.b
                /* renamed from: j */
                public void k(Drawable drawable) {
                    if (com.android.efix.d.c(new Object[]{drawable}, this, b, false, 6706).f1422a) {
                        return;
                    }
                    Object tag = appCompatTextView.getTag(R.id.pdd_res_0x7f09018b);
                    if (drawable != null && (tag instanceof CharSequence) && TextUtils.equals((CharSequence) tag, str) && i2 != 0) {
                        drawable.setBounds(0, 0, (int) ((n.b * (i * 1.0f)) / i2), n.b);
                        n.k(appCompatTextView, drawable, n.c);
                        return;
                    }
                    n.k(appCompatTextView, null, 0);
                }
            });
            return;
        }
        k(appCompatTextView, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void t(b bVar, PopupWindow popupWindow, int i) {
        if (bVar != null) {
            bVar.a(popupWindow, i);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void w(ViewGroup viewGroup, c cVar, View view) {
        if (!com.xunmeng.pinduoduo.util.aa.a()) {
            aa.c(viewGroup.getContext(), cVar, true, 2741567);
            RouterService.getInstance().go(viewGroup.getContext(), cVar.getLink(), null);
        }
    }
}
