package com.xunmeng.pinduoduo.goods.holder;

import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.OnLifecycleEvent;
import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.aimi.android.common.stat.EventStat;
import com.aimi.android.common.stat.util.NewEventTrackerUtils;
import com.xunmeng.core.log.Logger;
import com.xunmeng.pinduoduo.adapter_sdk.message.BotMessageConstants;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleConstraintLayout;
import com.xunmeng.pinduoduo.app_base_ui.widget.TimerViewSwitcher;
import com.xunmeng.pinduoduo.basekit.message.Message0;
import com.xunmeng.pinduoduo.basekit.message.MessageCenter;
import com.xunmeng.pinduoduo.basekit.message.MessageReceiver;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.goods.GoodsViewModel;
import com.xunmeng.pinduoduo.goods.ProductDetailFragment;
import com.xunmeng.pinduoduo.goods.entity.CombineGroup;
import com.xunmeng.pinduoduo.goods.entity.LeibnizResponse;
import com.xunmeng.pinduoduo.goods.entity.MemberInfo;
import com.xunmeng.pinduoduo.goods.util.ax;
import com.xunmeng.pinduoduo.goods.util.ay;
import com.xunmeng.pinduoduo.service.comment.ICommentTrack;
import com.xunmeng.pinduoduo.ui.widget.DividerLinearLayout;
import com.xunmeng.pinduoduo.widget.IconSVGView;
import com.xunmeng.router.Router;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class MergeGroupViewHolder extends au implements android.arch.lifecycle.f, View.OnClickListener, ViewSwitcher.ViewFactory, MessageReceiver, com.xunmeng.pinduoduo.goods.holder.c.a, m {
    public static com.android.efix.a efixTag;
    protected int HEIGHT_ONE_GROUP;
    private View bottomDivider;
    private com.xunmeng.pinduoduo.goods.holder.a childTopGroup;
    private final ICommentTrack commentTrack;
    protected View containerLayout;
    private int currentGroupStyle;
    protected FlexibleConstraintLayout fclBg;
    protected FlexibleConstraintLayout fclInnerBannerBg;
    protected FlexibleConstraintLayout fclInnerBg;
    private int fixedRealTimeInterval;
    private boolean forceUseNewTimer;
    private com.xunmeng.pinduoduo.goods.model.m goodsModel;
    private com.xunmeng.pinduoduo.goods.model.ad groupMode;
    private boolean hasTwoMember;
    private LinkedList<CombineGroup> hasTwoPxqGroup;
    protected IconSVGView icon;
    private LayoutInflater inflater;
    private boolean isSingleGroup;
    private String lastGoodsId;
    protected int lastPoint;
    protected View llContainer;
    protected DividerLinearLayout llTitle;
    private int loopTitleType;
    private WeakReference<ProductDetailFragment> mFragmentRef;
    private a mTimer;
    private int maxPxq;
    private final int minTimeInterval;
    private LinkedList<CombineGroup> otherGroup;
    private View pxqDivider;
    protected TextView seeMore;
    protected long startTime;
    protected TimerViewSwitcher switcher;
    protected TimerViewSwitcher titleSwitcher;
    protected CountDownTimer titleTimer;
    private View topDivider;
    private View topGroupContent;
    protected TextView tvTitle;

    private void adaptUiForLoopTitle(int i) {
        TimerViewSwitcher timerViewSwitcher;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 7641).f1422a || (timerViewSwitcher = this.titleSwitcher) == null) {
            return;
        }
        timerViewSwitcher.setVisibility(8);
        this.titleSwitcher.e();
        CountDownTimer countDownTimer = this.titleTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        this.llTitle.setVisibility(0);
        if (i != 0 && i != 1 && com.xunmeng.pinduoduo.aop_defensor.l.w(this.hasTwoPxqGroup) <= 0 && com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup) != 0) {
            this.llTitle.setVisibility(8);
            if (com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup) <= 2 && i == 2) {
                this.titleTimer = getTitleTimer();
                this.titleSwitcher.setVisibility(0);
                this.titleSwitcher.setInAnimation(this.itemView.getContext(), R.anim.pdd_res_0x7f0100a7);
                this.titleSwitcher.setOutAnimation(this.itemView.getContext(), R.anim.pdd_res_0x7f0100a8);
                this.titleSwitcher.setTimer(this.titleTimer);
                this.titleTimer.start();
            }
        }
    }

    private void adaptUiForUpStyle(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, efixTag, false, 7646).f1422a) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = this.pxqDivider.getLayoutParams();
        if (layoutParams instanceof LinearLayout.LayoutParams) {
            ((LinearLayout.LayoutParams) layoutParams).setMargins(0, 0, 0, 0);
        }
        this.topGroupContent.getLayoutParams().height = com.xunmeng.pinduoduo.goods.utils.a.W + com.xunmeng.pinduoduo.goods.utils.a.c;
        if (this.llTitle.getLayoutParams() instanceof FrameLayout.LayoutParams) {
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) this.llTitle.getLayoutParams();
            layoutParams2.height = i;
            layoutParams2.topMargin = i2;
            TextView textView = this.tvTitle;
            if (textView != null) {
                textView.setTextSize(1, 14.0f);
            }
        }
    }

    private void adaptUiWithNoBg() {
        View findViewById;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7648).f1422a || this.itemView.getContext() == null) {
            return;
        }
        Context context = this.itemView.getContext();
        this.HEIGHT_ONE_GROUP = com.xunmeng.pinduoduo.goods.utils.a.W;
        adaptUiForUpStyle(com.xunmeng.pinduoduo.goods.utils.a.B, com.xunmeng.pinduoduo.goods.utils.a.g);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.bottomDivider, 0);
        if (this.goodsDynamicSection != null && this.goodsDynamicSection.getData() != null && this.topDivider != null) {
            boolean z = true;
            if (com.xunmeng.pinduoduo.basekit.util.l.q(com.xunmeng.pinduoduo.basekit.util.l.g(this.goodsDynamicSection.getData(), "control"), "top_line") != 1) {
                z = false;
            }
            if (z) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.topDivider, 0);
            }
        }
        this.llTitle.setDividerHeight(0);
        this.llTitle.setBackgroundColor(context.getResources().getColor(R.color.pdd_res_0x7f060086));
        View currentView = this.switcher.getCurrentView();
        View view = null;
        if (currentView == null) {
            findViewById = null;
        } else {
            findViewById = currentView.findViewById(R.id.pdd_res_0x7f0905ce);
        }
        if (findViewById != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
        }
        View nextView = this.switcher.getNextView();
        if (nextView != null) {
            view = nextView.findViewById(R.id.pdd_res_0x7f0905ce);
        }
        if (view != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(view, 8);
        }
    }

    private void bindChild(CombineGroup combineGroup, CombineGroup combineGroup2) {
        if (com.android.efix.d.c(new Object[]{combineGroup, combineGroup2}, this, efixTag, false, 7687).f1422a) {
            return;
        }
        bindChild(combineGroup, combineGroup2, null);
    }

    private void bindChild(CombineGroup combineGroup, CombineGroup combineGroup2, LeibnizResponse.a aVar) {
        int i;
        List<com.xunmeng.pinduoduo.goods.entity.l> d;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{combineGroup, combineGroup2, aVar}, this, efixTag, false, 7689).f1422a) {
            return;
        }
        View currentView = this.switcher.getCurrentView();
        if (currentView != null && currentView.getTag().getClass().isArray()) {
            stopChildView((Object[]) currentView.getTag());
        }
        View nextView = this.switcher.getNextView();
        if (nextView.getTag().getClass().isArray()) {
            Object[] objArr = (Object[]) nextView.getTag();
            i = (bindItem((com.xunmeng.pinduoduo.goods.holder.a) objArr[0], combineGroup) ? 1 : 0) + 0 + (bindItem((com.xunmeng.pinduoduo.goods.holder.a) objArr[1], combineGroup2) ? 1 : 0);
        } else {
            i = 0;
        }
        View findViewById = nextView.findViewById(R.id.pdd_res_0x7f090ebd);
        if (findViewById != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
        }
        if (aVar == null) {
            d = null;
        } else {
            d = aVar.d();
        }
        if (findViewById != null && d != null && com.xunmeng.pinduoduo.aop_defensor.l.u(d) != 0) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            TextView textView = (TextView) nextView.findViewById(R.id.pdd_res_0x7f091962);
            com.xunmeng.pinduoduo.goods.utils.b.r(textView, com.xunmeng.pinduoduo.goods.util.ae.h(textView, d, 14, false, com.xunmeng.pinduoduo.goods.utils.a.c));
            trackLoopTitle(aVar);
        }
        TimerViewSwitcher timerViewSwitcher = this.switcher;
        if (timerViewSwitcher.getDisplayedChild() == 0) {
            i2 = 1;
        }
        timerViewSwitcher.setDisplayedChild(i2);
        ViewGroup.LayoutParams layoutParams = this.switcher.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.HEIGHT_ONE_GROUP * i;
            if (findViewById != null && findViewById.getVisibility() == 0) {
                layoutParams.height += com.xunmeng.pinduoduo.goods.utils.a.B + com.xunmeng.pinduoduo.goods.utils.a.g;
            }
            this.switcher.setLayoutParams(layoutParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bindChildForTimeStub(int i, int i2) {
        CombineGroup combineGroup;
        LeibnizResponse.a aVar;
        LeibnizResponse.a aVar2;
        List<LeibnizResponse.a> loopTitleData;
        int i3;
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, efixTag, false, 7681).f1422a) {
            return;
        }
        if (i != 1 && i != 2) {
            return;
        }
        LinkedList<CombineGroup> linkedList = this.otherGroup;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList) <= i) {
            this.switcher.e();
            return;
        }
        CombineGroup combineGroup2 = null;
        if (i == 2) {
            int i4 = i2 * 2;
            combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(linkedList, i4 % com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList));
            CombineGroup combineGroup3 = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(linkedList, (i4 + 1) % com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList));
            if (com.xunmeng.pinduoduo.goods.util.j.cl() && com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup) > 2 && com.xunmeng.pinduoduo.aop_defensor.l.w(this.hasTwoPxqGroup) == 0) {
                int i5 = this.loopTitleType;
                if (i5 != 2) {
                    if (i5 == 3 && (loopTitleData = getLoopTitleData(true)) != null && com.xunmeng.pinduoduo.aop_defensor.l.u(loopTitleData) > 0) {
                        String nickname = combineGroup.getNickname(0);
                        if (ScreenUtil.getDisplayDensity() > com.xunmeng.pinduoduo.goods.utils.a.aM + com.xunmeng.pinduoduo.goods.utils.a.ak) {
                            i3 = com.xunmeng.pinduoduo.goods.utils.a.aI;
                        } else {
                            i3 = com.xunmeng.pinduoduo.goods.utils.a.ar;
                        }
                        String i6 = com.xunmeng.pinduoduo.goods.util.q.i(this.itemView.getContext(), nickname, i3, 15);
                        aVar2 = (LeibnizResponse.a) com.xunmeng.pinduoduo.aop_defensor.l.y(loopTitleData, 0);
                        processDefaultLoopTitle(aVar2, i6);
                        combineGroup2 = aVar2;
                    }
                } else {
                    List<LeibnizResponse.a> loopTitleData2 = getLoopTitleData(false);
                    if (loopTitleData2 != null && com.xunmeng.pinduoduo.aop_defensor.l.u(loopTitleData2) > 1) {
                        aVar2 = (LeibnizResponse.a) com.xunmeng.pinduoduo.aop_defensor.l.y(loopTitleData2, i2 % com.xunmeng.pinduoduo.aop_defensor.l.u(loopTitleData2));
                        combineGroup2 = aVar2;
                    }
                }
            }
            CombineGroup combineGroup4 = combineGroup2;
            combineGroup2 = combineGroup3;
            aVar = combineGroup4;
        } else {
            combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(linkedList, i2 % com.xunmeng.pinduoduo.aop_defensor.l.u(linkedList));
            aVar = null;
        }
        bindChild(combineGroup, combineGroup2, aVar);
    }

    private void bindNoPxqGroup() {
        CombineGroup combineGroup;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7664).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cs()) {
            MergeChildGroupView.pxqNotShowIconAnimation = false;
        }
        int w = com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup);
        this.childTopGroup.e();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.topGroupContent, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.pxqDivider, 8);
        this.switcher.e();
        if (w > 2) {
            if (com.xunmeng.pinduoduo.goods.util.j.cs()) {
                MergeChildGroupView.canLoopIconAnimation = false;
            }
            a timer = getTimer(2);
            this.switcher.setTimer(timer);
            this.switcher.d();
            timer.b(SystemClock.elapsedRealtime());
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cs()) {
            MergeChildGroupView.canLoopIconAnimation = true;
        }
        clearSwitcher();
        CombineGroup combineGroup2 = null;
        if (com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup) > 0) {
            combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.A(this.otherGroup, 0);
        } else {
            combineGroup = null;
        }
        if (1 < com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup)) {
            combineGroup2 = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.A(this.otherGroup, 1);
        }
        bindChild(combineGroup, combineGroup2);
    }

    private void bindOnePxqGroup() {
        CombineGroup combineGroup;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7662).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cs()) {
            MergeChildGroupView.canLoopIconAnimation = false;
            MergeChildGroupView.pxqNotShowIconAnimation = true;
        }
        int w = com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup);
        bindItem(this.childTopGroup, (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.A(this.hasTwoPxqGroup, 0));
        this.switcher.e();
        if (w > 1) {
            if (this.currentGroupStyle != 5) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.pxqDivider, 0);
            } else {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.pxqDivider, 8);
            }
            a timer = getTimer(1);
            this.switcher.setTimer(timer);
            this.switcher.d();
            timer.b(SystemClock.elapsedRealtime());
            return;
        }
        clearSwitcher();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.pxqDivider, 8);
        if (com.xunmeng.pinduoduo.aop_defensor.l.w(this.otherGroup) > 0) {
            combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.A(this.otherGroup, 0);
        } else {
            combineGroup = null;
        }
        bindChild(combineGroup, null);
    }

    private void bindOtherView(int i) {
        com.xunmeng.pinduoduo.goods.model.ad adVar;
        int i2 = 0;
        if (com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 7657).f1422a || (adVar = this.groupMode) == null) {
            return;
        }
        if (i > 2 && !adVar.m()) {
            IconSVGView iconSVGView = this.icon;
            if (iconSVGView != null) {
                iconSVGView.setVisibility(0);
            }
            this.seeMore.setVisibility(0);
            this.llContainer.setClickable(true);
        } else if (i > 2 && this.groupMode.m()) {
            IconSVGView iconSVGView2 = this.icon;
            if (iconSVGView2 != null) {
                iconSVGView2.setVisibility(0);
            }
            this.seeMore.setVisibility(8);
            this.llContainer.setClickable(true);
        } else {
            IconSVGView iconSVGView3 = this.icon;
            if (iconSVGView3 != null) {
                iconSVGView3.setVisibility(8);
            }
            this.seeMore.setVisibility(8);
            this.llContainer.setClickable(false);
        }
        TextView textView = this.tvTitle;
        if (textView != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.O(textView, this.groupMode.g());
        }
        List<com.xunmeng.pinduoduo.goods.entity.l> i3 = this.groupMode.i();
        if (this.groupMode.m()) {
            i3 = this.groupMode.j();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cq()) {
            resetNormalStyle();
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cq() && this.groupMode.t() != null && this.groupMode.t().f15785a != 0) {
            setGroupCardStyle();
        } else if (com.xunmeng.pinduoduo.goods.util.j.cl() && this.loopTitleType == 1) {
            List<LeibnizResponse.a> loopTitleData = getLoopTitleData(false);
            LeibnizResponse.a aVar = null;
            if (loopTitleData != null && com.xunmeng.pinduoduo.aop_defensor.l.u(loopTitleData) > 0) {
                aVar = (LeibnizResponse.a) com.xunmeng.pinduoduo.aop_defensor.l.y(loopTitleData, 0);
            }
            if (aVar != null) {
                i3 = aVar.d();
            }
            this.seeMore.setVisibility(8);
            com.xunmeng.pinduoduo.goods.utils.b.r(this.tvTitle, com.xunmeng.pinduoduo.goods.util.ae.h(this.tvTitle, i3, 14, false, com.xunmeng.pinduoduo.goods.utils.a.c));
            trackLoopTitle(aVar);
        } else if (i3 != null && com.xunmeng.pinduoduo.goods.util.j.aF()) {
            com.xunmeng.pinduoduo.goods.utils.b.r(this.tvTitle, com.xunmeng.pinduoduo.goods.util.ae.e(i3));
            if (this.seeMore.getVisibility() != 8) {
                i2 = ay.x(this.seeMore);
            }
            int displayWidth = (ScreenUtil.getDisplayWidth() - com.xunmeng.pinduoduo.goods.utils.a.Y) - i2;
            float f = 15.0f;
            if (com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                f = 18.0f;
            }
            ay.B(displayWidth, this.tvTitle, (int) f, 12);
        }
    }

    private void bindSwitcher() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7659).f1422a) {
            return;
        }
        int w = com.xunmeng.pinduoduo.aop_defensor.l.w(this.hasTwoPxqGroup);
        if (w == 0) {
            bindNoPxqGroup();
        } else if (w == 1) {
            bindOnePxqGroup();
        } else if (w == 2) {
            bindTwoPxqGroup();
        } else {
            Logger.logE(com.pushsdk.a.d, "\u0005\u00073C0\u0005\u0007%d", "0", Integer.valueOf(w));
            hideView();
        }
    }

    private void bindTwoPxqGroup() {
        CombineGroup combineGroup;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7661).f1422a) {
            return;
        }
        if (com.xunmeng.pinduoduo.goods.util.j.cs()) {
            MergeChildGroupView.canLoopIconAnimation = true;
            MergeChildGroupView.pxqNotShowIconAnimation = false;
        }
        this.hasTwoMember = false;
        this.switcher.e();
        clearSwitcher();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.pxqDivider, 8);
        this.childTopGroup.e();
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.topGroupContent, 8);
        CombineGroup combineGroup2 = null;
        if (com.xunmeng.pinduoduo.aop_defensor.l.w(this.hasTwoPxqGroup) > 0) {
            combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.A(this.hasTwoPxqGroup, 0);
        } else {
            combineGroup = null;
        }
        if (1 < com.xunmeng.pinduoduo.aop_defensor.l.w(this.hasTwoPxqGroup)) {
            combineGroup2 = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.A(this.hasTwoPxqGroup, 1);
        }
        bindChild(combineGroup, combineGroup2);
    }

    public static boolean checkValid(com.xunmeng.pinduoduo.goods.model.m mVar) {
        com.xunmeng.pinduoduo.goods.model.ad adVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{mVar}, null, efixTag, true, 7636);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return (mVar == null || (adVar = mVar.M) == null || !adVar.f()) ? false : true;
    }

    private void clearSwitcher() {
        TimerViewSwitcher timerViewSwitcher;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7668).f1422a || (timerViewSwitcher = this.switcher) == null) {
            return;
        }
        timerViewSwitcher.e();
        this.switcher.setInAnimation(null);
        this.switcher.setOutAnimation(null);
        this.switcher.setTimer(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<LeibnizResponse.a> getLoopTitleData(boolean z) {
        LeibnizResponse.b bVar;
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, efixTag, false, 7672);
        if (c.f1422a) {
            return (List) c.b;
        }
        com.xunmeng.pinduoduo.goods.model.ad adVar = this.groupMode;
        if (adVar != null) {
            bVar = adVar.h();
        } else {
            bVar = null;
        }
        if (bVar == null) {
            return null;
        }
        if (!z) {
            return bVar.a();
        }
        return bVar.b();
    }

    private int getLoopTitleType() {
        com.xunmeng.pinduoduo.goods.model.ad adVar;
        LeibnizResponse.b h;
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7675);
        if (c.f1422a) {
            return ((Integer) c.b).intValue();
        }
        if (!com.xunmeng.pinduoduo.goods.util.j.cl() || (adVar = this.groupMode) == null || (h = adVar.h()) == null) {
            return 0;
        }
        List<LeibnizResponse.a> a2 = h.a();
        List<LeibnizResponse.a> b2 = h.b();
        if (a2 == null || com.xunmeng.pinduoduo.aop_defensor.l.u(a2) <= 0) {
            return (b2 == null || com.xunmeng.pinduoduo.aop_defensor.l.u(b2) <= 0) ? 0 : 3;
        } else if (com.xunmeng.pinduoduo.aop_defensor.l.u(a2) <= 1) {
            return 1;
        } else {
            return 2;
        }
    }

    private a getTimer(int i) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{new Integer(i)}, this, efixTag, false, 7669);
        if (c.f1422a) {
            return (a) c.b;
        }
        if (this.mTimer == null) {
            if (this.fixedRealTimeInterval < 500) {
                this.fixedRealTimeInterval = 500;
            }
            this.mTimer = new a(Long.MAX_VALUE, 100L, this.fixedRealTimeInterval, this);
        } else if (this.forceUseNewTimer) {
            clearSwitcher();
            this.mTimer.cancel();
            this.mTimer = new a(Long.MAX_VALUE, 100L, this.fixedRealTimeInterval, this);
        }
        this.mTimer.c(i);
        return this.mTimer;
    }

    private CountDownTimer getTitleTimer() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7645);
        if (c.f1422a) {
            return (CountDownTimer) c.b;
        }
        if (this.titleTimer == null) {
            this.titleTimer = new CountDownTimer(Long.MAX_VALUE, 100L) { // from class: com.xunmeng.pinduoduo.goods.holder.MergeGroupViewHolder.2

                /* renamed from: a  reason: collision with root package name */
                int f15893a = 0;
                long b = 0;

                @Override // android.os.CountDownTimer
                public void onTick(long j) {
                    if (MergeGroupViewHolder.this.titleSwitcher != null && com.xunmeng.pinduoduo.util.x.a(MergeGroupViewHolder.this.titleSwitcher.getContext())) {
                        long elapsedRealtime = SystemClock.elapsedRealtime() / ax.f16206a;
                        if (elapsedRealtime == this.b) {
                            return;
                        }
                        this.b = elapsedRealtime;
                        int i = 1;
                        this.f15893a++;
                        Object tag = MergeGroupViewHolder.this.titleSwitcher.getNextView().getTag();
                        List loopTitleData = MergeGroupViewHolder.this.getLoopTitleData(false);
                        if ((tag instanceof b) && loopTitleData != null && com.xunmeng.pinduoduo.aop_defensor.l.u(loopTitleData) > 0) {
                            LeibnizResponse.a aVar = (LeibnizResponse.a) com.xunmeng.pinduoduo.aop_defensor.l.y(loopTitleData, this.f15893a % com.xunmeng.pinduoduo.aop_defensor.l.u(loopTitleData));
                            ((b) tag).b(aVar.d());
                            MergeGroupViewHolder.this.trackLoopTitle(aVar);
                        }
                        TimerViewSwitcher timerViewSwitcher = MergeGroupViewHolder.this.titleSwitcher;
                        if (MergeGroupViewHolder.this.titleSwitcher.getDisplayedChild() != 0) {
                            i = 0;
                        }
                        timerViewSwitcher.setDisplayedChild(i);
                        return;
                    }
                    cancel();
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                }
            };
        }
        return this.titleTimer;
    }

    private void hideView() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7701).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.llContainer, 8);
        this.llTitle.setVisibility(8);
        this.switcher.setVisibility(8);
        this.switcher.e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onSwitcherMove(int i, int i2) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), new Integer(i2)}, this, efixTag, false, 7686).f1422a) {
            return;
        }
        if (this.switcher.getInAnimation() == null) {
            this.switcher.setInAnimation(this.itemView.getContext(), R.anim.pdd_res_0x7f0100a7);
        }
        if (this.switcher.getOutAnimation() == null) {
            this.switcher.setOutAnimation(this.itemView.getContext(), R.anim.pdd_res_0x7f0100a8);
        }
        bindChildForTimeStub(i, i2);
    }

    private void processDefaultLoopTitle(LeibnizResponse.a aVar, String str) {
        if (!com.android.efix.d.c(new Object[]{aVar, str}, this, efixTag, false, 7677).f1422a && aVar != null && aVar.d() != null && !TextUtils.isEmpty(str)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(aVar.d());
            while (V.hasNext()) {
                com.xunmeng.pinduoduo.goods.entity.l lVar = (com.xunmeng.pinduoduo.goods.entity.l) V.next();
                if (lVar != null && lVar.g == 1) {
                    String str2 = lVar.s;
                    String str3 = lVar.f15812a;
                    if (!TextUtils.isEmpty(str2) && str2.contains("#nickname#")) {
                        lVar.f15812a = str2.replace("#nickname#", str);
                    } else if (!TextUtils.isEmpty(str3) && str3.contains("#nickname#")) {
                        lVar.s = str3;
                        lVar.f15812a = str3.replace("#nickname#", str);
                    }
                }
            }
        }
    }

    private void resetNormalStyle() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7655).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.goods.utils.b.v(this.tvTitle, 15);
        View view = this.containerLayout;
        if (view != null) {
            view.setPadding(0, 0, 0, 0);
        }
        ay.r(this.switcher, 0);
        com.xunmeng.pinduoduo.goods.utils.b.j(this.fclBg, 8);
        com.xunmeng.pinduoduo.goods.utils.b.j(this.fclInnerBg, 8);
        com.xunmeng.pinduoduo.goods.utils.b.j(this.fclInnerBannerBg, 8);
        ay.o(this.fclBg, 0);
        ay.p(this.fclBg, 0);
        IconSVGView iconSVGView = this.icon;
        if (iconSVGView != null) {
            iconSVGView.setTextColor(com.xunmeng.pinduoduo.util.r.b("#26000000", -1));
        }
    }

    private void setGroupCardStyle() {
        com.xunmeng.pinduoduo.goods.model.ad adVar;
        com.xunmeng.pinduoduo.goods.entity.a t;
        TextView textView;
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7650).f1422a || (adVar = this.groupMode) == null || (t = adVar.t()) == null) {
            return;
        }
        int i = t.f15785a;
        List<com.xunmeng.pinduoduo.goods.entity.l> d = t.d();
        int b2 = com.xunmeng.pinduoduo.util.r.b(t.b, -65536);
        int b3 = com.xunmeng.pinduoduo.util.r.b(t.c, -65536);
        CharSequence h = com.xunmeng.pinduoduo.goods.util.ae.h(this.tvTitle, d, 14, false, 0);
        ay.t(this.tvTitle, h);
        FlexibleConstraintLayout flexibleConstraintLayout = this.fclBg;
        if (flexibleConstraintLayout != null && this.fclInnerBg != null) {
            com.xunmeng.pinduoduo.goods.utils.b.j(flexibleConstraintLayout, 0);
            com.xunmeng.pinduoduo.amui.flexibleview.a.a render = this.fclBg.getRender();
            render.T(b2);
            com.xunmeng.pinduoduo.amui.flexibleview.a.a render2 = this.fclInnerBg.getRender();
            this.llTitle.setBackgroundColor(0);
            if (i == 1) {
                View view = this.containerLayout;
                if (view != null) {
                    view.setPadding(com.xunmeng.pinduoduo.goods.utils.a.o, 0, com.xunmeng.pinduoduo.goods.utils.a.o, 0);
                }
                IconSVGView iconSVGView = this.icon;
                if (iconSVGView != null) {
                    iconSVGView.setTextColor(com.xunmeng.pinduoduo.util.r.b("#7FFFFFFF", -1));
                }
                render.an(com.xunmeng.pinduoduo.goods.utils.a.i, com.xunmeng.pinduoduo.goods.utils.a.i, com.xunmeng.pinduoduo.goods.utils.a.i, com.xunmeng.pinduoduo.goods.utils.a.i);
                com.xunmeng.pinduoduo.goods.utils.b.j(this.fclInnerBg, 0);
                if (this.fclInnerBg.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ((ConstraintLayout.LayoutParams) this.fclInnerBg.getLayoutParams()).setMargins(com.xunmeng.pinduoduo.goods.utils.a.f, com.xunmeng.pinduoduo.goods.utils.a.J, com.xunmeng.pinduoduo.goods.utils.a.f, com.xunmeng.pinduoduo.goods.utils.a.f);
                }
                render2.T(-1);
                render2.an(com.xunmeng.pinduoduo.goods.utils.a.g, com.xunmeng.pinduoduo.goods.utils.a.g, com.xunmeng.pinduoduo.goods.utils.a.g, com.xunmeng.pinduoduo.goods.utils.a.g);
                ay.r(this.switcher, com.xunmeng.pinduoduo.goods.utils.a.m);
                if (Build.VERSION.SDK_INT >= 17 && (textView = this.tvTitle) != null && d != null) {
                    int fullScreenWidth = ScreenUtil.getFullScreenWidth(com.xunmeng.pinduoduo.goods.util.n.c(textView.getContext())) - com.xunmeng.pinduoduo.goods.utils.a.ak;
                    float d2 = com.xunmeng.pinduoduo.goods.util.ae.d(this.tvTitle, h);
                    float f = com.xunmeng.pinduoduo.goods.utils.a.m;
                    if (com.xunmeng.pinduoduo.aop_defensor.l.u(d) > 0 && ((com.xunmeng.pinduoduo.goods.entity.l) com.xunmeng.pinduoduo.aop_defensor.l.y(d, 0)).g == 3) {
                        f += ScreenUtil.dip2px(((com.xunmeng.pinduoduo.goods.entity.l) com.xunmeng.pinduoduo.aop_defensor.l.y(d, 0)).j);
                    }
                    float f2 = f + d2;
                    Logger.logI(com.pushsdk.a.d, "\u0005\u00073BH\u0005\u0007%s\u0005\u0007%s", "0", Float.valueOf(f2), Integer.valueOf(fullScreenWidth));
                    if (f2 > fullScreenWidth) {
                        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(d);
                        while (V.hasNext()) {
                            com.xunmeng.pinduoduo.goods.entity.l lVar = (com.xunmeng.pinduoduo.goods.entity.l) V.next();
                            if (lVar != null && (lVar.g == 1 || lVar.g == 0)) {
                                lVar.r = true;
                            }
                        }
                        com.xunmeng.pinduoduo.goods.utils.b.v(this.tvTitle, 13);
                        ay.t(this.tvTitle, com.xunmeng.pinduoduo.goods.util.ae.i(this.tvTitle, d, 15, false, 0, 2));
                    }
                }
            } else if (i == 2) {
                View view2 = this.containerLayout;
                if (view2 != null) {
                    view2.setPadding(com.xunmeng.pinduoduo.goods.utils.a.e, 0, com.xunmeng.pinduoduo.goods.utils.a.e, 0);
                }
                ay.o(this.fclBg, com.xunmeng.pinduoduo.goods.utils.a.e);
                ay.p(this.fclBg, com.xunmeng.pinduoduo.goods.utils.a.e);
                IconSVGView iconSVGView2 = this.icon;
                if (iconSVGView2 != null) {
                    iconSVGView2.setTextColor(com.xunmeng.pinduoduo.util.r.b("#7FE02E24", -1));
                }
                render.an(0.0f, 0.0f, com.xunmeng.pinduoduo.goods.utils.a.i, com.xunmeng.pinduoduo.goods.utils.a.i);
                FlexibleConstraintLayout flexibleConstraintLayout2 = this.fclInnerBannerBg;
                if (flexibleConstraintLayout2 != null) {
                    flexibleConstraintLayout2.setVisibility(0);
                    if (Build.VERSION.SDK_INT >= 24) {
                        int b4 = com.xunmeng.pinduoduo.aop_defensor.p.b((Integer) Optional.ofNullable(this.goodsModel).map(u.f15962a).map(v.f15963a).map(w.f15964a).map(x.f15965a).orElse(0));
                        if (b4 == 0) {
                            b4 = 96;
                        }
                        ay.m(this.fclInnerBannerBg, ScreenUtil.dip2px(b4));
                    }
                    GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{b3, b2});
                    gradientDrawable.setShape(0);
                    gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, com.xunmeng.pinduoduo.goods.utils.a.i, com.xunmeng.pinduoduo.goods.utils.a.i, 0.0f, 0.0f});
                    if (Build.VERSION.SDK_INT >= 16) {
                        this.fclInnerBannerBg.setBackground(gradientDrawable);
                    }
                }
                com.xunmeng.pinduoduo.goods.utils.b.j(this.fclInnerBg, 0);
                if (this.fclInnerBg.getLayoutParams() instanceof ConstraintLayout.LayoutParams) {
                    ((ConstraintLayout.LayoutParams) this.fclInnerBg.getLayoutParams()).setMargins(com.xunmeng.pinduoduo.goods.utils.a.f, 0, com.xunmeng.pinduoduo.goods.utils.a.f, com.xunmeng.pinduoduo.goods.utils.a.f);
                }
                render2.T(-1);
                render2.an(com.xunmeng.pinduoduo.goods.utils.a.g, com.xunmeng.pinduoduo.goods.utils.a.g, com.xunmeng.pinduoduo.goods.utils.a.g, com.xunmeng.pinduoduo.goods.utils.a.g);
            }
        }
    }

    private void showView() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7698).f1422a) {
            return;
        }
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.llContainer, 0);
        this.llTitle.setVisibility(0);
        this.switcher.setVisibility(0);
    }

    private void stopChildView(Object[] objArr) {
        if (com.android.efix.d.c(new Object[]{objArr}, this, efixTag, false, 7696).f1422a || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            if (obj instanceof com.xunmeng.pinduoduo.goods.holder.a) {
                ((com.xunmeng.pinduoduo.goods.holder.a) obj).c();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void trackLoopTitle(LeibnizResponse.a aVar) {
        if (!com.android.efix.d.c(new Object[]{aVar}, this, efixTag, false, 7643).f1422a && aVar != null && !aVar.a()) {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.itemView.getContext()).b(8678387).f("benefit_type", aVar.c()).o().p();
            aVar.b(true);
        }
    }

    public boolean bindItem(com.xunmeng.pinduoduo.goods.holder.a aVar, CombineGroup combineGroup) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{aVar, combineGroup}, this, efixTag, false, 7695);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return aVar.d(combineGroup, this.goodsModel, this, this.isSingleGroup, this.hasTwoMember, this.groupMode);
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.m
    public void imprGroupTag(int i, List<com.xunmeng.pinduoduo.goods.entity.h> list) {
        if (com.android.efix.d.c(new Object[]{new Integer(i), list}, this, efixTag, false, 7707).f1422a) {
            return;
        }
        if (list != null) {
            com.xunmeng.pinduoduo.goods.dynamic.b.b.d(this.itemView.getContext(), list);
        } else {
            com.xunmeng.pinduoduo.goods.utils.track.b.b(this.itemView.getContext()).b(4264980).f("tag_type", i).o().p();
        }
    }

    @Override // android.widget.ViewSwitcher.ViewFactory
    public View makeView() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, efixTag, false, 7704);
        if (c.f1422a) {
            return (View) c.b;
        }
        if (this.inflater == null) {
            this.inflater = LayoutInflater.from(this.itemView.getContext());
        }
        LayoutInflater layoutInflater = this.inflater;
        if (layoutInflater == null) {
            return null;
        }
        View inflate = layoutInflater.inflate(R.layout.pdd_res_0x7f0c0791, (ViewGroup) null);
        com.xunmeng.pinduoduo.goods.holder.a aVar = new com.xunmeng.pinduoduo.goods.holder.a((ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091e92), (ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091e85), (ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091ec6));
        com.xunmeng.pinduoduo.goods.holder.a aVar2 = new com.xunmeng.pinduoduo.goods.holder.a((ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091e93), (ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091e86), (ViewStub) inflate.findViewById(R.id.pdd_res_0x7f091ec7));
        View findViewById = inflate.findViewById(R.id.pdd_res_0x7f091e77);
        View findViewById2 = inflate.findViewById(R.id.pdd_res_0x7f0907cb);
        if (com.xunmeng.pinduoduo.goods.util.j.cE()) {
            if (findViewById != null && findViewById2 != null) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 8);
                com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 0);
            }
            aVar.b((FrameLayout) inflate.findViewById(R.id.pdd_res_0x7f090438));
            aVar2.b((FrameLayout) inflate.findViewById(R.id.pdd_res_0x7f090439));
        } else if (findViewById != null && findViewById2 != null) {
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById, 0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(findViewById2, 8);
        }
        inflate.setTag(new com.xunmeng.pinduoduo.goods.holder.a[]{aVar, aVar2});
        return inflate;
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.c.a
    public void onCleared() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7721).f1422a) {
            return;
        }
        MessageCenter.getInstance().unregister(this, BotMessageConstants.GOODS_DETAIL_PAGE_SHOW);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!com.android.efix.d.c(new Object[]{view}, this, efixTag, false, 7712).f1422a && !com.xunmeng.pinduoduo.util.aa.a() && com.xunmeng.pinduoduo.util.x.c(this.mFragmentRef.get())) {
            com.xunmeng.pinduoduo.goods.model.ad adVar = this.groupMode;
            if (adVar != null && adVar.m() && this.currentGroupStyle != 5) {
                return;
            }
            Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cy", "0");
            com.xunmeng.pinduoduo.goods.utils.track.b.c(this.mFragmentRef.get()).b(4265017).n().p();
            com.xunmeng.pinduoduo.goods.widget.d.d(this.goodsModel, this.mFragmentRef.get());
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        if (com.android.efix.d.c(new Object[0], this, efixTag, false, 7719).f1422a) {
            return;
        }
        a aVar = this.mTimer;
        if (aVar != null) {
            aVar.cancel();
        }
        CountDownTimer countDownTimer = this.titleTimer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (this.mFragmentRef.get() != null) {
            this.mFragmentRef.get().getLifecycle().b(this);
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.m
    public void onItemClick(CombineGroup combineGroup) {
        if (com.android.efix.d.c(new Object[]{combineGroup}, this, efixTag, false, 7710).f1422a || com.xunmeng.pinduoduo.util.aa.a() || !com.xunmeng.pinduoduo.util.x.c(this.mFragmentRef.get()) || combineGroup == null) {
            return;
        }
        Logger.logI(com.pushsdk.a.d, "\u0005\u00073Cg\u0005\u0007%d", "0", Integer.valueOf(combineGroup.getGroupType()));
        com.xunmeng.pinduoduo.goods.entity.h clickTrack = combineGroup.getClickTrack();
        if (clickTrack != null) {
            com.xunmeng.pinduoduo.goods.dynamic.b.b.f(this.itemView.getContext(), clickTrack);
        } else {
            com.xunmeng.pinduoduo.goods.utils.track.b.c(this.mFragmentRef.get()).b(4264980).f("type", combineGroup.getGroupType()).h("button_desc", combineGroup.getButtonDesc()).n().p();
        }
        com.xunmeng.pinduoduo.goods.bottom.a.a(this.mFragmentRef.get(), 2);
        int groupType = combineGroup.getGroupType();
        if (groupType != 0) {
            if (groupType != 1) {
                if (groupType == 2) {
                    com.xunmeng.pinduoduo.goods.util.am.d(this.mFragmentRef.get().getContext(), this.goodsModel, 388659, combineGroup);
                    return;
                }
                return;
            }
            com.xunmeng.pinduoduo.goods.util.am.c(combineGroup.getLinkUrl(), this.mFragmentRef.get().getContext(), this.goodsModel, combineGroup.getGroupOrderId(), 382674, "local_group", combineGroup);
            return;
        }
        Map<String, String> pageMap = NewEventTrackerUtils.getPageMap(99807);
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "page_element", "join_btn");
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "group_order_id", combineGroup.getGroupOrderId());
        com.xunmeng.pinduoduo.aop_defensor.l.I(pageMap, "exps", this.commentTrack.getExtraParams());
        com.xunmeng.pinduoduo.goods.utils.track.b.a(this.mFragmentRef.get().getContext(), EventStat.Event.GOODS_JOIN_BTN_CLICK, pageMap);
        com.xunmeng.pinduoduo.goods.util.am.b(this.mFragmentRef.get().getContext(), this.goodsModel, combineGroup, pageMap);
    }

    @Override // com.xunmeng.pinduoduo.basekit.message.MessageReceiver
    public void onReceive(Message0 message0) {
        char c = 0;
        if (com.android.efix.d.c(new Object[]{message0}, this, efixTag, false, 7715).f1422a) {
            return;
        }
        String str = message0.name;
        if (((com.xunmeng.pinduoduo.aop_defensor.l.i(str) == -1323803096 && com.xunmeng.pinduoduo.aop_defensor.l.R(str, BotMessageConstants.GOODS_DETAIL_PAGE_SHOW)) ? (char) 65535 : (char) 65535) == 0) {
            int optInt = message0.payload.optInt("hashcode");
            if (this.itemView.getContext() != null && com.xunmeng.pinduoduo.aop_defensor.l.q(this.itemView.getContext()) == optInt) {
                if (message0.payload.optBoolean("show")) {
                    this.switcher.c();
                    TimerViewSwitcher timerViewSwitcher = this.titleSwitcher;
                    if (timerViewSwitcher != null && timerViewSwitcher.getVisibility() == 0) {
                        this.titleSwitcher.c();
                        return;
                    }
                    return;
                }
                TimerViewSwitcher timerViewSwitcher2 = this.titleSwitcher;
                if (timerViewSwitcher2 != null && timerViewSwitcher2.getVisibility() == 0) {
                    this.titleSwitcher.b();
                }
                this.switcher.b();
            }
        }
    }

    @Override // com.xunmeng.pinduoduo.goods.holder.au
    public void showView(com.xunmeng.pinduoduo.goods.model.m mVar, ProductDetailFragment productDetailFragment) {
        boolean z;
        CombineGroup combineGroup;
        if (com.android.efix.d.c(new Object[]{mVar, productDetailFragment}, this, efixTag, false, 7637).f1422a) {
            return;
        }
        if (mVar == null) {
            hideView();
            return;
        }
        com.xunmeng.pinduoduo.goods.model.ad adVar = mVar.M;
        if (adVar == null) {
            hideView();
            return;
        }
        if (adVar.c >= 500 && com.xunmeng.pinduoduo.goods.util.j.aF()) {
            this.fixedRealTimeInterval = adVar.c;
        }
        List<CombineGroup> e = adVar.e();
        if (e != null && com.xunmeng.pinduoduo.aop_defensor.l.u(e) != 0) {
            this.currentGroupStyle = adVar.l();
            showView();
            this.mFragmentRef = new WeakReference<>(productDetailFragment);
            productDetailFragment.getLifecycle().a(this);
            this.goodsModel = mVar;
            this.groupMode = adVar;
            this.hasTwoPxqGroup.clear();
            this.otherGroup.clear();
            this.isSingleGroup = true;
            this.hasTwoMember = false;
            if (ScreenUtil.getDisplayWidth(this.itemView.getContext()) >= ScreenUtil.dip2px(330.0f) && !com.xunmeng.pinduoduo.goods.service.a.a.f16158a) {
                z = false;
            } else {
                z = true;
            }
            for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(e); i++) {
                CombineGroup combineGroup2 = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(e, i);
                if (combineGroup2 != null) {
                    if (this.isSingleGroup && i >= 1 && (combineGroup = (CombineGroup) com.xunmeng.pinduoduo.aop_defensor.l.y(e, i - 1)) != null && combineGroup.getGroupType() != combineGroup2.getGroupType()) {
                        this.isSingleGroup = false;
                    }
                    List<MemberInfo> memberInfoList = combineGroup2.getMemberInfoList();
                    if (!this.hasTwoMember && com.xunmeng.pinduoduo.aop_defensor.l.u(memberInfoList) > 1 && !combineGroup2.hasPxqFriend() && combineGroup2.getGroupType() == 1) {
                        this.hasTwoMember = true;
                    }
                    if (z) {
                        this.otherGroup.add(combineGroup2);
                    } else if (combineGroup2.getGroupType() != 2 && combineGroup2.hasPxqFriend() && combineGroup2.isShared() && com.xunmeng.pinduoduo.aop_defensor.l.w(this.hasTwoPxqGroup) < this.maxPxq) {
                        this.hasTwoPxqGroup.add(combineGroup2);
                    } else {
                        this.otherGroup.add(combineGroup2);
                    }
                }
            }
            this.forceUseNewTimer = !TextUtils.equals(this.lastGoodsId, mVar.u());
            this.lastGoodsId = mVar.u();
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.bottomDivider, 8);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.topDivider, 8);
            if (com.xunmeng.pinduoduo.goods.util.j.cl()) {
                this.loopTitleType = getLoopTitleType();
            }
            if (adVar.l() == 5) {
                adaptUiWithNoBg();
                bindOtherView(com.xunmeng.pinduoduo.aop_defensor.l.u(e));
            }
            this.switcher.setPadding(com.xunmeng.pinduoduo.goods.utils.a.o, 0, com.xunmeng.pinduoduo.goods.utils.a.o, 0);
            bindOtherView(com.xunmeng.pinduoduo.aop_defensor.l.u(e));
            if (com.xunmeng.pinduoduo.goods.util.j.cl()) {
                adaptUiForLoopTitle(this.loopTitleType);
            }
            bindSwitcher();
            return;
        }
        hideView();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a extends CountDownTimer {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15894a;
        private int d;
        private long e;
        private long f;
        private int g;
        private boolean h;
        private WeakReference<MergeGroupViewHolder> i;

        public void b(long j) {
            if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f15894a, false, 7611).f1422a) {
                return;
            }
            if (!com.xunmeng.pinduoduo.goods.util.j.bA() || this.e <= 0) {
                this.e = j;
            }
            MergeGroupViewHolder mergeGroupViewHolder = this.i.get();
            if (mergeGroupViewHolder == null) {
                return;
            }
            if (com.xunmeng.pinduoduo.goods.util.j.bA()) {
                mergeGroupViewHolder.switcher.setInAnimation(null);
                mergeGroupViewHolder.switcher.setOutAnimation(null);
            }
            mergeGroupViewHolder.bindChildForTimeStub(this.g, 0);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j) {
            MergeGroupViewHolder mergeGroupViewHolder;
            if (com.android.efix.d.c(new Object[]{new Long(j)}, this, f15894a, false, 7613).f1422a || (mergeGroupViewHolder = this.i.get()) == null) {
                return;
            }
            long j2 = 0;
            if (com.xunmeng.pinduoduo.goods.util.j.bA()) {
                j2 = this.e % ax.f16206a;
            }
            int elapsedRealtime = (int) ((SystemClock.elapsedRealtime() - (this.e - j2)) / this.f);
            if (elapsedRealtime == this.d) {
                return;
            }
            this.d = elapsedRealtime;
            if (com.xunmeng.pinduoduo.goods.util.j.cs() && !this.h) {
                this.h = true;
                return;
            }
            mergeGroupViewHolder.onSwitcherMove(this.g, elapsedRealtime);
            if (com.xunmeng.pinduoduo.goods.util.j.cs()) {
                MessageCenter.getInstance().send(new Message0("goods_detail_button_icon_animation"));
            }
        }

        public a(long j, long j2, long j3, MergeGroupViewHolder mergeGroupViewHolder) {
            super(j, j2);
            this.d = 0;
            this.h = false;
            this.f = j3;
            this.i = new WeakReference<>(mergeGroupViewHolder);
        }

        public void c(int i) {
            this.g = i;
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
        }
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        public static com.android.efix.a f15895a;
        private TextView c;
        private View d;

        public void b(List<com.xunmeng.pinduoduo.goods.entity.l> list) {
            if (com.android.efix.d.c(new Object[]{list}, this, f15895a, false, 7609).f1422a) {
                return;
            }
            com.xunmeng.pinduoduo.goods.utils.b.r(this.c, com.xunmeng.pinduoduo.goods.util.ae.h(this.c, list, 14, false, com.xunmeng.pinduoduo.goods.utils.a.c));
        }

        public b(View view) {
            this.d = view;
            this.c = (TextView) view.findViewById(R.id.pdd_res_0x7f090fdf);
        }
    }

    public MergeGroupViewHolder(LayoutInflater layoutInflater, final View view, ProductDetailFragment productDetailFragment) {
        super(view);
        this.currentGroupStyle = 0;
        this.maxPxq = 2;
        this.hasTwoPxqGroup = new LinkedList<>();
        this.otherGroup = new LinkedList<>();
        this.lastPoint = -1;
        this.startTime = 0L;
        this.HEIGHT_ONE_GROUP = ScreenUtil.dip2px(60.0f);
        this.fixedRealTimeInterval = 5000;
        this.minTimeInterval = 500;
        this.forceUseNewTimer = false;
        this.loopTitleType = 0;
        this.inflater = layoutInflater;
        this.containerLayout = view.findViewById(R.id.pdd_res_0x7f090860);
        this.fclBg = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090657);
        this.fclInnerBannerBg = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090658);
        this.fclInnerBg = (FlexibleConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090659);
        this.llContainer = view.findViewById(R.id.pdd_res_0x7f090ebc);
        this.tvTitle = (TextView) view.findViewById(R.id.pdd_res_0x7f091962);
        this.llTitle = (DividerLinearLayout) view.findViewById(R.id.pdd_res_0x7f090ebd);
        this.topGroupContent = view.findViewById(R.id.pdd_res_0x7f090e80);
        this.seeMore = (TextView) view.findViewById(R.id.pdd_res_0x7f091b2b);
        this.pxqDivider = view.findViewById(R.id.pdd_res_0x7f0910fb);
        this.icon = (IconSVGView) view.findViewById(R.id.icon);
        this.childTopGroup = new com.xunmeng.pinduoduo.goods.holder.a((ViewStub) view.findViewById(R.id.pdd_res_0x7f091e91), (ViewStub) view.findViewById(R.id.pdd_res_0x7f091e84), (ViewStub) view.findViewById(R.id.pdd_res_0x7f091ec5));
        this.switcher = (TimerViewSwitcher) view.findViewById(R.id.pdd_res_0x7f0915f6);
        this.titleSwitcher = (TimerViewSwitcher) view.findViewById(R.id.pdd_res_0x7f090fd0);
        if (com.xunmeng.pinduoduo.goods.util.j.cl()) {
            this.titleSwitcher.setFactory(new ViewSwitcher.ViewFactory() { // from class: com.xunmeng.pinduoduo.goods.holder.MergeGroupViewHolder.1
                @Override // android.widget.ViewSwitcher.ViewFactory
                public View makeView() {
                    if (MergeGroupViewHolder.this.inflater == null) {
                        MergeGroupViewHolder.this.inflater = LayoutInflater.from(view.getContext());
                    }
                    if (MergeGroupViewHolder.this.inflater == null) {
                        return null;
                    }
                    View inflate = MergeGroupViewHolder.this.inflater.inflate(R.layout.pdd_res_0x7f0c0766, (ViewGroup) null);
                    inflate.setTag(new b(inflate));
                    return inflate;
                }
            });
            this.titleSwitcher.setOnClickListener(this);
        }
        this.bottomDivider = view.findViewById(R.id.pdd_res_0x7f09085d);
        this.topDivider = view.findViewById(R.id.pdd_res_0x7f090869);
        this.commentTrack = (ICommentTrack) Router.build("ICommentTrack").getModuleService(ICommentTrack.class);
        this.switcher.setFactory(this);
        this.llContainer.setOnClickListener(this);
        com.xunmeng.pinduoduo.goods.service.a.a.g(Float.NaN, Float.NaN, Float.NaN, 42.0f, this.llTitle);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 18.0f, this.tvTitle);
        com.xunmeng.pinduoduo.goods.service.a.a.h(Float.NaN, 16.0f, this.seeMore);
        MessageCenter.getInstance().register(this, BotMessageConstants.GOODS_DETAIL_PAGE_SHOW);
        GoodsViewModel fromContext = GoodsViewModel.fromContext(com.xunmeng.pinduoduo.goods.util.n.c(view.getContext()));
        if (fromContext != null) {
            fromContext.putMessageRecycler(this);
        }
    }
}
