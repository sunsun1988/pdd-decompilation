package com.xunmeng.pinduoduo.order.c;

import android.content.Context;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.track.ITracker;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.order.entity.p;
import com.xunmeng.pinduoduo.util.aa;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class j extends RecyclerView.ViewHolder implements View.OnClickListener {
    private TextView c;
    private List<a> d;
    private p e;
    private Context f;

    public static boolean a(p pVar) {
        return (pVar == null || pVar.f18773a == null || com.xunmeng.pinduoduo.aop_defensor.l.u(pVar.f18773a) <= 0 || com.xunmeng.pinduoduo.aop_defensor.l.y(pVar.f18773a, 0) == null) ? false : true;
    }

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public View f18718a;
        public ImageView b;
        public TextView c;
        public TextView d;

        a(View view, ImageView imageView, TextView textView, TextView textView2) {
            this.f18718a = view;
            this.b = imageView;
            this.c = textView;
            this.d = textView2;
        }
    }

    public void b(p pVar) {
        int i;
        if (pVar != null && pVar.f18773a != null && com.xunmeng.pinduoduo.aop_defensor.l.u(pVar.f18773a) != 0) {
            this.e = pVar;
            List<p.a> list = pVar.f18773a;
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list);
            if (!TextUtils.isEmpty(this.e.c)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.c, this.e.c);
            }
            ITracker.event().with(this.f).pageElSn(4678743).impr().track();
            if (u <= 3) {
                i = 1;
            } else {
                i = 2;
            }
            for (int i2 = 0; i2 < 6; i2++) {
                a aVar = (a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i2);
                if (i2 < u) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.f18718a, 0);
                    if (com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2) != null) {
                        if (!TextUtils.isEmpty(((p.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2)).b)) {
                            com.xunmeng.pinduoduo.aop_defensor.l.O(aVar.c, ((p.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2)).b);
                        }
                        String str = ((p.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i2)).c;
                        if (str != null && com.xunmeng.pinduoduo.aop_defensor.l.m(str) != 0) {
                            GlideUtils.with(this.f).load(str).into(aVar.b);
                            aVar.b.setColorFilter(new PorterDuffColorFilter(Color.argb(10, 0, 0, 0), PorterDuff.Mode.SRC_ATOP));
                        }
                    }
                    ITracker.event().with(this.f).pageElSn(4678744).impr().track();
                    ITracker.event().with(this.f).pageElSn(4806725).impr().track();
                } else if (i2 < i * 3) {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.f18718a, 4);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.T(aVar.f18718a, 8);
                }
            }
            ITracker.event().with(this.f).pageElSn(4678742).impr().track();
        }
    }

    public j(View view) {
        super(view);
        this.f = view.getContext();
        this.c = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0918e3);
        this.itemView.findViewById(R.id.pdd_res_0x7f091d99).setOnClickListener(this);
        ArrayList arrayList = new ArrayList(6);
        this.d = arrayList;
        arrayList.add(new a(this.itemView.findViewById(R.id.pdd_res_0x7f090846), (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ac0), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab8), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab2)));
        this.d.add(new a(this.itemView.findViewById(R.id.pdd_res_0x7f090847), (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ac1), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab9), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab3)));
        this.d.add(new a(this.itemView.findViewById(R.id.pdd_res_0x7f090848), (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ac2), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090aba), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab4)));
        this.d.add(new a(this.itemView.findViewById(R.id.pdd_res_0x7f090849), (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ac3), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090abb), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab5)));
        this.d.add(new a(this.itemView.findViewById(R.id.pdd_res_0x7f09084a), (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ac4), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090abc), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab6)));
        this.d.add(new a(this.itemView.findViewById(R.id.pdd_res_0x7f09084b), (ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f090ac5), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090abd), (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f090ab7)));
        for (int i = 0; i < 6; i++) {
            ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).d.setOnClickListener(this);
            ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).b.setOnClickListener(this);
            if (((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).c instanceof FlexibleTextView) {
                com.xunmeng.pinduoduo.amui.flexibleview.a.b render = ((FlexibleTextView) ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).c).getRender();
                render.ap(0);
                render.aq(GradientDrawable.Orientation.BOTTOM_TOP);
                render.U(new int[]{1895825408, 0});
            }
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (aa.a()) {
            return;
        }
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091d99) {
            p pVar = this.e;
            if (pVar != null && !TextUtils.isEmpty(pVar.b)) {
                RouterService.getInstance().go(this.f, this.e.b, null);
                ITracker.event().with(this.f).pageElSn(4678743).click().track();
                return;
            }
            return;
        }
        for (int i = 0; i < 6; i++) {
            if (id == ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).d.getId()) {
                p pVar2 = this.e;
                if (pVar2 != null && pVar2.f18773a != null && com.xunmeng.pinduoduo.aop_defensor.l.y(this.e.f18773a, i) != null && !TextUtils.isEmpty(((p.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e.f18773a, i)).d)) {
                    RouterService.getInstance().go(this.f, ((p.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e.f18773a, i)).d, null);
                    ITracker.event().with(this.f).pageElSn(4678744).click().track();
                    return;
                }
                return;
            } else if (id == ((a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.d, i)).b.getId()) {
                p pVar3 = this.e;
                if (pVar3 != null && pVar3.f18773a != null && com.xunmeng.pinduoduo.aop_defensor.l.y(this.e.f18773a, i) != null && !TextUtils.isEmpty(((p.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e.f18773a, i)).e)) {
                    RouterService.getInstance().go(this.f, ((p.a) com.xunmeng.pinduoduo.aop_defensor.l.y(this.e.f18773a, i)).e, null);
                    ITracker.event().with(this.f).pageElSn(4806725).click().track();
                    return;
                }
                return;
            }
        }
    }
}
