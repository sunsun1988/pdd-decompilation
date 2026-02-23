package com.xunmeng.pinduoduo.order.c;

import android.app.Activity;
import android.support.v4.app.Fragment;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.order.OrderFragment;
import com.xunmeng.pinduoduo.order.OrderListFragment;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18682a;
    private LinearLayout c;
    private IconSVGView d;
    private TextView e;
    private TextView f;

    public void b(boolean z, OrderFragment orderFragment, int i) {
        SpannableString an;
        int i2;
        float f;
        float f2;
        float f3;
        float f4;
        int i3 = 0;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), orderFragment, new Integer(i)}, this, f18682a, false, 22542).f1422a) {
            return;
        }
        if (z) {
            this.d.edit().b("e775").g();
            if (orderFragment.T()) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, ImString.get(R.string.app_order_no_relative_order_search));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, com.xunmeng.pinduoduo.order.utils.a.am(new a(orderFragment)));
                this.f.setHighlightColor(0);
                this.f.setMovementMethod(new com.xunmeng.pinduoduo.order.utils.b());
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, ImString.get(R.string.app_order_no_relative_order));
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, ImString.get(R.string.app_order_empty_desc_text));
            }
        } else {
            this.d.edit().b("e775").g();
            if (i == 0) {
                an = com.xunmeng.pinduoduo.order.utils.a.al(new a(orderFragment));
            } else {
                an = com.xunmeng.pinduoduo.order.utils.a.an(new b(orderFragment), new a(orderFragment));
            }
            if (com.xunmeng.pinduoduo.order.utils.a.a()) {
                this.f.setTextSize(1, 18.0f);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, an);
            this.f.setHighlightColor(0);
            this.f.setMovementMethod(new com.xunmeng.pinduoduo.order.utils.b());
            String K = com.xunmeng.pinduoduo.order.utils.c.K();
            boolean R = com.xunmeng.pinduoduo.aop_defensor.l.R("2", K);
            boolean R2 = com.xunmeng.pinduoduo.aop_defensor.l.R("1", K);
            ViewGroup.LayoutParams layoutParams = this.c.getLayoutParams();
            if (R2) {
                f = 154.0f;
            } else {
                if (R) {
                    i2 = 98;
                } else {
                    i2 = 226;
                }
                f = i2;
            }
            layoutParams.height = ScreenUtil.dip2px(f);
            IconSVGView iconSVGView = this.d;
            int i4 = 8;
            if (R) {
                i3 = 8;
            }
            iconSVGView.setVisibility(i3);
            if (!R) {
                IconSVGView.a edit = this.d.edit();
                if (R2) {
                    f3 = 46.0f;
                } else {
                    f3 = 48.0f;
                }
                edit.f(ScreenUtil.dip2px(f3)).g();
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.d.getLayoutParams();
                if (R2) {
                    f4 = 26.0f;
                } else {
                    f4 = 60.0f;
                }
                layoutParams2.topMargin = ScreenUtil.dip2px(f4);
            }
            LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) this.e.getLayoutParams();
            if (R) {
                f2 = 25.0f;
            } else {
                if (R2) {
                    i4 = 6;
                }
                f2 = i4;
            }
            layoutParams3.topMargin = ScreenUtil.dip2px(f2);
        }
        ITracker.event().with(orderFragment).pageElSn(5081750).impr().track();
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends ClickableSpan implements c {
        public static com.android.efix.a b;
        private boolean c;
        private int d = -16289793;
        private int e = -16756046;
        private OrderFragment f;

        private void g(Activity activity) {
            if (com.android.efix.d.c(new Object[]{activity}, this, b, false, 22545).f1422a) {
                return;
            }
            ITracker.event().with(activity).pageElSn(3804320).click().track();
            com.xunmeng.pinduoduo.api_login.b.a.a().b().r(activity, "24", true);
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 22540).f1422a && !aa.a() && view.getContext() != null && this.f != null) {
                g((Activity) view.getContext());
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            int i;
            if (com.android.efix.d.c(new Object[]{textPaint}, this, b, false, 22543).f1422a) {
                return;
            }
            if (this.c) {
                i = this.e;
            } else {
                i = this.d;
            }
            textPaint.setColor(i);
            textPaint.setUnderlineText(false);
        }

        public a(OrderFragment orderFragment) {
            this.f = orderFragment;
            ITracker.event().with(orderFragment).pageElSn(3804320).impr().track();
        }

        @Override // com.xunmeng.pinduoduo.order.c.c
        public void a(boolean z) {
            this.c = z;
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class b extends ClickableSpan implements c {
        public static com.android.efix.a b;
        private WeakReference<Fragment> c;
        private boolean d;
        private int e = -16289793;
        private int f = -16756046;

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            Fragment fragment;
            if (!com.android.efix.d.c(new Object[]{view}, this, b, false, 22541).f1422a && !aa.a() && this.c.get() != null && (fragment = this.c.get()) != null) {
                Fragment parentFragment = fragment.getParentFragment();
                if (parentFragment instanceof OrderListFragment) {
                    OrderListFragment orderListFragment = (OrderListFragment) parentFragment;
                    orderListFragment.k(false);
                    orderListFragment.g(0);
                    ITracker.event().with(fragment).pageElSn(3804318).click().track();
                }
            }
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            int i;
            if (com.android.efix.d.c(new Object[]{textPaint}, this, b, false, 22544).f1422a) {
                return;
            }
            super.updateDrawState(textPaint);
            if (this.d) {
                i = this.f;
            } else {
                i = this.e;
            }
            textPaint.setColor(i);
            textPaint.setUnderlineText(false);
        }

        public b(Fragment fragment) {
            this.c = new WeakReference<>(fragment);
            ITracker.event().with(fragment).pageElSn(3804318).impr().track();
        }

        @Override // com.xunmeng.pinduoduo.order.c.c
        public void a(boolean z) {
            this.d = z;
        }
    }

    public f(View view) {
        super(view);
        this.c = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f091d77);
        this.d = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b71);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091841);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
    }
}
