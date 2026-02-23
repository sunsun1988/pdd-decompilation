package com.xunmeng.pinduoduo.timeline.moment_detail.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ModuleDetailFriendRecGoodsCellBinder implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.timeline.moment_detail.b.b, b> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public b onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0660, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new b(inflate);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(b bVar, com.xunmeng.pinduoduo.timeline.moment_detail.b.b bVar2, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, bVar, bVar2, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }
}
