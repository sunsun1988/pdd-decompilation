package com.xunmeng.pinduoduo.pisces.a;

import android.support.v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.pisces.model.PiscesViewModel;
import com.xunmeng.pinduoduo.pisces.widget.ImageSelectView;
import com.xunmeng.pinduoduo.util.aa;
import com.xunmeng.pinduoduo.util.ad;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class i extends RecyclerView.ViewHolder implements View.OnClickListener {
    private ImageView h;
    private ImageSelectView i;
    private PiscesViewModel j;
    private TextView k;
    private MediaEntity l;

    public static i a(ViewGroup viewGroup) {
        return new i(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c040a, viewGroup, false));
    }

    public void b(final MediaEntity mediaEntity) {
        if (mediaEntity == null) {
            return;
        }
        this.l = mediaEntity;
        com.xunmeng.pinduoduo.social.common.util.e.b(this.itemView.getContext()).load(mediaEntity.getPath()).diskCacheStrategy(DiskCacheStrategy.RESULT).error(R.drawable.pdd_res_0x7f07035b).placeHolder(R.drawable.pdd_res_0x7f07035b).centerCrop().into(this.h);
        this.i.setTag(mediaEntity);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.j).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, mediaEntity) { // from class: com.xunmeng.pinduoduo.pisces.a.m
            private final i b;
            private final MediaEntity c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.c(this.c, (PiscesViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = mediaEntity;
            }
        });
        if (mediaEntity.isVideo()) {
            this.k.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.k, ad.a(mediaEntity.duration));
            PLog.logI("ImageViewHolder", "mediaType is " + mediaEntity.getType() + "duration is " + mediaEntity.time, "0");
            return;
        }
        this.k.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(List list, com.xunmeng.pinduoduo.pisces.c.d dVar) {
        dVar.i(list.indexOf(this.l));
    }

    public i(View view) {
        super(view);
        this.h = (ImageView) view.findViewById(R.id.pdd_res_0x7f090034);
        this.i = (ImageSelectView) view.findViewById(R.id.pdd_res_0x7f090970);
        this.k = (TextView) view.findViewById(R.id.pdd_res_0x7f09182e);
        this.h.setOnClickListener(this);
        this.i.setOnClickListener(this);
        PiscesViewModel p = PiscesViewModel.p(view.getContext());
        this.j = p;
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074nP\u0005\u0007%s", "0", p);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void c(MediaEntity mediaEntity, PiscesViewModel piscesViewModel) {
        int indexOf;
        if (piscesViewModel.j()) {
            this.i.setVisibility(8);
        }
        List<MediaEntity> value = this.j.e().getValue();
        ImageSelectView imageSelectView = this.i;
        if (value == null) {
            indexOf = -1;
        } else {
            indexOf = value.indexOf(mediaEntity);
        }
        imageSelectView.setSelectIndex(indexOf);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(final MediaEntity mediaEntity, PiscesViewModel piscesViewModel) {
        if (AbTest.instance().isFlowControl("app_pisces_enable_click_track_5580", true)) {
            EventTrackSafetyUtils.with(this.itemView.getContext()).pageElSn(5030211).append("photo_state", !com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.j.e().getValue()).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(mediaEntity) { // from class: com.xunmeng.pinduoduo.pisces.a.n

                /* renamed from: a  reason: collision with root package name */
                private final MediaEntity f19263a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    Boolean valueOf;
                    valueOf = Boolean.valueOf(((List) obj).contains(this.f19263a));
                    return valueOf;
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19263a = mediaEntity;
                }
            }).j(false))).click().track();
        }
        piscesViewModel.o(mediaEntity, this.itemView.getContext(), this.j.r());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (aa.a()) {
            return;
        }
        if (id == R.id.pdd_res_0x7f090034) {
            PiscesViewModel piscesViewModel = this.j;
            if (piscesViewModel == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074ol", "0");
                return;
            } else if (piscesViewModel.j()) {
                final ArrayList arrayList = new ArrayList();
                arrayList.add(this.l);
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.pisces.d.c.a(this.itemView.getContext())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(arrayList) { // from class: com.xunmeng.pinduoduo.pisces.a.j
                    private final List b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((com.xunmeng.pinduoduo.pisces.c.d) obj).j(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = arrayList;
                    }
                });
            } else {
                final List<MediaEntity> value = this.j.a().getValue();
                if (value != null && !value.isEmpty()) {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(com.xunmeng.pinduoduo.pisces.d.c.a(this.itemView.getContext())).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, value) { // from class: com.xunmeng.pinduoduo.pisces.a.k
                        private final i b;
                        private final List c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            this.b.f(this.c, (com.xunmeng.pinduoduo.pisces.c.d) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                            this.c = value;
                        }
                    });
                } else {
                    return;
                }
            }
        }
        if (id == R.id.pdd_res_0x7f090970) {
            final MediaEntity mediaEntity = (MediaEntity) view.getTag();
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.j).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, mediaEntity) { // from class: com.xunmeng.pinduoduo.pisces.a.l
                private final i b;
                private final MediaEntity c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.d(this.c, (PiscesViewModel) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = mediaEntity;
                }
            });
        }
    }
}
