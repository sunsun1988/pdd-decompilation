package com.xunmeng.pinduoduo.mall.b.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.aw;
import com.xunmeng.pinduoduo.mall.holder.dh;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class d extends dh {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17393a;
    public final Context b;
    private final View f;
    private final LinearLayout g;
    private final TextView h;
    private boolean i;

    public static d c(ViewGroup viewGroup, View.OnClickListener onClickListener) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup, onClickListener}, null, f17393a, true, 9019);
        if (c.f1422a) {
            return (d) c.b;
        }
        return new d(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c030a, viewGroup, false), onClickListener);
    }

    private static void j(ViewGroup viewGroup) {
        if (com.android.efix.d.c(new Object[]{viewGroup}, null, f17393a, true, 9030).f1422a) {
            return;
        }
        FlexibleView flexibleView = new FlexibleView(viewGroup.getContext());
        flexibleView.getRender().T(-10987173);
        flexibleView.getRender().ai(114514.0f);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(ScreenUtil.dip2px(1.0f), ScreenUtil.dip2px(1.0f));
        marginLayoutParams.leftMargin = ScreenUtil.dip2px(5.0f);
        marginLayoutParams.rightMargin = ScreenUtil.dip2px(5.0f);
        viewGroup.addView(flexibleView, marginLayoutParams);
    }

    public void e(aw.e eVar) {
        Context context;
        if (!com.android.efix.d.c(new Object[]{eVar}, this, f17393a, false, 9025).f1422a && eVar != null && eVar.b != null && !eVar.b.isEmpty()) {
            LinearLayout linearLayout = this.g;
            if (linearLayout != null) {
                linearLayout.removeAllViews();
            }
            View view = this.f;
            if (view != null) {
                l.T(view, 0);
            }
            TextView textView = this.h;
            if (textView != null) {
                l.O(textView, eVar.f17581a);
            }
            if (!this.i && (context = this.b) != null) {
                this.i = true;
                NewEventTrackerUtils.with(context).pageElSn(8797741).impr().track();
            }
            List<String> list = eVar.b;
            int u = l.u(list);
            for (int i = 0; i < u; i++) {
                TextView textView2 = new TextView(this.b);
                textView2.setTextColor(-1726671594);
                l.O(textView2, (String) l.y(list, i));
                textView2.setTextSize(1, 13.0f);
                if (i != u - 1) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                    LinearLayout linearLayout2 = this.g;
                    if (linearLayout2 != null) {
                        linearLayout2.addView(textView2, marginLayoutParams);
                        j(this.g);
                    }
                } else {
                    LinearLayout linearLayout3 = this.g;
                    if (linearLayout3 != null) {
                        linearLayout3.addView(textView2, -2, -2);
                    }
                }
            }
        }
    }

    public d(View view, final View.OnClickListener onClickListener) {
        super(view);
        this.i = false;
        this.b = view.getContext();
        this.f = view.findViewById(R.id.pdd_res_0x7f090490);
        this.g = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e74);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f0918bb);
        view.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.b.b.d.1

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f17394a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                if (com.android.efix.d.c(new Object[]{view2}, this, f17394a, false, 9012).f1422a) {
                    return;
                }
                View.OnClickListener onClickListener2 = onClickListener;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(view2);
                }
                if (d.this.b != null) {
                    NewEventTrackerUtils.with(d.this.b).pageElSn(8797741).click().track();
                }
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
    }
}
