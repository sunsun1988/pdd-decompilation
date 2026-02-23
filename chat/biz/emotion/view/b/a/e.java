package com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.GifItem;
import com.xunmeng.pinduoduo.chat.foundation.widget.l;
import com.xunmeng.pinduoduo.chat.unifylayer.dcenter.impl.mall.submsg.GifMessage;
import com.xunmeng.pinduoduo.deprecated.chat.adapter.BrokableGridLayoutManager;
import com.xunmeng.pinduoduo.deprecated.chat.entity.GifPack;
import com.xunmeng.pinduoduo.ui.widget.ScrollingWrapperVerticalView;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class e extends com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a {
    public com.xunmeng.pinduoduo.chat.api.foundation.c<GifMessage> g;
    public com.xunmeng.pinduoduo.chat.biz.emotion.a.c h;
    public com.xunmeng.pinduoduo.chat.biz.emotion.a.a i;
    public l.a j;
    private GifPack.GifGroup m;
    private RecyclerView n;
    private com.xunmeng.pinduoduo.deprecated.chat.adapter.a o;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.e$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.deprecated.chat.c.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ BrokableGridLayoutManager f9167a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(RecyclerView recyclerView, BrokableGridLayoutManager brokableGridLayoutManager) {
            super(recyclerView);
            this.f9167a = brokableGridLayoutManager;
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.c.a
        public void c(RecyclerView.ViewHolder viewHolder, MotionEvent motionEvent) {
            if (e.this.g != null) {
                Object tag = viewHolder.itemView.getTag();
                if (tag instanceof GifMessage) {
                    e.this.g.accept((GifMessage) tag);
                    NewEventTrackerUtils.with(viewHolder.itemView.getContext()).pageElSn(1117963).click().track();
                }
            }
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.c.a
        public void d(RecyclerView.ViewHolder viewHolder, MotionEvent motionEvent) {
            Object tag = viewHolder.itemView.getTag();
            if (e.this.i != null) {
                e.this.i.a(false);
            }
            if (e.this.j != null) {
                e.this.j.c();
            }
            if (tag instanceof GifMessage) {
                GifMessage gifMessage = (GifMessage) tag;
                if (viewHolder instanceof com.xunmeng.pinduoduo.chat.biz.emotion.a.a) {
                    e.this.i = (com.xunmeng.pinduoduo.chat.biz.emotion.a.a) viewHolder;
                    e.this.i.a(true);
                }
                GifItem gifItem = new GifItem();
                gifItem.setImageDescription(gifMessage.getDescription());
                gifItem.setImageModel(gifMessage.getGifUrl());
                e.this.j = l.e(viewHolder.itemView.getContext()).a(gifItem);
                e.this.j.b(viewHolder.itemView);
                this.f9167a.i(false);
                m.a(e.this.h, g.f9169a);
            }
        }

        @Override // com.xunmeng.pinduoduo.deprecated.chat.c.a
        public void e() {
            if (e.this.i != null) {
                e.this.i.a(false);
            }
            if (e.this.j != null) {
                e.this.j.c();
            }
            this.f9167a.i(true);
            m.a(e.this.h, h.f9170a);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a
    public View b(Context context) {
        this.n = new RecyclerView(context);
        this.n.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.n.setBackgroundColor(f9161a);
        BrokableGridLayoutManager brokableGridLayoutManager = new BrokableGridLayoutManager(context, 4);
        this.n.setLayoutManager(brokableGridLayoutManager);
        RecyclerView recyclerView = this.n;
        recyclerView.addOnItemTouchListener(new AnonymousClass1(recyclerView, brokableGridLayoutManager));
        com.xunmeng.pinduoduo.deprecated.chat.adapter.a aVar = new com.xunmeng.pinduoduo.deprecated.chat.adapter.a();
        this.o = aVar;
        this.n.setAdapter(aVar);
        this.n.setHasFixedSize(true);
        this.n.setItemViewCacheSize(12);
        m.a(this.m, new com.xunmeng.pinduoduo.chat.api.foundation.c(this) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a.f

            /* renamed from: a  reason: collision with root package name */
            private final e f9168a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                this.f9168a.l((GifPack.GifGroup) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9168a = this;
            }
        });
        ScrollingWrapperVerticalView scrollingWrapperVerticalView = new ScrollingWrapperVerticalView(context, null);
        scrollingWrapperVerticalView.addView(this.n);
        return scrollingWrapperVerticalView;
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a
    public Object c() {
        if (TextUtils.isEmpty(this.m.getGroupIconUrl())) {
            return Integer.valueOf((int) R.drawable.pdd_res_0x7f070144);
        }
        return this.m.getGroupIconUrl();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void l(GifPack.GifGroup gifGroup) {
        this.o.b(gifGroup.getGifList());
    }

    public e(GifPack.GifGroup gifGroup) {
        this.m = gifGroup;
    }

    public void k(com.xunmeng.pinduoduo.chat.api.foundation.c<GifMessage> cVar) {
        this.g = cVar;
    }

    @Override // com.xunmeng.pinduoduo.chat.biz.emotion.view.b.a
    public int d() {
        return 2;
    }
}
