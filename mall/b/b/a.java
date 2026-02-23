package com.xunmeng.pinduoduo.mall.b.b;

import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.mall.entity.aw;
import com.xunmeng.pinduoduo.mall.holder.dh;
import com.xunmeng.pinduoduo.mall.widget.MallAvatarsMarquee;
import com.xunmeng.pinduoduo.popup.j;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.x;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends dh {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f17389a;
    private final MallAvatarsMarquee f;
    private final TextView g;
    private final TextView h;
    private final View i;
    private final TextView j;
    private final Context k;
    private boolean l;

    public static a b(ViewGroup viewGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{viewGroup}, null, f17389a, true, 9008);
        if (c.f1422a) {
            return (a) c.b;
        }
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c02f9, viewGroup, false));
    }

    public void c(final aw.b bVar, boolean z) {
        Context context;
        MallAvatarsMarquee mallAvatarsMarquee;
        if (com.android.efix.d.c(new Object[]{bVar, new Byte(z ? (byte) 1 : (byte) 0)}, this, f17389a, false, 9009).f1422a || bVar == null) {
            return;
        }
        if (bVar.f17578a != null && (mallAvatarsMarquee = this.f) != null) {
            mallAvatarsMarquee.setData(bVar.f17578a);
            this.f.i();
        }
        if (this.g != null) {
            if (!TextUtils.isEmpty(bVar.b)) {
                if (l.m(bVar.b) > 5) {
                    l.O(this.g, i.b(bVar.b, 0, 5) + "...");
                } else {
                    l.O(this.g, bVar.b);
                }
            }
            if (!this.l && (context = this.k) != null) {
                this.l = true;
                NewEventTrackerUtils.with(context).pageElSn(8763455).impr().track();
            }
        }
        if (this.h != null && !TextUtils.isEmpty(bVar.c)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(bVar.c + "\ue617");
            spannableStringBuilder.setSpan(new com.xunmeng.pinduoduo.mall.n.b(this.h.getContext(), ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(13.0f), ScreenUtil.dip2px(13.0f)), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            l.O(this.h, spannableStringBuilder);
        }
        if (z) {
            d(true);
        }
        this.itemView.setOnClickListener(new View.OnClickListener(bVar) { // from class: com.xunmeng.pinduoduo.mall.b.b.b

            /* renamed from: a  reason: collision with root package name */
            private final aw.b f17390a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                a.e(this.f17390a, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17390a = bVar;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.mall.holder.bb
    public void d(boolean z) {
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f17389a, false, 9011).f1422a) {
            return;
        }
        if (z) {
            TextView textView = this.g;
            if (textView != null) {
                textView.setTextColor(-3355444);
            }
            TextView textView2 = this.h;
            if (textView2 != null) {
                textView2.setTextColor(-3355444);
                return;
            }
            return;
        }
        TextView textView3 = this.g;
        if (textView3 != null) {
            textView3.setTextColor(-10987173);
        }
        TextView textView4 = this.h;
        if (textView4 != null) {
            textView4.setTextColor(-10987173);
        }
    }

    public a(View view) {
        super(view);
        this.l = false;
        this.k = view.getContext();
        this.f = (MallAvatarsMarquee) view.findViewById(R.id.pdd_res_0x7f091012);
        this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f091015);
        this.h = (TextView) view.findViewById(R.id.pdd_res_0x7f091014);
        this.i = view.findViewById(R.id.pdd_res_0x7f091016);
        this.j = (TextView) view.findViewById(R.id.pdd_res_0x7f091013);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void e(aw.b bVar, View view) {
        if (!aa.a() && view != null && view.getContext() != null) {
            Context context = view.getContext();
            String str = bVar.d;
            aw.c cVar = bVar.e;
            if (str != null && cVar != null) {
                if (context != null) {
                    NewEventTrackerUtils.with(context).pageElSn(8763455).click().track();
                }
                char c = 65535;
                int i = l.i(str);
                if (i != -1263203643) {
                    if (i == -710984497 && l.R(str, "highLayer")) {
                        c = 1;
                    }
                } else if (l.R(str, "openUrl")) {
                    c = 0;
                }
                if (c != 0) {
                    if (c == 1) {
                        Activity d = x.d(context);
                        if (d != null && !TextUtils.isEmpty(cVar.f17579a)) {
                            j.w().b(cVar.f17579a).c("click").i().l().o(500).A(d);
                            return;
                        }
                        Logger.logE("MallFavAvatarsHolder", "highLayer,activity or url is null, actionData = " + cVar, "0");
                        return;
                    }
                    return;
                } else if (!TextUtils.isEmpty(cVar.f17579a)) {
                    RouterService.getInstance().go(context, cVar.f17579a, null);
                    return;
                } else {
                    Logger.logE("MallFavAvatarsHolder", "openUrl, url is null, actionData = " + cVar, "0");
                    return;
                }
            }
            Logger.logE("MallFavAvatarsHolder", "action or actionData is null, actionData = " + cVar + " , action = " + str, "0");
        }
    }
}
