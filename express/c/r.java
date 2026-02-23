package com.xunmeng.pinduoduo.express.c;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.business_ui.components.btn.PddButtonDesign;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.express.entry.NewShipping;
import com.xunmeng.pinduoduo.permission.PermissionManager;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class r extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.express.a.b f14772a;
    private TextView e;
    private IconSVGView f;
    private TextView g;
    private PddButtonDesign h;
    private View.OnClickListener i;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a extends com.xunmeng.pinduoduo.express.view.d {
        private NewShipping.b b;
        private String d;

        public a(int i, int i2) {
            super(i, i2);
        }

        public a(NewShipping.b bVar, int i, int i2) {
            super(i, i2);
            this.b = bVar;
        }

        public a(NewShipping.b bVar, int i, int i2, String str) {
            super(i, i2);
            this.b = bVar;
            this.d = str;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View view) {
            if (com.xunmeng.pinduoduo.util.aa.a()) {
                return;
            }
            NewShipping.b bVar = this.b;
            if (bVar != null) {
                if (bVar.g == 1 && !TextUtils.isEmpty(this.b.f)) {
                    com.xunmeng.pinduoduo.express.util.f.e(r.this.itemView.getContext(), this.b.f);
                } else if (!TextUtils.isEmpty(this.b.h) && this.b.g == 0 && com.xunmeng.pinduoduo.express.util.a.m()) {
                    RouterService.getInstance().go(view.getContext(), this.b.h, null);
                } else if (this.b.g == 3) {
                    RouterService.getInstance().go(view.getContext(), this.b.j, null);
                } else if (this.b.g == 4 && this.d != null) {
                    RouterService.getInstance().go(view.getContext(), this.d, null);
                }
                if (this.b.b == 50) {
                    r.this.c(view.getContext(), this.b.c, true);
                    return;
                }
                return;
            }
            r.this.d(view.getContext(), 2090789);
            PermissionManager.requestNotificationPermission(view.getContext(), null);
            com.xunmeng.pinduoduo.express.util.f.b(r.this.itemView, false);
            r.this.f14772a.r = false;
            com.xunmeng.pinduoduo.express.util.f.h();
        }
    }

    public void b(com.xunmeng.pinduoduo.express.a.b bVar, boolean z, NewShipping newShipping) {
        CharSequence j;
        if (newShipping != null && com.xunmeng.pinduoduo.express.util.a.h()) {
            this.g.setVisibility(8);
            this.h.setVisibility(8);
            final NewShipping.b eventAboveTrace = newShipping.getEventAboveTrace();
            if (eventAboveTrace != null) {
                if (eventAboveTrace.b == 50) {
                    bVar.r = true;
                    com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
                    this.f14772a = bVar;
                    this.e.setVisibility(0);
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, j(eventAboveTrace));
                    this.e.setLinksClickable(true);
                    this.e.setHighlightColor(0);
                    this.e.setMovementMethod(com.xunmeng.pinduoduo.express.view.c.a());
                    this.f.setVisibility(8);
                    c(this.e.getContext(), eventAboveTrace.c, false);
                    return;
                } else if (com.xunmeng.pinduoduo.express.util.a.m()) {
                    if (TextUtils.isEmpty(eventAboveTrace.i)) {
                        this.e.setVisibility(8);
                        this.f.setVisibility(8);
                        bVar.r = true;
                        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
                        bVar.r = true;
                        this.g.setVisibility(0);
                        TextView textView = this.g;
                        if (eventAboveTrace.g == 4) {
                            j = k(eventAboveTrace);
                        } else {
                            j = j(eventAboveTrace);
                        }
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, j);
                        this.g.setLinksClickable(true);
                        this.g.setHighlightColor(0);
                        this.g.setMovementMethod(com.xunmeng.pinduoduo.express.view.c.a());
                        this.g.setPadding(com.xunmeng.pinduoduo.express.d.a.l, com.xunmeng.pinduoduo.express.d.a.h, com.xunmeng.pinduoduo.express.d.a.l, com.xunmeng.pinduoduo.express.d.a.h);
                        return;
                    } else if (!TextUtils.isEmpty(eventAboveTrace.i) && !TextUtils.isEmpty(eventAboveTrace.h)) {
                        this.g.setPadding(com.xunmeng.pinduoduo.express.d.a.l, com.xunmeng.pinduoduo.express.d.a.h, com.xunmeng.pinduoduo.express.d.a.I, com.xunmeng.pinduoduo.express.d.a.h);
                        this.e.setVisibility(8);
                        this.f.setVisibility(8);
                        bVar.r = true;
                        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
                        bVar.r = true;
                        this.g.setVisibility(0);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(this.g, j(eventAboveTrace));
                        this.g.setLinksClickable(true);
                        this.g.setHighlightColor(0);
                        this.g.setMovementMethod(com.xunmeng.pinduoduo.express.view.c.a());
                        this.h.setVisibility(0);
                        this.h.setText(eventAboveTrace.i);
                        this.h.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.r.1
                            @Override // android.view.View.OnClickListener
                            public void onClick(View view) {
                                RouterService.getInstance().go(r.this.itemView.getContext(), eventAboveTrace.h, null);
                            }
                        });
                        return;
                    }
                }
            }
        }
        if (com.xunmeng.pinduoduo.express.util.c.f(this.itemView.getContext()) && !z && !com.xunmeng.pinduoduo.express.util.c.l(newShipping)) {
            bVar.r = true;
            com.xunmeng.pinduoduo.express.util.f.b(this.itemView, true);
            this.f14772a = bVar;
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.e, l());
            this.e.setLinksClickable(true);
            this.e.setHighlightColor(0);
            this.e.setMovementMethod(com.xunmeng.pinduoduo.express.view.c.a());
            this.f.setVisibility(0);
            this.f.setOnClickListener(this.i);
            return;
        }
        bVar.r = false;
        com.xunmeng.pinduoduo.express.util.f.b(this.itemView, false);
    }

    private SpannableString j(NewShipping.b bVar) {
        SpannableString spannableString = new SpannableString(bVar.l() + bVar.m());
        spannableString.setSpan(new a(bVar, this.itemView.getResources().getColor(R.color.pdd_res_0x7f060105), this.itemView.getResources().getColor(R.color.pdd_res_0x7f060104)), com.xunmeng.pinduoduo.aop_defensor.l.m(bVar.l()), spannableString.length(), 33);
        return spannableString;
    }

    private SpannableStringBuilder k(NewShipping.b bVar) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<NewShipping.e> k = bVar.k();
        if (k != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(k);
            int i = 0;
            int i2 = 0;
            while (V.hasNext()) {
                NewShipping.e eVar = (NewShipping.e) V.next();
                if (eVar.f14798a != null) {
                    spannableStringBuilder.append((CharSequence) eVar.f14798a);
                    i += com.xunmeng.pinduoduo.aop_defensor.l.m(eVar.f14798a);
                    if (eVar.b != null) {
                        spannableStringBuilder.setSpan(new a(bVar, this.itemView.getResources().getColor(R.color.pdd_res_0x7f060105), this.itemView.getResources().getColor(R.color.pdd_res_0x7f060104), eVar.b), i2, i, 33);
                    }
                    i2 += com.xunmeng.pinduoduo.aop_defensor.l.m(eVar.f14798a);
                }
            }
        }
        return spannableStringBuilder;
    }

    private SpannableString l() {
        SpannableString spannableString = new SpannableString(ImString.get(R.string.app_express_open_notify_text));
        spannableString.setSpan(new a(this.itemView.getResources().getColor(R.color.pdd_res_0x7f060105), this.itemView.getResources().getColor(R.color.pdd_res_0x7f060104)), spannableString.length() - 4, spannableString.length(), 33);
        return spannableString;
    }

    public r(View view) {
        super(view);
        this.i = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.express.c.r.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                r.this.d(view2.getContext(), 2095563);
                com.xunmeng.pinduoduo.express.util.f.b(r.this.itemView, false);
                r.this.f14772a.r = false;
                com.xunmeng.pinduoduo.express.util.f.h();
            }
        };
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f091a08);
        this.f = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090b6c);
        this.h = (PddButtonDesign) view.findViewById(R.id.pdd_res_0x7f090b6d);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091a06);
    }

    public void c(Context context, int i, boolean z) {
        EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(context).appendSafely("goods_id", this.f14772a.i).appendSafely("order_sn", this.f14772a.k).appendSafely("msg_type", (Object) 50).appendSafely("sub_type", (Object) Integer.valueOf(i)).pageElSn(6687035);
        if (z) {
            pageElSn.click().track();
        } else {
            pageElSn.impr().track();
        }
    }

    public void d(Context context, int i) {
        NewEventTrackerUtils.with(context).appendSafely("goods_id", this.f14772a.i).appendSafely("order_sn", this.f14772a.k).pageElSn(i).click().track();
    }
}
