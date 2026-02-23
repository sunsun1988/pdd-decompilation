package com.xunmeng.pinduoduo.favbase.n;

import android.app.Activity;
import android.content.Context;
import android.support.v4.app.Fragment;
import android.support.v4.app.FragmentManager;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.date.DateUtil;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.favbase.collect_orders.CollectOrdersFragment;
import com.xunmeng.pinduoduo.favbase.entity.BaseTextItemBean;
import com.xunmeng.pinduoduo.favbase.model.FavListModel;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.util.List;
import java.util.ListIterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public final class ab {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f15187a;

    private static void h(JsonElement jsonElement, FragmentManager fragmentManager, Fragment fragment) {
        if (com.android.efix.d.c(new Object[]{jsonElement, fragmentManager, fragment}, null, f15187a, true, 6731).f1422a || jsonElement == null) {
            return;
        }
        CollectOrdersFragment.d(jsonElement.toString(), fragmentManager, fragment);
    }

    private static void i(FragmentManager fragmentManager, Context context, com.xunmeng.pinduoduo.favbase.coupon.d dVar, boolean z) {
        String z2;
        if (com.android.efix.d.c(new Object[]{fragmentManager, context, dVar, new Byte(z ? (byte) 1 : (byte) 0)}, null, f15187a, true, 6733).f1422a) {
            return;
        }
        if (context instanceof Activity) {
            com.xunmeng.pinduoduo.popup.highlayer.a.b w = com.xunmeng.pinduoduo.popup.j.w();
            if (a.y() && dVar != null && (z2 = dVar.z()) != null) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("goodsIds", z2);
                    w.e(jSONObject);
                } catch (JSONException unused) {
                }
            }
            if (z) {
                w.l();
            }
            w.b(c.e()).c("pdd_merge_pay_module").o(500).A((Activity) context);
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073u0", "0");
    }

    private static void j(BaseTextItemBean baseTextItemBean, final TextView textView, final int i, final Context context, final int i2) {
        if (com.android.efix.d.c(new Object[]{baseTextItemBean, textView, new Integer(i), context, new Integer(i2)}, null, f15187a, true, 6737).f1422a || !a.P() || DateUtil.isSameDay2(System.currentTimeMillis(), i.c())) {
            return;
        }
        final List<com.xunmeng.pinduoduo.favbase.entity.q> toastItemEntityList = baseTextItemBean.getToastItemEntityList();
        if (com.xunmeng.pinduoduo.fastjs.utils.b.a(toastItemEntityList)) {
            return;
        }
        ThreadPool.getInstance().postDelayTaskWithView(textView, ThreadBiz.Search, "YellowHolderHelper#handlePreRichText#showToastItem", new Runnable(context, textView, toastItemEntityList, i2, i) { // from class: com.xunmeng.pinduoduo.favbase.n.ad

            /* renamed from: a  reason: collision with root package name */
            private final Context f15190a;
            private final TextView b;
            private final List c;
            private final int d;
            private final int e;

            @Override // java.lang.Runnable
            public void run() {
                ab.e(this.f15190a, this.b, this.c, this.d, this.e);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15190a = context;
                this.b = textView;
                this.c = toastItemEntityList;
                this.d = i2;
                this.e = i;
            }
        }, 200L);
    }

    private static float l(TextView textView, BaseTextItemBean baseTextItemBean) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{textView, baseTextItemBean}, null, f15187a, true, 6740);
        if (c.f1422a) {
            return ((Float) c.b).floatValue();
        }
        CharSequence text = textView.getText();
        if (text == null) {
            return 0.0f;
        }
        float measureText = textView.getPaint().measureText(text.toString());
        if (baseTextItemBean.getDisplayType() == 1) {
            measureText += com.xunmeng.pinduoduo.favbase.f.a.g * 2;
        }
        return measureText + ((LinearLayout.LayoutParams) textView.getLayoutParams()).rightMargin;
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x020b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0214  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean b(final com.xunmeng.pinduoduo.favbase.entity.r r19, final android.content.Context r20, android.view.ViewGroup r21, android.view.ViewGroup r22, android.view.ViewGroup r23, final android.support.v4.app.FragmentManager r24, final com.xunmeng.pinduoduo.favbase.coupon.d r25, final android.support.v4.app.Fragment r26, final com.xunmeng.pinduoduo.favbase.model.FavListModel r27) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.favbase.n.ab.b(com.xunmeng.pinduoduo.favbase.entity.r, android.content.Context, android.view.ViewGroup, android.view.ViewGroup, android.view.ViewGroup, android.support.v4.app.FragmentManager, com.xunmeng.pinduoduo.favbase.coupon.d, android.support.v4.app.Fragment, com.xunmeng.pinduoduo.favbase.model.FavListModel):boolean");
    }

    public static void c(Context context, ViewGroup viewGroup, float f, List<BaseTextItemBean> list, int i, int i2, int i3, boolean z, boolean z2) {
        BaseTextItemBean baseTextItemBean;
        BaseTextItemBean baseTextItemBean2 = null;
        if (com.android.efix.d.c(new Object[]{context, viewGroup, new Float(f), list, new Integer(i), new Integer(i2), new Integer(i3), new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, null, f15187a, true, 6735).f1422a) {
            return;
        }
        viewGroup.setVisibility(0);
        ListIterator<BaseTextItemBean> listIterator = list.listIterator();
        float f2 = 0.0f;
        while (listIterator.hasNext()) {
            BaseTextItemBean next = listIterator.next();
            if (next != null) {
                if (listIterator.hasNext()) {
                    baseTextItemBean = (BaseTextItemBean) com.xunmeng.pinduoduo.aop_defensor.l.y(list, listIterator.nextIndex());
                } else {
                    baseTextItemBean = baseTextItemBean2;
                }
                BaseTextItemBean baseTextItemBean3 = baseTextItemBean2;
                TextView textView = (TextView) k.e(next, baseTextItemBean, context, viewGroup, i, i2, i3, z, z2, true, f - f2);
                float l = l(textView, next);
                float f3 = f2 + l;
                if (f3 <= f) {
                    viewGroup.addView(textView);
                } else if (f2 == 0.0f) {
                    for (int px2dip = ScreenUtil.px2dip(textView.getTextSize()); px2dip > 0 && l(textView, next) > f; px2dip--) {
                        textView.setTextSize(1, px2dip);
                    }
                    viewGroup.addView(textView);
                } else {
                    return;
                }
                j(next, textView, (int) l, context, (int) f3);
                f2 = f3;
                baseTextItemBean2 = baseTextItemBean3;
            }
        }
    }

    private static void k(final Context context, ViewGroup viewGroup, List<BaseTextItemBean> list, int i, int i2, int i3) {
        BaseTextItemBean baseTextItemBean;
        View.OnClickListener onClickListener;
        BaseTextItemBean baseTextItemBean2;
        BaseTextItemBean baseTextItemBean3 = null;
        if (com.android.efix.d.c(new Object[]{context, viewGroup, list, new Integer(i), new Integer(i2), new Integer(i3)}, null, f15187a, true, 6738).f1422a) {
            return;
        }
        viewGroup.setVisibility(0);
        ListIterator<BaseTextItemBean> listIterator = list.listIterator(com.xunmeng.pinduoduo.aop_defensor.l.u(list));
        View.OnClickListener onClickListener2 = null;
        while (listIterator.hasPrevious()) {
            final BaseTextItemBean previous = listIterator.previous();
            if (previous == null) {
                onClickListener = onClickListener2;
                baseTextItemBean2 = baseTextItemBean3;
            } else {
                if (listIterator.hasPrevious()) {
                    baseTextItemBean = (BaseTextItemBean) com.xunmeng.pinduoduo.aop_defensor.l.y(list, listIterator.previousIndex());
                } else {
                    baseTextItemBean = baseTextItemBean3;
                }
                onClickListener = onClickListener2;
                baseTextItemBean2 = baseTextItemBean3;
                viewGroup.addView(k.e(previous, baseTextItemBean, context, viewGroup, i, i2, i3, false, true, false, -1.0f), 0);
                if (onClickListener == null) {
                    if (previous.getDisplayType() == 2 && !TextUtils.isEmpty(previous.getLink())) {
                        onClickListener2 = new View.OnClickListener(context, previous) { // from class: com.xunmeng.pinduoduo.favbase.n.ae

                            /* renamed from: a  reason: collision with root package name */
                            private final Context f15191a;
                            private final BaseTextItemBean b;

                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                RouterService.getInstance().go(this.f15191a, this.b.getLink(), null);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.f15191a = context;
                                this.b = previous;
                            }
                        };
                    } else {
                        onClickListener2 = onClickListener;
                    }
                    baseTextItemBean3 = baseTextItemBean2;
                }
            }
            onClickListener2 = onClickListener;
            baseTextItemBean3 = baseTextItemBean2;
        }
        viewGroup.setOnClickListener(onClickListener2);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(final Context context, TextView textView, List list, final int i, final int i2) {
        if (!com.xunmeng.pinduoduo.util.x.b(context)) {
            return;
        }
        i.b(System.currentTimeMillis());
        final j jVar = new j(textView);
        com.xunmeng.pinduoduo.router.h.a.d("com.xunmeng.pinduoduo.favbase.utils.FavRichTextPopupWindow");
        jVar.M().K(jVar.L(list)).G(17).J(12, 6, 12, 6).e(com.xunmeng.pinduoduo.util.r.b("#cc000000", -872415232)).h(4).g(6).m(3).q(-3).o(33).i(80).j(0).t();
        final View contentView = jVar.getContentView();
        contentView.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.xunmeng.pinduoduo.favbase.n.ab.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                contentView.getViewTreeObserver().removeGlobalOnLayoutListener(this);
                int[] iArr = new int[2];
                contentView.getLocationOnScreen(iArr);
                jVar.j(ScreenUtil.px2dip((i - (i2 / 2)) - iArr[0]));
                jVar.t();
            }
        });
        aa.e(context);
        HandlerBuilder.getMainHandler(ThreadBiz.Search).postDelayed("YellowHolderHelper#handlePreRichText#HideSimpleText", new Runnable(context, jVar) { // from class: com.xunmeng.pinduoduo.favbase.n.af

            /* renamed from: a  reason: collision with root package name */
            private final Context f15192a;
            private final j b;

            @Override // java.lang.Runnable
            public void run() {
                ab.f(this.f15192a, this.b);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f15192a = context;
                this.b = jVar;
            }
        }, 3000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void f(Context context, j jVar) {
        if (!com.xunmeng.pinduoduo.util.x.b(context)) {
            return;
        }
        jVar.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(Context context, String str, StringBuilder sb, FragmentManager fragmentManager, com.xunmeng.pinduoduo.favbase.coupon.d dVar, FavListModel favListModel, com.xunmeng.pinduoduo.favbase.entity.r rVar, Fragment fragment, View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        boolean z = true;
        aa.d(context, str, sb.toString(), true);
        if (str.endsWith("favor_coupon_list.html")) {
            if (favListModel.B().getValue() != Boolean.TRUE) {
                z = false;
            }
            i(fragmentManager, context, dVar, z);
        } else if (str.endsWith("prompt_promotion_goods_list.html")) {
            if (favListModel.B().getValue() != Boolean.TRUE) {
                h(rVar.c, fragmentManager, fragment);
            }
        } else {
            RouterService.getInstance().go(context, str, null);
        }
    }
}
