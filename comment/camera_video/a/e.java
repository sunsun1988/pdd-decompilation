package com.xunmeng.pinduoduo.comment.camera_video.a;

import android.support.constraint.ConstraintLayout;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.comment.j.r;
import com.xunmeng.pinduoduo.comment_base.music.model.MusicModel;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class e extends RecyclerView.Adapter<b> {

    /* renamed from: a  reason: collision with root package name */
    public final List<com.xunmeng.pinduoduo.comment.n.b> f13501a;
    public a b;
    private SparseArray<com.xunmeng.pinduoduo.comment.n.b> f;
    private LayoutInflater g;
    private com.xunmeng.pinduoduo.comment.o.a h;
    private int i;
    private final int j;
    private final int k;
    private int l;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public interface a {
        void k(com.xunmeng.pinduoduo.comment.n.b bVar);
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c extends b implements r.c {
        public View d;
        public ImageView e;
        public ConstraintLayout f;
        public FlexibleImageView g;

        @Override // com.xunmeng.pinduoduo.comment.camera_video.a.e.b
        public void c(com.xunmeng.pinduoduo.comment.n.b bVar, int i) {
            this.f13503a.setImageResource(bVar.f13672a);
            l.O(this.b, bVar.b);
        }

        @Override // com.xunmeng.pinduoduo.comment.j.r.c
        public void h(MusicModel musicModel) {
            if (musicModel != null && !TextUtils.equals(musicModel.musicId, "0")) {
                l.U(this.e, 0);
                try {
                    if (!TextUtils.isEmpty(musicModel.musicIcon)) {
                        this.g.setVisibility(0);
                        GlideUtils.with(this.itemView.getContext()).load(musicModel.musicIcon).transform(new com.xunmeng.pinduoduo.glide.a(this.itemView.getContext(), ScreenUtil.dip2px(1.0f), -1)).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.comment.camera_video.a.e.c.2
                            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                            public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                                c.this.g.setVisibility(8);
                                return false;
                            }

                            @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                            public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                                return false;
                            }
                        }).into(this.f13503a);
                        ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) this.f13503a.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = ScreenUtil.dip2px(21.0f);
                            layoutParams.height = ScreenUtil.dip2px(21.0f);
                            layoutParams.topMargin = ScreenUtil.dip2px(4.0f);
                            this.f13503a.setLayoutParams(layoutParams);
                        }
                    }
                } catch (Exception e) {
                    Logger.e("VideoEditModeAdapter", e);
                }
                this.f13503a.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                this.b.setSingleLine();
                this.b.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                this.b.setMarqueeRepeatLimit(-1);
                this.b.setSelected(true);
                l.O(this.b, musicModel.musicName);
                return;
            }
            l.U(this.e, 8);
            l.O(this.b, ImString.getString((int) R.string.pgc_video_edit_music_music));
            this.f13503a.setImageResource(R.drawable.pdd_res_0x7f0701cb);
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) this.f13503a.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = ScreenUtil.dip2px(29.0f);
                layoutParams2.height = ScreenUtil.dip2px(29.0f);
                layoutParams2.topMargin = ScreenUtil.dip2px(0.0f);
                layoutParams2.bottomMargin = ScreenUtil.dip2px(1.0f);
                this.f13503a.setLayoutParams(layoutParams2);
            }
        }

        public c(View view) {
            super(view);
            this.d = view.findViewById(R.id.pdd_res_0x7f091d1f);
            this.e = (ImageView) view.findViewById(R.id.pdd_res_0x7f090ca6);
            this.f = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f091dab);
            this.g = (FlexibleImageView) view.findViewById(R.id.pdd_res_0x7f091daa);
            GlideUtils.with(view.getContext()).load("https://funimg.pddpic.com/61c5954f-90d5-417a-8071-99c241736cdc.webp").into(this.e);
            view.setOnTouchListener(new View.OnTouchListener() { // from class: com.xunmeng.pinduoduo.comment.camera_video.a.e.c.1
                @Override // android.view.View.OnTouchListener
                public boolean onTouch(View view2, MotionEvent motionEvent) {
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action == 1) {
                            l.T(c.this.d, 4);
                        }
                    } else {
                        l.T(c.this.d, 0);
                    }
                    return false;
                }
            });
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class d extends b {
        @Override // com.xunmeng.pinduoduo.comment.camera_video.a.e.b
        public void c(com.xunmeng.pinduoduo.comment.n.b bVar, int i) {
            this.f13503a.setImageResource(bVar.f13672a);
            l.O(this.b, bVar.b);
        }

        public d(View view) {
            super(view);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: d */
    public b onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i == 1) {
            c cVar = new c(this.g.inflate(R.layout.pdd_res_0x7f0c019d, viewGroup, false));
            this.h.n(cVar);
            return cVar;
        }
        return new d(this.g.inflate(R.layout.pdd_res_0x7f0c019e, viewGroup, false));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static abstract class b extends RecyclerView.ViewHolder {

        /* renamed from: a  reason: collision with root package name */
        ImageView f13503a;
        TextView b;

        public abstract void c(com.xunmeng.pinduoduo.comment.n.b bVar, int i);

        public b(View view) {
            super(view);
            this.f13503a = (ImageView) view.findViewById(R.id.pdd_res_0x7f091da9);
            this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091dad);
        }
    }

    public boolean c() {
        if (this.i > this.l) {
            return true;
        }
        return false;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: e */
    public void onBindViewHolder(b bVar, final int i) {
        bVar.c((com.xunmeng.pinduoduo.comment.n.b) l.y(this.f13501a, i), i);
        bVar.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.comment.camera_video.a.e.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (e.this.b != null) {
                    e.this.b.k((com.xunmeng.pinduoduo.comment.n.b) l.y(e.this.f13501a, i));
                }
            }
        });
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return l.u(this.f13501a);
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return ((com.xunmeng.pinduoduo.comment.n.b) l.y(this.f13501a, i)).d() ? 1 : 0;
    }

    public e(LayoutInflater layoutInflater, int[] iArr, com.xunmeng.pinduoduo.comment.o.a aVar, a aVar2) {
        ArrayList arrayList = new ArrayList();
        this.f13501a = arrayList;
        this.f = new SparseArray<>(6);
        this.j = ScreenUtil.dip2px(47.0f);
        this.k = ScreenUtil.dip2px(53.0f);
        this.l = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(118.0f);
        com.xunmeng.pinduoduo.comment.n.b bVar = new com.xunmeng.pinduoduo.comment.n.b(R.drawable.pdd_res_0x7f0701bf, ImString.getString((int) R.string.app_comment_camera_videoedit_filter), 0);
        this.f.clear();
        this.f.put(bVar.c, bVar);
        com.xunmeng.pinduoduo.comment.n.b bVar2 = new com.xunmeng.pinduoduo.comment.n.b(R.drawable.pdd_res_0x7f0701cb, ImString.getString((int) R.string.pgc_video_edit_music_music), 1);
        this.f.put(bVar2.c, bVar2);
        com.xunmeng.pinduoduo.comment.n.b bVar3 = new com.xunmeng.pinduoduo.comment.n.b(R.drawable.pdd_res_0x7f0701ce, ImString.getString((int) R.string.app_comment_camera_videoedit_sticker), 2);
        this.f.put(bVar3.c, bVar3);
        com.xunmeng.pinduoduo.comment.n.b bVar4 = new com.xunmeng.pinduoduo.comment.n.b(R.drawable.pdd_res_0x7f0701be, ImString.getString((int) R.string.app_comment_camera_videoedit_clip), 3);
        this.f.put(bVar4.c, bVar4);
        com.xunmeng.pinduoduo.comment.n.b bVar5 = new com.xunmeng.pinduoduo.comment.n.b(R.drawable.pdd_res_0x7f0701d0, ImString.getString((int) R.string.app_comment_camera_videoedit_text), 4);
        this.f.put(bVar5.c, bVar5);
        arrayList.clear();
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            com.xunmeng.pinduoduo.comment.n.b bVar6 = this.f.get(l.b(iArr, i));
            this.f13501a.add(bVar6);
            if (bVar6.d()) {
                this.i += this.j;
            } else {
                this.i += this.k;
            }
        }
        this.g = layoutInflater;
        this.b = aVar2;
        this.h = aVar;
    }
}
