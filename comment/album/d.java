package com.xunmeng.pinduoduo.comment.album;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.load.DecodeFormat;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.entity.BaseMedia;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {
    public final b b;
    private final LayoutInflater f;

    /* renamed from: a  reason: collision with root package name */
    public final List<com.xunmeng.pinduoduo.app_album_resource.entity.b> f13410a = new ArrayList();
    public int c = 0;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
        private final TextView c;
        private final ImageView d;

        public a(View view) {
            super(view);
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f090400);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090402);
        }

        public void b(com.xunmeng.pinduoduo.app_album_resource.entity.b bVar) {
            String str;
            if (bVar != null) {
                if (bVar.c != null && !TextUtils.isEmpty(bVar.c.path)) {
                    GlideUtils.with(this.itemView.getContext()).load(bVar.c.path).format(DecodeFormat.PREFER_RGB_565).error(R.drawable.pdd_res_0x7f070195).into(this.d);
                } else {
                    this.d.setImageResource(R.drawable.pdd_res_0x7f070195);
                }
                if (!TextUtils.isEmpty(bVar.f6926a)) {
                    String str2 = bVar.f6926a;
                    int i = 0;
                    if (bVar.d != null) {
                        i = l.u(bVar.d);
                    }
                    str = str2 + "(" + i + ")";
                    l.O(this.c, str);
                    this.itemView.setOnClickListener(this);
                }
            } else {
                this.d.setImageResource(R.drawable.pdd_res_0x7f070195);
            }
            str = com.pushsdk.a.d;
            l.O(this.c, str);
            this.itemView.setOnClickListener(this);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int adapterPosition = getAdapterPosition();
            Logger.logI("CommentCameraAlbumCategoryAdapter", "onClick.comment AlbumCategoryViewHolder onClick pos:" + adapterPosition, "0");
            if (adapterPosition >= 0 && adapterPosition <= l.u(d.this.f13410a)) {
                if (adapterPosition != d.this.c) {
                    if (d.this.b != null && l.u(d.this.f13410a) > adapterPosition) {
                        d.this.b.b((com.xunmeng.pinduoduo.app_album_resource.entity.b) l.y(d.this.f13410a, adapterPosition));
                    }
                    d.this.c = adapterPosition;
                    return;
                }
                d.this.b.c();
            }
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface b {
        void b(com.xunmeng.pinduoduo.app_album_resource.entity.b bVar);

        void c();
    }

    public void d(List<com.xunmeng.pinduoduo.app_album_resource.entity.b> list, List<BaseMedia> list2) {
        this.f13410a.clear();
        com.xunmeng.pinduoduo.app_album_resource.entity.b bVar = new com.xunmeng.pinduoduo.app_album_resource.entity.b();
        if (list2 != null) {
            if (l.u(list2) == 0) {
                bVar.c = null;
            } else {
                bVar.c = (BaseMedia) l.y(list2, 0);
            }
            bVar.d = list2;
            bVar.f6926a = ImString.getString((int) R.string.app_comment_camera_album_first_folder_name);
            bVar.b = null;
            this.f13410a.add(bVar);
        }
        this.f13410a.addAll(list);
        notifyDataSetChanged();
    }

    public com.xunmeng.pinduoduo.app_album_resource.entity.b e() {
        if (l.u(this.f13410a) == 0) {
            return null;
        }
        return (com.xunmeng.pinduoduo.app_album_resource.entity.b) l.y(this.f13410a, 0);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.f13410a);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        ((a) viewHolder).b((com.xunmeng.pinduoduo.app_album_resource.entity.b) l.y(this.f13410a, i));
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(this.f.inflate(R.layout.pdd_res_0x7f0c0185, viewGroup, false));
    }

    public d(Context context, b bVar) {
        this.f = LayoutInflater.from(context);
        this.b = bVar;
    }
}
