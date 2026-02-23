package com.xunmeng.pinduoduo.timeline.media_browser.component;

import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.TextView;
import com.aimi.android.common.util.ActivityToastUtil;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.basekit.util.TimeStamp;
import com.xunmeng.pinduoduo.putils.NewBaseApplication;
import com.xunmeng.pinduoduo.rich.BottomBoardContainer;
import com.xunmeng.pinduoduo.social.common.comment.PostCommentProcedure;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.common.entity.ConversationInfo;
import com.xunmeng.pinduoduo.social.common.entity.Moment;
import com.xunmeng.pinduoduo.social.common.entity.User;
import com.xunmeng.pinduoduo.social.common.media_browser.DanMuComponent;
import com.xunmeng.pinduoduo.social.common.media_browser.gq;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.input.InputLayout;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.listener.PanelStrategy;
import com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.KeyboardMonitor;
import com.xunmeng.pinduoduo.threadpool.HandlerBuilder;
import com.xunmeng.pinduoduo.threadpool.PddHandler;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.timeline.big_image.BigPageExtraResp;
import com.xunmeng.pinduoduo.timeline.big_imge.EmojiQuickCommentLayout;
import com.xunmeng.pinduoduo.timeline.big_imge.FlyEmojiView;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import com.xunmeng.pinduoduo.timeline.media_browser.component.PxqBottomInputComponent;
import com.xunmeng.pinduoduo.timeline.service.ch;
import com.xunmeng.pinduoduo.timeline.service.de;
import com.xunmeng.pinduoduo.timeline.service.dk;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class PxqBottomInputComponent extends AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> implements View.OnClickListener {
    private EmojiQuickCommentLayout emojiQuickCommentLayout;
    private FlyEmojiView flyEmojiView;
    private PddHandler handler;
    private InputLayout inputLayout;
    private boolean isInflateInputPanel;
    private boolean isSmallScreen;
    private KeyboardMonitor keyboardMonitor;
    private Comment replayComment;
    private View rootView;
    private com.xunmeng.pinduoduo.threadpool.an runnable;
    private com.xunmeng.pinduoduo.social.common.view.switchpanel.k switchPanel;
    private TextView tvBottomEdit;
    private TextView tvEmojiIcon;
    private TextView tvRecommendEmoji;
    private View viewDividerAfterEmojiQuick;
    private View viewDividerAfterRecommend;
    public final String TAG = "PxqBottomInputComponent@" + com.xunmeng.pinduoduo.aop_defensor.l.q(this);
    private final int LOCAL_RECOMMEND_WORD_QUICK_COMMENT_SCENE = 1000001;
    private final boolean isEnableOptMediaBrowserQuickCommentScene = com.xunmeng.pinduoduo.timeline.b.ap.R();
    private final List<String> recommendEmojiList = new ArrayList();
    private final List<String> quickEmojiList = new ArrayList();
    private final List<Comment> commentList = new ArrayList();
    private int currentRecommendEmojiIndex = 0;
    private final StringBuilder quickEmojiRecord = new StringBuilder();
    public final com.xunmeng.pinduoduo.timeline.service.ch workDao = com.xunmeng.pinduoduo.timeline.service.ci.d();
    private final Moment fakeMoment = new Moment();

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.media_browser.component.PxqBottomInputComponent$1  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass1 extends com.xunmeng.pinduoduo.social.common.comment.z {
        final /* synthetic */ int f;
        final /* synthetic */ com.xunmeng.pinduoduo.social.common.comment.y g;

        AnonymousClass1(int i, com.xunmeng.pinduoduo.social.common.comment.y yVar) {
            this.f = i;
            this.g = yVar;
        }

        @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
        /* renamed from: d */
        public void a(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
            if (!PxqBottomInputComponent.this.isMall() && this.f == 12) {
                com.xunmeng.pinduoduo.arch.foundation.b.f g = com.xunmeng.pinduoduo.arch.foundation.b.f.c(PxqBottomInputComponent.this.findComponent("DanMuComponent")).g(ac.f23538a);
                final com.xunmeng.pinduoduo.social.common.comment.y yVar2 = this.g;
                g.f(new com.xunmeng.pinduoduo.arch.foundation.a.a(yVar2) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.ad
                    private final com.xunmeng.pinduoduo.social.common.comment.y b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((DanMuComponent) ((AbsUiComponent) obj)).updatePendingComment(this.b.f);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = yVar2;
                    }
                });
                if (com.xunmeng.pinduoduo.social.common.util.ci.E()) {
                    PLog.logI(PxqBottomInputComponent.this.TAG, "\u0005\u00075go", "0");
                    com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.PHOTO_BROWSER.getBizType(), "danmu_sending").m("sending_process", "2").o();
                }
            }
            super.a(yVar);
        }

        @Override // com.xunmeng.pinduoduo.social.common.comment.z, com.xunmeng.pinduoduo.social.common.comment.v
        /* renamed from: i */
        public void b(com.xunmeng.pinduoduo.social.common.comment.y yVar) {
            super.b(yVar);
            if (PxqBottomInputComponent.this.isMall()) {
                ActivityToastUtil.showActivityToast(PxqBottomInputComponent.this.getActivity(), ImString.get(R.string.app_timeline_comment_media_browser_comment_success));
            }
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public static final /* synthetic */ boolean k(AbsUiComponent absUiComponent) {
            return absUiComponent instanceof DanMuComponent;
        }
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.timeline.media_browser.component.PxqBottomInputComponent$2  reason: invalid class name */
    /* loaded from: classes6.dex */
    public class AnonymousClass2 implements de {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ int f23533a;
        final /* synthetic */ Comment b;
        final /* synthetic */ String f;

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void c(Moment moment, Comment comment, String str, String str2, List<ConversationInfo> list) {
            String str3;
            boolean z;
            if (this.f23533a == 12 && com.xunmeng.pinduoduo.social.common.util.ci.E()) {
                PLog.logI(PxqBottomInputComponent.this.TAG, "\u0005\u00075go", "0");
                com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.PHOTO_BROWSER.getBizType(), "danmu_sending").m("sending_process", "2").o();
            }
            this.b.setCommentTime(com.xunmeng.pinduoduo.aop_defensor.p.c(TimeStamp.getRealLocalTime()) / 1000);
            this.b.setConversation(str);
            this.b.setNanoTime(str2);
            if (comment != null) {
                str3 = comment.getNanoTime();
                this.b.setToUser(comment.getFromUser());
                z = true;
            } else {
                str3 = null;
                z = false;
            }
            this.b.setConversationInfo(list);
            String str4 = (String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(moment).h(ae.f23539a).j(null);
            if (!TextUtils.isEmpty(str4)) {
                PLog.logI(PxqBottomInputComponent.this.TAG, "doPostComment: conversation = " + this.f + ", requestNanoTime = " + str2, "0");
                com.xunmeng.pinduoduo.timeline.b.aw.a(str4, str, list, str2, str3, null, z);
            }
        }

        AnonymousClass2(int i, Comment comment, String str) {
            this.f23533a = i;
            this.b = comment;
            this.f = str;
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void d(Moment moment, String str, String str2, String str3) {
            if (!PxqBottomInputComponent.this.isContextValid()) {
                return;
            }
            PxqBottomInputComponent.this.workDao.a(str3);
        }

        @Override // com.xunmeng.pinduoduo.timeline.service.de
        public void e(final String str) {
            if (!PxqBottomInputComponent.this.isContextValid()) {
                return;
            }
            PxqBottomInputComponent.this.workDao.c(str, new ch.a(this, str) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.af
                private final PxqBottomInputComponent.AnonymousClass2 b;
                private final String c;

                @Override // com.xunmeng.pinduoduo.timeline.service.ch.a
                public void a(Object obj) {
                    this.b.h(this.c, (WorkSpec) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = str;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public final /* synthetic */ void h(String str, WorkSpec workSpec) {
            if (PxqBottomInputComponent.this.isContextValid()) {
                dk.f(workSpec, PxqBottomInputComponent.this.workDao, str, PxqBottomInputComponent.this.TAG);
                String str2 = PxqBottomInputComponent.this.TAG;
                PLog.logI(str2, "comment post failed id = " + str, "0");
            }
        }
    }

    private Comment buildComment(String str) {
        return gq.f(false, str, 1, 100);
    }

    protected void doPostComment(int i, int i2, String str, Comment comment, Comment comment2) {
        int i3;
        int i4;
        if (this.isEnableOptMediaBrowserQuickCommentScene && i2 == 1000001) {
            i3 = 1;
            i4 = 12;
        } else {
            i3 = i;
            i4 = i2;
        }
        if (gq.f22029a) {
            com.xunmeng.pinduoduo.social.common.comment.y z = com.xunmeng.pinduoduo.social.common.comment.y.C().r(getProps().c).o((String) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().f).h(a.f23536a).h(b.f23553a).j(null)).q(getMomentTimestamp()).v(i3).w(i4).y(comment.getCommentSn()).t(str).s(comment2).p(PostCommentProcedure.class).z();
            com.xunmeng.pinduoduo.social.common.comment.e.c(this.mContext, z, new AnonymousClass1(i2, z));
            return;
        }
        com.xunmeng.pinduoduo.timeline.b.r.c((LifecycleOwner) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).h(m.f23600a).j(null), this.fakeMoment, comment2, str, new ArrayList(), StringUtil.get32UUID(), this.workDao, i3, i4, new AnonymousClass2(i2, comment, str));
    }

    private void doComment(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            Comment buildComment = buildComment(str);
            if (!gq.f22029a) {
                this.commentList.add(buildComment);
            }
            if (this.isEnableOptMediaBrowserQuickCommentScene) {
                postComment(0, 1000001, str, buildComment, null);
            } else {
                postComment(0, 10, str, buildComment, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: doEmojiQuick */
    public void bridge$lambda$0$PxqBottomInputComponent(String str, int i) {
        if (str != null && !TextUtils.isEmpty(str)) {
            this.quickEmojiRecord.append(str);
            if (isMall() && !TextUtils.isEmpty(this.quickEmojiRecord.toString())) {
                restartCountdown();
                return;
            }
            dispatchSingleEvent(Event.obtain("event_insert_dan_mu_item", buildComment(this.quickEmojiRecord.toString())).addExtInfo("event_key_dan_mu_pending", true));
            com.xunmeng.pinduoduo.timeline.b.ag.a(300L);
            String replace = str.replace("[", com.pushsdk.a.d).replace("]", com.pushsdk.a.d);
            if (!TextUtils.isEmpty(replace)) {
                this.flyEmojiView.c(i, 6, com.xunmeng.pinduoduo.rich.emoji.i.d(replace));
            }
        }
    }

    private String getInputHint() {
        if (this.isSmallScreen && !com.xunmeng.pinduoduo.social.common.util.a.c(this.recommendEmojiList) && !com.xunmeng.pinduoduo.social.common.util.a.c(this.quickEmojiList)) {
            return ImString.get(R.string.app_timeline_big_pic_hint_small_screen);
        }
        if (isMall()) {
            return ImString.get(R.string.app_timeline_big_pic_mall_hint);
        }
        return ImString.get(R.string.app_timeline_big_pic_hint);
    }

    private void hideSoftInput() {
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.switchPanel;
        if (kVar != null) {
            this.replayComment = null;
            kVar.j(true);
        }
    }

    private void initData() {
        this.fakeMoment.setUser((User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().f).h(z.f23609a).j(null));
        if (TextUtils.equals(getProps().f21888a, "pxq_media_browser")) {
            this.fakeMoment.setBroadcastSn(getProps().c);
        }
        this.fakeMoment.setTimestamp(getMomentTimestamp());
    }

    private void initFlyEmoji() {
        ViewGroup.LayoutParams layoutParams = this.flyEmojiView.getLayoutParams();
        layoutParams.height = ScreenUtil.dip2px(230.0f);
        layoutParams.width = (ScreenUtil.dip2px(28.0f) * com.xunmeng.pinduoduo.aop_defensor.l.u(this.quickEmojiList)) + 100;
        this.flyEmojiView.setLayoutParams(layoutParams);
        this.flyEmojiView.setData(this.quickEmojiList);
        if (!isMall()) {
            this.flyEmojiView.a();
        }
    }

    private void initInputPanel() {
        if (!this.isInflateInputPanel) {
            View inflate = ((ViewStub) this.rootView.getRootView().findViewById(R.id.pdd_res_0x7f091ea4)).inflate();
            this.isInflateInputPanel = true;
            this.inputLayout = (InputLayout) inflate.findViewById(R.id.pdd_res_0x7f09095a);
            this.switchPanel = com.xunmeng.pinduoduo.social.common.view.switchpanel.r.a(this.mContext).l(true).s(this.inputLayout).t(new com.xunmeng.pinduoduo.social.common.view.switchpanel.a.a((BottomBoardContainer) inflate.findViewById(R.id.pdd_res_0x7f090352))).v().w(getInputHint()).n(this.keyboardMonitor).o(new com.xunmeng.pinduoduo.social.common.view.q(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.l
                private final PxqBottomInputComponent b;

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public void a(View view) {
                    this.b.lambda$initInputPanel$10$PxqBottomInputComponent(view);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q
                public long getFastClickInterval() {
                    return com.xunmeng.pinduoduo.social.common.view.r.b(this);
                }

                @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
                public void onClick(View view) {
                    com.xunmeng.pinduoduo.social.common.view.r.a(this, view);
                }
            }).p(new com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.n
                private final PxqBottomInputComponent b;

                @Override // com.xunmeng.pinduoduo.social.common.view.switchpanel.monitor.b
                public void a(boolean z, int i) {
                    this.b.lambda$initInputPanel$13$PxqBottomInputComponent(z, i);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            }).u(PanelStrategy.EMOTION_HOLD);
        }
    }

    private void initQuickEmoji() {
        this.emojiQuickCommentLayout.setVisibility(0);
        this.emojiQuickCommentLayout.a(this.quickEmojiList);
    }

    private void initRecommendEmoji(boolean z) {
        if (z) {
            this.tvRecommendEmoji.setVisibility(0);
            com.xunmeng.pinduoduo.aop_defensor.l.T(this.viewDividerAfterRecommend, 0);
            this.tvEmojiIcon.setVisibility(8);
            com.xunmeng.pinduoduo.rich.g.a((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.recommendEmojiList, 0)).c().q(this.tvRecommendEmoji);
            return;
        }
        this.tvRecommendEmoji.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.viewDividerAfterRecommend, 8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.viewDividerAfterEmojiQuick, 0);
        this.tvEmojiIcon.setVisibility(0);
    }

    private void inputPanelClickSendComment(String str) {
        if (str != null && !TextUtils.isEmpty(str)) {
            Comment buildComment = buildComment(str);
            buildComment.setToUser((User) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.replayComment).h(d.f23593a).j(null));
            if (!gq.f22029a) {
                this.commentList.add(buildComment);
            }
            postComment(0, 10, str, buildComment, this.replayComment);
        }
    }

    private void setupView(BigPageExtraResp bigPageExtraResp) {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        if (bigPageExtraResp != null) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(bigPageExtraResp.getEmojiMap()).h(new com.xunmeng.pinduoduo.arch.foundation.a.c(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.ab

                /* renamed from: a  reason: collision with root package name */
                private final PxqBottomInputComponent f23537a;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.c, com.xunmeng.pinduoduo.arch.foundation.a.b
                public Object apply(Object obj) {
                    return this.f23537a.lambda$setupView$4$PxqBottomInputComponent((Map) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23537a = this;
                }
            }).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(arrayList, arrayList2) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.c
                private final List b;
                private final List c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    PxqBottomInputComponent.lambda$setupView$5$PxqBottomInputComponent(this.b, this.c, (BigPageExtraResp.EmojiBean) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = arrayList;
                    this.c = arrayList2;
                }
            });
        }
        if (com.xunmeng.pinduoduo.social.common.util.a.c(arrayList2)) {
            arrayList2.addAll(com.xunmeng.pinduoduo.timeline.videoalbum.b.c.a());
        }
        this.tvBottomEdit.setHint(getInputHint());
        if (com.xunmeng.pinduoduo.rich.emoji.i.g()) {
            if (com.xunmeng.pinduoduo.social.common.util.a.c(arrayList)) {
                initRecommendEmoji(false);
            } else {
                this.recommendEmojiList.addAll(arrayList);
                initRecommendEmoji(true);
            }
            this.quickEmojiList.addAll(arrayList2);
            initQuickEmoji();
            initFlyEmoji();
            if (isMall()) {
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.viewDividerAfterRecommend, 0);
                com.xunmeng.pinduoduo.aop_defensor.l.T(this.viewDividerAfterEmojiQuick, 8);
                this.tvEmojiIcon.setVisibility(8);
                return;
            }
            return;
        }
        PLog.logI(this.TAG, "\u0005\u00075gq", "0");
        this.tvRecommendEmoji.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.viewDividerAfterRecommend, 8);
        this.emojiQuickCommentLayout.setVisibility(8);
        com.xunmeng.pinduoduo.aop_defensor.l.T(this.viewDividerAfterEmojiQuick, 8);
        this.tvEmojiIcon.setVisibility(8);
    }

    private void startCountdown() {
        if (this.handler == null) {
            this.handler = HandlerBuilder.getMainHandler(ThreadBiz.PXQ);
        }
        if (this.runnable == null) {
            this.runnable = new com.xunmeng.pinduoduo.threadpool.an(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.o

                /* renamed from: a  reason: collision with root package name */
                private final PxqBottomInputComponent f23601a;

                @Override // java.lang.Runnable
                public void run() {
                    this.f23601a.lambda$startCountdown$14$PxqBottomInputComponent();
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f23601a = this;
                }

                @Override // com.xunmeng.pinduoduo.threadpool.an
                public String getSubName() {
                    return com.xunmeng.pinduoduo.threadpool.ao.a(this);
                }

                @Override // com.xunmeng.pinduoduo.threadpool.an
                public boolean isNoLog() {
                    return com.xunmeng.pinduoduo.threadpool.ao.b(this);
                }
            };
        }
        this.handler.removeCallbacks(this.runnable);
        this.handler.postDelayed(this.TAG, this.runnable, 500L);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    protected void handleBroadcastEvent(Event event) {
        if (TextUtils.equals(event.name, "event_big_page_extra")) {
            setupView((BigPageExtraResp) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(v.f23605a).h(w.f23606a).j(null));
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public boolean handleSingleEvent(Event event) {
        if (TextUtils.equals(event.name, "event_to_hide_input")) {
            hideSoftInput();
            return true;
        } else if (TextUtils.equals(event.name, "event_dan_mu_pending_insert")) {
            Comment comment = (Comment) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(x.f23607a).h(y.f23608a).j(null);
            if (comment != null) {
                if (!gq.f22029a) {
                    this.commentList.add(comment);
                }
                postComment(1, 12, this.quickEmojiRecord.toString(), comment, null);
                StringBuilder sb = this.quickEmojiRecord;
                sb.delete(0, sb.length());
            }
            return true;
        } else {
            if (TextUtils.equals(event.name, "event_to_reply_comment")) {
                if (event.object instanceof Comment) {
                    this.replayComment = (Comment) event.object;
                }
                showSoftInput(this.replayComment);
            }
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initInputPanel$13$PxqBottomInputComponent(boolean z, int i) {
        if (!z) {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.inputLayout.getEtInput()).h(p.f23602a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.q
                private final PxqBottomInputComponent b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.lambda$initInputPanel$12$PxqBottomInputComponent((CharSequence) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initInputPanel$9$PxqBottomInputComponent(TextView textView) {
        com.xunmeng.pinduoduo.aop_defensor.l.O(this.tvBottomEdit, com.pushsdk.a.d);
    }

    private long getMomentTimestamp() {
        return com.xunmeng.pinduoduo.aop_defensor.p.c((Long) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).h(h.f23596a).h(i.f23597a).h(j.f23598a).h(k.f23599a).j(0L));
    }

    private void initView(View view) {
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(R.id.pdd_res_0x7f090359);
        this.tvBottomEdit = (TextView) view.findViewById(R.id.pdd_res_0x7f091765);
        this.tvRecommendEmoji = (TextView) view.findViewById(R.id.pdd_res_0x7f091abf);
        this.viewDividerAfterRecommend = view.findViewById(R.id.pdd_res_0x7f0905d2);
        if (isMall()) {
            this.emojiQuickCommentLayout = (EmojiQuickCommentLayout) view.findViewById(R.id.pdd_res_0x7f090ed1);
        } else {
            this.emojiQuickCommentLayout = (EmojiQuickCommentLayout) view.findViewById(R.id.pdd_res_0x7f090f2a);
        }
        this.viewDividerAfterEmojiQuick = view.findViewById(R.id.pdd_res_0x7f0905d1);
        this.tvEmojiIcon = (TextView) view.findViewById(R.id.pdd_res_0x7f090a64);
        this.flyEmojiView = (FlyEmojiView) view.findViewById(R.id.pdd_res_0x7f0907b0);
        constraintLayout.setClickable(true);
        this.tvBottomEdit.setOnClickListener(this);
        this.tvRecommendEmoji.setOnClickListener(this);
        this.tvEmojiIcon.setOnClickListener(this);
        this.emojiQuickCommentLayout.setEmojiClickListener(new EmojiQuickCommentLayout.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.aa
            private final PxqBottomInputComponent b;

            @Override // com.xunmeng.pinduoduo.timeline.big_imge.EmojiQuickCommentLayout.a
            public void a(String str, int i) {
                this.b.bridge$lambda$0$PxqBottomInputComponent(str, i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        if (isMall()) {
            this.tvBottomEdit.setHintTextColor(-1298359140);
            this.tvBottomEdit.setTextSize(15.0f);
        }
        this.tvBottomEdit.setHint(getInputHint());
        this.keyboardMonitor = new KeyboardMonitor(this.mContext);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$setupView$5$PxqBottomInputComponent(List list, List list2, BigPageExtraResp.EmojiBean emojiBean) {
        List<String> leftEmojiList = emojiBean.getLeftEmojiList();
        List<String> rightEmojiList = emojiBean.getRightEmojiList();
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(leftEmojiList)) {
            list.addAll(leftEmojiList);
        }
        if (!com.xunmeng.pinduoduo.social.common.util.a.c(rightEmojiList)) {
            list2.addAll(rightEmojiList);
        }
    }

    private void postComment(int i, int i2, String str, Comment comment, Comment comment2) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(e.f23594a).h(f.f23595a).f(g.b);
        doPostComment(i, i2, str, comment, comment2);
    }

    private void showSoftInput(Comment comment) {
        User fromUser;
        initInputPanel();
        String inputHint = getInputHint();
        if (comment != null && (fromUser = comment.getFromUser()) != null && !com.xunmeng.pinduoduo.timeline.extension.b.b.a(fromUser.getScid())) {
            String displayName = fromUser.getDisplayName();
            if (!TextUtils.isEmpty(displayName) && com.xunmeng.pinduoduo.aop_defensor.l.m(displayName) > 4) {
                displayName = com.xunmeng.pinduoduo.aop_defensor.i.b(displayName, 0, 4) + ImString.getString((int) R.string.app_timeline_nick);
            }
            inputHint = ImString.format(R.string.app_timeline_comment_relay_text, displayName);
        }
        com.xunmeng.pinduoduo.social.common.view.switchpanel.k kVar = this.switchPanel;
        if (kVar != null) {
            kVar.n(inputHint);
            this.switchPanel.h();
        }
    }

    public boolean isMall() {
        return TextUtils.equals((CharSequence) com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().b).j(com.pushsdk.a.d), "pxq_mall_update");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initInputPanel$10$PxqBottomInputComponent(View view) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(r.f23603a).h(s.f23604a).f(t.b);
        InputLayout inputLayout = this.inputLayout;
        if (inputLayout != null && inputLayout.getEtInput() != null) {
            inputPanelClickSendComment(com.xunmeng.pinduoduo.aop_defensor.l.l(this.inputLayout.getEtInput().getText().toString()));
            this.inputLayout.getEtInput().setText(com.pushsdk.a.d);
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.tvBottomEdit).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.timeline.media_browser.component.u
                private final PxqBottomInputComponent b;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.lambda$initInputPanel$9$PxqBottomInputComponent((TextView) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                }
            });
        }
        hideSoftInput();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initInputPanel$12$PxqBottomInputComponent(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            this.tvBottomEdit.setHint(getInputHint());
        } else {
            com.xunmeng.pinduoduo.rich.g.b(charSequence).c().q(this.tvBottomEdit);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ BigPageExtraResp.EmojiBean lambda$setupView$4$PxqBottomInputComponent(Map map) {
        return (BigPageExtraResp.EmojiBean) com.xunmeng.pinduoduo.aop_defensor.l.h(map, getProps().c);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$startCountdown$14$PxqBottomInputComponent() {
        if (isContextValid()) {
            postComment(1, 12, this.quickEmojiRecord.toString(), buildComment(this.quickEmojiRecord.toString()), null);
            StringBuilder sb = this.quickEmojiRecord;
            sb.delete(0, sb.length());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (com.xunmeng.pinduoduo.util.aa.a()) {
            return;
        }
        int id = view.getId();
        if (id != R.id.pdd_res_0x7f091765 && id != R.id.pdd_res_0x7f090a64) {
            if (id == R.id.pdd_res_0x7f091abf) {
                doComment((String) com.xunmeng.pinduoduo.social.common.util.a.h(this.recommendEmojiList, this.currentRecommendEmojiIndex));
                int u = (this.currentRecommendEmojiIndex + 1) % com.xunmeng.pinduoduo.aop_defensor.l.u(this.recommendEmojiList);
                this.currentRecommendEmojiIndex = u;
                com.xunmeng.pinduoduo.rich.g.a((String) com.xunmeng.pinduoduo.aop_defensor.l.y(this.recommendEmojiList, u)).c().q(this.tvRecommendEmoji);
                return;
            }
            return;
        }
        showSoftInput(null);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        boolean z;
        super.onComponentCreate(context, view, (View) aVar);
        this.rootView = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c05d3, (ViewGroup) view);
        if (ScreenUtil.getDisplayWidth(NewBaseApplication.getContext()) <= ScreenUtil.dip2px(360.0f)) {
            z = true;
        } else {
            z = false;
        }
        this.isSmallScreen = z;
        initData();
        initView(this.rootView);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$0$PxqBottomInputComponent(Object obj) {
        return obj instanceof BigPageExtraResp;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ BigPageExtraResp lambda$handleBroadcastEvent$1$PxqBottomInputComponent(Object obj) {
        return (BigPageExtraResp) obj;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleSingleEvent$2$PxqBottomInputComponent(Object obj) {
        return obj instanceof Comment;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Comment lambda$handleSingleEvent$3$PxqBottomInputComponent(Object obj) {
        return (Comment) obj;
    }

    private void restartCountdown() {
        startCountdown();
    }

    public List<Comment> getCommentList() {
        return this.commentList;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "BottomInputComponent";
    }
}
