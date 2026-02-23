package com.xunmeng.pinduoduo.search.holder;

import android.arch.lifecycle.ViewModelProviders;
import android.content.Context;
import android.support.v4.app.FragmentActivity;
import android.support.v7.widget.AppCompatTextView;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.xunmeng.android_ui.SimpleNearbyViewNew;
import com.xunmeng.pinduoduo.app_search_common.widgets.NewSearchTagCouponView;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.search.apm.SearchResultApmViewModel;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.search.widgets.SearchTagCoupon;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class f extends com.xunmeng.android_ui.o implements c {
    public static com.android.efix.a J;
    private static final int[] X = {com.xunmeng.pinduoduo.search.d.b.j, com.xunmeng.pinduoduo.search.d.b.ag, com.xunmeng.pinduoduo.search.d.b.ag};
    private static final int[] Y = {com.xunmeng.pinduoduo.search.d.b.i, com.xunmeng.pinduoduo.search.d.b.j, com.xunmeng.pinduoduo.search.d.b.j};
    private static final int[] Z = {com.xunmeng.pinduoduo.search.d.b.i, com.xunmeng.pinduoduo.search.d.b.m, com.xunmeng.pinduoduo.search.d.b.m};
    private static final int[] aa = {com.xunmeng.pinduoduo.search.d.b.i, com.xunmeng.pinduoduo.search.d.b.g, com.xunmeng.pinduoduo.search.d.b.g};
    public TextView K;
    private final TextView ab;
    private final View ac;
    private Context ad;
    private final TextView ae;
    private final ImageView af;
    private final LinearLayout ag;
    private final View ah;
    private final ViewStub ai;
    private ViewStub aj;
    private SearchTagCoupon ak;
    private NewSearchTagCouponView al;
    private LinearLayout am;
    private TextView an;
    private com.xunmeng.pinduoduo.search.holder.a.a ao;
    private f.a ap;
    private final AppCompatTextView aq;
    private final View ar;

    public static f M(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{layoutInflater, viewGroup, new Integer(i)}, null, J, true, 11528);
        if (c.f1422a) {
            return (f) c.b;
        }
        return new f(layoutInflater.inflate(R.layout.pdd_res_0x7f0c04b1, viewGroup, false), i);
    }

    private void aA(List<SearchResultEntity.c> list) {
        int i;
        if (com.android.efix.d.c(new Object[]{list}, this, J, false, 11542).f1422a || this.f == null) {
            return;
        }
        this.f.setVisibility(8);
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                SearchResultEntity.c cVar = (SearchResultEntity.c) V.next();
                if (cVar != null && !TextUtils.isEmpty(cVar.a())) {
                    arrayList.add(cVar);
                }
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f.setVisibility(0);
            int childCount = this.f.getChildCount();
            float f = 0.0f;
            int i2 = (com.xunmeng.pinduoduo.search.d.b.j * 2) + com.xunmeng.pinduoduo.search.d.b.b;
            int i3 = 0;
            for (int i4 = 0; i4 < childCount; i4++) {
                View childAt = this.f.getChildAt(i4);
                com.xunmeng.pinduoduo.aop_defensor.l.T(childAt, 8);
                int i5 = i3;
                while (i3 < com.xunmeng.pinduoduo.aop_defensor.l.u(arrayList)) {
                    i5 = i3 + 1;
                    SearchResultEntity.c cVar2 = (SearchResultEntity.c) com.xunmeng.pinduoduo.aop_defensor.l.y(arrayList, i3);
                    if (cVar2 != null && !TextUtils.isEmpty(cVar2.a())) {
                        TextView textView = (TextView) childAt;
                        az(textView, cVar2);
                        if (i4 > 0) {
                            i = i2;
                        } else {
                            i = 0;
                        }
                        float measureText = textView.getPaint().measureText(cVar2.a());
                        childAt.getLayoutParams().width = (int) measureText;
                        float f2 = measureText + i;
                        f += f2;
                        if (f > this.l) {
                            f -= f2;
                            com.xunmeng.pinduoduo.aop_defensor.l.T(childAt, 8);
                        }
                    }
                    i3 = i5;
                }
                i3 = i5;
            }
        }
    }

    private void aB(SearchResultEntity searchResultEntity, SearchResultEntity.b bVar) {
        if (com.android.efix.d.c(new Object[]{searchResultEntity, bVar}, this, J, false, 11544).f1422a) {
            return;
        }
        if (bVar == null) {
            this.ag.setVisibility(8);
        } else {
            aC(bVar.c(), bVar.b(), EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(5508424).appendSafely("idx", (Object) Integer.valueOf(getAdapterPosition())).appendSafely("brand_id", bVar.d()).appendSafely("goods_id", searchResultEntity.getGoods_id()).appendSafely("btn_idx", (Object) Integer.valueOf(getAdapterPosition())).click().track());
        }
    }

    private void aC(String str, final String str2, final Map<String, String> map) {
        if (com.android.efix.d.c(new Object[]{str, str2, map}, this, J, false, 11546).f1422a) {
            return;
        }
        if (!TextUtils.isEmpty(str2)) {
            this.ag.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.holder.f.2

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20280a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (com.android.efix.d.c(new Object[]{view}, this, f20280a, false, 11515).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.search.s.j.g(f.this.itemView.getContext(), str2, map);
                }
            });
        }
        this.ag.setVisibility(0);
        if (!TextUtils.isEmpty(str)) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, str);
        }
    }

    private void aD() {
        if (com.android.efix.d.c(new Object[0], this, J, false, 11549).f1422a || this.K != null) {
            return;
        }
        this.K = new TextView(this.ad);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, com.xunmeng.pinduoduo.search.d.b.s);
        layoutParams.addRule(5, R.id.pdd_res_0x7f090780);
        layoutParams.rightMargin = com.xunmeng.pinduoduo.search.d.b.m;
        this.K.setLayoutParams(layoutParams);
        this.K.setIncludeFontPadding(false);
        this.K.setGravity(16);
        this.K.setPadding(com.xunmeng.pinduoduo.search.d.b.e, 0, com.xunmeng.pinduoduo.search.d.b.e, 0);
        this.K.setEllipsize(TextUtils.TruncateAt.END);
        this.K.setMaxLines(1);
        this.K.setBackgroundResource(R.drawable.pdd_res_0x7f0703ae);
        this.K.setTextSize(1, 12.0f);
        ((ViewGroup) this.itemView).addView(this.K);
    }

    private void as() {
        int b;
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        if (com.android.efix.d.c(new Object[0], this, J, false, 11526).f1422a || (b = com.xunmeng.pinduoduo.aop_defensor.p.b(com.xunmeng.pinduoduo.search.s.u.S())) == 0) {
            return;
        }
        if (this.i != null) {
            AppCompatTextView appCompatTextView = this.i;
            if (b == 1) {
                i7 = -857723356;
            } else {
                i7 = -6513508;
            }
            appCompatTextView.setTextColor(i7);
        }
        AppCompatTextView appCompatTextView2 = this.i;
        if (b == 1) {
            i = com.xunmeng.pinduoduo.search.d.b.r;
        } else {
            i = com.xunmeng.pinduoduo.search.d.b.q;
        }
        com.xunmeng.pinduoduo.search.g.e.d(appCompatTextView2, i);
        ImageView imageView = this.af;
        if (b == 1) {
            i2 = com.xunmeng.pinduoduo.search.d.b.u;
        } else {
            i2 = com.xunmeng.pinduoduo.search.d.b.s;
        }
        com.xunmeng.pinduoduo.search.g.e.d(imageView, i2);
        TextView textView = this.ae;
        if (b == 1) {
            i3 = com.xunmeng.pinduoduo.search.d.b.r;
        } else {
            i3 = com.xunmeng.pinduoduo.search.d.b.q;
        }
        com.xunmeng.pinduoduo.search.g.e.d(textView, i3);
        AppCompatTextView appCompatTextView3 = this.g;
        if (b == 1) {
            i4 = com.xunmeng.pinduoduo.search.d.b.ai;
        } else {
            i4 = com.xunmeng.pinduoduo.search.d.b.p;
        }
        com.xunmeng.pinduoduo.search.g.e.d(appCompatTextView3, i4);
        AppCompatTextView appCompatTextView4 = this.h;
        if (b == 1) {
            i5 = com.xunmeng.pinduoduo.search.d.b.q;
        } else {
            i5 = com.xunmeng.pinduoduo.search.d.b.ai;
        }
        com.xunmeng.pinduoduo.search.g.e.d(appCompatTextView4, i5);
        AppCompatTextView appCompatTextView5 = this.aq;
        if (b == 1) {
            i6 = com.xunmeng.pinduoduo.search.d.b.m;
        } else {
            i6 = com.xunmeng.pinduoduo.search.d.b.k;
        }
        com.xunmeng.pinduoduo.search.g.e.d(appCompatTextView5, i6);
    }

    private void at(ViewGroup.LayoutParams layoutParams, int i, int i2, int i3, int i4) {
        if (!com.android.efix.d.c(new Object[]{layoutParams, new Integer(i), new Integer(i2), new Integer(i3), new Integer(i4)}, this, J, false, 11531).f1422a && (layoutParams instanceof RelativeLayout.LayoutParams)) {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = i;
            layoutParams2.bottomMargin = i2;
            layoutParams2.addRule(2, i3);
            layoutParams2.addRule(3, i4);
        }
    }

    private ViewGroup.LayoutParams au() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, J, false, 11532);
        if (c.f1422a) {
            return (ViewGroup.LayoutParams) c.b;
        }
        SearchTagCoupon searchTagCoupon = this.ak;
        if (searchTagCoupon != null && searchTagCoupon.getVisibility() == 0) {
            return this.ak.getLayoutParams();
        }
        NewSearchTagCouponView newSearchTagCouponView = this.al;
        if (newSearchTagCouponView == null || newSearchTagCouponView.getVisibility() != 0) {
            return null;
        }
        return this.al.getLayoutParams();
    }

    private int av(boolean z, SearchResultEntity searchResultEntity, boolean z2) {
        int i = 0;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), searchResultEntity, new Byte(z2 ? (byte) 1 : (byte) 0)}, this, J, false, 11534);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!z) {
            return 0;
        }
        if (!searchResultEntity.hasValidTagList() ? au() != null : this.ah != null) {
            i = 1;
        }
        if (!z2 && searchResultEntity.hasValidPropTags() && this.f != null) {
            i++;
        }
        if (searchResultEntity.hasValidPhonePropInfo()) {
            i++;
        }
        if (searchResultEntity.hasValidPhoneRankInfo()) {
            i++;
        }
        if (z2 && searchResultEntity.hasValidPropTags() && this.f != null) {
            i++;
        }
        if (searchResultEntity.hasValidSkuFilterInfo()) {
            return i + 1;
        }
        return i;
    }

    private void aw(boolean z, List<String> list, List<String> list2) {
        ViewStub viewStub;
        if (com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0), list, list2}, this, J, false, 11535).f1422a) {
            return;
        }
        if (!z) {
            LinearLayout linearLayout = this.am;
            if (linearLayout != null) {
                linearLayout.setVisibility(8);
                return;
            }
            return;
        }
        if (this.am == null && (viewStub = this.ai) != null) {
            View inflate = viewStub.inflate();
            if (inflate instanceof LinearLayout) {
                this.am = (LinearLayout) inflate;
            }
        }
        LinearLayout linearLayout2 = this.am;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
            TextView textView = (TextView) this.am.findViewById(R.id.pdd_res_0x7f091202);
            if (textView != null) {
                ax(textView, list2);
            }
            RecyclerView recyclerView = (RecyclerView) this.am.findViewById(R.id.pdd_res_0x7f0908cb);
            if (recyclerView != null) {
                ay(recyclerView, list);
            }
        }
    }

    private void ax(TextView textView, List<String> list) {
        if (com.android.efix.d.c(new Object[]{textView, list}, this, J, false, 11536).f1422a) {
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        if (list != null && !list.isEmpty()) {
            int min = Math.min(com.xunmeng.pinduoduo.aop_defensor.l.u(list), 4);
            for (int i = 0; i < min; i++) {
                stringBuffer.append((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
                if (i != min - 1) {
                    stringBuffer.append(" | ");
                }
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, stringBuffer);
    }

    private void ay(RecyclerView recyclerView, List<String> list) {
        if (com.android.efix.d.c(new Object[]{recyclerView, list}, this, J, false, 11537).f1422a) {
            return;
        }
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            recyclerView.setVisibility(0);
            if (this.ao == null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(this.ad, 0, false));
                com.xunmeng.pinduoduo.search.holder.a.a aVar = new com.xunmeng.pinduoduo.search.holder.a.a();
                this.ao = aVar;
                recyclerView.setAdapter(aVar);
            }
            if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 6) {
                ArrayList arrayList = new ArrayList(6);
                for (int i = 0; i < 6; i++) {
                    arrayList.add((String) com.xunmeng.pinduoduo.aop_defensor.l.y(list, i));
                }
                this.ao.a(arrayList);
                return;
            }
            this.ao.a(list);
            return;
        }
        recyclerView.setVisibility(8);
    }

    private void az(TextView textView, SearchResultEntity.c cVar) {
        if (com.android.efix.d.c(new Object[]{textView, cVar}, this, J, false, 11541).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.search.s.z.e(textView, cVar.c());
        textView.setVisibility(0);
        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, cVar.a());
        textView.setTextColor(com.xunmeng.pinduoduo.util.r.b(cVar.b(), -6513508));
        textView.setGravity(19);
        textView.setEllipsize(null);
    }

    public void L() {
        if (com.android.efix.d.c(new Object[0], this, J, false, 11527).f1422a) {
            return;
        }
        Context context = this.ad;
        if (context instanceof FragmentActivity) {
            final SearchResultApmViewModel searchResultApmViewModel = (SearchResultApmViewModel) ViewModelProviders.of((FragmentActivity) context).get(SearchResultApmViewModel.class);
            if (searchResultApmViewModel.u()) {
                if (this.ap == null) {
                    this.ap = new f.a() { // from class: com.xunmeng.pinduoduo.search.holder.f.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f20279a;

                        @Override // com.xunmeng.pinduoduo.util.page_time.f.a
                        public void b() {
                            if (com.android.efix.d.c(new Object[0], this, f20279a, false, 11511).f1422a) {
                                return;
                            }
                            searchResultApmViewModel.t();
                        }
                    };
                }
                com.xunmeng.pinduoduo.util.page_time.f.a(this.itemView, this.ap);
            }
        }
    }

    public void N() {
        if (com.android.efix.d.c(new Object[0], this, J, false, 11529).f1422a) {
            return;
        }
        this.f.setVisibility(0);
        this.c.setVisibility(0);
        this.i.setVisibility(0);
    }

    public void O(SearchResultEntity searchResultEntity) {
        if (com.android.efix.d.c(new Object[]{searchResultEntity}, this, J, false, 11530).f1422a || searchResultEntity.isHandledTagAboutInfo()) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        searchResultEntity.getClass();
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, g.a(searchResultEntity), h.b);
        searchResultEntity.getClass();
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, i.a(searchResultEntity), j.b);
        searchResultEntity.getClass();
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, k.a(searchResultEntity), l.b);
        searchResultEntity.getClass();
        com.xunmeng.pinduoduo.aop_defensor.l.I(linkedHashMap, m.a(searchResultEntity), n.b);
        int i = 2;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            if (i > 0 && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) ((com.xunmeng.pinduoduo.arch.foundation.a.e) entry.getKey()).get())) {
                i--;
            } else {
                ((com.xunmeng.pinduoduo.arch.foundation.a.a) entry.getValue()).a(searchResultEntity);
            }
        }
        searchResultEntity.setHandledTagAboutInfo(true);
    }

    public void Q(SearchResultEntity searchResultEntity) {
        if (com.android.efix.d.c(new Object[]{searchResultEntity}, this, J, false, 11548).f1422a) {
            return;
        }
        View view = this.ac;
        if (view instanceof ViewGroup) {
            this.an = com.xunmeng.pinduoduo.search.g.e.f(searchResultEntity, this.ad, (ViewGroup) view, this.an, com.xunmeng.pinduoduo.search.d.b.at);
        }
    }

    public void R(SearchResultEntity searchResultEntity) {
        com.xunmeng.pinduoduo.search.entity.m skuProp;
        if (com.android.efix.d.c(new Object[]{searchResultEntity}, this, J, false, 11551).f1422a || (skuProp = searchResultEntity.getSkuProp()) == null) {
            return;
        }
        String c = skuProp.c();
        if (TextUtils.isEmpty(c)) {
            return;
        }
        aD();
        TextView textView = this.K;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, c);
            this.K.setTextColor(com.xunmeng.pinduoduo.util.r.b(skuProp.a(), -10987173));
            this.K.setVisibility(0);
        }
    }

    public void T() {
        if (com.android.efix.d.c(new Object[0], this, J, false, 11553).f1422a) {
            return;
        }
        SearchTagCoupon searchTagCoupon = this.ak;
        if (searchTagCoupon != null) {
            searchTagCoupon.e();
        }
        NewSearchTagCouponView newSearchTagCouponView = this.al;
        if (newSearchTagCouponView != null) {
            newSearchTagCouponView.d();
        }
    }

    public SearchTagCoupon V() {
        ViewStub viewStub;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, J, false, 11555);
        if (c.f1422a) {
            return (SearchTagCoupon) c.b;
        }
        if (this.ak == null && (viewStub = this.aj) != null) {
            View inflate = viewStub.inflate();
            if (inflate instanceof SearchTagCoupon) {
                this.ak = (SearchTagCoupon) inflate;
            }
        }
        return this.ak;
    }

    public NewSearchTagCouponView W() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, J, false, 11557);
        if (c.f1422a) {
            return (NewSearchTagCouponView) c.b;
        }
        if (this.al == null) {
            this.al = new NewSearchTagCouponView(this.ad);
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.addRule(5, R.id.pdd_res_0x7f090780);
            layoutParams.addRule(2, R.id.pdd_res_0x7f091a6f);
            layoutParams.rightMargin = com.xunmeng.pinduoduo.search.d.b.p;
            layoutParams.bottomMargin = com.xunmeng.pinduoduo.search.d.b.d;
            this.al.setLayoutParams(layoutParams);
            this.al.setId(R.id.pdd_res_0x7f091e26);
            this.al.setUseMaxWidth(true);
            this.al.b(false);
            ((ViewGroup) this.itemView).addView(this.al);
        }
        return this.al;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public void h() {
        if (com.android.efix.d.c(new Object[0], this, J, false, 11559).f1422a) {
            return;
        }
        d.a(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void P(com.xunmeng.pinduoduo.search.entity.SearchResultEntity r18) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.search.holder.f.P(com.xunmeng.pinduoduo.search.entity.SearchResultEntity):void");
    }

    public f(View view, int i) {
        super(view, i);
        this.ad = view.getContext();
        this.ah = view.findViewById(R.id.pdd_res_0x7f090f7d);
        this.ae = (TextView) view.findViewById(R.id.pdd_res_0x7f0916c9);
        this.af = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ba2);
        this.ag = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0912d9);
        this.ai = (ViewStub) view.findViewById(R.id.pdd_res_0x7f0911fc);
        this.aj = (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ebf);
        com.xunmeng.pinduoduo.search.s.z.d(this.h);
        com.xunmeng.pinduoduo.search.s.z.d(this.g);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f090720);
        this.ac = findViewById;
        if (findViewById != null) {
            findViewById.setBackgroundColor(-197380);
        }
        this.ab = (TextView) view.findViewById(R.id.pdd_res_0x7f091aac);
        this.aq = (AppCompatTextView) view.findViewById(R.id.pdd_res_0x7f091213);
        this.ar = view.findViewById(R.id.pdd_res_0x7f091212);
        as();
    }

    public TextView S() {
        return this.ae;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    /* renamed from: U */
    public AppCompatTextView i() {
        return this.aq;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView a() {
        return this.K;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView b() {
        return this.ae;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public ImageView c() {
        return this.af;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView d() {
        return this.h;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView e() {
        return this.g;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public TextView f() {
        return this.i;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public SimpleNearbyViewNew g() {
        return this.c;
    }

    @Override // com.xunmeng.pinduoduo.search.holder.c
    public View j() {
        return this.ar;
    }
}
