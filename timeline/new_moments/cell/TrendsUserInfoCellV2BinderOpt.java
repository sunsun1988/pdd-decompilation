package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TrendsUserInfoCellV2BinderOpt implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.social.new_moments.a.h, ky> {
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public ky onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate;
        if (com.xunmeng.pinduoduo.social.common.n.a.d().j()) {
            inflate = com.xunmeng.pinduoduo.social.common.b.b.a().d(viewGroup.getContext(), R.layout.pdd_res_0x7f0c05f2, "app_timeline_cell_header_user_info_v2", new ViewGroup.LayoutParams(-1, -2), new com.xunmeng.pinduoduo.social.common.b.c(viewGroup.getContext()), viewGroup);
        } else {
            inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05f2, viewGroup, false);
        }
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new ky(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(ky kyVar, com.xunmeng.pinduoduo.social.new_moments.a.h hVar, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, kyVar, hVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }
}
