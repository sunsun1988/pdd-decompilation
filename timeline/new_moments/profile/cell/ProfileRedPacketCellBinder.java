package com.xunmeng.pinduoduo.timeline.new_moments.profile.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ProfileRedPacketCellBinder implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.timeline.new_moments.profile.a.r, ay> {
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public ay onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0692, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new ay(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(ay ayVar, com.xunmeng.pinduoduo.timeline.new_moments.profile.a.r rVar, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, ayVar, rVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }
}
