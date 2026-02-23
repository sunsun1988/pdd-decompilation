package com.xunmeng.pinduoduo.search.left_brand_bar;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.search.entity.n;
import com.xunmeng.pinduoduo.search.left_brand_bar.c;
import com.xunmeng.pinduoduo.search.r.i;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.impr.ITrack;
import com.xunmeng.pinduoduo.util.impr.Trackable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends com.xunmeng.pinduoduo.app_search_common.a.a<n, C0829a> implements ITrack {
    private c.a s;
    private int t;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.search.left_brand_bar.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0829a extends SimpleHolder<n> {
        private final TextView c;
        private final ImageView d;
        private final View e;

        public void a(n nVar, boolean z) {
            if (nVar == null) {
                return;
            }
            l.O(this.c, nVar.c());
            if (z) {
                l.T(this.e, 0);
                this.c.getPaint().setFakeBoldText(true);
                this.c.setTextColor(-2085340);
            } else {
                l.T(this.e, 8);
                this.c.getPaint().setFakeBoldText(false);
                this.c.setTextColor(-15395562);
            }
            if (TextUtils.isEmpty(nVar.e())) {
                l.U(this.d, 8);
                return;
            }
            l.U(this.d, 0);
            GlideUtils.with(this.itemView.getContext()).imageCDNParams(GlideUtils.ImageCDNParams.QUARTER_SCREEN).load(nVar.e()).decodeDesiredSize(com.xunmeng.pinduoduo.search.d.b.ao, com.xunmeng.pinduoduo.search.d.b.ai).into(this.d);
        }

        public C0829a(View view) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f091770);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909fd);
            this.e = view.findViewById(R.id.pdd_res_0x7f0905ce);
        }

        static C0829a b(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            return new C0829a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0494, viewGroup, false));
        }
    }

    public void r() {
        this.t = 0;
    }

    public String q() {
        n f;
        int i = this.t;
        if (i < 0 || i >= l.u(this.f7772a) || (f = f(this.t)) == null) {
            return null;
        }
        return f.d();
    }

    public a(Context context, c.a aVar) {
        super(context);
        this.s = aVar;
        this.t = 0;
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public List<Trackable> findTrackables(List<Integer> list) {
        int b;
        if (list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Integer num = (Integer) V.next();
            if (num != null && (b = p.b(num)) >= 0 && b < l.u(this.f7772a)) {
                arrayList.add(new i(f(p.b(num)), p.b(num)));
            }
        }
        return arrayList;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: n */
    public C0829a k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return C0829a.b(layoutInflater, viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: o */
    public void onBindViewHolder(C0829a c0829a, int i) {
        boolean z;
        super.onBindViewHolder(c0829a, i);
        if (i >= 0 && i < l.u(this.f7772a)) {
            n nVar = (n) l.y(this.f7772a, i);
            if (this.t == i) {
                z = true;
            } else {
                z = false;
            }
            c0829a.a(nVar, z);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: p */
    public void l(int i, n nVar) {
        if (aa.a() || this.t == i) {
            return;
        }
        Logger.logI("SearchBrandBarAdapter", "click %d", "0", Integer.valueOf(i));
        EventTrackSafetyUtils.with(this.b).pageElSn(6562095).appendSafely("brand_id", nVar.b()).appendSafely("prop_id", nVar.a()).appendSafely("tag_idx", (Object) Integer.valueOf(i)).click().track();
        int i2 = this.t;
        this.t = i;
        notifyItemChanged(i2);
        notifyItemChanged(this.t);
        this.s.V(nVar);
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void track(List<Trackable> list) {
        if (list.isEmpty()) {
            return;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            Trackable trackable = (Trackable) V.next();
            if (trackable instanceof i) {
                ((i) trackable).a(this.b);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.util.impr.ITrack
    public void trackEnd(List list) {
        com.xunmeng.pinduoduo.util.impr.b.a(this, list);
    }
}
