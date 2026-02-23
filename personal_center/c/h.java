package com.xunmeng.pinduoduo.personal_center.c;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.ImageView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.personal_center.entity.IconConfig;
import com.xunmeng.pinduoduo.personal_center.view.OtherItemListView;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.util.impr.RecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.page_time.f;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class h extends RecyclerView.ViewHolder {

    /* renamed from: a  reason: collision with root package name */
    public com.xunmeng.pinduoduo.personal_center.util.k f19145a;
    private com.xunmeng.pinduoduo.personal_center.b e;
    private OtherItemListView f;
    private com.xunmeng.pinduoduo.personal_center.a g;
    private View.OnLayoutChangeListener h;
    private ImageView i;
    private ImpressionTracker j;
    private boolean k;
    private com.xunmeng.pinduoduo.personal_center.entity.g l;

    private void n(com.xunmeng.pinduoduo.personal_center.entity.f fVar, JSONObject jSONObject) {
        List<IconConfig> list;
        List<IconConfig> list2 = null;
        if (fVar != null) {
            list2 = fVar.m();
            list = fVar.l();
        } else {
            list = null;
        }
        if (com.xunmeng.pinduoduo.personal_center.tenIcon.c.c(fVar) && fVar != null) {
            ArrayList arrayList = new ArrayList(fVar.h.subList(0, 4));
            arrayList.add(com.xunmeng.pinduoduo.personal_center.tenIcon.c.b(fVar.g, fVar.h, jSONObject));
            this.e.c(arrayList, jSONObject);
            return;
        }
        this.e.b(list2, list, jSONObject);
    }

    private void m(com.xunmeng.pinduoduo.personal_center.entity.g gVar, JSONObject jSONObject) {
        boolean z;
        ImageView imageView;
        if (gVar != null) {
            if (gVar.i() && (imageView = this.i) != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, 0);
            }
            if (this.l != gVar) {
                z = true;
            } else {
                z = false;
            }
            this.l = gVar;
            this.e.c(gVar.f19183a, jSONObject);
            this.e.d(gVar);
            if (!this.e.f19095a && z) {
                this.f.scrollToPosition(0);
            } else {
                this.e.f19095a = false;
            }
        }
    }

    private View.OnLayoutChangeListener o() {
        if (this.h == null) {
            this.h = new View.OnLayoutChangeListener(this) { // from class: com.xunmeng.pinduoduo.personal_center.c.i

                /* renamed from: a  reason: collision with root package name */
                private final h f19147a;

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19147a = this;
                }

                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    this.f19147a.d(view, i, i2, i3, i4, i5, i6, i7, i8);
                }
            };
        }
        return this.h;
    }

    public void b(com.xunmeng.pinduoduo.personal_center.entity.f fVar, com.xunmeng.pinduoduo.personal_center.entity.g gVar, JSONObject jSONObject) {
        if (this.k && gVar != null && gVar.i()) {
            m(gVar, jSONObject);
        } else {
            n(fVar, jSONObject);
        }
        com.xunmeng.pinduoduo.util.page_time.f.a(this.f, new f.a() { // from class: com.xunmeng.pinduoduo.personal_center.c.h.1
            @Override // com.xunmeng.pinduoduo.util.page_time.f.a
            public void b() {
                if (h.this.f19145a != null) {
                    h.this.f19145a.s();
                }
            }
        });
    }

    public void c(JSONObject jSONObject) {
        this.e.e(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        Logger.logI(com.pushsdk.a.d, "\u0005\u00074lG", "0");
        this.f19145a.r();
        view.removeOnLayoutChangeListener(this.h);
    }

    public h(View view, com.xunmeng.pinduoduo.personal_center.a aVar, com.xunmeng.pinduoduo.personal_center.util.k kVar, com.xunmeng.pinduoduo.personal_center.util.g gVar, boolean z) {
        super(view);
        this.k = z;
        this.g = aVar;
        this.f19145a = kVar;
        this.f = (OtherItemListView) view.findViewById(R.id.pdd_res_0x7f090f01);
        com.xunmeng.pinduoduo.personal_center.b bVar = new com.xunmeng.pinduoduo.personal_center.b(view.getContext(), this.g, kVar, gVar, z);
        this.e = bVar;
        this.f.setAdapter(bVar);
        this.f.setVisibility(0);
        this.f.setFocusableInTouchMode(false);
        this.f.requestFocus();
        this.f.addOnLayoutChangeListener(o());
        ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090235);
        this.i = imageView;
        if (z && imageView != null) {
            r rVar = new r(this.f);
            rVar.b(com.xunmeng.pinduoduo.util.r.b("#E54032", -65536), com.xunmeng.pinduoduo.util.r.b("#D8D8D8", -7829368));
            this.i.setImageDrawable(rVar);
            OtherItemListView otherItemListView = this.f;
            otherItemListView.setPadding(otherItemListView.getPaddingLeft(), this.f.getPaddingTop(), this.f.getPaddingRight(), ScreenUtil.dip2px(12.0f));
            OtherItemListView otherItemListView2 = this.f;
            com.xunmeng.pinduoduo.personal_center.b bVar2 = this.e;
            ImpressionTracker impressionTracker = new ImpressionTracker(new RecyclerViewTrackableManager(otherItemListView2, bVar2, bVar2));
            this.j = impressionTracker;
            impressionTracker.startTracking();
        }
    }
}
