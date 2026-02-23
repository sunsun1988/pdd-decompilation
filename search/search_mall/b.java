package com.xunmeng.pinduoduo.search.search_mall;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_base_ui.holder.EmptyHolder;
import com.xunmeng.pinduoduo.app_search_common.sort.SearchSortType;
import com.xunmeng.pinduoduo.search.widgets.AnchorView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class b extends EmptyHolder {
    private AnchorView c;
    private View d;
    private TextView e;
    private com.xunmeng.pinduoduo.search.viewmodel.a f;

    public void b() {
        AnchorView anchorView;
        com.xunmeng.pinduoduo.search.viewmodel.a aVar = this.f;
        int i = 8;
        if (aVar == null) {
            AnchorView anchorView2 = this.c;
            if (anchorView2 != null) {
                anchorView2.setVisibility(8);
            }
            View view = this.d;
            if (view != null) {
                l.T(view, 8);
                return;
            }
            return;
        }
        if (aVar.ai() && (anchorView = this.c) != null) {
            anchorView.setVisibility(8);
        } else {
            AnchorView anchorView3 = this.c;
            if (anchorView3 != null && anchorView3.getVisibility() != 0) {
                this.c.setVisibility(0);
            }
        }
        if (com.xunmeng.pinduoduo.search.viewmodel.a.i != null && l.R(SearchSortType.BRAND_.sort(), com.xunmeng.pinduoduo.search.viewmodel.a.i.m()) && this.f.Y() == 0 && !TextUtils.isEmpty(this.f.J().T())) {
            l.O(this.e, this.f.J().T());
            this.e.setVisibility(0);
        } else {
            this.e.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            if (this.f.J().n()) {
                i = 0;
            }
            l.T(view2, i);
        }
    }

    public b(View view, com.xunmeng.pinduoduo.search.viewmodel.a aVar) {
        super(view);
        this.f = aVar;
        this.c = (AnchorView) view.findViewById(R.id.pdd_res_0x7f090175);
        this.d = view.findViewById(R.id.pdd_res_0x7f09062c);
        this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f09176f);
        AnchorView anchorView = this.c;
        if (anchorView != null) {
            anchorView.setVisibility(8);
        }
        View view2 = this.d;
        if (view2 != null) {
            if (aVar != null) {
                l.T(view2, aVar.J().n() ? 0 : 8);
            } else {
                l.T(view2, 8);
            }
        }
    }

    public AnchorView a() {
        return this.c;
    }
}
