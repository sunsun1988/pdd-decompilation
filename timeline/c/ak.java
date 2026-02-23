package com.xunmeng.pinduoduo.timeline.c;

import android.support.v4.util.Pair;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import com.xunmeng.pinduoduo.ui.widget.RatioRoundedImageView;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class ak extends RecyclerView.Adapter<a> {
    private static final boolean d = com.xunmeng.pinduoduo.timeline.b.ap.ar();
    private Review.ReviewVideo e;
    private final List<ReviewPicInfo> f = new ArrayList();
    private final View.OnClickListener g;

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a extends RecyclerView.ViewHolder {
        private final RatioRoundedImageView c;
        private final ImageView d;

        private void e(String str, int i, int i2, int i3, boolean z) {
            Pair<Integer, Integer> g;
            if (i3 == 1) {
                if (z) {
                    g = com.xunmeng.pinduoduo.social.common.util.as.d(i, i2, 0.6f);
                } else {
                    g = com.xunmeng.pinduoduo.social.common.util.as.g(i, i2, 0.6f);
                }
                if (g.first != null && g.second != null) {
                    ViewGroup.LayoutParams layoutParams = this.itemView.getLayoutParams();
                    layoutParams.width = com.xunmeng.pinduoduo.aop_defensor.p.b(g.first);
                    layoutParams.height = com.xunmeng.pinduoduo.aop_defensor.p.b(g.second);
                    this.itemView.setLayoutParams(layoutParams);
                    this.c.setRatio((com.xunmeng.pinduoduo.aop_defensor.p.b(g.second) * 1.0f) / com.xunmeng.pinduoduo.aop_defensor.p.b(g.first));
                }
            } else {
                ViewGroup.LayoutParams layoutParams2 = this.itemView.getLayoutParams();
                layoutParams2.width = -1;
                layoutParams2.height = -2;
                this.itemView.setLayoutParams(layoutParams2);
                this.c.setRatio(1.0f);
            }
            int i4 = 8;
            if (!TextUtils.isEmpty(str)) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 0);
                ImageView imageView = this.d;
                if (z) {
                    i4 = 0;
                }
                com.xunmeng.pinduoduo.aop_defensor.l.U(imageView, i4);
                com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).centerCrop().into(this.c);
                return;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.itemView, 8);
        }

        public void a(Review.ReviewVideo reviewVideo, int i) {
            String str;
            int i2;
            int i3;
            if (reviewVideo != null) {
                str = reviewVideo.getCoverImageUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            String str2 = str;
            if (reviewVideo != null) {
                i2 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(reviewVideo.getCoverImageWidth());
            } else {
                i2 = 0;
            }
            if (reviewVideo != null) {
                i3 = com.xunmeng.pinduoduo.basekit.commonutil.b.a(reviewVideo.getCoverImageHeight());
            } else {
                i3 = 0;
            }
            e(str2, i2, i3, i, true);
        }

        public void b(ReviewPicInfo reviewPicInfo, int i) {
            String str;
            int i2;
            int i3;
            if (reviewPicInfo != null) {
                str = reviewPicInfo.getUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            String str2 = str;
            if (reviewPicInfo != null) {
                i2 = reviewPicInfo.getWidth();
            } else {
                i2 = 0;
            }
            if (reviewPicInfo != null) {
                i3 = reviewPicInfo.getHeight();
            } else {
                i3 = 0;
            }
            e(str2, i2, i3, i, false);
        }

        public a(View view, View.OnClickListener onClickListener) {
            super(view);
            this.c = (RatioRoundedImageView) view.findViewById(R.id.pdd_res_0x7f09138f);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b93);
            view.setOnClickListener(onClickListener);
        }
    }

    public void a(Review.ReviewVideo reviewVideo, List<ReviewPicInfo> list) {
        this.e = reviewVideo;
        this.f.clear();
        this.f.addAll(list);
        notifyDataSetChanged();
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: c */
    public void onBindViewHolder(a aVar, int i) {
        Review.ReviewVideo reviewVideo = this.e;
        if (reviewVideo != null && i == 0) {
            aVar.a(reviewVideo, getItemCount());
            return;
        }
        if (reviewVideo != null) {
            i--;
        }
        if (i >= 0 && i < com.xunmeng.pinduoduo.aop_defensor.l.u(this.f)) {
            aVar.b((ReviewPicInfo) com.xunmeng.pinduoduo.aop_defensor.l.y(this.f, i), getItemCount());
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i;
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(this.f);
        if (this.e != null) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = u + i;
        if (d) {
            return Math.min(i2, 3);
        }
        return i2;
    }

    public ak(View.OnClickListener onClickListener) {
        this.g = onClickListener;
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c066c, viewGroup, false), this.g);
    }
}
