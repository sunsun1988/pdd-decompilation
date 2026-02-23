package com.xunmeng.pinduoduo.image_search.widget;

import android.text.TextUtils;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.image_search.entity.MoreSortEntity;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class f extends com.xunmeng.pinduoduo.app_search_common.sort.a {
    private View A;
    private RelativeLayout B;
    private TextView C;

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.a
    protected void r() {
        s(this.f);
    }

    public void y(String str) {
        if (TextUtils.equals(str, SearchSortType.BRAND_.sort())) {
            this.C.setTextColor(this.e);
        } else {
            this.C.setTextColor(this.f);
        }
    }

    public void z(MoreSortEntity moreSortEntity) {
        if (moreSortEntity == null) {
            this.B.setVisibility(8);
            PLog.logI(com.pushsdk.a.d, "\u0005\u00073Kc", "0");
            return;
        }
        this.B.setVisibility(0);
        l.O(this.C, moreSortEntity.getText());
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.a
    protected void i() {
        findById(R.id.pdd_res_0x7f091b98).setOnClickListener(this);
        findById(R.id.pdd_res_0x7f091b9c).setOnClickListener(this);
        findById(R.id.pdd_res_0x7f091b9b).setOnClickListener(this);
        TextView textView = (TextView) findViewById(R.id.pdd_res_0x7f091b99);
        this.C = textView;
        textView.setOnClickListener(this);
        this.B = (RelativeLayout) findViewById(R.id.pdd_res_0x7f09141b);
        this.A = findById(R.id.pdd_res_0x7f09141a);
        this.h = findById(R.id.pdd_res_0x7f091b98);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.sort.a, android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f091b98) {
            o(this.A, com.xunmeng.pinduoduo.app_search_common.b.a.m);
        } else if (id == R.id.pdd_res_0x7f091b9c) {
            j(SearchSortType.SALES_);
        } else if (id == R.id.pdd_res_0x7f091b9b) {
            n();
        } else if (id == R.id.pdd_res_0x7f091b99 && !l.R(this.b.sort(), SearchSortType.BRAND_.sort())) {
            j(SearchSortType.BRAND_);
        }
    }

    public f(View view, com.xunmeng.pinduoduo.app_search_common.d.c cVar) {
        super(view, cVar);
    }
}
