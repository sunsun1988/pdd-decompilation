package com.xunmeng.pinduoduo.timeline.moment_feed.cell;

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
public class ModuleDoubleColumnGoodsLoadMoreCellBinder implements h<com.xunmeng.pinduoduo.timeline.moment_feed.b.b, c> {
    public static com.android.efix.a efixTag;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(c cVar, com.xunmeng.pinduoduo.timeline.moment_feed.b.b bVar, int i) {
        if (com.android.efix.d.c(new Object[]{cVar, bVar, new Integer(i)}, this, efixTag, false, 16556).f1422a) {
            return;
        }
        i.a(this, cVar, bVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, list, new Integer(i)}, this, efixTag, false, 16558).f1422a) {
            return;
        }
        i.b(this, aVar, list, i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public c onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment, viewGroup, new Integer(i)}, this, efixTag, false, 16551);
        if (c.f1422a) {
            return (c) c.b;
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05e9, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new c(inflate);
    }
}
