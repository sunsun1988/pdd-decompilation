package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TrendsComFollowBuyersCellBinder implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.social.new_moments.a.b, bh> {
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public bh onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05e1, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new bh(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(bh bhVar, com.xunmeng.pinduoduo.social.new_moments.a.b bVar, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, bhVar, bVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }
}
