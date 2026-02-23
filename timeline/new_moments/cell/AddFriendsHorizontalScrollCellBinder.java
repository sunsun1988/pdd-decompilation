package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class AddFriendsHorizontalScrollCellBinder implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.timeline.new_moments.b.a, a> {
    public static com.android.efix.a efixTag;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(a aVar, com.xunmeng.pinduoduo.timeline.new_moments.b.a aVar2, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, aVar2, new Integer(i)}, this, efixTag, false, 23551).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, aVar, aVar2, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, list, new Integer(i)}, this, efixTag, false, 23552).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public a onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment, viewGroup, new Integer(i)}, this, efixTag, false, 23544);
        if (c.f1422a) {
            return (a) c.b;
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05da, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new a(inflate);
    }
}
