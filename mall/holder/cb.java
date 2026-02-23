package com.xunmeng.pinduoduo.mall.holder;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.entity.ForwardProps;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.airbnb.lottie.LottieAnimationView;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.google.gson.JsonElement;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;
import com.xunmeng.pinduoduo.app_base_ui.widget.IconView;
import com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.JSONFormatUtils;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.mall.MallFragment;
import com.xunmeng.pinduoduo.mall.b.a.a;
import com.xunmeng.pinduoduo.mall.entity.Comment;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.entity.ai;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableManager;
import com.xunmeng.pinduoduo.util.impr.ChildRecyclerViewTrackableStateManager;
import com.xunmeng.pinduoduo.util.impr.ImpressionTracker;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class cb extends RecyclerView.ViewHolder implements View.OnClickListener, com.xunmeng.pinduoduo.ac.a.a, PDDRecyclerView.IRecycleHolder, com.xunmeng.pinduoduo.mall.comment.s {
    private static final int G = ScreenUtil.dip2px(1.0f);
    private static final int H = ScreenUtil.dip2px(2.0f);
    private static final int I = ScreenUtil.dip2px(4.0f);
    private static final int J = ScreenUtil.dip2px(80.0f);
    private static final int K = com.xunmeng.pinduoduo.mall.c.ac.b("#e02e24");
    private static final int L = ScreenUtil.getDisplayWidth() - ScreenUtil.dip2px(62.0f);
    private String M;
    private String N;
    private String O;
    private com.xunmeng.pinduoduo.mall.b.a P;
    private LinearLayout Q;
    private LinearLayout R;
    private RelativeLayout S;
    private ImageView[] T;
    private RelativeLayout U;
    private RelativeLayout V;
    private TextView W;
    private TextView X;
    private TextView Y;
    private IconView Z;
    private boolean aA;
    private boolean aB;
    private String aC;
    private com.xunmeng.pinduoduo.mall.comment.t aD;
    private com.xunmeng.pinduoduo.mall.a.a aE;
    private String aF;
    private RecyclerView aG;
    private WeakReference<PDDFragment> aH;
    private View.OnClickListener aI;
    private a.InterfaceC0722a aJ;
    private RecyclerView aa;
    private String ab;
    private List<ViewAttrs> ac;
    private List<View> ad;
    private List<TextView> ae;
    private ImageView af;
    private LinearLayout ag;
    private TextView ah;
    private LinearLayout ai;
    private ImageView aj;
    private TextView ak;
    private TextView al;
    private TextView am;
    private TextView an;
    private ViewGroup ao;
    private TextView ap;
    private IconSVGView aq;
    private RelativeLayout ar;
    private TextView as;
    private LottieAnimationView at;
    private IconSVGView au;
    private TextView av;
    private IconSVGView aw;
    private LinearLayout ax;
    private TextView ay;
    private ICommentTrack az;
    public int b;
    public int c;
    public String d;
    public MallCommentInfoEntity.CommentEntity e;
    public TextView f;
    public com.xunmeng.pinduoduo.mall.b.a.a g;
    public Context h;
    public ViewGroup i;
    public boolean j;
    public int k;
    public WeakReference<Bitmap> l;
    public final boolean m;

    private MallCommentInfoEntity.AppendEntity aP(MallCommentInfoEntity.CommentEntity commentEntity) {
        List<MallCommentInfoEntity.AppendEntity> appendList;
        if (commentEntity == null || (appendList = commentEntity.getAppendList()) == null || com.xunmeng.pinduoduo.aop_defensor.l.u(appendList) == 0) {
            return null;
        }
        return (MallCommentInfoEntity.AppendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(appendList, 0);
    }

    private void aL() {
        int displayWidth = ((ScreenUtil.getDisplayWidth(this.itemView.getContext()) - (ScreenUtil.dip2px(12.0f) * 2)) - (ScreenUtil.dip2px(3.0f) * 2)) / 3;
        com.xunmeng.pinduoduo.mall.c.ae.l(this.Q, 0, displayWidth);
        com.xunmeng.pinduoduo.mall.c.ae.l(this.U, 0, displayWidth);
        com.xunmeng.pinduoduo.mall.c.ae.l(this.V, displayWidth, displayWidth);
        for (int i = 0; i < 3; i++) {
            View childAt = this.Q.getChildAt((i % 3) * 2);
            if (childAt instanceof ImageView) {
                ImageView[] imageViewArr = this.T;
                imageViewArr[i] = (ImageView) childAt;
                com.xunmeng.pinduoduo.mall.c.ae.l(imageViewArr[i], displayWidth, displayWidth);
                childAt.setOnClickListener(this);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: aM */
    public void F() {
        String a2 = com.xunmeng.pinduoduo.mall.t.a.a("com.xunmeng.pinduoduo.native.config", "review_list_fav_animation.json");
        if (!TextUtils.isEmpty(a2)) {
            try {
                this.at.setAnimationFromJson(a2, null);
                this.aA = true;
                return;
            } catch (Exception unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073Uj", "0");
                this.aA = false;
                return;
            }
        }
        Logger.logE(com.pushsdk.a.d, "\u0005\u00073UL", "0");
        this.aA = false;
    }

    private void aO(boolean z) {
        this.R.setVisibility(0);
        if (!z) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, ImString.get(R.string.app_mall_fold_more_add_comment));
            this.Z.setText("\ue61a");
            this.e.setShowMoreAddComment(true);
            return;
        }
        this.e.setShowMoreAddComment(false);
        this.Z.setText("\ue616");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.Y, ImString.format(R.string.app_mall_has_more_add_comment, Integer.valueOf(this.e.getAppendNum())));
    }

    private void aR(MallCommentInfoEntity.CommentEntity commentEntity, int i) {
        commentEntity.setProcessedName(com.xunmeng.pinduoduo.mall.c.ae.n(this.ah, commentEntity.getName(), i));
    }

    private void aV(int i) {
        this.e.setReviewCount(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ay, com.xunmeng.pinduoduo.mall.c.ae.g(i));
    }

    private void aW(MallCommentInfoEntity.CommentEntity commentEntity, boolean z) {
        String extraParams;
        int i;
        if (commentEntity == null) {
            return;
        }
        Comment.VideoEntity videoEntity = null;
        if (z) {
            MallCommentInfoEntity.AppendEntity aP = aP(commentEntity);
            if (aP != null) {
                videoEntity = aP.getAppendVideo();
            }
        } else {
            videoEntity = commentEntity.getCommentVideo();
        }
        if (videoEntity != null) {
            EventTrackSafetyUtils.Builder pageElSn = NewEventTrackerUtils.with(this.h).pageElSn(4147665);
            ICommentTrack iCommentTrack = this.az;
            if (iCommentTrack == null) {
                extraParams = com.pushsdk.a.d;
            } else {
                extraParams = iCommentTrack.getExtraParams();
            }
            EventTrackSafetyUtils.Builder append = pageElSn.append("exps", extraParams).append("review_video_url", videoEntity.getUrl()).append("review_id", commentEntity.getReviewId()).append("pgc_id", commentEntity.getPgcId());
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            append.append("review_type", i).click().track();
        }
    }

    private void aX() {
        ImageView[] imageViewArr;
        this.ad.clear();
        this.ac.clear();
        for (ImageView imageView : this.T) {
            if (imageView.getVisibility() == 0) {
                this.ad.add(imageView);
            }
        }
        this.ac = ViewAttrs.getViewAttrs(this.ad);
    }

    private List<MallCommentInfoEntity.CommentEntity> aY() {
        ArrayList arrayList = new ArrayList();
        com.xunmeng.pinduoduo.mall.b.a aVar = this.P;
        if (aVar != null) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.d());
            while (V.hasNext()) {
                MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) V.next();
                if (commentEntity != null && !com.xunmeng.pinduoduo.mall.c.ad.b(commentEntity, false).isEmpty()) {
                    arrayList.add(commentEntity);
                }
            }
        }
        return arrayList;
    }

    private void be() {
        this.ai.removeAllViews();
        if (this.ae == null) {
            this.ae = new ArrayList();
            for (int i = 0; i < 4; i++) {
                TextView textView = new TextView(this.itemView.getContext());
                textView.setTextSize(12.0f);
                textView.setBackgroundResource(R.drawable.pdd_res_0x7f07027c);
                textView.setGravity(17);
                textView.setSingleLine();
                textView.setIncludeFontPadding(false);
                textView.setTextColor(K);
                int i2 = H;
                int i3 = G;
                textView.setPadding(i2, i3, i2, i3);
                this.ae.add(textView);
            }
            return;
        }
        for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(this.ae); i4++) {
            TextView textView2 = (TextView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ae, i4);
            if (textView2 != null) {
                textView2.setOnClickListener(null);
                if (textView2.getParent() instanceof ViewGroup) {
                    ((ViewGroup) textView2.getParent()).removeView(textView2);
                }
            }
        }
    }

    public static void q(Context context, List<Comment.PicturesEntity> list, Comment.VideoEntity videoEntity, RelativeLayout relativeLayout, ImageView[] imageViewArr, RelativeLayout relativeLayout2, RelativeLayout relativeLayout3, TextView textView) {
        List<String> r = r(list);
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(r);
        PLog.logI("MallCommentItemHolder", "loadImageAndVideo() pictureSize " + u, "0");
        if (u == 0 && (videoEntity == null || TextUtils.isEmpty(videoEntity.getCoverImageUrl()))) {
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
                if (i >= u) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i], 8);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i], 0);
                    GlideUtils.with(context).placeHolder(R.drawable.pdd_res_0x7f07027e).load(com.xunmeng.pinduoduo.aop_defensor.l.y(r, i)).build().into(imageViewArr[i]);
                }
            }
        } else {
            PLog.logI("MallCommentItemHolder", "loadImageAndVideo() commentVideo.getCoverImageUrl() " + videoEntity.getCoverImageUrl(), "0");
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
                GlideUtils.with(context).placeHolder(R.drawable.pdd_res_0x7f07027e).load(videoEntity.getCoverImageUrl()).isWebp(true).width(360).build().into(imageViewArr[0]);
            }
            for (int i2 = 1; i2 < imageViewArr.length; i2++) {
                int i3 = i2 - 1;
                if (i3 >= u) {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i2], 8);
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.U(imageViewArr[i2], 0);
                    GlideUtils.with(context).placeHolder(R.drawable.pdd_res_0x7f07027e).load(com.xunmeng.pinduoduo.aop_defensor.l.y(r, i3)).isWebp(true).width(360).build().into(imageViewArr[i2]);
                }
            }
        }
    }

    public static List<String> r(List<Comment.PicturesEntity> list) {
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

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void A(JSONObject jSONObject) {
        if (jSONObject != null) {
            aV(jSONObject.optInt("reply_count", 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void B(CharSequence charSequence, MallCommentInfoEntity.CommentEntity commentEntity) {
        if (charSequence == null) {
            return;
        }
        if (this.am.getPaint().measureText(charSequence, 0, com.xunmeng.pinduoduo.aop_defensor.l.t(charSequence)) > this.am.getMeasuredWidth() + 2) {
            commentEntity.enableTrackTag = false;
            this.am.setVisibility(8);
            return;
        }
        commentEntity.enableTrackTag = true;
        this.am.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void C(View view) {
        com.xunmeng.pinduoduo.mall.c.ae.m(this.f, this.ab);
        this.f.setMaxLines(Integer.MAX_VALUE);
        this.i.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void D(MallCommentInfoEntity.CommentEntity commentEntity, View view) {
        com.xunmeng.pinduoduo.mall.b.a aVar = this.P;
        if (aVar != null) {
            aVar.e(commentEntity, this.b);
        }
    }

    public void n(MallCommentInfoEntity.CommentEntity commentEntity, int i, int i2, String str) {
        this.c = i;
        o(commentEntity, i2, str);
    }

    public void o(MallCommentInfoEntity.CommentEntity commentEntity, int i, String str) {
        if (commentEntity == null) {
            return;
        }
        this.k = 0;
        TextView textView = this.as;
        if (textView != null) {
            textView.setVisibility(8);
        }
        boolean z = this.j;
        if (z) {
            this.j = !z;
        }
        this.aF = str;
        this.b = i;
        this.e = commentEntity;
        this.aB = false;
        this.aC = com.pushsdk.a.d;
        aN(commentEntity);
        q(this.h, commentEntity.getCommentPictures(), commentEntity.getCommentVideo(), this.S, this.T, this.U, this.V, this.W);
        aQ(commentEntity);
        aS(commentEntity);
        aT(commentEntity);
        aU(commentEntity);
        com.xunmeng.pinduoduo.mall.a.a aVar = this.aE;
        if (aVar != null) {
            aVar.e(com.xunmeng.pinduoduo.mall.c.a.b(this.e), com.xunmeng.pinduoduo.mall.c.a.a(this.e), true);
            this.aE.f(com.xunmeng.pinduoduo.mall.c.a.b(this.e), com.xunmeng.pinduoduo.mall.c.a.a(this.e), true);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i;
        MallCommentInfoEntity.AppendEntity aP;
        if (this.e != null && !com.xunmeng.pinduoduo.util.aa.a()) {
            int id = view.getId();
            int i2 = 0;
            if (id == R.id.pdd_res_0x7f09050b) {
                this.aD.b(view.getContext(), this.e, this.N);
                com.xunmeng.pinduoduo.mall.a.a aVar = this.aE;
                if (aVar != null) {
                    aVar.e(com.xunmeng.pinduoduo.mall.c.a.b(this.e), com.xunmeng.pinduoduo.mall.c.a.a(this.e), false);
                    return;
                }
                return;
            }
            String str = com.pushsdk.a.d;
            if (id == R.id.pdd_res_0x7f090e68) {
                if (this.e.isShowMoreAddComment()) {
                    com.xunmeng.pinduoduo.mall.b.a.a aVar2 = this.g;
                    MallCommentInfoEntity.CommentEntity commentEntity = this.e;
                    aVar2.a(commentEntity, aP(commentEntity), null);
                    aO(true);
                    PDDFragment u = u();
                    if (u != null) {
                        NewEventTrackerUtils.with(u).pageElSn(5444169).append(s()).click().track();
                    }
                } else if (!this.e.isShowMoreAddComment() && com.xunmeng.pinduoduo.aop_defensor.l.u(this.e.getAppendEntityList()) > 0) {
                    aO(false);
                    com.xunmeng.pinduoduo.mall.b.a.a aVar3 = this.g;
                    MallCommentInfoEntity.CommentEntity commentEntity2 = this.e;
                    aVar3.a(commentEntity2, aP(commentEntity2), this.e.getAppendEntityList());
                    NewEventTrackerUtils.with(this.h).pageElSn(5444168).append(s()).click().track();
                } else if (this.aE != null && (aP = aP(this.e)) != null) {
                    MallCommentInfoEntity.GoodsEntity goodsInfo = this.e.getGoodsInfo();
                    com.xunmeng.pinduoduo.mall.a.a aVar4 = this.aE;
                    String reviewId = this.e.getReviewId();
                    if (goodsInfo != null) {
                        str = goodsInfo.getGoodsId();
                    }
                    aVar4.i(reviewId, str, this.e.getAppendNum(), aP.getAppendId(), this.b);
                    NewEventTrackerUtils.with(this.h).pageElSn(5444168).append(s()).click().track();
                }
            } else if (id == R.id.pdd_res_0x7f09050e) {
                com.xunmeng.pinduoduo.mall.a.a aVar5 = this.aE;
                if (aVar5 != null) {
                    aVar5.f(com.xunmeng.pinduoduo.mall.c.a.b(this.e), com.xunmeng.pinduoduo.mall.c.a.a(this.e), false);
                }
                if (!com.aimi.android.common.auth.b.K()) {
                    RouterService.getInstance().go(this.h, "login.html", null);
                    return;
                }
                HashMap hashMap = new HashMap();
                MallCommentInfoEntity.CommentEntity commentEntity3 = this.e;
                if (commentEntity3 != null) {
                    MallCommentInfoEntity.GoodsEntity goodsInfo2 = commentEntity3.getGoodsInfo();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", this.e.getReviewId());
                    if (com.xunmeng.pinduoduo.mall.c.s.w()) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pgc_id", this.e.getPgcId());
                    }
                    if (goodsInfo2 != null) {
                        str = goodsInfo2.getGoodsId();
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", str);
                    v((Activity) this.h, hashMap, new com.xunmeng.pinduoduo.popup.highlayer.a.a(this) { // from class: com.xunmeng.pinduoduo.mall.holder.ch
                        private final cb b;

                        @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                        public void a(JSONObject jSONObject) {
                            this.b.A(jSONObject);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = this;
                        }
                    });
                }
            } else {
                int u2 = com.xunmeng.pinduoduo.aop_defensor.l.u(r(this.e.getCommentPictures()));
                if (this.e.getCommentVideo() == null) {
                    i = 0;
                } else {
                    i = 1;
                }
                int i3 = u2 + i;
                if (id == R.id.pdd_res_0x7f090c72) {
                    aW(this.e, false);
                } else if (id == R.id.pdd_res_0x7f0909bd) {
                    aW(this.e, true);
                    i2 = i3;
                } else {
                    int indexOf = Arrays.asList(this.T).indexOf(view);
                    if (indexOf >= 0) {
                        if (indexOf == 0) {
                            aW(this.e, false);
                        }
                        i2 = indexOf;
                    }
                }
                PDDFragment u3 = u();
                if (u3 != null) {
                    Map<String, String> s = s();
                    com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "1204946");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(s, "op", EventStat.Op.CLICK.value());
                    EventTrackSafetyUtils.trackEvent(u3, (IEvent) null, s);
                }
                aX();
                w(view.getContext(), i2);
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_ui.widget.PDDRecyclerView.IRecycleHolder
    public void onRecycle() {
        PLog.logI(com.pushsdk.a.d, "\u0005\u00073UO", "0");
        for (ImageView imageView : this.T) {
            ba(imageView);
        }
    }

    public Map<String, String> s() {
        String c;
        HashMap hashMap = new HashMap();
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exps", com.xunmeng.pinduoduo.mall.c.a.a(this.e));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", com.xunmeng.pinduoduo.mall.c.a.b(this.e));
        com.xunmeng.pinduoduo.mall.b.a aVar = this.P;
        if (aVar == null) {
            c = com.pushsdk.a.d;
        } else {
            c = aVar.c();
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "tag_id", c);
        return hashMap;
    }

    public List<ai.a> t(MallCommentInfoEntity.a aVar) {
        return Collections.singletonList(new ai.a(aVar.f17551a, aVar.b, Integer.toString(aVar.c), 0));
    }

    public PDDFragment u() {
        WeakReference<PDDFragment> weakReference = this.aH;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public void w(Context context, int i) {
        String c;
        ForwardProps forwardProps = new ForwardProps("mall_comment_browse.html");
        JSONObject jSONObject = new JSONObject();
        forwardProps.setType("pdd_mall_comment_browse");
        MallCommentInfoEntity.CommentEntity commentEntity = this.e;
        if (commentEntity == null || !commentEntity.isFromGoodsComment) {
            com.xunmeng.pinduoduo.mall.comment.u.d(aY());
        }
        try {
            WeakReference<PDDFragment> weakReference = this.aH;
            if (weakReference != null && (weakReference.get() instanceof MallFragment)) {
                jSONObject.put("mall_page_sn", "10039");
            }
            jSONObject.put("activity_style_", 1);
            jSONObject.put(CommentInfo.CARD_COMMENT, JSONFormatUtils.toJson(this.e));
            jSONObject.put("offset", i);
            jSONObject.put("mall_id", this.M);
            jSONObject.put("msn", this.N);
            jSONObject.put("goods_id", this.O);
            jSONObject.put("mall_props", this.d);
            com.xunmeng.pinduoduo.mall.b.a aVar = this.P;
            if (aVar == null) {
                c = com.pushsdk.a.d;
            } else {
                c = aVar.c();
            }
            jSONObject.put("tag_id", c);
            jSONObject.put("list_id", this.aF);
            MallCommentInfoEntity.CommentEntity commentEntity2 = this.e;
            if (commentEntity2 != null && commentEntity2.isFromGoodsComment) {
                jSONObject.put("self_comment_only", true);
            }
            com.xunmeng.pinduoduo.mall.b.a aVar2 = this.P;
            if (aVar2 != null) {
                aVar2.f(jSONObject);
            }
            forwardProps.setProps(jSONObject.toString());
        } catch (JSONException e) {
            ThrowableExtension.printStackTrace(e);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("photo_browser_config", aZ());
        com.xunmeng.pinduoduo.router.e.b(context, forwardProps, null, bundle);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void x(View view) {
        bd(this.aC);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void y(View view) {
        bd(this.aC);
    }

    public cb(com.xunmeng.pinduoduo.mall.entity.a aVar) {
        super(aVar.l());
        this.T = new ImageView[3];
        this.ac = new ArrayList();
        this.ad = new ArrayList();
        this.j = true;
        this.aB = false;
        this.k = 0;
        this.m = com.xunmeng.pinduoduo.mall.c.s.bI();
        this.aI = new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.mall.holder.cb.1
            private void c(Context context, Bitmap bitmap, MallCommentInfoEntity.GoodsEntity goodsEntity) {
                String str;
                if (bitmap != null) {
                    try {
                        ByteBuffer allocate = ByteBuffer.allocate(bitmap.getByteCount());
                        Map<String, String> s = cb.this.s();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "8063094");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "goods_id", goodsEntity.getGoodsId());
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "op", EventStat.Op.CLICK.value());
                        if (cb.this.e != null) {
                            JsonElement jsonElement = cb.this.e.getpRec();
                            if (jsonElement != null) {
                                str = jsonElement.toString();
                            } else {
                                str = com.pushsdk.a.d;
                            }
                            com.xunmeng.pinduoduo.aop_defensor.l.I(s, "p_rec", str);
                        }
                        PDDFragment u = cb.this.u();
                        if (u != null) {
                            EventTrackSafetyUtils.trackEvent(u, (IEvent) null, s);
                        }
                        bitmap.copyPixelsToBuffer(allocate);
                        com.xunmeng.pinduoduo.image_search.api.a.c.b(context, allocate, com.xunmeng.pinduoduo.image_search.api.a.c.a().setImageDimension(bitmap.getWidth(), bitmap.getHeight()).setSearchMet("pic_search_store_soldout").setGoodsId(goodsEntity.getGoodsId()).setSource("10335"));
                    } catch (Throwable unused) {
                    }
                }
            }

            private void b(View view, MallCommentInfoEntity.GoodsEntity goodsEntity) {
                String str;
                if (TextUtils.isEmpty(goodsEntity.getGoodsUrl())) {
                    return;
                }
                Map<String, String> s = cb.this.s();
                if (cb.this.k == 1) {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "7815545");
                    com.xunmeng.pinduoduo.aop_defensor.l.I(s, "idx", String.valueOf(cb.this.b));
                } else if (goodsEntity.isOnSale()) {
                    if (cb.this.m) {
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "idx", String.valueOf(cb.this.c));
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "1204074");
                } else {
                    com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "1353344");
                }
                com.xunmeng.pinduoduo.aop_defensor.l.I(s, "goods_id", goodsEntity.getGoodsId());
                com.xunmeng.pinduoduo.aop_defensor.l.I(s, "op", EventStat.Op.CLICK.value());
                if (cb.this.e != null) {
                    JsonElement jsonElement = cb.this.e.getpRec();
                    if (jsonElement != null) {
                        str = jsonElement.toString();
                    } else {
                        str = com.pushsdk.a.d;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(s, "p_rec", str);
                }
                PDDFragment u = cb.this.u();
                if (u != null) {
                    EventTrackSafetyUtils.trackEvent(u, (IEvent) null, s);
                }
                com.xunmeng.pinduoduo.mall.c.d.e(view.getContext(), goodsEntity.getGoodsUrl(), cb.this.d);
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (!(view.getTag() instanceof MallCommentInfoEntity.GoodsEntity)) {
                    return;
                }
                MallCommentInfoEntity.GoodsEntity goodsEntity = (MallCommentInfoEntity.GoodsEntity) view.getTag();
                if (!goodsEntity.isOnSale() && com.xunmeng.pinduoduo.mall.c.s.aD() && cb.this.k == 0) {
                    if (cb.this.l != null && cb.this.l.get() != null) {
                        c(cb.this.h, cb.this.l.get(), goodsEntity);
                        return;
                    } else {
                        b(view, goodsEntity);
                        return;
                    }
                }
                b(view, goodsEntity);
            }
        };
        this.aJ = new a.InterfaceC0722a() { // from class: com.xunmeng.pinduoduo.mall.holder.cb.4
            @Override // com.xunmeng.pinduoduo.mall.b.a.a.InterfaceC0722a
            public void a(int i, int i2) {
                int i3;
                int i4;
                int u = com.xunmeng.pinduoduo.aop_defensor.l.u(cb.r(cb.this.e.getCommentPictures()));
                if (cb.this.e.getCommentVideo() == null) {
                    i3 = 0;
                } else {
                    i3 = 1;
                }
                List<MallCommentInfoEntity.AppendEntity> d = cb.this.g.d();
                for (int i5 = 0; i5 < i; i5++) {
                    MallCommentInfoEntity.AppendEntity appendEntity = (MallCommentInfoEntity.AppendEntity) com.xunmeng.pinduoduo.aop_defensor.l.y(d, i5);
                    u += com.xunmeng.pinduoduo.aop_defensor.l.u(cb.r(appendEntity.getAppendPictures()));
                    if (appendEntity.getAppendVideo() == null) {
                        i4 = 0;
                    } else {
                        i4 = 1;
                    }
                    i3 += i4;
                }
                cb cbVar = cb.this;
                cbVar.w(cbVar.h, i2 + u + i3);
            }

            @Override // com.xunmeng.pinduoduo.mall.b.a.a.InterfaceC0722a
            public Map<String, String> b() {
                return cb.this.s();
            }
        };
        this.h = aVar.m();
        this.M = aVar.n();
        this.N = aVar.o();
        this.O = aVar.p();
        this.d = aVar.r();
        this.aE = aVar.s();
        this.P = aVar.q();
        this.az = aVar.t();
        this.aG = aVar.u();
        this.aH = aVar.v();
        this.aD = new com.xunmeng.pinduoduo.mall.comment.t(this);
        aK(this.itemView);
        ThreadPool.getInstance().ioTask(ThreadBiz.Mall, "MallCommentItemHolder#<init>", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.holder.cc

            /* renamed from: a  reason: collision with root package name */
            private final cb f17698a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17698a.F();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17698a = this;
            }
        });
    }

    private void aK(View view) {
        ViewGroup viewGroup = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091455);
        this.ao = viewGroup;
        viewGroup.setOnClickListener(this.aI);
        this.ao.setOnTouchListener(new View.OnTouchListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.cd

            /* renamed from: a  reason: collision with root package name */
            private final cb f17699a;

            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View view2, MotionEvent motionEvent) {
                return this.f17699a.E(view2, motionEvent);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17699a = this;
            }
        });
        TextView textView = (TextView) view.findViewById(R.id.pdd_res_0x7f091456);
        this.ap = textView;
        textView.setOnClickListener(this.aI);
        this.Q = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090504);
        this.S = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f090503);
        this.U = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f0913c2);
        this.V = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f091429);
        this.W = (TextView) view.findViewById(R.id.pdd_res_0x7f091c03);
        this.af = (ImageView) view.findViewById(R.id.pdd_res_0x7f0909c6);
        this.ah = (TextView) view.findViewById(R.id.pdd_res_0x7f0919bc);
        this.ai = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09161d);
        this.f = (TextView) view.findViewById(R.id.pdd_res_0x7f0917a9);
        this.ag = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e7b);
        this.X = (TextView) view.findViewById(R.id.pdd_res_0x7f0918ce);
        this.aj = (ImageView) view.findViewById(R.id.pdd_res_0x7f090abe);
        this.ak = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c2);
        this.al = (TextView) view.findViewById(R.id.pdd_res_0x7f091b0e);
        this.am = (TextView) view.findViewById(R.id.pdd_res_0x7f0917d2);
        this.an = (TextView) view.findViewById(R.id.pdd_res_0x7f0918c5);
        this.i = (ViewGroup) view.findViewById(R.id.pdd_res_0x7f091d71);
        this.aq = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090c4d);
        this.ar = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f09050b);
        this.as = (TextView) view.findViewById(R.id.pdd_res_0x7f0917bf);
        this.at = (LottieAnimationView) view.findViewById(R.id.pdd_res_0x7f090501);
        this.au = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f09050d);
        this.av = (TextView) view.findViewById(R.id.pdd_res_0x7f09050c);
        this.ax = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f09050e);
        this.aw = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090510);
        this.ay = (TextView) view.findViewById(R.id.pdd_res_0x7f09050f);
        this.ar.setOnClickListener(this);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(R.id.pdd_res_0x7f091444);
        this.aa = recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(this.h));
        com.xunmeng.pinduoduo.mall.b.a.a aVar = new com.xunmeng.pinduoduo.mall.b.a.a(this.h, this.az, this.aJ);
        this.g = aVar;
        this.aa.setAdapter(aVar);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.pdd_res_0x7f090e68);
        this.R = linearLayout;
        linearLayout.setOnClickListener(this);
        this.Y = (TextView) view.findViewById(R.id.pdd_res_0x7f0916b7);
        this.Z = (IconView) view.findViewById(R.id.pdd_res_0x7f090905);
        ((ImageView) view.findViewById(R.id.pdd_res_0x7f090c72)).setOnClickListener(this);
        aL();
        WeakReference<PDDFragment> weakReference = this.aH;
        if (weakReference != null && weakReference.get() != null) {
            RecyclerView recyclerView2 = this.aa;
            com.xunmeng.pinduoduo.mall.b.a.a aVar2 = this.g;
            new ChildRecyclerViewTrackableStateManager().init(new ImpressionTracker(new ChildRecyclerViewTrackableManager(recyclerView2, aVar2, aVar2)), this.aa, this.aG, this.aH.get());
        }
    }

    private void aN(MallCommentInfoEntity.CommentEntity commentEntity) {
        MallCommentInfoEntity.AppendEntity aP = aP(commentEntity);
        if (aP == null) {
            this.aa.setVisibility(8);
            this.R.setVisibility(8);
            return;
        }
        this.aa.setVisibility(0);
        if (commentEntity.getAppendNum() > 0) {
            if (commentEntity.isShowMoreAddComment()) {
                aO(false);
                this.g.a(commentEntity, aP, commentEntity.getAppendEntityList());
                return;
            }
            aO(true);
            this.g.a(commentEntity, aP, null);
            return;
        }
        this.g.a(commentEntity, aP, null);
        this.R.setVisibility(8);
    }

    private void aQ(final MallCommentInfoEntity.CommentEntity commentEntity) {
        if (!TextUtils.isEmpty(commentEntity.getAvatar())) {
            GlideUtils.with(this.itemView.getContext()).load(commentEntity.getAvatar()).placeHolder(R.drawable.pdd_res_0x7f0704a5).error(R.drawable.pdd_res_0x7f0704a5).build().into(this.af);
        }
        int i = 0;
        this.aq.setVisibility(0);
        this.aq.setOnClickListener(new View.OnClickListener(this, commentEntity) { // from class: com.xunmeng.pinduoduo.mall.holder.ce

            /* renamed from: a  reason: collision with root package name */
            private final cb f17700a;
            private final MallCommentInfoEntity.CommentEntity b;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17700a.D(this.b, view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17700a = this;
                this.b = commentEntity;
            }
        });
        this.i.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.cf

            /* renamed from: a  reason: collision with root package name */
            private final cb f17701a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                this.f17701a.C(view);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17701a = this;
            }
        });
        this.i.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.xunmeng.pinduoduo.mall.holder.cb.2
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                cb.this.i.getViewTreeObserver().removeOnPreDrawListener(this);
                if (cb.this.f.getLineCount() > 3) {
                    if (cb.this.j) {
                        Map<String, String> s = cb.this.s();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "1204949");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "op", EventStat.Op.IMPR.value());
                        EventTrackSafetyUtils.trackEvent(cb.this.itemView.getContext(), (IEvent) null, s);
                    }
                    cb.this.i.setVisibility(0);
                    cb.this.f.setMaxLines(3);
                    return true;
                }
                cb.this.i.setVisibility(8);
                return true;
            }
        });
        this.ab = commentEntity.getComment();
        boolean z = !TextUtils.isEmpty(commentEntity.getSpecs());
        LinearLayout linearLayout = this.ag;
        if (!z) {
            i = 8;
        }
        linearLayout.setVisibility(i);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.X, commentEntity.getSpecs());
        this.f.setMaxLines(3);
        aR(commentEntity, bb(commentEntity));
        com.xunmeng.pinduoduo.mall.c.ae.m(this.f, this.ab);
    }

    private void aS(final MallCommentInfoEntity.CommentEntity commentEntity) {
        int i;
        String str;
        MallCommentInfoEntity.GoodsEntity goodsInfo = commentEntity.getGoodsInfo();
        if (goodsInfo == null) {
            this.ao.setVisibility(8);
            return;
        }
        if (!TextUtils.isEmpty(goodsInfo.getPicUrl())) {
            GlideUtils.with(this.itemView.getContext()).load(goodsInfo.getPicUrl()).listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.mall.holder.cb.3
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    if (obj instanceof com.bumptech.glide.load.resource.bitmap.j) {
                        cb.this.l = new WeakReference<>(((com.bumptech.glide.load.resource.bitmap.j) obj).c());
                        return false;
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    return false;
                }
            }).into(this.aj);
        }
        this.ao.setTag(goodsInfo);
        this.ap.setTag(goodsInfo);
        if (!goodsInfo.isOnSale() && com.xunmeng.pinduoduo.mall.c.s.aD() && this.k == 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.ap, "找同款");
            this.ap.setVisibility(0);
        } else {
            this.ap.setText(R.string.app_mall_go_to_group);
            TextView textView = this.ap;
            if (goodsInfo.isOnSale()) {
                i = 0;
            } else {
                i = 8;
            }
            textView.setVisibility(i);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ak, goodsInfo.getGoodsName());
        if (this.am != null) {
            MallCommentInfoEntity.a tagTip = commentEntity.getTagTip();
            if (tagTip != null && com.xunmeng.pinduoduo.mall.c.s.aR()) {
                this.am.setVisibility(0);
                this.am.setTextSize(1, tagTip.c);
                final CharSequence a2 = com.xunmeng.pinduoduo.mall.n.e.a(this.am, t(tagTip));
                if (!TextUtils.isEmpty(a2)) {
                    com.xunmeng.pinduoduo.aop_defensor.l.O(this.am, a2);
                    com.xunmeng.pinduoduo.mall.c.aj.a(this.am, new Runnable(this, a2, commentEntity) { // from class: com.xunmeng.pinduoduo.mall.holder.cg

                        /* renamed from: a  reason: collision with root package name */
                        private final cb f17702a;
                        private final CharSequence b;
                        private final MallCommentInfoEntity.CommentEntity c;

                        @Override // java.lang.Runnable
                        public void run() {
                            this.f17702a.B(this.b, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.f17702a = this;
                            this.b = a2;
                            this.c = commentEntity;
                        }
                    });
                }
            } else {
                this.am.setVisibility(8);
            }
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.al, goodsInfo.getSalesTip());
        TextView textView2 = this.ak;
        if (goodsInfo.isOnSale()) {
            str = "#58595b";
        } else {
            str = "#9c9c9c";
        }
        textView2.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b(str));
        if (goodsInfo.priceType == 2) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.an, com.xunmeng.pinduoduo.mall.c.ae.d(goodsInfo.getPrice(), 13.0f, 12.0f, 6.0f, 16.0f));
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.O(this.an, com.xunmeng.pinduoduo.mall.c.ae.c(goodsInfo.getPrice(), 12.0f, 6.0f, 16.0f));
        }
        this.an.getPaint().setFakeBoldText(true);
    }

    private void aT(MallCommentInfoEntity.CommentEntity commentEntity) {
        boolean isFavored = commentEntity.isFavored();
        int favCount = (int) commentEntity.getFavCount();
        if (isFavored) {
            this.au.setSVG("e854", ScreenUtil.dip2px(16.0f), "#E02E24", "#C51E14");
            com.xunmeng.pinduoduo.mall.c.ae.h(this.av, -2085340, -3858924);
        } else {
            this.au.setSVG("e857", ScreenUtil.dip2px(16.0f), "#58595B", "#151516");
            com.xunmeng.pinduoduo.mall.c.ae.h(this.av, -10987173, -15395562);
        }
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.av, com.xunmeng.pinduoduo.mall.c.ae.f(favCount));
    }

    private void aU(MallCommentInfoEntity.CommentEntity commentEntity) {
        commentEntity.getGoodsInfo();
        int i = 8;
        if (com.xunmeng.pinduoduo.mall.c.s.aS()) {
            LinearLayout linearLayout = this.ax;
            if (!commentEntity.notShowReply()) {
                i = 0;
            }
            linearLayout.setVisibility(i);
        } else {
            LinearLayout linearLayout2 = this.ax;
            if (!commentEntity.isHitSensitive()) {
                i = 0;
            }
            linearLayout2.setVisibility(i);
        }
        this.ax.setOnClickListener(this);
        this.aw.setSVG("e856", ScreenUtil.dip2px(16.0f), "#58595B", "#151516");
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ay, com.xunmeng.pinduoduo.mall.c.ae.g((int) commentEntity.getReviewCount()));
        com.xunmeng.pinduoduo.mall.c.ae.h(this.ay, -10987173, -15395562);
    }

    private PhotoBrowserConfig aZ() {
        return PhotoBrowserConfig.newInstance().setEnablePagerLoop(true).setEnableDrag(true).setEnableVideoLoop(false).setEnableVideoAutoPlay(true).setViewAttrsList(this.ac);
    }

    private void ba(ImageView imageView) {
        if (imageView.getVisibility() == 0 && ((View) imageView.getParent()).getVisibility() == 0) {
            GlideUtils.clear(imageView);
            imageView.setImageDrawable(null);
        }
    }

    private int bb(MallCommentInfoEntity.CommentEntity commentEntity) {
        boolean z;
        int i;
        int i2;
        List<TextView> list;
        TextView textView;
        if (commentEntity.getNameWidth() == 0 && !TextUtils.isEmpty(commentEntity.getName())) {
            commentEntity.setNameWidth((int) this.ah.getPaint().measureText(commentEntity.getName()));
        }
        List<MallCommentInfoEntity.MallCommentTag> commentTags = commentEntity.getCommentTags();
        if (commentTags != null && !commentTags.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        LinearLayout linearLayout = this.ai;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        if (z) {
            i2 = ScreenUtil.getDisplayWidth() / 4;
        } else {
            i2 = L;
        }
        this.ah.setMaxWidth(i2);
        this.ah.setOnClickListener(null);
        this.af.setOnClickListener(null);
        this.ah.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b("#151516"));
        be();
        int displayWidth = (ScreenUtil.getDisplayWidth() - J) - Math.min(commentEntity.getNameWidth(), i2);
        if (z) {
            int i3 = 0;
            for (int i4 = 0; i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(commentTags); i4++) {
                MallCommentInfoEntity.MallCommentTag mallCommentTag = (MallCommentInfoEntity.MallCommentTag) com.xunmeng.pinduoduo.aop_defensor.l.y(commentTags, i4);
                if (mallCommentTag != null && (list = this.ae) != null && i4 < com.xunmeng.pinduoduo.aop_defensor.l.u(list) && (textView = (TextView) com.xunmeng.pinduoduo.aop_defensor.l.y(this.ae, i4)) != null) {
                    TextPaint paint = textView.getPaint();
                    String text = mallCommentTag.getText();
                    if (!TextUtils.isEmpty(text)) {
                        float measureText = paint.measureText(text);
                        int i5 = I;
                        i3 = (int) (i3 + measureText + i5 + i5);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(textView, text);
                    }
                    bc(mallCommentTag, textView);
                    if (i3 >= displayWidth) {
                        break;
                    }
                    this.ai.addView(textView);
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
                    marginLayoutParams.leftMargin = I;
                    marginLayoutParams.rightMargin = 0;
                    textView.setLayoutParams(marginLayoutParams);
                    if (mallCommentTag.getTagType() == 1 && this.j) {
                        Map<String, String> s = s();
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "2786587");
                        com.xunmeng.pinduoduo.aop_defensor.l.I(s, "op", EventStat.Op.IMPR.value());
                        EventTrackSafetyUtils.trackEvent(this.itemView.getContext(), (IEvent) null, s);
                    }
                }
            }
        }
        return i2;
    }

    private void bc(MallCommentInfoEntity.MallCommentTag mallCommentTag, TextView textView) {
        View.OnClickListener onClickListener;
        final String linkUrl = mallCommentTag.getLinkUrl();
        boolean z = true;
        z = (TextUtils.isEmpty(linkUrl) || mallCommentTag.getTagType() != 1) ? false : false;
        if (z) {
            onClickListener = new View.OnClickListener(this, linkUrl) { // from class: com.xunmeng.pinduoduo.mall.holder.ci

                /* renamed from: a  reason: collision with root package name */
                private final cb f17703a;
                private final String b;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17703a.z(this.b, view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17703a = this;
                    this.b = linkUrl;
                }
            };
        } else {
            onClickListener = null;
        }
        textView.setOnClickListener(onClickListener);
        if (!this.aB) {
            this.aB = z;
            if (z) {
                this.aC = linkUrl;
            }
        }
        if (this.aB) {
            this.ah.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.cj

                /* renamed from: a  reason: collision with root package name */
                private final cb f17704a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17704a.y(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17704a = this;
                }
            });
            this.af.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.holder.ck

                /* renamed from: a  reason: collision with root package name */
                private final cb f17705a;

                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    this.f17705a.x(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17705a = this;
                }
            });
            this.ah.setTextColor(com.xunmeng.pinduoduo.mall.c.ac.b("#e02e24"));
        }
    }

    private void bd(String str) {
        com.xunmeng.pinduoduo.mall.a.a aVar;
        if (!com.xunmeng.pinduoduo.util.aa.a() && (aVar = this.aE) != null) {
            aVar.d(str);
            Map<String, String> s = s();
            com.xunmeng.pinduoduo.aop_defensor.l.I(s, "page_el_sn", "2786587");
            com.xunmeng.pinduoduo.aop_defensor.l.I(s, "op", EventStat.Op.CLICK.value());
            EventTrackSafetyUtils.trackEvent(this.itemView.getContext(), (IEvent) null, s);
        }
    }

    public static void v(Activity activity, Map<String, String> map, com.xunmeng.pinduoduo.popup.highlayer.a.a aVar) {
        if (!com.xunmeng.pinduoduo.util.x.a(activity)) {
            return;
        }
        Uri.Builder buildUpon = com.xunmeng.pinduoduo.aop_defensor.r.a(com.xunmeng.pinduoduo.apollo.a.l().y("lego.goods_comment_list_router_url", "lego_goods_detail_comment_list_popup.html?lego_type=v8&lego_minversion=5.66.0&lego_ssr_api=%2Fapi%2Fgoods_detail_lego_pages%2Fget_config%2Fgoods_detail_comment_list_popup&rp=0")).buildUpon();
        if (map != null) {
            for (String str : map.keySet()) {
                buildUpon.appendQueryParameter(str, (String) com.xunmeng.pinduoduo.aop_defensor.l.h(map, str));
            }
        }
        com.xunmeng.pinduoduo.popup.j.w().b(buildUpon.toString()).c("REPLY_WINDOW_MODE").r(aVar).o(500).A(activity);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean E(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (Build.VERSION.SDK_INT >= 19) {
            PLog.logD("MallCommentItemHolder", "itemView Action Event" + MotionEvent.actionToString(action), "0");
        }
        if (action != 0) {
            if (action == 1 || action == 3) {
                this.ao.setBackgroundResource(R.drawable.pdd_res_0x7f070277);
                return false;
            }
            return false;
        }
        this.ao.setBackgroundResource(R.drawable.pdd_res_0x7f070278);
        return false;
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.s
    public void a(com.xunmeng.pinduoduo.mall.entity.ap apVar, MallCommentInfoEntity.CommentEntity commentEntity) {
        long j;
        if (apVar.a() == 0) {
            boolean z = !commentEntity.isFavored();
            commentEntity.setFavored(z);
            long favCount = commentEntity.getFavCount();
            if (z) {
                j = favCount + 1;
            } else {
                j = favCount - 1;
            }
            commentEntity.setFavCount((int) j);
            aT(commentEntity);
            if (z) {
                ToastUtil.showCustomToast(ImString.get(R.string.app_mall_comment_favor_success_tip));
                if (this.aA) {
                    com.xunmeng.pinduoduo.mall.c.ae.k(this.at, this.au);
                    return;
                }
                return;
            }
            return;
        }
        ToastUtil.showCustomToast(apVar.b());
    }

    @Override // com.xunmeng.pinduoduo.ac.a.a
    public void p(MallCommentInfoEntity.CommentEntity commentEntity, int i, String str, String str2) {
        TextView textView;
        int i2;
        o(commentEntity, i, str);
        MallCommentInfoEntity.CommentEntity commentEntity2 = this.e;
        if (commentEntity2 != null && (textView = this.as) != null) {
            if (commentEntity2.isFromGoodsComment) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            textView.setVisibility(i2);
            if (!TextUtils.isEmpty(str2)) {
                com.xunmeng.pinduoduo.aop_defensor.l.O(this.as, str2);
                this.k = 1;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void z(String str, View view) {
        bd(str);
    }
}
