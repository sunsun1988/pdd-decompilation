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
public class ModuleRecFeedTitleCellBinder implements h<com.xunmeng.pinduoduo.timeline.moment_feed.b.c, e> {
    public static com.android.efix.a efixTag;

    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public void a(e eVar, com.xunmeng.pinduoduo.timeline.moment_feed.b.c cVar, int i) {
        if (com.android.efix.d.c(new Object[]{eVar, cVar, new Integer(i)}, this, efixTag, false, 16559).f1422a) {
            return;
        }
        i.a(this, eVar, cVar, i);
    }

    public void a(com.xunmeng.pinduoduo.timeline.new_moments.base.a aVar, List list, int i) {
        if (com.android.efix.d.c(new Object[]{aVar, list, new Integer(i)}, this, efixTag, false, 16561).f1422a) {
            return;
        }
        i.b(this, aVar, list, i);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.xunmeng.pinduoduo.timeline.new_moments.base.h
    public e onCreateCell(Fragment fragment, ViewGroup viewGroup, int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{fragment, viewGroup, new Integer(i)}, this, efixTag, false, 16555);
        if (c.f1422a) {
            return (e) c.b;
        }
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0607, viewGroup, false);
        if (inflate != null) {
            inflate.setTag(R.id.pdd_res_0x7f0902b0, fragment);
        }
        return new e(inflate);
    }
}
