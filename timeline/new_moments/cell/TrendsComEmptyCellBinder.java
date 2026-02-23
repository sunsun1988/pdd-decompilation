package com.xunmeng.pinduoduo.timeline.new_moments.cell;

import android.support.v4.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TrendsComEmptyCellBinder implements com.xunmeng.pinduoduo.timeline.new_moments.base.h<com.xunmeng.pinduoduo.social.new_moments.a.be, bg> {
    public static com.android.efix.a efixTag;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(bg bgVar, com.xunmeng.pinduoduo.social.new_moments.a.be beVar, int i) {
        if (com.android.efix.d.c(new Object[]{bgVar, beVar, new Integer(i)}, this, efixTag, false, 16815).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.a(this, bgVar, beVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, list, new Integer(i)}, this, efixTag, false, 16817).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.timeline.new_moments.base.i.b(this, aVar, list, i);
    }

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public bg onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment, viewGroup, new Integer(i)}, this, efixTag, false, 23549);
        if (c.f1422a) {
            return (bg) c.b;
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05e0, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new bg(inflate);
    }
}
