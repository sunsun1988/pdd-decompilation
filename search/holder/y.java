package com.xunmeng.pinduoduo.search.holder;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.api_router.interfaces.RouterService;
import com.xunmeng.pinduoduo.common.track.EventTrackSafetyUtils;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.search.entity.SearchResultEntity;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import java.lang.ref.WeakReference;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public final class y extends RecyclerView.OnScrollListener {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f20317a;
    private static final int l = NewBaseApplication.c().getResources().getDimensionPixelSize(R.dimen.pdd_res_0x7f080120);
    public final Context b;
    private SearchResultEntity n;
    private WeakReference<s> o;
    private final String k = "SearchSimilarEntryHolder";
    private int m = -1;
    public AnimatorSet c = null;

    private View p(View view) {
        ViewStub viewStub;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{view}, this, f20317a, false, 22820);
        if (c.f1422a) {
            return (View) c.b;
        }
        View findViewById = view.findViewById(R.id.pdd_res_0x7f0905e6);
        if (findViewById == null && (viewStub = (ViewStub) view.findViewById(R.id.pdd_res_0x7f0905e7)) != null) {
            return viewStub.inflate();
        }
        return findViewById;
    }

    public void d(boolean z) {
        s sVar;
        View view;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f20317a, false, 22806).f1422a && !com.xunmeng.pinduoduo.app_search_common.g.s.a() && com.xunmeng.pinduoduo.search.s.u.W() && !z && this.m != -1 && this.n != null) {
            WeakReference<s> weakReference = this.o;
            final View view2 = null;
            if (weakReference != null) {
                sVar = weakReference.get();
            } else {
                sVar = null;
            }
            if (sVar != null) {
                view2 = sVar.itemView;
            }
            if (view2 == null) {
                return;
            }
            Object tag = view2.getTag(R.id.pdd_res_0x7f090295);
            if (!(tag instanceof Integer) || com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag) != 0 || (view = sVar.B) == null) {
                return;
            }
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = view.getMeasuredHeight();
            view.setLayoutParams(layoutParams);
            final View p = p(view2);
            if (p == null) {
                return;
            }
            ViewGroup viewGroup = sVar.z;
            int i = l;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(viewGroup, "translationY", -i);
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(sVar.m, "translationY", -i);
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(sVar.n, "translationY", -i);
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(p, "translationY", -i);
            AnimatorSet animatorSet = new AnimatorSet();
            this.c = animatorSet;
            animatorSet.playTogether(ofFloat4, ofFloat, ofFloat2, ofFloat3);
            this.c.setDuration(500L);
            this.c.addListener(new Animator.AnimatorListener() { // from class: com.xunmeng.pinduoduo.search.holder.y.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f20318a;

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    if (com.android.efix.d.c(new Object[]{animator}, this, f20318a, false, 22807).f1422a) {
                        return;
                    }
                    view2.setTag(R.id.pdd_res_0x7f090295, 2);
                    y.this.c = null;
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                    if (com.android.efix.d.c(new Object[]{animator}, this, f20318a, false, 22800).f1422a) {
                        return;
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.T(p, 0);
                    view2.setTag(R.id.pdd_res_0x7f090295, 1);
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }
            });
            this.n.setSimilarEntryAnimationEnd(true);
            EventTrackSafetyUtils.with(this.b).appendSafely("btn_idx", (Object) Integer.valueOf(this.m)).appendSafely("goods_id", this.n.goods_id).pageElSn(8809506).impr().track();
            i(sVar, this.n, this.m);
            this.m = -1;
            this.c.start();
        }
    }

    public void e(SearchResultEntity searchResultEntity, s sVar, int i, int i2) {
        SearchResultEntity.d similarTagInfo;
        if (!com.android.efix.d.c(new Object[]{searchResultEntity, sVar, new Integer(i), new Integer(i2)}, this, f20317a, false, 22824).f1422a && !com.xunmeng.pinduoduo.app_search_common.g.s.a() && com.xunmeng.pinduoduo.search.s.u.W() && (similarTagInfo = searchResultEntity.getSimilarTagInfo()) != null && similarTagInfo.a() == 2) {
            PLog.logI("SearchSimilarEntryHolder", "click position=" + i, "0");
            this.n = searchResultEntity;
            this.o = new WeakReference<>(sVar);
            this.m = i2;
            View view = sVar.itemView;
            Object tag = view.getTag(R.id.pdd_res_0x7f090295);
            if (tag == null) {
                view.setTag(R.id.pdd_res_0x7f090295, 0);
            }
            if ((tag instanceof Integer) && com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) tag) == 3) {
                view.setTag(R.id.pdd_res_0x7f090295, 0);
            }
        }
    }

    public void f() {
        if (!com.android.efix.d.c(new Object[0], this, f20317a, false, 22825).f1422a && com.xunmeng.pinduoduo.search.s.u.W() && this.c != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076hZ", "0");
            this.c.cancel();
        }
    }

    public void g(final s sVar, final SearchResultEntity searchResultEntity, final int i) {
        View view;
        final View findViewById;
        boolean z = false;
        if (com.android.efix.d.c(new Object[]{sVar, searchResultEntity, new Integer(i)}, this, f20317a, false, 22827).f1422a || com.xunmeng.pinduoduo.app_search_common.g.s.a() || !com.xunmeng.pinduoduo.search.s.u.W() || searchResultEntity == null || (findViewById = (view = sVar.itemView).findViewById(R.id.pdd_res_0x7f090813)) == null) {
            return;
        }
        if (view.getTag(R.id.pdd_res_0x7f090295) != null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076i1", "0");
            j(sVar, 0);
            view.setTag(R.id.pdd_res_0x7f090295, null);
        }
        ViewGroup.LayoutParams layoutParams = findViewById.getLayoutParams();
        layoutParams.height = -2;
        findViewById.setLayoutParams(layoutParams);
        SearchResultEntity.d similarTagInfo = searchResultEntity.getSimilarTagInfo();
        if (similarTagInfo != null && searchResultEntity.isSimilarEntryAnimationEnd() && similarTagInfo.a() == 2) {
            z = true;
        }
        if (view.getTag(R.id.pdd_res_0x7f090295) == null && z) {
            if (sVar.B != null) {
                ThreadPool.getInstance().postTaskWithView(sVar.B, ThreadBiz.Search, "SearchSimilarEntryHolder#bindSearchResultDoubleViewHolder", new Runnable() { // from class: com.xunmeng.pinduoduo.search.holder.y.2

                    /* renamed from: a  reason: collision with root package name */
                    public static com.android.efix.a f20319a;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (com.android.efix.d.c(new Object[0], this, f20319a, false, 22798).f1422a) {
                            return;
                        }
                        y.this.h(sVar, findViewById, i);
                        y.this.i(sVar, searchResultEntity, i);
                    }
                });
                return;
            }
            return;
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00076i2", "0");
    }

    public void h(s sVar, View view, int i) {
        if (com.android.efix.d.c(new Object[]{sVar, view, new Integer(i)}, this, f20317a, false, 22828).f1422a) {
            return;
        }
        PLog.logI("SearchSimilarEntryHolder", "dataPosition = " + i + ",这个位置应保持平移的状态，但是当前item不是，需要展示找同款入口，container.getMeasuredHeight=" + view.getMeasuredHeight(), "0");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = view.getMeasuredHeight();
        view.setLayoutParams(layoutParams);
        j(sVar, -l);
        sVar.itemView.setTag(R.id.pdd_res_0x7f090295, 2);
    }

    public void i(final s sVar, final SearchResultEntity searchResultEntity, final int i) {
        View p;
        if (com.android.efix.d.c(new Object[]{sVar, searchResultEntity, new Integer(i)}, this, f20317a, false, 22829).f1422a || (p = p(sVar.itemView)) == null) {
            return;
        }
        p.setOnClickListener(new View.OnClickListener() { // from class: com.xunmeng.pinduoduo.search.holder.y.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f20320a;

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                SearchResultEntity searchResultEntity2;
                if (!com.android.efix.d.c(new Object[]{view}, this, f20320a, false, 22801).f1422a && (searchResultEntity2 = searchResultEntity) != null && searchResultEntity2.goods_id != null) {
                    String b = com.xunmeng.pinduoduo.search.dislikev2.f.b(searchResultEntity);
                    String goods_name = searchResultEntity.getGoods_name();
                    String str = searchResultEntity.goods_id;
                    if (b == null) {
                        b = com.pushsdk.a.d;
                    }
                    RouterService.getInstance().go(y.this.b, com.xunmeng.pinduoduo.search.s.j.m(goods_name, str, b), null);
                    searchResultEntity.setSimilarEntryAnimationEnd(false);
                    EventTrackSafetyUtils.with(y.this.b).pageElSn(8809506).appendSafely("btn_idx", (Object) Integer.valueOf(i)).appendSafely("goods_id", searchResultEntity.goods_id).click().track();
                    HandlerBuilder.getMainHandler(ThreadBiz.Search).postDelayed("SearchSimilarEntryHolder#setDoubleSimilarEntryOnClickListener", new Runnable() { // from class: com.xunmeng.pinduoduo.search.holder.y.3.1

                        /* renamed from: a  reason: collision with root package name */
                        public static com.android.efix.a f20321a;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (com.android.efix.d.c(new Object[0], this, f20321a, false, 22803).f1422a) {
                                return;
                            }
                            y.this.j(sVar, 0);
                            sVar.itemView.setTag(R.id.pdd_res_0x7f090295, 3);
                        }
                    }, 200L);
                }
            }
        });
    }

    public void j(s sVar, int i) {
        if (com.android.efix.d.c(new Object[]{sVar, new Integer(i)}, this, f20317a, false, 22830).f1422a) {
            return;
        }
        if (sVar.z != null) {
            sVar.z.setTranslationY(i);
        }
        if (sVar.m != null) {
            sVar.m.setTranslationY(i);
        }
        if (sVar.n != null) {
            sVar.n.setTranslationY(i);
        }
        View p = p(sVar.itemView);
        if (p == null) {
            return;
        }
        p.setTranslationY(i);
        if (i != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(p, 0);
        } else {
            com.xunmeng.pinduoduo.aop_defensor.l.T(p, 8);
        }
    }

    @Override // android.support.v7.widget.RecyclerView.OnScrollListener
    public void onScrolled(RecyclerView recyclerView, int i, int i2) {
        AnimatorSet animatorSet;
        s sVar;
        if (com.android.efix.d.c(new Object[]{recyclerView, new Integer(i), new Integer(i2)}, this, f20317a, false, 22813).f1422a) {
            return;
        }
        super.onScrolled(recyclerView, i, i2);
        if (com.xunmeng.pinduoduo.search.s.u.W() && (animatorSet = this.c) != null && animatorSet.isRunning()) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00076hY", "0");
            this.c.cancel();
            WeakReference<s> weakReference = this.o;
            View view = null;
            if (weakReference != null) {
                sVar = weakReference.get();
            } else {
                sVar = null;
            }
            if (sVar != null) {
                view = sVar.itemView;
            }
            if (view == null) {
                return;
            }
            j(sVar, -l);
            view.setTag(R.id.pdd_res_0x7f090295, 2);
        }
    }

    public y(Context context, com.xunmeng.pinduoduo.search.c cVar) {
        this.b = context;
    }
}
