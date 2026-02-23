package com.xunmeng.pinduoduo.mall.comment;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.support.v4.app.FragmentActivity;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.EventTrackInfo;
import com.aimi.android.common.stat.IEvent;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.aimi.android.common.util.ToastUtil;
import com.airbnb.lottie.LottieAnimationView;
import com.google.gson.JsonElement;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemConfig;
import com.xunmeng.pinduoduo.app_base_photo_browser.entity.PhotoBrowserItemEntity;
import com.xunmeng.pinduoduo.app_base_photo_browser.transitions.ViewAttrs;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter;
import com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter$OnLoadMoreListener$$CC;
import com.xunmeng.pinduoduo.base.activity.BaseActivity;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.util.CollectionUtils;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.mall.b.aj;
import com.xunmeng.pinduoduo.mall.c.ad;
import com.xunmeng.pinduoduo.mall.c.ae;
import com.xunmeng.pinduoduo.mall.comment.MallCommentListBrowserFragment;
import com.xunmeng.pinduoduo.mall.entity.MallCommentInfoEntity;
import com.xunmeng.pinduoduo.mall.entity.an;
import com.xunmeng.pinduoduo.mall.entity.ao;
import com.xunmeng.pinduoduo.mall.entity.ap;
import com.xunmeng.pinduoduo.mall.holder.cb;
import com.xunmeng.pinduoduo.mall.holder.co;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class MallCommentListBrowserFragment extends MallBaseCommentBrowserFragment implements View.OnClickListener {
    @EventTrackInfo(key = "goods_id")
    private String S;
    private MallCommentInfoEntity.CommentEntity U;
    private RelativeLayout W;
    private IconSVGView X;
    private LottieAnimationView Y;
    private TextView Z;
    private IconSVGView aa;
    private TextView ab;
    private LottieAnimationView ac;
    private GradientDrawable ae;
    private GradientDrawable af;
    private GradientDrawable ag;
    private GradientDrawable ah;
    private String al;
    private String am;
    private boolean ao;
    @EventTrackInfo(key = "page_name", value = "mall_comments")
    private String r;
    @EventTrackInfo(key = "mall_id")
    private String u;
    @EventTrackInfo(key = "page_sn")
    private String s = "31284";
    @EventTrackInfo(key = "tag_id")
    private String t = "0";
    private int T = 0;
    private List<MallCommentInfoEntity.CommentEntity> V = new ArrayList();
    private boolean ad = false;
    private boolean ai = false;
    private boolean aj = true;
    private int ak = 0;
    private int an = 0;
    private boolean ap = false;
    private BaseLoadingListAdapter.OnLoadMoreListener aq = new BaseLoadingListAdapter.OnLoadMoreListener(this) { // from class: com.xunmeng.pinduoduo.mall.comment.h

        /* renamed from: a  reason: collision with root package name */
        private final MallCommentListBrowserFragment f17521a;

        @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
        public void onLoadMore() {
            this.f17521a.O();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.f17521a = this;
        }

        @Override // com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter.OnLoadMoreListener
        public void tellLoadMoreScene(int i) {
            BaseLoadingListAdapter$OnLoadMoreListener$$CC.tellLoadMoreScene(this, i);
        }
    };

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.mall.comment.MallCommentListBrowserFragment$3  reason: invalid class name */
    /* loaded from: classes5.dex */
    public class AnonymousClass3 extends AnimatorListenerAdapter {
        AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ boolean b(FragmentActivity fragmentActivity) {
            return MallCommentListBrowserFragment.this.isAdded();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(MallCommentListBrowserFragment.this.getActivity()).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.mall.comment.m

                /* renamed from: a  reason: collision with root package name */
                private final MallCommentListBrowserFragment.AnonymousClass3 f17525a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f17525a.b((FragmentActivity) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17525a = this;
                }
            }).f(n.b);
        }
    }

    private void ar(MallCommentInfoEntity.CommentEntity commentEntity) {
        MallCommentInfoEntity.GoodsEntity goodsInfo;
        if (commentEntity != null && (goodsInfo = commentEntity.getGoodsInfo()) != null) {
            this.S = goodsInfo.getGoodsId();
        }
    }

    private void as() {
        this.o.c(new ao.a().a(this.u).b(this.i).c(this.j).d());
    }

    private void at() {
        PhotoBrowserItemEntity j;
        MallCommentBrowserItemConfig mallCommentBrowserItemConfig;
        MallCommentInfoEntity.CommentEntity commentEntity;
        if (this.b != null && (j = getPagerAdapter().j()) != null) {
            PhotoBrowserItemConfig itemConfig = j.getItemConfig();
            if ((itemConfig instanceof MallCommentBrowserItemConfig) && (commentEntity = (mallCommentBrowserItemConfig = (MallCommentBrowserItemConfig) itemConfig).comment) != null) {
                y(commentEntity, mallCommentBrowserItemConfig.getCommentDesc());
                ax(commentEntity);
                ay(commentEntity);
            }
        }
    }

    private void au() {
        this.ae = ae.i(this.ae, "#E02E24");
        this.af = ae.i(this.af, "#C51E14");
        this.ag = ae.i(this.ag, "#4D000000");
        this.ah = ae.i(this.ah, "#80000000");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: av */
    public void M() {
        String a2 = com.xunmeng.pinduoduo.mall.t.a.a("com.xunmeng.pinduoduo.native.config", "review_browse_fav_animation.json");
        if (!TextUtils.isEmpty(a2)) {
            try {
                LottieAnimationView lottieAnimationView = this.Y;
                lottieAnimationView.getClass();
                lottieAnimationView.setAnimationFromJson(a2, null);
                this.ad = true;
            } catch (Exception unused) {
                Logger.logE(com.pushsdk.a.d, "\u0005\u00073U8", "0");
                this.ad = false;
            }
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073U9", "0");
            this.ad = false;
        }
        LottieAnimationView lottieAnimationView2 = this.ac;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setRepeatCount(0);
            this.ac.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.mall.comment.MallCommentListBrowserFragment.2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    if (MallCommentListBrowserFragment.this.ac != null) {
                        MallCommentListBrowserFragment.this.ac.setVisibility(8);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void aw(MallCommentInfoEntity.CommentEntity commentEntity, String str) {
        Message0 message0 = new Message0(str);
        message0.put("mall_id", this.u);
        message0.put("review_id", commentEntity.getReviewId());
        message0.put("pgc_id", commentEntity.getPgcId());
        MessageCenter.getInstance().send(message0);
    }

    private void az() {
        if (this.l == 2 && !this.aj) {
            return;
        }
        this.o.d(new an.a().a(new WeakReference<>(this)).b(this.ak + 1).c(this.t).d(this.l).f(this.al).h(com.xunmeng.pinduoduo.aop_defensor.l.u(this.V) + ((this.ak - this.an) * 20)).e(this.am).g(this.j).i());
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void C(aj ajVar) {
        ajVar.ag(this.aq);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void O() {
        if (!this.ai && !this.ap) {
            this.ai = true;
            az();
        }
    }

    @Override // com.xunmeng.pinduoduo.base.fragment.BaseFragment, com.aimi.android.common.interfaces.c
    public Map<String, String> getPageContext() {
        com.aimi.android.common.interfaces.c cVar = this.pageContextDelegate;
        if (cVar != null) {
            return cVar.getPageContext();
        }
        if (isReusePageContext()) {
            return getReferPageContext();
        }
        if (!hasPageContext()) {
            return getContainerPageContext();
        }
        refreshEventTrackInfoToPageContext(this.pageContext);
        String str = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.pageContext, "page_sn");
        String str2 = (String) com.xunmeng.pinduoduo.aop_defensor.l.h(this.pageContext, "page_name");
        if (!TextUtils.isEmpty(str)) {
            this.pageId = str + com.aimi.android.common.stat.c.l();
        } else if (!TextUtils.isEmpty(str2)) {
            this.pageId = str2 + com.aimi.android.common.stat.c.l();
        }
        if (!TextUtils.isEmpty(this.pageId)) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(this.pageContext, "page_id", this.pageId);
        }
        FragmentActivity activity = getActivity();
        if (!TextUtils.isEmpty(this.pageId) && (activity instanceof BaseActivity)) {
            ((BaseActivity) activity).updatePageStack(1, this.pageId);
        }
        return this.pageContext;
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void q(MallCommentInfoEntity.CommentEntity commentEntity, MallCommentInfoEntity.GoodsEntity goodsEntity) {
        String str;
        HashMap hashMap = new HashMap();
        if (goodsEntity.isOnSale()) {
            str = "1204950";
        } else {
            str = "1364680";
        }
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "page_el_sn", str);
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "exps", this.f17505a.getExtraParams());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", goodsEntity.getGoodsId());
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", com.xunmeng.pinduoduo.mall.c.a.b(commentEntity));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "idx", String.valueOf(getPagerAdapter().s()));
        com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "op", EventStat.Op.CLICK.value());
        JsonElement jsonElement = commentEntity.getpRec();
        if (jsonElement != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "p_rec", jsonElement.toString());
        }
        EventTrackSafetyUtils.trackEvent(this, (IEvent) null, hashMap);
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void w(MallCommentInfoEntity.CommentEntity commentEntity) {
        if (this.l != 2 && !commentEntity.isFavoring()) {
            if (commentEntity.isFavored()) {
                LottieAnimationView lottieAnimationView = this.ac;
                if (lottieAnimationView != null && !lottieAnimationView.isAnimating()) {
                    this.ac.setVisibility(0);
                    this.ac.playAnimation();
                    return;
                }
                return;
            }
            this.o.e(this.n, this, commentEntity, true, this.i);
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    public void x(String str) {
        NewEventTrackerUtils.with(this.n).pageElSn(1821556).append("review_id", str).append("exps", this.f17505a.getExtraParams()).impr().track();
    }

    private int aA(int i, List<MallCommentBrowserItemConfig> list) {
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            MallCommentBrowserItemConfig mallCommentBrowserItemConfig = (MallCommentBrowserItemConfig) V.next();
            MallCommentInfoEntity.CommentEntity commentEntity = this.U;
            if (commentEntity != null && commentEntity.equals(mallCommentBrowserItemConfig.comment)) {
                break;
            }
            i++;
        }
        return i;
    }

    private void ax(MallCommentInfoEntity.CommentEntity commentEntity) {
        GradientDrawable gradientDrawable;
        GradientDrawable gradientDrawable2;
        boolean isFavored = commentEntity.isFavored();
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.Z, ae.f((int) commentEntity.getFavCount()));
        RelativeLayout relativeLayout = this.W;
        Context context = getContext();
        if (isFavored) {
            gradientDrawable = this.ae;
        } else {
            gradientDrawable = this.ag;
        }
        if (isFavored) {
            gradientDrawable2 = this.af;
        } else {
            gradientDrawable2 = this.ah;
        }
        relativeLayout.setBackgroundDrawable(ae.j(context, gradientDrawable, gradientDrawable2));
        EventTrackSafetyUtils.with(this).pageElSn(2949055).append("review_id", com.xunmeng.pinduoduo.mall.c.a.b(commentEntity)).append("exps", this.f17505a.getExtraParams()).impr().track();
        this.f.setTag(commentEntity);
    }

    private void ay(MallCommentInfoEntity.CommentEntity commentEntity) {
        ar(commentEntity);
        commentEntity.getGoodsInfo();
        int i = 8;
        if (com.xunmeng.pinduoduo.mall.c.s.aS()) {
            LinearLayout linearLayout = this.g;
            if (!commentEntity.notShowReply()) {
                i = 0;
            }
            linearLayout.setVisibility(i);
        } else {
            LinearLayout linearLayout2 = this.g;
            if (!commentEntity.isHitSensitive()) {
                i = 0;
            }
            linearLayout2.setVisibility(i);
        }
        this.g.setTag(commentEntity);
        this.g.setOnClickListener(this);
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.ab, ae.g((int) commentEntity.getReviewCount()));
        this.aa.setBackgroundDrawable(ae.j(getContext(), this.ag, this.ah));
        EventTrackSafetyUtils.with(this).pageElSn(2949056).append("review_id", com.xunmeng.pinduoduo.mall.c.a.b(commentEntity)).append("exps", this.f17505a.getExtraParams()).impr().track();
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment, com.xunmeng.pinduoduo.mall.comment.r
    public void E(MallCommentInfoEntity mallCommentInfoEntity, int i) {
        if (isAdded() && mallCommentInfoEntity != null) {
            this.ak = i;
            MallCommentInfoEntity.CommentResult commentResult = mallCommentInfoEntity.getCommentResult();
            if (commentResult != null) {
                this.aj = commentResult.isHasMore();
                List<MallCommentInfoEntity.CommentEntity> commentList = commentResult.getCommentList();
                if (commentList != null) {
                    CollectionUtils.removeDuplicate(this.V, commentList);
                    ArrayList arrayList = new ArrayList(ad.a(commentList, this.ao));
                    this.f17505a.parseExtraParams(commentResult.getExps());
                    getPagerAdapter().n(com.xunmeng.pinduoduo.app_base_photo_browser.a.a(arrayList));
                }
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment, com.xunmeng.pinduoduo.mall.comment.r
    public void F() {
        if (!isAdded()) {
            return;
        }
        this.ai = false;
    }

    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment, com.xunmeng.pinduoduo.mall.comment.r
    public void H(ap apVar, MallCommentInfoEntity.CommentEntity commentEntity, boolean z) {
        long j;
        LottieAnimationView lottieAnimationView;
        if (apVar.a() == 0) {
            boolean z2 = !commentEntity.isFavored();
            commentEntity.setFavored(z2);
            long favCount = commentEntity.getFavCount();
            if (z2) {
                j = favCount + 1;
            } else {
                j = favCount - 1;
            }
            commentEntity.setFavCount((int) j);
            ax(commentEntity);
            if (z2) {
                if (!z) {
                    ToastUtil.showCustomToast(ImString.get(R.string.app_mall_comment_favor_success_tip));
                }
                if (this.ad && (lottieAnimationView = this.Y) != null) {
                    ae.k(lottieAnimationView, this.X);
                }
                LottieAnimationView lottieAnimationView2 = this.ac;
                if (lottieAnimationView2 != null && z && !lottieAnimationView2.isAnimating()) {
                    this.ac.setVisibility(0);
                    this.ac.playAnimation();
                }
            }
            aw(commentEntity, "mall_msg_notify_com_fav");
            return;
        }
        ToastUtil.showCustomToast(apVar.b());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean L(FragmentActivity fragmentActivity) {
        return isAdded();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    protected void exitDragAnimation(float f, float f2, float f3) {
        ViewAttrs targetAnimViewDataPosViewAttrs;
        PhotoBrowserConfig photoBrowserConfig = getPhotoBrowserConfig();
        onSwitchCustomUI(false);
        if (photoBrowserConfig.getTransitionType() != 0 && (targetAnimViewDataPosViewAttrs = getTargetAnimViewDataPosViewAttrs()) != null && getView() != null) {
            com.xunmeng.pinduoduo.app_base_photo_browser.transitions.a.d(getView(), this.mDragLayout, targetAnimViewDataPosViewAttrs, new AnonymousClass3(), f, f2, f3, true, true);
        } else {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(getActivity()).g(new com.xunmeng.pinduoduo.arch.foundation.a.d(this) { // from class: com.xunmeng.pinduoduo.mall.comment.k

                /* renamed from: a  reason: collision with root package name */
                private final MallCommentListBrowserFragment f17524a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.d
                public boolean test(Object obj) {
                    return this.f17524a.L((FragmentActivity) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f17524a = this;
                }
            }).f(l.b);
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public ViewAttrs getTargetAnimViewDataPosViewAttrs() {
        List<ViewAttrs> viewAttrsList = getPhotoBrowserConfig().getViewAttrsList();
        if (viewAttrsList.isEmpty()) {
            return null;
        }
        int s = getPagerAdapter().s() - this.T;
        if (s >= com.xunmeng.pinduoduo.aop_defensor.l.u(viewAttrsList)) {
            return (ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.y(viewAttrsList, com.xunmeng.pinduoduo.aop_defensor.l.u(viewAttrsList) - 1);
        }
        if (s <= 0) {
            return (ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.y(viewAttrsList, 0);
        }
        return (ViewAttrs) com.xunmeng.pinduoduo.aop_defensor.l.y(viewAttrsList, s);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment, com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment
    public void initViews(View view) {
        super.initViews(view);
        this.W = (RelativeLayout) view.findViewById(R.id.pdd_res_0x7f09064d);
        this.X = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f090650);
        this.Y = (LottieAnimationView) view.findViewById(R.id.pdd_res_0x7f090651);
        this.Z = (TextView) view.findViewById(R.id.pdd_res_0x7f09064f);
        this.f.setOnClickListener(this);
        this.aa = (IconSVGView) view.findViewById(R.id.pdd_res_0x7f091376);
        this.ab = (TextView) view.findViewById(R.id.pdd_res_0x7f091375);
        this.ac = (LottieAnimationView) view.findViewById(R.id.pdd_res_0x7f0905e5);
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0908ad);
        findViewById.getClass();
        View view2 = findViewById;
        com.xunmeng.pinduoduo.aop_defensor.l.T(view2, 0);
        findViewById.getClass();
        view2.setOnClickListener(new View.OnClickListener(this) { // from class: com.xunmeng.pinduoduo.mall.comment.i

            /* renamed from: a  reason: collision with root package name */
            private final MallCommentListBrowserFragment f17522a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view3) {
                this.f17522a.N(view3);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17522a = this;
            }
        });
        ThreadPool.getInstance().ioTask(ThreadBiz.Mall, "MallCommentListBrowserFragment#initViews", new Runnable(this) { // from class: com.xunmeng.pinduoduo.mall.comment.j

            /* renamed from: a  reason: collision with root package name */
            private final MallCommentListBrowserFragment f17523a;

            @Override // java.lang.Runnable
            public void run() {
                this.f17523a.M();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f17523a = this;
            }
        });
        au();
        at();
        D(getPhotoBrowserConfig().getDefaultDataIndex());
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        int id = view.getId();
        if (id == R.id.pdd_res_0x7f09064e) {
            if (view.getTag() instanceof MallCommentInfoEntity.CommentEntity) {
                MallCommentInfoEntity.CommentEntity commentEntity = (MallCommentInfoEntity.CommentEntity) view.getTag();
                ar(commentEntity);
                this.o.e(this.n, this, commentEntity, false, this.i);
                EventTrackSafetyUtils.with(this).pageElSn(2949055).append("review_id", com.xunmeng.pinduoduo.mall.c.a.b(commentEntity)).append("exps", this.f17505a.getExtraParams()).click().track();
            }
        } else if (id == R.id.pdd_res_0x7f091374 && (view.getTag() instanceof MallCommentInfoEntity.CommentEntity)) {
            final MallCommentInfoEntity.CommentEntity commentEntity2 = (MallCommentInfoEntity.CommentEntity) view.getTag();
            ar(this.U);
            EventTrackSafetyUtils.with(this).pageElSn(2949056).append("review_id", com.xunmeng.pinduoduo.mall.c.a.b(commentEntity2)).append("exps", this.f17505a.getExtraParams()).append("tag_id", this.t).click().track();
            if (!com.aimi.android.common.auth.b.K()) {
                RouterService.getInstance().go(this.n, "login.html", null);
                return;
            }
            MallCommentInfoEntity.GoodsEntity goodsInfo = commentEntity2.getGoodsInfo();
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "review_id", commentEntity2.getReviewId());
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "pgc_id", commentEntity2.getPgcId());
            if (goodsInfo != null) {
                str = goodsInfo.getGoodsId();
            } else {
                str = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.aop_defensor.l.I(hashMap, "goods_id", str);
            cb.v((Activity) this.n, hashMap, new com.xunmeng.pinduoduo.popup.highlayer.a.a() { // from class: com.xunmeng.pinduoduo.mall.comment.MallCommentListBrowserFragment.1
                @Override // com.xunmeng.pinduoduo.popup.highlayer.a.a
                public void a(JSONObject jSONObject) {
                    if (jSONObject != null) {
                        int optInt = jSONObject.optInt("reply_count", 0);
                        commentEntity2.setReviewCount(optInt);
                        com.xunmeng.pinduoduo.aop_defensor.l.O(MallCommentListBrowserFragment.this.ab, ae.g(optInt));
                        MallCommentListBrowserFragment.this.aw(commentEntity2, "mall_msg_notify_com_reply");
                    }
                }
            });
        }
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, android.support.v4.view.ViewPager.OnPageChangeListener
    public void onPageSelected(int i) {
        B(i);
        D(i);
        at();
    }

    @Override // com.xunmeng.pinduoduo.app_base_photo_browser.BasePhotoBrowserFragment, com.xunmeng.pinduoduo.drag.DragLayout.a
    public boolean supportDrag() {
        if (!getPhotoBrowserConfig().isEnableDrag()) {
            return false;
        }
        com.xunmeng.pinduoduo.app_base_photo_browser.c.b i = getPagerAdapter().i();
        PhotoBrowserItemEntity j = getPagerAdapter().j();
        if (j == null || !(i instanceof co) || j.getImageLoadState() != 2) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:35:? A[RETURN, SYNTHETIC] */
    @Override // com.xunmeng.pinduoduo.mall.comment.MallBaseCommentBrowserFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void v() {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.mall.comment.MallCommentListBrowserFragment.v():void");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void N(View view) {
        G();
    }
}
