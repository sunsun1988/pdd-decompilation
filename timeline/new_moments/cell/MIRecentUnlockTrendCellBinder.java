package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.timeline.entity.MIRecentUnlockTrendData;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MIRecentUnlockTrendCellBinder implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.timeline.new_moments.b.b<MIRecentUnlockTrendData>, ni> {
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public ni onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05fd, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new ni(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(ni niVar, com.xunmeng.pinduoduo.timeline.new_moments.b.b<MIRecentUnlockTrendData> bVar, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, niVar, bVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }
}
