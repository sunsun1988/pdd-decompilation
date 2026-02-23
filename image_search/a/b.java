package com.xunmeng.pinduoduo.image_search.a;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.image_search.h.k;
import com.xunmeng.pinduoduo.ui.widget.SimpleHolder;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b extends com.xunmeng.pinduoduo.app_search_common.a.a<BaseMedia, a> {
    private final int A;
    private InterfaceC0682b w;
    private boolean x;
    private boolean y;
    private boolean z;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends SimpleHolder<BaseMedia> {
        private final ImageView c;
        private final View d;
        private final View e;
        private final int f;
        private TextView g;

        public static a a(LayoutInflater layoutInflater, ViewGroup viewGroup) {
            return new a(layoutInflater.inflate(R.layout.pdd_res_0x7f0c029a, viewGroup, false));
        }

        public void b(BaseMedia baseMedia, boolean z) {
            String str;
            if (baseMedia == null) {
                return;
            }
            if (k.u()) {
                str = baseMedia.getUriPath();
            } else {
                str = baseMedia.path;
            }
            if (str == null) {
                return;
            }
            GlideUtils.Builder with = GlideUtils.with(this.itemView.getContext());
            int i = this.f;
            with.override(i, i).load(str).cacheConfig(com.xunmeng.pinduoduo.glide.diskcache.b.f()).centerCrop().into(this.c);
            if (z) {
                l.T(this.d, 0);
                l.T(this.e, 0);
            } else {
                l.T(this.d, 8);
                l.T(this.e, 8);
            }
            if (baseMedia instanceof com.xunmeng.pinduoduo.app_album_resource.entity.d) {
                this.g.setVisibility(0);
                l.O(this.g, com.xunmeng.pinduoduo.image_search.new_version.localFocus.video.k.a(((com.xunmeng.pinduoduo.app_album_resource.entity.d) baseMedia).f6928a));
                return;
            }
            this.g.setVisibility(8);
        }

        public a(View view) {
            super(view);
            this.g = (TextView) view.findViewById(R.id.pdd_res_0x7f0905eb);
            ImageView imageView = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
            this.c = imageView;
            this.d = view.findViewById(R.id.pdd_res_0x7f0918f2);
            this.e = view.findViewById(R.id.pdd_res_0x7f091caa);
            if (imageView != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int displayWidth = (ScreenUtil.getDisplayWidth(view.getContext()) - ScreenUtil.dip2px(3.0f)) / 4;
                layoutParams.width = displayWidth;
                this.f = displayWidth;
                layoutParams.height = layoutParams.width;
                imageView.setLayoutParams(layoutParams);
                return;
            }
            this.f = 0;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.image_search.a.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public interface InterfaceC0682b {
        void a(BaseMedia baseMedia, int i);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.x) {
            return Math.min(super.getItemCount(), this.A);
        }
        return super.getItemCount();
    }

    public void q(boolean z) {
        this.x = z;
        int u = l.u(g());
        int i = this.A;
        if (u > i) {
            notifyItemRangeInserted(i, l.u(g()) - this.A);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: r */
    public a k(LayoutInflater layoutInflater, ViewGroup viewGroup, int i) {
        return a.a(LayoutInflater.from(this.b), viewGroup);
    }

    public void s(boolean z) {
        if (this.y != z && com.xunmeng.pinduoduo.image_search.h.d.m()) {
            this.y = z;
            this.z = !z;
            if (!u()) {
                notifyItemChanged(0);
            }
        }
    }

    public boolean u() {
        if (l.u(this.f7772a) == 0) {
            return true;
        }
        return false;
    }

    public b(Context context) {
        super(context);
        int i;
        this.x = true;
        this.y = false;
        this.z = false;
        if (k.p()) {
            i = 12;
        } else {
            i = 8;
        }
        this.A = i;
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a, android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: t */
    public void onBindViewHolder(a aVar, int i) {
        boolean z;
        super.onBindViewHolder(aVar, i);
        BaseMedia baseMedia = (BaseMedia) l.y(this.f7772a, i);
        if (this.y && i == 0) {
            z = true;
        } else {
            z = false;
        }
        aVar.b(baseMedia, z);
    }

    @Override // com.xunmeng.pinduoduo.app_search_common.a.a
    /* renamed from: v */
    public void l(int i, BaseMedia baseMedia) {
        super.l(i, baseMedia);
        InterfaceC0682b interfaceC0682b = this.w;
        if (interfaceC0682b != null) {
            interfaceC0682b.a(baseMedia, i);
        }
    }

    public void n(InterfaceC0682b interfaceC0682b) {
        this.w = interfaceC0682b;
    }

    public void p(boolean z) {
        this.x = z;
    }

    public boolean o() {
        return this.x;
    }
}
