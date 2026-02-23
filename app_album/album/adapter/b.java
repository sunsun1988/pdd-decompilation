package com.xunmeng.pinduoduo.app_album.album.adapter;

import android.graphics.Rect;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_album.album.MultiImageSelectorFragment;
import com.xunmeng.pinduoduo.app_album.album.adapter.b;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class b extends RecyclerView.Adapter<C0389b> {

    /* renamed from: a  reason: collision with root package name */
    public MultiImageSelectorFragment f6850a;
    private List<String> k = new ArrayList();
    private a l;
    private boolean m;

    /* compiled from: Pdd */
    /* loaded from: classes3.dex */
    public interface a {
        void b(String str);

        void c(String str);

        void d(int i);
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.app_album.album.adapter.b$b  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0389b extends RecyclerView.ViewHolder {
        private ImageView c;
        private ImageView d;

        C0389b(View view, boolean z) {
            super(view);
            ImageView imageView;
            this.c = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090032);
            if (z && (imageView = this.c) != null) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                int i = com.xunmeng.pinduoduo.app_album.album.a.d.b;
                layoutParams.width = i;
                layoutParams.height = i;
                this.c.setLayoutParams(layoutParams);
            }
        }

        void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                GlideUtils.with(this.itemView.getContext()).load(str).diskCacheStrategy(DiskCacheStrategy.RESULT).error(R.drawable.pdd_res_0x7f070570).centerCrop().into(this.c);
            }
        }

        public ImageView b() {
            return this.d;
        }
    }

    public void c(List<String> list) {
        if (list != null) {
            a aVar = this.l;
            if (aVar != null) {
                aVar.d(list.isEmpty() ? 8 : 0);
            }
            this.k.clear();
            this.k.addAll(list);
            notifyDataSetChanged();
            return;
        }
        a aVar2 = this.l;
        if (aVar2 != null) {
            aVar2.d(8);
        }
    }

    public List<String> d() {
        List<String> list = this.k;
        if (list != null && !list.isEmpty()) {
            return this.k;
        }
        return new ArrayList();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: f */
    public void onBindViewHolder(C0389b c0389b, int i) {
        String str = (String) l.y(this.k, i);
        BaseMedia baseMedia = (BaseMedia) l.h(this.f6850a.b, str);
        if (baseMedia != null) {
            str = com.xunmeng.pinduoduo.app_album.album.a.b.f(baseMedia);
        }
        c0389b.a(str);
    }

    public RecyclerView.ItemDecoration g() {
        return new RecyclerView.ItemDecoration() { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.b.1
            @Override // android.support.v7.widget.RecyclerView.ItemDecoration
            public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
                int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
                int dip2px = ScreenUtil.dip2px(10.0f);
                int dip2px2 = ScreenUtil.dip2px(12.0f);
                if (childAdapterPosition == 0) {
                    rect.left = dip2px2;
                    rect.right = 0;
                } else if (childAdapterPosition == b.this.getItemCount() - 1) {
                    rect.left = dip2px;
                    rect.right = dip2px2;
                } else {
                    rect.left = dip2px;
                    rect.right = 0;
                }
            }
        };
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.k);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void h(C0389b c0389b, View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.c(n(c0389b));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void i(final C0389b c0389b, Object obj) {
        ((View) obj).setOnClickListener(new View.OnClickListener(this, c0389b) { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.e

            /* renamed from: a  reason: collision with root package name */
            private final b f6853a;
            private final b.C0389b b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6853a.j(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6853a = this;
                this.b = c0389b;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void j(C0389b c0389b, View view) {
        a aVar = this.l;
        if (aVar != null) {
            aVar.b(n(c0389b));
        }
    }

    public b(a aVar, MultiImageSelectorFragment multiImageSelectorFragment) {
        this.l = aVar;
        this.f6850a = multiImageSelectorFragment;
    }

    private String n(C0389b c0389b) {
        int adapterPosition = c0389b.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < l.u(this.k)) {
            return (String) l.y(this.k, adapterPosition);
        }
        return null;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public C0389b onCreateViewHolder(ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0099, viewGroup, false);
        final C0389b c0389b = new C0389b(inflate, this.m);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(inflate.findViewById(R.id.pdd_res_0x7f090032)).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, c0389b) { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.c
            private final b b;
            private final b.C0389b c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.i(this.c, obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = c0389b;
            }
        });
        inflate.setOnClickListener(new View.OnClickListener(this, c0389b) { // from class: com.xunmeng.pinduoduo.app_album.album.adapter.d

            /* renamed from: a  reason: collision with root package name */
            private final b f6852a;
            private final b.C0389b b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f6852a.h(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f6852a = this;
                this.b = c0389b;
            }
        });
        return c0389b;
    }

    public void b(boolean z) {
        this.m = z;
    }
}
