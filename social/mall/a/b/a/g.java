package com.xunmeng.pinduoduo.social.mall.a.b.a;

import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.makeramen.roundedimageview.RoundedImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.social.common.entity.Review;
import com.xunmeng.pinduoduo.social.common.entity.ReviewPicInfo;
import java.util.ArrayList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class g extends RecyclerView.Adapter<a> {
    private static final boolean d = com.xunmeng.pinduoduo.social.mall.c.a.m();
    private Review.ReviewVideo e;
    private final List<ReviewPicInfo> f = new ArrayList(0);

    /* JADX INFO: Access modifiers changed from: protected */
    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a extends RecyclerView.ViewHolder {
        private final RoundedImageView c;
        private final ImageView d;

        public void a(Review.ReviewVideo reviewVideo) {
            String str;
            if (reviewVideo != null) {
                str = reviewVideo.getCoverImageUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            e(str, true);
        }

        public void b(ReviewPicInfo reviewPicInfo) {
            String str;
            if (reviewPicInfo != null) {
                str = reviewPicInfo.getUrl();
            } else {
                str = com.pushsdk.a.d;
            }
            e(str, false);
        }

        public a(View view) {
            super(view);
            this.c = (RoundedImageView) view.findViewById(R.id.pdd_res_0x7f09138f);
            this.d = (ImageView) view.findViewById(R.id.pdd_res_0x7f090b93);
        }

        private void e(String str, boolean z) {
            int i = 8;
            if (!TextUtils.isEmpty(str)) {
                l.T(this.itemView, 0);
                com.xunmeng.pinduoduo.social.common.util.e.a(this.itemView.getContext()).load(str).imageCDNParams(GlideUtils.ImageCDNParams.HALF_SCREEN).centerCrop().into(this.c);
                ImageView imageView = this.d;
                if (z) {
                    i = 0;
                }
                l.U(imageView, i);
                return;
            }
            l.T(this.itemView, 8);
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
            aVar.a(reviewVideo);
            return;
        }
        if (reviewVideo != null) {
            i--;
        }
        if (i >= 0 && i < l.u(this.f)) {
            aVar.b((ReviewPicInfo) l.y(this.f, i));
        }
    }

    @Override // android.support.v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        int i;
        int u = l.u(this.f);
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

    @Override // android.support.v7.widget.RecyclerView.Adapter
    /* renamed from: b */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new a(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c0599, viewGroup, false));
    }
}
