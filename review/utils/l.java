package com.xunmeng.pinduoduo.review.utils;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.airbnb.lottie.LottieAnimationView;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.api_review.entity.Comment;
import com.xunmeng.pinduoduo.review.utils.l;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.util.ImString;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import java.io.InputStream;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class l {

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public interface a {
        void a(boolean z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void h(LottieAnimationView lottieAnimationView, String str, a aVar) {
        try {
            lottieAnimationView.setAnimationFromJson(str, null);
            if (aVar != null) {
                aVar.a(true);
            }
        } catch (Exception e) {
            Logger.logE("ReviewReplyUtils", "initFavAnimation failed, e=" + e, "0");
            if (aVar != null) {
                aVar.a(false);
            }
        }
    }

    public static void b(com.xunmeng.pinduoduo.review.entity.h hVar, int i, List<com.xunmeng.pinduoduo.api_review.entity.a> list) {
        hVar.p = i;
        List<com.xunmeng.pinduoduo.api_review.entity.a> B = hVar.B();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
            if (B != null && !B.isEmpty()) {
                com.xunmeng.pinduoduo.api_review.entity.a aVar = (com.xunmeng.pinduoduo.api_review.entity.a) com.xunmeng.pinduoduo.aop_defensor.l.y(B, 0);
                if (!((com.xunmeng.pinduoduo.api_review.entity.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).equals(aVar)) {
                    list.add(aVar);
                }
            }
            hVar.C(list);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 2) {
            hVar.C(list);
        }
    }

    public static void e(final LottieAnimationView lottieAnimationView, final IconSVGView iconSVGView) {
        iconSVGView.setVisibility(8);
        lottieAnimationView.setVisibility(0);
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: com.xunmeng.pinduoduo.review.utils.l.1
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                super.onAnimationCancel(animator);
                IconSVGView.this.setVisibility(0);
                lottieAnimationView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                IconSVGView.this.setVisibility(0);
                lottieAnimationView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
            }
        });
        lottieAnimationView.playAnimation();
    }

    public static void f(final LottieAnimationView lottieAnimationView, final int i, final a aVar) {
        if (lottieAnimationView == null) {
            return;
        }
        HandlerBuilder.shareHandler(ThreadBiz.Goods).post("ReviewReplyUtils#initFavAnimation", new Runnable(i, lottieAnimationView, aVar) { // from class: com.xunmeng.pinduoduo.review.utils.m

            /* renamed from: a  reason: collision with root package name */
            private final int f19893a;
            private final LottieAnimationView b;
            private final l.a c;

            @Override // java.lang.Runnable
            public void run() {
                l.g(this.f19893a, this.b, this.c);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f19893a = i;
                this.b = lottieAnimationView;
                this.c = aVar;
            }
        });
    }

    public static void a(Comment comment, int i, List<com.xunmeng.pinduoduo.api_review.entity.a> list) {
        comment.setReplyCount(i);
        List<com.xunmeng.pinduoduo.api_review.entity.a> commentReplyList = comment.getCommentReplyList();
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 1) {
            if (commentReplyList != null && !commentReplyList.isEmpty()) {
                com.xunmeng.pinduoduo.api_review.entity.a aVar = (com.xunmeng.pinduoduo.api_review.entity.a) com.xunmeng.pinduoduo.aop_defensor.l.y(commentReplyList, 0);
                if (!((com.xunmeng.pinduoduo.api_review.entity.a) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).equals(aVar)) {
                    list.add(aVar);
                }
            }
            comment.setCommentReplyList(list);
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) == 2) {
            comment.setCommentReplyList(list);
        }
    }

    public static String c(int i) {
        if (i == 0) {
            return ImString.getString((int) R.string.app_review_reply_no_comment);
        }
        if (i > 0 && i < 10000) {
            return String.valueOf(i);
        }
        if (i >= 10000 && i <= 100000) {
            if (i % 10000 == 0) {
                return ImString.format(R.string.app_review_text_dozens_of_thousand, Integer.valueOf(i / 10000));
            }
            double d = i;
            Double.isNaN(d);
            return ImString.format(R.string.app_review_text_dozens_of_thousand, com.xunmeng.pinduoduo.aop_defensor.h.h("%.1f", Double.valueOf(d / 10000.0d)));
        } else if (i > 100000) {
            return ImString.get(R.string.app_review_reply_fav_max_count);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074EZ\u0005\u0007%d", "0", Integer.valueOf(i));
            return ImString.getString((int) R.string.app_review_reply_no_comment);
        }
    }

    public static String d(int i) {
        if (i == 0) {
            return ImString.get(R.string.app_review_reply_like_tip);
        }
        if (i > 0 && i < 10000) {
            return String.valueOf(i);
        }
        if (i >= 10000 && i <= 100000) {
            if (i % 10000 == 0) {
                return ImString.format(R.string.app_review_text_dozens_of_thousand, Integer.valueOf(i / 10000));
            }
            double d = i;
            Double.isNaN(d);
            return ImString.format(R.string.app_review_text_dozens_of_thousand, com.xunmeng.pinduoduo.aop_defensor.h.h("%.1f", Double.valueOf(d / 10000.0d)));
        } else if (i > 100000) {
            return ImString.get(R.string.app_review_reply_fav_max_count);
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074Fs\u0005\u0007%d", "0", Integer.valueOf(i));
            return ImString.get(R.string.app_review_reply_like_tip);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void g(int i, final LottieAnimationView lottieAnimationView, final a aVar) {
        String str;
        com.xunmeng.pinduoduo.arch.vita.fs.d.a x = com.xunmeng.pinduoduo.arch.vita.k.a().x("com.xunmeng.pinduoduo.native.config");
        if (x == null) {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00074FB", "0");
            return;
        }
        if (i == 0) {
            str = "review_list_fav_animation.json";
        } else {
            str = "review_browse_fav_animation.json";
        }
        try {
            InputStream e = x.e(str);
            if (e != null) {
                final String g = com.aimi.android.common.util.g.g(e);
                Runnable runnable = new Runnable(lottieAnimationView, g, aVar) { // from class: com.xunmeng.pinduoduo.review.utils.n

                    /* renamed from: a  reason: collision with root package name */
                    private final LottieAnimationView f19894a;
                    private final String b;
                    private final l.a c;

                    @Override // java.lang.Runnable
                    public void run() {
                        l.h(this.f19894a, this.b, this.c);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.f19894a = lottieAnimationView;
                        this.b = g;
                        this.c = aVar;
                    }
                };
                if (com.xunmeng.pinduoduo.review.c.a.a()) {
                    HandlerBuilder.getMainHandler(ThreadBiz.Goods).post("ReviewReplyUtils#initFavAnimationMain", runnable);
                } else {
                    runnable.run();
                }
            }
        } finally {
            x.k();
        }
    }
}
