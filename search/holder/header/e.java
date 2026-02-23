package com.xunmeng.pinduoduo.search.holder.header;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.google.gson.JsonElement;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.common_mall.ui_tag.MallHeaderTagManager;
import com.xunmeng.pinduoduo.search.entity.header.c;
import com.xunmeng.pinduoduo.search.widgets.SearchActivityEntryLayout;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class e extends SimpleHolder<com.xunmeng.pinduoduo.search.entity.header.c> {
    private static int j;

    /* renamed from: a  reason: collision with root package name */
    public Context f20300a;
    public String b;
    private final int e;
    private final int f;
    private LayoutInflater g;
    private com.xunmeng.pinduoduo.search.entity.header.c h;
    private SearchActivityEntryLayout i;
    private View.OnClickListener k;

    private void m(MallHeaderTagManager mallHeaderTagManager, int i, LinearLayout linearLayout, c.a aVar, int i2) {
        View inflate;
        IconSVGView iconSVGView;
        if (i2 == 2) {
            inflate = this.g.inflate(R.layout.pdd_res_0x7f0c049a, (ViewGroup) linearLayout, false);
        } else {
            inflate = this.g.inflate(R.layout.pdd_res_0x7f0c0495, (ViewGroup) linearLayout, false);
        }
        inflate.setTag(R.id.pdd_res_0x7f090281, aVar.a());
        inflate.setTag(R.id.pdd_res_0x7f090283, aVar.e());
        inflate.setTag(R.id.pdd_res_0x7f090284, aVar.f());
        inflate.setTag(R.id.pdd_res_0x7f090285, Integer.valueOf(aVar.h()));
        inflate.setTag(R.id.pdd_res_0x7f090282, aVar.g());
        linearLayout.addView(inflate, 0);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f0909dd);
        String d = aVar.d();
        if (d != null && !TextUtils.isEmpty(d)) {
            if (imageView != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
                GlideUtils.with(this.f20300a).load(d).isWebp(true).quality(GlideUtils.ImageQuality.GOODS_DETAIL).build().into(imageView);
            }
        } else if (imageView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 8);
        }
        ImageView imageView2 = (ImageView) inflate.findViewById(R.id.pdd_res_0x7f090990);
        String i3 = aVar.i();
        if (i3 != null) {
            GlideUtils.with(this.f20300a).load(i3).isWebp(true).build().into(imageView2);
        }
        if (r.d(aVar.k()) && (iconSVGView = (IconSVGView) inflate.findViewById(R.id.ic_arrow)) != null) {
            iconSVGView.setTextColor(aVar.k());
        }
        TextView textView = (TextView) inflate.findViewById(R.id.pdd_res_0x7f091af8);
        if (textView != null) {
            if (!TextUtils.isEmpty(aVar.j())) {
                textView.setVisibility(0);
                textView.setTextColor(r.b(aVar.l(), 13421772));
                textView.setTextSize(1, aVar.m());
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, aVar.j());
            } else {
                textView.setVisibility(8);
            }
        }
        mallHeaderTagManager.d((LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090f45), j, aVar.n(), com.xunmeng.pinduoduo.app_search_common.b.a.g);
        mallHeaderTagManager.d((LinearLayout) inflate.findViewById(R.id.pdd_res_0x7f090f46), j, aVar.o(), com.xunmeng.pinduoduo.app_search_common.b.a.l);
        if (i != 0) {
            ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.xunmeng.pinduoduo.app_search_common.b.a.f7774a);
            SearchActivityEntryLayout searchActivityEntryLayout = new SearchActivityEntryLayout(this.f20300a);
            searchActivityEntryLayout.setEnableShowTopLine(true);
            linearLayout.addView(searchActivityEntryLayout, 0, layoutParams);
        }
        inflate.setOnClickListener(this.k);
    }

    public void c(String str, MallHeaderTagManager mallHeaderTagManager, com.xunmeng.pinduoduo.search.entity.header.c cVar, boolean z) {
        this.b = str;
        this.i.setEnableShowTopLine(z);
        if (cVar != null && !cVar.a().isEmpty()) {
            if (cVar.equals(this.h)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                return;
            }
            if (this.i.getChildCount() > 0) {
                this.i.removeAllViews();
            }
            n(mallHeaderTagManager, this.i, cVar.a());
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            this.h = cVar;
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    private e(View view, Context context, LayoutInflater layoutInflater) {
        super(view);
        this.k = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.holder.header.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                String str;
                String str2;
                Map<String, String> track;
                Object tag = view2.getTag(R.id.pdd_res_0x7f090283);
                String str3 = null;
                if (tag instanceof String) {
                    str = (String) tag;
                } else {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                Object tag2 = view2.getTag(R.id.pdd_res_0x7f090284);
                if (tag2 instanceof String) {
                    str2 = (String) tag2;
                } else {
                    str2 = null;
                }
                Object tag3 = view2.getTag(R.id.pdd_res_0x7f090285);
                JsonElement jsonElement = (JsonElement) view2.getTag(R.id.pdd_res_0x7f090281);
                int i = 1;
                if (tag3 instanceof Integer) {
                    i = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag3);
                }
                String d = com.xunmeng.pinduoduo.web_url_handler.b.a.d(str, "_x_query", e.this.b);
                if (i == 2) {
                    Object tag4 = view2.getTag(R.id.pdd_res_0x7f090282);
                    if (tag4 instanceof String) {
                        str3 = (String) tag4;
                    }
                    track = NewEventTrackerUtils.with(e.this.f20300a).click().pageElSn(1932388).appendSafely("billboard_id", str3).track();
                } else {
                    track = NewEventTrackerUtils.with(e.this.f20300a).click().pageElSn(92315).appendSafely("ad", (Object) jsonElement).appendSafely("scene_name", str2).track();
                }
                RouterService.getInstance().go(view2.getContext(), d, com.xunmeng.pinduoduo.search.s.j.i(view2.getContext(), track));
            }
        };
        this.f20300a = context;
        this.g = layoutInflater;
        int displayWidth = ScreenUtil.getDisplayWidth(context);
        this.e = displayWidth;
        this.f = (displayWidth * 70) / 375;
        this.i = (SearchActivityEntryLayout) view.findViewById(R.id.pdd_res_0x7f0914c1);
        if (j == 0) {
            j = ScreenUtil.getDisplayWidth(context) - (((com.xunmeng.pinduoduo.app_search_common.b.a.p + com.xunmeng.pinduoduo.app_search_common.b.a.L) + com.xunmeng.pinduoduo.app_search_common.b.a.o) + com.xunmeng.pinduoduo.app_search_common.b.a.z);
        }
    }

    public static e d(LayoutInflater layoutInflater, ViewGroup viewGroup, Context context) {
        return new e(layoutInflater.inflate(R.layout.pdd_res_0x7f0c048b, viewGroup, false), context, layoutInflater);
    }

    private void l(int i, LinearLayout linearLayout, c.a aVar) {
        int i2;
        int c = aVar.c();
        int b = aVar.b();
        String e = aVar.e();
        String d = aVar.d();
        String f = aVar.f();
        if (c != 0 && b != 0) {
            i2 = (int) (b * (this.e / c));
        } else {
            i2 = this.f;
        }
        int i3 = this.e;
        ImageView imageView = new ImageView(this.f20300a);
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setTag(R.id.pdd_res_0x7f090281, aVar.a());
        imageView.setTag(R.id.pdd_res_0x7f090283, e);
        imageView.setTag(R.id.pdd_res_0x7f090284, f);
        linearLayout.addView(imageView, 0, new LinearLayout.LayoutParams(i3, i2));
        if (i != 0) {
            ViewGroup.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, com.xunmeng.pinduoduo.app_search_common.b.a.f7774a);
            SearchActivityEntryLayout searchActivityEntryLayout = new SearchActivityEntryLayout(this.f20300a);
            searchActivityEntryLayout.setEnableShowTopLine(true);
            linearLayout.addView(searchActivityEntryLayout, 0, layoutParams);
        }
        if (d != null) {
            GlideUtils.with(this.f20300a).load(d).isWebp(true).quality(GlideUtils.ImageQuality.GOODS_DETAIL).build().into(imageView);
        }
        imageView.setOnClickListener(this.k);
    }

    private void n(MallHeaderTagManager mallHeaderTagManager, LinearLayout linearLayout, List<c.a> list) {
        for (int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list) - 1; u >= 0; u--) {
            c.a aVar = (c.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, u);
            if (aVar == null) {
                return;
            }
            int h = aVar.h();
            if (h != 0) {
                if (h == 1 || h == 2) {
                    m(mallHeaderTagManager, u, linearLayout, aVar, aVar.h());
                }
            } else {
                l(u, linearLayout, aVar);
            }
        }
    }
}
