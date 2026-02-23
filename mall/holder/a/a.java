package com.xunmeng.pinduoduo.mall.holder.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.b.a.a;
import com.xunmeng.pinduoduo.mall.c.ae;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.holder.cb;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import java.util.Arrays;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a extends RecyclerView.ViewHolder implements View.OnClickListener {
    private static final int f = ((ScreenUtil.getDisplayWidth() - (ScreenUtil.dip2px(12.0f) * 2)) - (ScreenUtil.dip2px(3.0f) * 2)) / 3;

    /* renamed from: a  reason: collision with root package name */
    public TextView f17647a;
    public ViewGroup b;
    private Context e;
    private LinearLayout g;
    private LinearLayout h;
    private RelativeLayout i;
    private RelativeLayout j;
    private RelativeLayout k;
    private RelativeLayout l;
    private TextView m;
    private TextView n;
    private String o;
    private ImageView[] p;
    private MallCommentInfoEntity.CommentEntity q;
    private MallCommentInfoEntity.AppendEntity r;
    private a.InterfaceC0722a s;
    private ICommentTrack t;
    private int u;

    private void v() {
        this.k = (RelativeLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0913b0);
        this.j = (RelativeLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0913af);
        this.i = (RelativeLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0904fe);
        this.m = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091721);
        this.n = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f0902be);
        this.f17647a = (TextView) this.itemView.findViewById(R.id.pdd_res_0x7f091720);
        this.l = (RelativeLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0913ae);
        this.h = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0904ff);
        this.b = (ViewGroup) this.itemView.findViewById(R.id.pdd_res_0x7f091d67);
        this.g = (LinearLayout) this.itemView.findViewById(R.id.pdd_res_0x7f0902bc);
        ((ImageView) this.itemView.findViewById(R.id.pdd_res_0x7f0909bd)).setOnClickListener(this);
        w();
    }

    private void w() {
        LinearLayout linearLayout = this.h;
        int i = f;
        ae.l(linearLayout, 0, i);
        ae.l(this.j, 0, i);
        ae.l(this.k, i, i);
        for (int i2 = 0; i2 < 3; i2++) {
            View childAt = this.h.getChildAt((i2 % 3) * 2);
            if (childAt instanceof ImageView) {
                ImageView[] imageViewArr = this.p;
                imageViewArr[i2] = (ImageView) childAt;
                ImageView imageView = imageViewArr[i2];
                int i3 = f;
                ae.l(imageView, i3, i3);
                childAt.setOnClickListener(this);
            }
        }
    }

    private void x(MallCommentInfoEntity.AppendEntity appendEntity) {
        this.g.setVisibility(0);
        this.b.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.a.b

            /* renamed from: a  reason: collision with root package name */
            private final a f17649a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17649a.d(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17649a = this;
            }
        });
        this.b.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.mall.holder.a.a.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                a.this.b.getViewTreeObserver().removeOnPreDrawListener(this);
                if (a.this.f17647a.getLineCount() > 3) {
                    a.this.b.setVisibility(0);
                    a.this.f17647a.setMaxLines(3);
                    return true;
                }
                a.this.b.setVisibility(8);
                return true;
            }
        });
        if (appendEntity == null) {
            return;
        }
        String appendComment = appendEntity.getAppendComment();
        this.o = appendComment;
        if (TextUtils.isEmpty(appendComment) && l.u(appendEntity.getAppendPictures()) == 0 && appendEntity.getAppendVideo() == null) {
            this.o = appendEntity.getEmptyCommentText();
        }
        if (TextUtils.isEmpty(this.o)) {
            this.l.setVisibility(8);
        } else {
            this.l.setVisibility(0);
            ae.m(this.f17647a, this.o);
        }
        l.O(this.n, appendEntity.getTimeText());
        cb.q(this.e, appendEntity.getAppendPictures(), appendEntity.getAppendVideo(), this.i, this.p, this.j, this.k, this.m);
    }

    private void y() {
        Comment.VideoEntity videoEntity;
        String extraParams;
        MallCommentInfoEntity.AppendEntity appendEntity = this.r;
        if (appendEntity != null) {
            videoEntity = appendEntity.getAppendVideo();
        } else {
            videoEntity = null;
        }
        if (videoEntity != null) {
            EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.e).pageElSn(4147665);
            ICommentTrack iCommentTrack = this.t;
            if (iCommentTrack == null) {
                extraParams = com.pushsdk.a.d;
            } else {
                extraParams = iCommentTrack.getExtraParams();
            }
            pageElSn.append("exps", extraParams).append("review_video_url", videoEntity.getUrl()).append("review_id", this.q.getReviewId()).append("pgc_id", this.q.getPgcId()).append("review_type", 2).click().track();
        }
    }

    public void c(MallCommentInfoEntity.AppendEntity appendEntity, int i) {
        this.r = appendEntity;
        this.u = i;
        x(appendEntity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void d(View view) {
        ae.m(this.f17647a, this.o);
        this.f17647a.setMaxLines(Integer.MAX_VALUE);
        this.b.setVisibility(8);
    }

    public a(View view, ICommentTrack iCommentTrack, MallCommentInfoEntity.CommentEntity commentEntity, a.InterfaceC0722a interfaceC0722a) {
        super(view);
        this.p = new ImageView[3];
        this.e = view.getContext();
        this.t = iCommentTrack;
        this.q = commentEntity;
        this.s = interfaceC0722a;
        v();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int indexOf;
        if (view.getId() == R.id.pdd_res_0x7f0909bd) {
            indexOf = 0;
            y();
        } else {
            indexOf = Arrays.asList(this.p).indexOf(view);
            if (indexOf == 0) {
                y();
            }
        }
        Map<String, String> b = this.s.b();
        l.I(b, "page_el_sn", "1204946");
        l.I(b, "op", EventStat.Op.CLICK.value());
        EventTrackSafetyUtils.trackEvent(this.itemView.getContext(), (IEvent) null, b);
        this.s.a(this.u, indexOf);
    }
}
