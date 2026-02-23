package com.xunmeng.pinduoduo.timeline.moment_list.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.timeline.new_moments.base.h;
import com.xunmeng.pinduoduo.timeline.new_moments.base.i;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class MomentFriendsOrderEmptyCellBinder implements h<com.xunmeng.pinduoduo.timeline.moment_list.b.a, a> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public a onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0656, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new a(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(a aVar, com.xunmeng.pinduoduo.timeline.moment_list.b.a aVar2, int i) {
        i.a(this, aVar, aVar2, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        i.b(this, aVar, list, i);
    }
}
