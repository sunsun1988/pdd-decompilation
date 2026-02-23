package com.xunmeng.pinduoduo.search.sort.dynamic_sort.a;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends h {

    /* renamed from: a  reason: collision with root package name */
    protected IconSVGView f20430a;
    protected IconSVGView b;
    private com.xunmeng.pinduoduo.app_search_common.filter.c e;

    @Override // com.xunmeng.pinduoduo.search.sort.dynamic_sort.a.h, com.xunmeng.pinduoduo.ui.widget.SimpleHolder
    /* renamed from: d */
    public void bindData(com.xunmeng.pinduoduo.app_search_common.entity.sort.a aVar) {
        int i;
        if (aVar == null) {
            return;
        }
        boolean A = this.e.A();
        aVar.setTemporarySelected(A);
        aVar.commitSelected(true);
        m(aVar.getDisplayText(), A);
        IconSVGView iconSVGView = this.f20430a;
        if (A) {
            i = this.j;
        } else {
            i = -3355444;
        }
        iconSVGView.setTextColor(i);
    }

    public a(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, View view) {
        super(view);
        this.e = cVar;
        this.f20430a = (IconSVGView) findById(R.id.icon);
        this.b = (IconSVGView) findById(R.id.pdd_res_0x7f0908ed);
    }

    public static a c(com.xunmeng.pinduoduo.app_search_common.filter.c cVar, LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return new a(cVar, layoutInflater.inflate(R.layout.pdd_res_0x7f0c0478, viewGroup, false));
    }
}
