package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ModuleNewTopUgcCellBinderOpt implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.timeline.new_moments.b.k, pe> {
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public pe onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate;
        if (com.xunmeng.pinduoduo.social.common.n.a.d().j()) {
            inflate = com.xunmeng.pinduoduo.social.common.b.b.a().d(viewGroup.getContext(), R.layout.pdd_res_0x7f0c0600, "app_timeline_cell_new_top_ugc", new ViewGroup.LayoutParams(-1, -2), new com.xunmeng.pinduoduo.social.common.b.c(viewGroup.getContext()), viewGroup);
        } else {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0600, viewGroup, false);
        }
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new pe(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(pe peVar, com.xunmeng.pinduoduo.timeline.new_moments.b.k kVar, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, peVar, kVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }
}
