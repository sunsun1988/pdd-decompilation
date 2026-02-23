package com.xunmeng.pinduoduo.image_search.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.image_search.h.k;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a extends com.xunmeng.pinduoduo.app_search_common.a.a<com.xunmeng.pinduoduo.app_album_resource.entity.b, C0681a> {
    private b r;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0681a extends SimpleHolder<com.xunmeng.pinduoduo.app_album_resource.entity.b> {
        private final ImageView c;
        private final TextView d;
        private final TextView e;

        public static C0681a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            return new C0681a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c0299, viewGroup, false));
        }

        public C0681a(View view) {
            super(view);
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a4a);
            this.d = (TextView) view.findViewById(R.id.pdd_res_0x7f09188d);
            this.e = (TextView) view.findViewById(R.id.pdd_res_0x7f0917f5);
        }

        @Override // com.xunmeng.pinduoduo.ui.widget.SimpleHolder
        /* renamed from: b */
        public void bindData(com.xunmeng.pinduoduo.app_album_resource.entity.b bVar) {
            String str;
            super.bindData(bVar);
            if (bVar != null && bVar.d != null) {
                if (bVar.c != null) {
                    if (k.u()) {
                        str = bVar.c.getUriPath();
                    } else {
                        str = bVar.c.path;
                    }
                    GlideUtils.with(this.itemView.getContext()).load(str).centerCrop().into(this.c);
                }
                l.O(this.d, bVar.f6926a);
                TextView textView = this.e;
                l.O(textView, "（" + l.u(bVar.d) + "）");
                return;
            }
            l.T(this.itemView, 8);
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void a(com.xunmeng.pinduoduo.app_album_resource.entity.b bVar);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: p */
    public C0681a k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return C0681a.a(LayoutInflater.from(this.b), viewGroup);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: n */
    public void onBindViewHolder(C0681a c0681a, int i) {
        super.onBindViewHolder(c0681a, i);
        c0681a.bindData((com.xunmeng.pinduoduo.app_album_resource.entity.b) l.y(this.f7772a, i));
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: q */
    public void l(int i, com.xunmeng.pinduoduo.app_album_resource.entity.b bVar) {
        super.l(i, bVar);
        b bVar2 = this.r;
        if (bVar2 != null) {
            bVar2.a(bVar);
        }
    }

    public a(Context context) {
        super(context);
    }

    public void o(b bVar) {
        this.r = bVar;
    }
}
