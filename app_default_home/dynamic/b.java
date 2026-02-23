package com.xunmeng.pinduoduo.app_default_home.dynamic;

import android.content.Context;
import android.support.v7.widget.StaggeredGridLayoutManager;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.android_ui.component.ShadowRoundRectLayout;
import com.xunmeng.pinduoduo.app_default_home.e.k;
import com.xunmeng.pinduoduo.app_default_home.e.l;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.home.base.d.e;
import com.xunmeng.pinduoduo.home.base.util.f;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends com.xunmeng.pinduoduo.app_dynamic_view.f.b implements com.xunmeng.pinduoduo.app_default_home.holder.b {
    private static int ar;
    private boolean ap;
    private int aq;

    public static b a(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, PDDFragment pDDFragment) {
        return b(layoutInflater, viewGroup, i, pDDFragment, null);
    }

    public static int e(int i) {
        if (i >= 30000 && i < 40000) {
            return R.layout.pdd_res_0x7f0c01ce;
        }
        return R.layout.pdd_res_0x7f0c01cd;
    }

    public void d(com.xunmeng.pinduoduo.app_dynamic_view.b.c cVar, com.xunmeng.pinduoduo.lego.service.a aVar) {
        if (this.itemView instanceof ShadowRoundRectLayout) {
            ((ShadowRoundRectLayout) this.itemView).setShadowBlur(ScreenUtil.dip2px(3.5f));
        }
        if (this.aq >= 40000 && (this.itemView.getLayoutParams() instanceof StaggeredGridLayoutManager.b)) {
            ((StaggeredGridLayoutManager.b) this.itemView.getLayoutParams()).c(true);
        }
        ai(39002, aVar);
        an();
        am();
        ag(cVar);
    }

    @Override // com.xunmeng.pinduoduo.app_default_home.holder.b
    public void setGrayMode(boolean z) {
        if (this.ap != z) {
            this.ap = z;
            f.d(this.itemView, z);
        }
    }

    public b(View view, Context context, PDDFragment pDDFragment, int i) {
        super(view, context, pDDFragment);
        ak().l(false);
        this.aq = i;
    }

    public static b b(LayoutInflater layoutInflater, ViewGroup viewGroup, int i, PDDFragment pDDFragment, Context context) {
        View view;
        int e = e(i);
        if (e == R.layout.pdd_res_0x7f0c01cd && com.xunmeng.pinduoduo.app_default_home.util.b.n() && ar < 2) {
            Context context2 = viewGroup.getContext();
            view = e.g(context2, viewGroup, "default_home_header_lego_container" + e + ar, -1, -2);
            ar = ar + 1;
        } else {
            view = null;
        }
        if (view == null) {
            view = layoutInflater.inflate(e, viewGroup, false);
        }
        return new b(view, context, pDDFragment, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Object f(List list, Context context) throws Exception {
        if (com.xunmeng.pinduoduo.app_default_home.util.c.d() && list != null && !list.isEmpty()) {
            Object obj = list.get(0);
            if (obj instanceof Long) {
                com.xunmeng.pinduoduo.app_default_home.d.a.a().d("home_lego_preload", Long.toString(((Long) obj).longValue()));
                return null;
            }
            return null;
        }
        return null;
    }

    public void c() {
        an();
        am();
        ai(39001, c.b);
        if (com.xunmeng.pinduoduo.home.base.util.a.a()) {
            k.a().b(String.valueOf(this.aq), new l(this));
        }
    }
}
