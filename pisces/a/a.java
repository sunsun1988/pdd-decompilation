package com.xunmeng.pinduoduo.pisces.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import com.xunmeng.pinduoduo.pisces.a.a;
import com.xunmeng.pinduoduo.pisces.entity.MediaEntity;
import com.xunmeng.pinduoduo.pisces.entity.MediaFolderEntity;
import com.xunmeng.pinduoduo.pisces.model.PiscesViewModel;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    private final List<MediaFolderEntity> b = new ArrayList();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.pisces.a.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public static class C0780a extends RecyclerView.ViewHolder {
        private ImageView e;
        private TextView f;
        private PiscesViewModel g;

        public static C0780a a(ViewGroup viewGroup) {
            return new C0780a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0409, viewGroup, false));
        }

        private String h(MediaFolderEntity mediaFolderEntity) {
            StringBuilder sb = new StringBuilder();
            if (TextUtils.isEmpty(mediaFolderEntity.folderName)) {
                sb.append("*");
            } else {
                sb.append(mediaFolderEntity.folderName);
            }
            sb.append("(");
            sb.append(com.xunmeng.pinduoduo.aop_defensor.l.u(mediaFolderEntity.getMediaEntities()));
            sb.append(")");
            return sb.toString();
        }

        public void b(MediaFolderEntity mediaFolderEntity) {
            MediaEntity mediaEntity;
            if (mediaFolderEntity == null || mediaFolderEntity.getMediaEntities().isEmpty() || (mediaEntity = (MediaEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(mediaFolderEntity.getMediaEntities(), 0)) == null) {
                return;
            }
            this.itemView.setTag(mediaFolderEntity);
            com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(mediaEntity.getPath()).diskCacheStrategy(DiskCacheStrategy.RESULT).placeHolder(R.drawable.pdd_res_0x7f07035b).error(R.drawable.pdd_res_0x7f07035b).centerCrop().into(this.e);
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.f, h(mediaFolderEntity));
        }

        public C0780a(View view) {
            super(view);
            this.g = PiscesViewModel.p(view.getContext());
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090a4a);
            this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f09188d);
            view.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.pisces.a.b

                /* renamed from: a  reason: collision with root package name */
                private final a.C0780a f19259a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    this.f19259a.c(view2);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f19259a = this;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ void d(MediaFolderEntity mediaFolderEntity, PiscesViewModel piscesViewModel) {
            if (AbTest.instance().isFlowControl("ab_pisces_enable_preview_total_album_5320", false)) {
                piscesViewModel.c().setValue(mediaFolderEntity.getMediaEntities());
            } else {
                piscesViewModel.a().setValue(mediaFolderEntity.getMediaEntities());
            }
            piscesViewModel.b().setValue(mediaFolderEntity);
            piscesViewModel.g().setValue(mediaFolderEntity.folderName);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void c(View view) {
            final MediaFolderEntity mediaFolderEntity = (MediaFolderEntity) view.getTag();
            if (mediaFolderEntity == null) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074o1", "0");
            } else {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.g).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(mediaFolderEntity) { // from class: com.xunmeng.pinduoduo.pisces.a.c
                    private final MediaFolderEntity b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        a.C0780a.d(this.b, (PiscesViewModel) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = mediaFolderEntity;
                    }
                });
            }
        }
    }

    public void a(List<MediaFolderEntity> list) {
        if (list != null && !list.isEmpty()) {
            if (this.b.equals(list)) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074o4", "0");
                return;
            }
            this.b.clear();
            this.b.addAll(list);
            notifyDataSetChanged();
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return com.xunmeng.pinduoduo.aop_defensor.l.u(this.b);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        if (viewHolder instanceof C0780a) {
            ((C0780a) viewHolder).b((MediaFolderEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return C0780a.a(viewGroup);
    }
}
