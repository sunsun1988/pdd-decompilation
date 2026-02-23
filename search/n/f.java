package com.xunmeng.pinduoduo.search.n;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.UnderlineSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.entity.g;
import com.xunmeng.pinduoduo.search.k.l;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.r;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends SimpleHolder<com.xunmeng.pinduoduo.search.viewmodel.a> implements TagCloudLayout.TagItemClickListener {

    /* renamed from: a  reason: collision with root package name */
    protected b f20357a;
    protected Context b;
    protected LayoutInflater c;
    public com.xunmeng.pinduoduo.search.b.b d;
    private TagCloudLayout h;
    private TextView i;
    private ViewGroup j;
    private l k;

    private void l(g.b bVar) {
        if (bVar == null) {
            return;
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap("main", "corrected_query");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_el_sn", "99877");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "q_opt", String.valueOf(bVar.a()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "qc_level", String.valueOf(bVar.b()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "qc_query", String.valueOf(bVar.c()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "qc_type", String.valueOf(bVar.d()));
        EventTrackSafetyUtils.trackEvent(this.itemView.getContext(), EventStat.Event.SEARCH_CORRECTED_QUERY_IMPR, pageMap);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.tags.TagCloudLayout.TagItemClickListener
    public void onItemClick(int i) {
        String item = this.f20357a.getItem(i);
        if (!TextUtils.isEmpty(item)) {
            EventTrackSafetyUtils.with(this.b).pageElSn(637970).idx(i).append("target_query", item).click().track();
            l lVar = this.k;
            if (lVar != null) {
                lVar.c(i - 1, this.f20357a.getItem(i));
            }
        }
    }

    private f(LayoutInflater layoutInflater, View view, com.xunmeng.pinduoduo.search.b.b bVar) {
        super(view);
        this.c = layoutInflater;
        this.b = view.getContext();
        this.f20357a = new b(this.c, true);
        this.d = bVar;
        this.h = (TagCloudLayout) findById(R.id.pdd_res_0x7f09161b);
        this.i = (TextView) findById(R.id.pdd_res_0x7f0912d1);
        this.j = (ViewGroup) findById(R.id.pdd_res_0x7f090d08);
        this.h.setAdapter(this.f20357a);
        this.h.setItemClickListener(this);
    }

    public static f e(LayoutInflater layoutInflater, ViewGroup viewGroup, com.xunmeng.pinduoduo.search.b.b bVar) {
        return new f(layoutInflater, layoutInflater.inflate(R.layout.pdd_res_0x7f0c04cd, viewGroup, false), bVar);
    }

    @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: g */
    public void bindData(com.xunmeng.pinduoduo.search.viewmodel.a aVar) {
        super.bindData(aVar);
        com.xunmeng.pinduoduo.search.entity.g an = aVar.an();
        if (an != null) {
            List<g.a> a2 = an.a();
            if (a2.isEmpty()) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
                return;
            }
            this.itemView.setBackgroundColor(r.b(an.c(), -1));
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(a2);
            while (V.hasNext()) {
                final g.a aVar2 = (g.a) V.next();
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(aVar2.d());
                int a3 = aVar2.a();
                if (a3 != 0) {
                    if (a3 != 1) {
                        if (a3 == 2) {
                            spannableStringBuilder2.setSpan(new ClickableSpan() { // from class: com.xunmeng.pinduoduo.search.n.f.1
                                @Override // android.text.style.ClickableSpan
                                public void onClick(View view) {
                                    if (f.this.d != null) {
                                        f.this.d.a(aVar2.d(), aVar2.d(), 0, null);
                                    }
                                }
                            }, 0, com.xunmeng.pinduoduo.aop_defensor.l.m(aVar2.d()), 33);
                            spannableStringBuilder2.setSpan(new ForegroundColorSpan(r.b(aVar2.b(), -16777216)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(aVar2.d()), 33);
                            spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(aVar2.c())), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(aVar2.d()), 33);
                            spannableStringBuilder2.setSpan(new UnderlineSpan(), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(aVar2.d()), 33);
                            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                            this.i.setMovementMethod(LinkMovementMethod.getInstance());
                        }
                    } else {
                        IconSVGView iconSVGView = new IconSVGView(this.b);
                        iconSVGView.setSVG(aVar2.d(), ScreenUtil.dip2px(aVar2.c()), aVar2.b());
                        Drawable drawable = iconSVGView.getDrawable();
                        if (drawable != null) {
                            spannableStringBuilder2.setSpan(new a(drawable), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(aVar2.d()), 33);
                            spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                            spannableStringBuilder.append((CharSequence) " ");
                        }
                    }
                } else {
                    spannableStringBuilder2.setSpan(new ForegroundColorSpan(r.b(aVar2.b(), -16777216)), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(aVar2.d()), 33);
                    spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(ScreenUtil.dip2px(aVar2.c())), 0, com.xunmeng.pinduoduo.aop_defensor.l.m(aVar2.d()), 33);
                    spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                }
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, spannableStringBuilder);
            List<com.xunmeng.pinduoduo.search.entity.l> d = an.d();
            if (d.isEmpty()) {
                this.j.setVisibility(8);
            } else {
                this.j.setVisibility(0);
                this.f20357a.a(d);
            }
            if (an.b() == 0) {
                this.itemView.setPadding(ScreenUtil.dip2px(14.0f), ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(10.0f), ScreenUtil.dip2px(10.0f));
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.i.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.i.setLayoutParams(marginLayoutParams);
                this.i.setLineSpacing(0.0f, 1.3f);
            }
            l(an.e());
            return;
        }
        String aa = aVar.aa();
        List<com.xunmeng.pinduoduo.search.entity.l> ab = aVar.ab();
        if (aa != null && com.xunmeng.pinduoduo.aop_defensor.l.m(aa) != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
            StringBuilder sb = new StringBuilder(ImString.getString((int) R.string.app_search_empty_result_rec_query_tip_prefix));
            int length = sb.length();
            sb.append(aa);
            sb.append(ImString.getString((int) R.string.app_search_empty_result_rec_query_tip_suffix));
            SpannableString spannableString = new SpannableString(sb);
            spannableString.setSpan(new ForegroundColorSpan(-15395562), length, com.xunmeng.pinduoduo.aop_defensor.l.m(aa) + length, 33);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.i, spannableString);
            if (ab != null && !ab.isEmpty()) {
                this.j.setVisibility(0);
                this.f20357a.a(ab);
                return;
            }
            this.j.setVisibility(8);
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
    }

    public void f(l lVar) {
        this.k = lVar;
    }
}
