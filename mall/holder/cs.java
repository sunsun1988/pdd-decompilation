package com.xunmeng.pinduoduo.mall.holder;

import android.content.Context;
import android.os.Build;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.app_base_ui.widget.StarRatingDsrView;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class cs extends RecyclerView.ViewHolder implements View.OnClickListener, PDDRecyclerView.IRecycleHolder {
    private List<ViewAttrs> A;
    private List<View> B;
    private ImageView C;
    private TextView D;
    private TextView E;
    private TextView F;
    private ImageView G;
    private TextView H;
    private TextView I;
    private TextView J;
    private RelativeLayout K;
    private LinearLayout L;
    private ImageView M;
    private ImageView N;
    private MallCommentInfoEntity.CommentEntity O;
    private com.xunmeng.pinduoduo.mall.a.a P;
    private com.xunmeng.pinduoduo.mall.a.g Q;
    private Context R;
    private StarRatingDsrView S;
    private TextView T;

    /* renamed from: a  reason: collision with root package name */
    public TextView f17720a;
    public TextView b;
    public ViewGroup c;
    public ViewGroup d;
    private LinearLayout j;
    private LinearLayout k;
    private RelativeLayout l;
    private RelativeLayout m;
    private ImageView[] n;
    private ImageView[] o;
    private RelativeLayout p;
    private RelativeLayout q;
    private LinearLayout r;
    private RelativeLayout s;
    private RelativeLayout t;
    private RelativeLayout u;
    private RelativeLayout v;
    private TextView w;
    private TextView x;
    private TextView y;
    private TextView z;

    private void W() {
        int displayWidth = ((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - (ScreenUtil.dip2px(12.0f) * 2)) - (ScreenUtil.dip2px(3.0f) * 2)) / 3;
        com.xunmeng.pinduoduo.mall.c.ae.l(this.j, 0, displayWidth);
        com.xunmeng.pinduoduo.mall.c.ae.l(this.k, 0, displayWidth);
        com.xunmeng.pinduoduo.mall.c.ae.l(this.p, 0, displayWidth);
        com.xunmeng.pinduoduo.mall.c.ae.l(this.q, 0, displayWidth);
        com.xunmeng.pinduoduo.mall.c.ae.l(this.t, displayWidth, displayWidth);
        com.xunmeng.pinduoduo.mall.c.ae.l(this.u, displayWidth, displayWidth);
        for (int i = 0; i < 3; i++) {
            int i2 = (i % 3) * 2;
            View childAt = this.j.getChildAt(i2);
            if (childAt instanceof ImageView) {
                ImageView[] imageViewArr = this.n;
                imageViewArr[i] = (ImageView) childAt;
                com.xunmeng.pinduoduo.mall.c.ae.l(imageViewArr[i], displayWidth, displayWidth);
                childAt.setOnClickListener(this);
            }
            View childAt2 = this.k.getChildAt(i2);
            if (childAt2 instanceof ImageView) {
                ImageView[] imageViewArr2 = this.o;
                imageViewArr2[i] = (ImageView) childAt2;
                com.xunmeng.pinduoduo.mall.c.ae.l(imageViewArr2[i], displayWidth, displayWidth);
                childAt2.setOnClickListener(this);
            }
        }
    }

    private List<String> ac(List<Comment.PicturesEntity> list) {
        LinkedList linkedList = new LinkedList();
        if (list != null && com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 0) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                Comment.PicturesEntity picturesEntity = (Comment.PicturesEntity) V.next();
                if (picturesEntity != null && !TextUtils.isEmpty(picturesEntity.url)) {
                    linkedList.add(picturesEntity.url);
                }
            }
        }
        return linkedList;
    }

    private void ad(View view) {
        int i;
        if (this.O != null && !com.xunmeng.pinduoduo.util.aa.a()) {
            int id = view.getId();
            int u = com.xunmeng.pinduoduo.aop_defensor.l.u(ac(this.O.getCommentPictures()));
            int i2 = 0;
            if (this.O.getCommentVideo() == null) {
                i = 0;
            } else {
                i = 1;
            }
            int i3 = u + i;
            if (id != R.id.pdd_res_0x7f090c72) {
                if (id == R.id.pdd_res_0x7f0909bd) {
                    i2 = i3;
                } else {
                    i2 = Arrays.asList(this.n).indexOf(view);
                    if (i2 < 0) {
                        i2 = i3 + Arrays.asList(this.o).indexOf(view);
                    }
                }
            }
            ae();
            com.xunmeng.pinduoduo.mall.a.g gVar = this.Q;
            if (gVar != null) {
                gVar.a(this.O, this.A, i2);
            }
        }
    }

    private void ae() {
        ImageView[] imageViewArr;
        ImageView[] imageViewArr2;
        this.B.clear();
        this.A.clear();
        for (ImageView imageView : this.n) {
            if (imageView.getVisibility() == 0) {
                this.B.add(imageView);
            }
        }
        for (ImageView imageView2 : this.o) {
            if (imageView2.getVisibility() == 0) {
                this.B.add(imageView2);
            }
        }
        this.A = ViewAttrs.getViewAttrs(this.B);
    }

    public void e(MallCommentInfoEntity.CommentEntity commentEntity) {
        if (commentEntity != null) {
            this.O = commentEntity;
            Z(commentEntity);
            aa(commentEntity);
            X(commentEntity);
            ab(commentEntity);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void f(String str, View view) {
        com.xunmeng.pinduoduo.mall.c.ae.m(this.f17720a, str);
        this.f17720a.setMaxLines(Integer.MAX_VALUE);
        this.c.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void g(String str, View view) {
        com.xunmeng.pinduoduo.mall.c.ae.m(this.b, str);
        this.b.setMaxLines(Integer.MAX_VALUE);
        this.d.setVisibility(8);
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        for (ImageView imageView : this.n) {
            af(imageView);
        }
        for (ImageView imageView2 : this.o) {
            af(imageView2);
        }
    }

    public cs(com.xunmeng.pinduoduo.mall.entity.as asVar) {
        super(asVar.e());
        this.n = new ImageView[3];
        this.o = new ImageView[3];
        this.A = new ArrayList();
        this.B = new ArrayList();
        this.R = asVar.f();
        this.P = asVar.g();
        this.Q = asVar.h();
        U(this.itemView);
        W();
    }

    private void U(View view) {
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091455);
        this.K = relativeLayout;
        relativeLayout.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.ct

            /* renamed from: a  reason: collision with root package name */
            private final cs f17723a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                this.f17723a.i(view2);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17723a = this;
            }
        });
        this.K.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.cu

            /* renamed from: a  reason: collision with root package name */
            private final cs f17724a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f17724a.h(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17724a = this;
            }
        });
        this.j = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090504);
        this.k = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0904ff);
        this.l = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f090503);
        this.m = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0904fe);
        this.p = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913c2);
        this.q = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913af);
        this.r = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f0902bc);
        this.t = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091429);
        this.u = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913b0);
        this.w = (TextView) view.findViewById(R.id.pdd_res_0x7f091c03);
        this.x = (TextView) view.findViewById(R.id.pdd_res_0x7f091721);
        this.y = (TextView) view.findViewById(R.id.pdd_res_0x7f0902be);
        this.C = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.D = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.E = (TextView) view.findViewById(R.id.pdd_res_0x7f091811);
        this.F = (TextView) view.findViewById(R.id.tv_date);
        this.f17720a = (TextView) view.findViewById(R.id.pdd_res_0x7f0917a9);
        this.s = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913ba);
        this.b = (TextView) view.findViewById(R.id.pdd_res_0x7f091720);
        this.v = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913ae);
        this.z = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ce);
        this.G = (ImageView) view.findViewById(R.id.pdd_res_0x7f090abe);
        this.H = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        this.I = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0e);
        this.J = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c5);
        this.c = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d71);
        this.d = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d67);
        this.M = (ImageView) view.findViewById(R.id.pdd_res_0x7f090c72);
        this.N = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909bd);
        this.M.setOnClickListener(this);
        this.N.setOnClickListener(this);
        this.L = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090f6f);
        this.S = (StarRatingDsrView) view.findViewById(R.id.pdd_res_0x7f090c1d);
        this.T = (TextView) view.findViewById(R.id.pdd_res_0x7f091bad);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V */
    public void i(View view) {
        MallCommentInfoEntity.CommentEntity commentEntity;
        MallCommentInfoEntity.GoodsEntity goodsInfo;
        int i;
        Object tag = view.getTag();
        if ((tag instanceof MallCommentInfoEntity.CommentEntity) && (goodsInfo = (commentEntity = (MallCommentInfoEntity.CommentEntity) tag).getGoodsInfo()) != null) {
            String goodsUrl = goodsInfo.getGoodsUrl();
            if (this.Q != null && !TextUtils.isEmpty(goodsUrl)) {
                this.Q.b(goodsUrl);
            }
            boolean z = !TextUtils.isEmpty(commentEntity.getReviewId());
            EventTrackSafetyUtils.Builder with = NewEventTrackerUtils.with(this.R);
            if (z) {
                i = 4329598;
            } else {
                i = 4329597;
            }
            with.pageElSn(i).append("goods_id", goodsInfo.getGoodsId()).impr().track();
        }
    }

    private void X(MallCommentInfoEntity.CommentEntity commentEntity) {
        List<MallCommentInfoEntity.AppendEntity> appendList = commentEntity.getAppendList();
        if (appendList != null && !appendList.isEmpty()) {
            this.r.setVisibility(0);
            MallCommentInfoEntity.AppendEntity appendEntity = (MallCommentInfoEntity.AppendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(appendList, 0);
            if (appendEntity == null) {
                return;
            }
            final String appendComment = appendEntity.getAppendComment();
            if (TextUtils.isEmpty(appendComment)) {
                this.v.setVisibility(8);
            } else {
                this.v.setVisibility(0);
                com.xunmeng.pinduoduo.mall.c.ae.m(this.b, appendComment);
            }
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.y, appendEntity.getTimeText());
            Y(appendEntity.getAppendPictures(), appendEntity.getAppendVideo(), this.m, this.o, this.q, this.u, this.x);
            this.d.setOnClickListener(new View.OnClickListener(this, appendComment) { // from class: com.xunmeng.pinduoduo.mall.holder.cv

                /* renamed from: a  reason: collision with root package name */
                private final cs f17725a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17725a.g(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17725a = this;
                    this.b = appendComment;
                }
            });
            this.d.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.mall.holder.cs.1
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    cs.this.d.getViewTreeObserver().removeOnPreDrawListener(this);
                    if (cs.this.b.getLineCount() > 3) {
                        cs.this.d.setVisibility(0);
                        cs.this.b.setMaxLines(3);
                        return true;
                    }
                    cs.this.d.setVisibility(8);
                    return true;
                }
            });
            return;
        }
        this.r.setVisibility(8);
    }

    private void Y(List<Comment.PicturesEntity> list, Comment.VideoEntity videoEntity, RelativeLayout relativeLayout, ImageView[] imageViewArr, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView) {
        boolean z;
        List<String> ac = ac(list);
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(ac);
        if (u == 0 && (videoEntity == null || TextUtils.isEmpty(videoEntity.getCoverImageUrl()))) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            relativeLayout.setVisibility(8);
        } else if (videoEntity == null) {
            relativeLayout2.setVisibility(8);
            relativeLayout3.setVisibility(8);
            if (u > 3) {
                relativeLayout2.setVisibility(0);
                textView.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.format(R.string.app_mall_comment_more_picture_hint, String.valueOf(u)));
            } else {
                textView.setVisibility(8);
            }
            relativeLayout.setVisibility(0);
            for (int i = 0; i < imageViewArr.length; i++) {
                if (i < u) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i], 0);
                    GlideUtils.with(this.itemView.getContext()).placeHolder(R.drawable.pdd_res_0x7f07027e).load(com.xunmeng.pinduoduo.aop_defensor.l.y(ac, i)).build().into(imageViewArr[i]);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i], 8);
                }
            }
        } else {
            relativeLayout2.setVisibility(0);
            if (com.xunmeng.pinduoduo.mall.c.i.a()) {
                relativeLayout3.setVisibility(0);
            } else {
                relativeLayout3.setVisibility(8);
            }
            if (u > 2) {
                textView.setVisibility(0);
                com.xunmeng.pinduoduo.aop_defensor.l.O(textView, ImString.format(R.string.app_mall_comment_more_picture_hint, String.valueOf(u + 1)));
            } else {
                textView.setVisibility(8);
            }
            relativeLayout.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[0], 0);
            if (!TextUtils.isEmpty(videoEntity.getCoverImageUrl())) {
                GlideUtils.with(this.itemView.getContext()).placeHolder(R.drawable.pdd_res_0x7f07027e).load(videoEntity.getCoverImageUrl()).isWebp(true).width(360).build().into(imageViewArr[0]);
            }
            for (int i2 = 1; i2 < imageViewArr.length; i2++) {
                int i3 = i2 - 1;
                if (i3 < u) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i2], 0);
                    GlideUtils.with(this.itemView.getContext()).placeHolder(R.drawable.pdd_res_0x7f07027e).load(com.xunmeng.pinduoduo.aop_defensor.l.y(ac, i3)).isWebp(true).width(360).build().into(imageViewArr[i2]);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i2], 8);
                }
            }
        }
    }

    private void Z(MallCommentInfoEntity.CommentEntity commentEntity) {
        int i;
        if (!TextUtils.isEmpty(commentEntity.getAvatar())) {
            GlideUtils.with(this.itemView.getContext()).load(commentEntity.getAvatar()).placeHolder(R.drawable.pdd_res_0x7f0704a5).error(R.drawable.pdd_res_0x7f0704a5).build().into(this.C);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.D, commentEntity.getName());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.E, commentEntity.getTitleDesc());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.F, commentEntity.getTime());
        boolean z = !TextUtils.isEmpty(commentEntity.getSpecs());
        TextView textView = this.z;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.z, commentEntity.getSpecs());
        if (commentEntity.getComprehensiveDsr() > 0 && !TextUtils.isEmpty(commentEntity.getComprehensiveTitle())) {
            this.L.setVisibility(0);
            this.S.a(commentEntity.getComprehensiveDsr());
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.T, commentEntity.getComprehensiveTitle());
        }
    }

    private void aa(MallCommentInfoEntity.CommentEntity commentEntity) {
        final String comment = commentEntity.getComment();
        if (!TextUtils.isEmpty(comment)) {
            this.s.setVisibility(0);
            this.f17720a.setMaxLines(3);
            this.c.setOnClickListener(new View.OnClickListener(this, comment) { // from class: com.xunmeng.pinduoduo.mall.holder.cw

                /* renamed from: a  reason: collision with root package name */
                private final cs f17726a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17726a.f(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17726a = this;
                    this.b = comment;
                }
            });
            this.c.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.mall.holder.cs.2
                @Override // android.view.ViewTreeObserver.OnPreDrawListener
                public boolean onPreDraw() {
                    cs.this.c.getViewTreeObserver().removeOnPreDrawListener(this);
                    if (cs.this.f17720a.getLineCount() > 3) {
                        cs.this.c.setVisibility(0);
                        cs.this.f17720a.setMaxLines(3);
                        return true;
                    }
                    cs.this.c.setVisibility(8);
                    return true;
                }
            });
            com.xunmeng.pinduoduo.mall.c.ae.m(this.f17720a, comment);
        } else {
            this.s.setVisibility(8);
        }
        Y(commentEntity.getCommentPictures(), commentEntity.getCommentVideo(), this.l, this.n, this.p, this.t, this.w);
    }

    private void ab(MallCommentInfoEntity.CommentEntity commentEntity) {
        String str;
        MallCommentInfoEntity.GoodsEntity goodsInfo = commentEntity.getGoodsInfo();
        if (goodsInfo == null) {
            this.K.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(goodsInfo.getPicUrl())) {
            GlideUtils.with(this.itemView.getContext()).load(goodsInfo.getPicUrl()).build().into(this.G);
        }
        this.K.setTag(commentEntity);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.H, goodsInfo.getGoodsName());
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.I, goodsInfo.getSalesTip());
        TextView textView = this.H;
        if (goodsInfo.isOnSale()) {
            str = "#58595b";
        } else {
            str = "#9c9c9c";
        }
        textView.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.J, com.xunmeng.pinduoduo.mall.c.ae.c(goodsInfo.getPrice(), 12.0f, 6.0f, 16.0f));
        this.J.getPaint().setFakeBoldText(true);
    }

    private void af(ImageView imageView) {
        if (imageView.getVisibility() == 0 && ((View) imageView.getParent()).getVisibility() == 0) {
            GlideUtils.clear(imageView);
            imageView.setImageDrawable(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean h(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (Build.VERSION.SDK_INT >= 19) {
            PLog.logD("MallCommentItemHolder", "itemView Action Event" + MotionEvent.actionToString(action), "0");
        }
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.K.setBackgroundResource(R.drawable.pdd_res_0x7f070277);
                return false;
            }
            return false;
        }
        this.K.setBackgroundResource(R.drawable.pdd_res_0x7f070278);
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        ad(view);
    }
}
