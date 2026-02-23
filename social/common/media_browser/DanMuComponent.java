package com.xunmeng.pinduoduo.social.common.media_browser;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.base.fragment.PDDFragment;
import com.xunmeng.pinduoduo.basekit.util.StringUtil;
import com.xunmeng.pinduoduo.social.common.component.AbsUiComponent;
import com.xunmeng.pinduoduo.social.common.component.Event;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.timeline.extension.cmt.ReportGroupInfo;
import com.xunmeng.pinduoduo.timeline.view.danmu.MomentCommentDanMuContainer;
import com.xunmeng.pinduoduo.timeline.widget.danmu.BaseDanMuContainer;
import com.xunmeng.pinduoduo.util.ImString;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class DanMuComponent extends AbsUiComponent<com.xunmeng.pinduoduo.social.common.media_browser.b.a> {
    private MomentCommentDanMuContainer danMuContainer;
    private boolean hasDanMuQuote;
    private Comment recordPendingComment;
    private View rootView;
    private MomentCommentDanMuContainer singleDanMuContainer;
    private final String TAG = "DanMuComponent@" + com.xunmeng.pinduoduo.aop_defensor.l.q(this);
    private final boolean isEnableFixInsertDanMuAfterPause = com.xunmeng.pinduoduo.social.common.util.ci.v();
    private final boolean isEnableFixDeleteDanMuAfterPause = com.xunmeng.pinduoduo.social.common.util.ci.w();
    private final List<Comment> pendingCommentList = new ArrayList();

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean lambda$handleBroadcastEvent$15$DanMuComponent(Object obj) {
        boolean z;
        if (obj != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) obj)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean lambda$handleBroadcastEvent$18$DanMuComponent(Object obj) {
        boolean z;
        if (obj != null && com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) obj)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBroadcastEvent$20$DanMuComponent(boolean z, MomentCommentDanMuContainer momentCommentDanMuContainer) {
        int i;
        if (z) {
            i = 4;
        } else {
            i = 0;
        }
        momentCommentDanMuContainer.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean lambda$handleSingleEvent$11$DanMuComponent(Integer num) {
        boolean z;
        if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleSingleEvent$2$DanMuComponent(Event event, MomentCommentDanMuContainer momentCommentDanMuContainer) {
        momentCommentDanMuContainer.setDataList((List) event.object);
        momentCommentDanMuContainer.start();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean lambda$handleSingleEvent$6$DanMuComponent(Integer num) {
        boolean z;
        if (num != null && com.xunmeng.pinduoduo.aop_defensor.p.b(num) == 2) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    protected void handleBroadcastEvent(final Event event) {
        if (!TextUtils.equals(event.name, "event_quote") && !TextUtils.equals(event.name, "event_sync_quote") && !TextUtils.equals(event.name, "event_double_click_quote")) {
            if (TextUtils.equals(event.name, "event_expand_text_click")) {
                final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(l.f22040a).h(m.f22041a).j(false));
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.singleDanMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(g) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.o
                    private final boolean b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        DanMuComponent.lambda$handleBroadcastEvent$19$DanMuComponent(this.b, (MomentCommentDanMuContainer) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = g;
                    }
                });
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(g) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.p
                    private final boolean b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        DanMuComponent.lambda$handleBroadcastEvent$20$DanMuComponent(this.b, (MomentCommentDanMuContainer) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = g;
                    }
                });
                return;
            }
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, event) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.k
            private final DanMuComponent b;
            private final Event c;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$handleBroadcastEvent$16$DanMuComponent(this.c, (MomentCommentDanMuContainer) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = event;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public boolean handleSingleEvent(final Event event) {
        if (TextUtils.equals(event.name, "event_init_dan_mu_data")) {
            if ((event.object instanceof List) && !com.xunmeng.pinduoduo.social.common.util.a.c((List) event.object) && (com.xunmeng.pinduoduo.aop_defensor.l.y((List) event.object, 0) instanceof Comment)) {
                Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V((List) event.object);
                while (V.hasNext()) {
                    final Comment comment = (Comment) V.next();
                    if (comment != null && comment.isUp() && comment.getFromUser() != null && com.xunmeng.pinduoduo.timeline.extension.b.b.a(comment.getFromUser().getScid())) {
                        this.hasDanMuQuote = true;
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(comment) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.n
                            private final Comment b;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                            public void a(Object obj) {
                                ((MomentCommentDanMuContainer) obj).setTag(R.id.pdd_res_0x7f0902a1, this.b);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = comment;
                            }
                        });
                    }
                }
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(event) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.y
                    private final Event b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        DanMuComponent.lambda$handleSingleEvent$2$DanMuComponent(this.b, (MomentCommentDanMuContainer) obj);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = event;
                    }
                });
                return true;
            }
        } else if (TextUtils.equals(event.name, "event_insert_dan_mu_item")) {
            if (event.object instanceof Comment) {
                if (event.object.equals(this.recordPendingComment)) {
                    PLog.logI(this.TAG, "\u0005\u00074YZ", "0");
                    return true;
                }
                String str = this.TAG;
                PLog.logI(str, "insertComment: comment = " + event.object, "0");
                final boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.extInfo).h(ah.f21869a).g(ai.f21870a).h(aj.f21871a).j(false));
                if (this.isEnableFixInsertDanMuAfterPause) {
                    if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).h(ak.f21872a).h(al.f21873a).j(false))) {
                        PLog.logI(this.TAG, "\u0005\u00074Zm", "0");
                        this.pendingCommentList.add((Comment) event.object);
                    } else {
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.singleDanMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(event, g) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.am
                            private final Event b;
                            private final boolean c;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                            public void a(Object obj) {
                                DanMuComponent.lambda$handleSingleEvent$7$DanMuComponent(this.b, this.c, (MomentCommentDanMuContainer) obj);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = event;
                                this.c = g;
                            }
                        });
                        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(event, g) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.d
                            private final Event b;
                            private final boolean c;

                            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                            public void a(Object obj) {
                                MomentCommentDanMuContainer momentCommentDanMuContainer = (MomentCommentDanMuContainer) obj;
                                momentCommentDanMuContainer.insert((Comment) this.b.object, this.c);
                            }

                            /* JADX INFO: Access modifiers changed from: package-private */
                            {
                                this.b = event;
                                this.c = g;
                            }
                        });
                    }
                } else {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.singleDanMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(event, g) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.e
                        private final Event b;
                        private final boolean c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            DanMuComponent.lambda$handleSingleEvent$9$DanMuComponent(this.b, this.c, (MomentCommentDanMuContainer) obj);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = event;
                            this.c = g;
                        }
                    });
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(event, g) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.f
                        private final Event b;
                        private final boolean c;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            MomentCommentDanMuContainer momentCommentDanMuContainer = (MomentCommentDanMuContainer) obj;
                            momentCommentDanMuContainer.insert((Comment) this.b.object, this.c);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = event;
                            this.c = g;
                        }
                    });
                }
                return true;
            }
        } else if (TextUtils.equals(event.name, "event_delete_dan_mu_item") && (event.object instanceof Comment)) {
            String str2 = this.TAG;
            PLog.logI(str2, "deleteComment: comment = " + event.object, "0");
            if (this.isEnableFixDeleteDanMuAfterPause) {
                if (com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).h(g.f22019a).h(h.f22039a).j(false))) {
                    this.danMuContainer.getDataLinkedList().h((Comment) event.object);
                } else {
                    com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(event) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.i
                        private final Event b;

                        @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                        public void a(Object obj) {
                            ((MomentCommentDanMuContainer) obj).delete((Comment) this.b.object);
                        }

                        /* JADX INFO: Access modifiers changed from: package-private */
                        {
                            this.b = event;
                        }
                    });
                }
            } else {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(event) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.j
                    private final Event b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((MomentCommentDanMuContainer) obj).delete((Comment) this.b.object);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = event;
                    }
                });
            }
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$handleBroadcastEvent$16$DanMuComponent(Event event, MomentCommentDanMuContainer momentCommentDanMuContainer) {
        handleQuote(com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(event.object).g(af.f21867a).h(ag.f21868a).j(false)));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$26$DanMuComponent(Comment comment) {
        String str = this.TAG;
        PLog.logI(str, "onPendingInsertEnd: comment = " + comment, "0");
        if (com.xunmeng.pinduoduo.social.common.util.ci.E()) {
            com.xunmeng.pinduoduo.timeline.extension.cmt.a.a(ReportGroupInfo.PHOTO_BROWSER.getBizType(), "danmu_sending").m("sending_process", "1").o();
        }
        if (comment != null && TextUtils.isEmpty(comment.getCommentSn())) {
            comment.setCommentSn(StringUtil.get32UUID());
        }
        this.recordPendingComment = comment;
        dispatchSingleEvent(Event.obtain("event_dan_mu_pending_insert", comment));
    }

    public void updatePendingComment(Comment comment) {
        this.recordPendingComment = comment;
        MomentCommentDanMuContainer momentCommentDanMuContainer = this.danMuContainer;
        if (momentCommentDanMuContainer != null && comment != null) {
            momentCommentDanMuContainer.getDataLinkedList().i(comment);
        }
    }

    private void handleQuote(boolean z) {
        if (z) {
            if (this.hasDanMuQuote) {
                return;
            }
            this.hasDanMuQuote = true;
            Comment f = gq.f(true, ImString.get(R.string.app_social_common_thumb_up), 1, 100);
            this.danMuContainer.setTag(R.id.pdd_res_0x7f0902a1, f);
            this.danMuContainer.insert(f);
        } else if (com.xunmeng.pinduoduo.social.common.util.ci.K() && !this.hasDanMuQuote) {
        } else {
            this.hasDanMuQuote = false;
            Object tag = this.danMuContainer.getTag(R.id.pdd_res_0x7f0902a1);
            if (tag instanceof Comment) {
                this.danMuContainer.delete((Comment) tag);
            }
        }
    }

    private void initView(View view) {
        this.singleDanMuContainer = (MomentCommentDanMuContainer) view.findViewById(R.id.pdd_res_0x7f090ee1);
        this.danMuContainer = (MomentCommentDanMuContainer) view.findViewById(R.id.pdd_res_0x7f090ee0);
        this.singleDanMuContainer.setBusinessId(getProps().f21888a);
        this.singleDanMuContainer.setCurrentFragment(getProps().k);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.q
            private final DanMuComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$initView$21$DanMuComponent((PDDFragment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.danMuContainer.setBusinessId(getProps().f21888a);
        this.danMuContainer.setCurrentFragment(getProps().k);
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.r
            private final DanMuComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$initView$22$DanMuComponent((PDDFragment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.danMuContainer.setOnDanMuItemClickListener(new BaseDanMuContainer.a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.s
            private final DanMuComponent b;

            @Override // com.xunmeng.pinduoduo.timeline.widget.danmu.BaseDanMuContainer.a
            public void a(Object obj) {
                this.b.lambda$initView$25$DanMuComponent((Comment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
        this.danMuContainer.setOnInsertListener(new BaseDanMuContainer.b(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.t
            private final DanMuComponent b;

            @Override // com.xunmeng.pinduoduo.timeline.widget.danmu.BaseDanMuContainer.b
            public void a(Object obj) {
                this.b.lambda$initView$26$DanMuComponent((Comment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleBroadcastEvent$19$DanMuComponent(boolean z, MomentCommentDanMuContainer momentCommentDanMuContainer) {
        int i;
        momentCommentDanMuContainer.clearData();
        if (!z) {
            momentCommentDanMuContainer.reset();
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        momentCommentDanMuContainer.setVisibility(i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleSingleEvent$7$DanMuComponent(Event event, boolean z, MomentCommentDanMuContainer momentCommentDanMuContainer) {
        if (momentCommentDanMuContainer.getVisibility() == 0) {
            momentCommentDanMuContainer.insert((Comment) event.object, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ void lambda$handleSingleEvent$9$DanMuComponent(Event event, boolean z, MomentCommentDanMuContainer momentCommentDanMuContainer) {
        if (momentCommentDanMuContainer.getVisibility() == 0) {
            momentCommentDanMuContainer.insert((Comment) event.object, z);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$21$DanMuComponent(PDDFragment pDDFragment) {
        pDDFragment.getLifecycle().a(this.singleDanMuContainer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$22$DanMuComponent(PDDFragment pDDFragment) {
        pDDFragment.getLifecycle().a(this.danMuContainer);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$initView$25$DanMuComponent(final Comment comment) {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(v.f22042a).h(w.f22043a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(comment) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.x
            private final Comment b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                Comment comment2 = this.b;
                ((com.xunmeng.pinduoduo.social.common.media_browser.a.c) obj).a(com.xunmeng.pinduoduo.social.common.media_browser.c.c.a(1).b("type", Integer.valueOf(r2.isUp() ? 1 : 2)).c());
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = comment;
            }
        });
        boolean g = com.xunmeng.pinduoduo.aop_defensor.p.g((Boolean) com.xunmeng.pinduoduo.arch.foundation.b.f.c(comment).h(z.f22044a).h(aa.f21863a).h(ab.f21864a).j(false));
        String str = this.TAG;
        PLog.logI(str, "onDanMuItemClick: isMyScid = " + g + ", comment = " + comment, "0");
        if (!g && !comment.isUp()) {
            if (!comment.isUp()) {
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().m).h(ac.f21865a).h(ad.f21866a).f(ae.b);
            }
            dispatchSingleEvent(Event.obtain("event_to_reply_comment", comment));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void lambda$onComponentDestroy$27$DanMuComponent(PDDFragment pDDFragment) {
        pDDFragment.getLifecycle().b(this.danMuContainer);
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsUiComponent
    public void onComponentCreate(Context context, View view, com.xunmeng.pinduoduo.social.common.media_browser.b.a aVar) {
        super.onComponentCreate(context, view, (View) aVar);
        View N = com.xunmeng.pinduoduo.aop_defensor.l.N(context, R.layout.pdd_res_0x7f0c0562, (ViewGroup) view);
        this.rootView = N;
        initView(N);
        this.mUiView = this.rootView;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsLifecycleUiComponent
    public void onComponentDestroy() {
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(getProps().k).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.u
            private final DanMuComponent b;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.lambda$onComponentDestroy$27$DanMuComponent((PDDFragment) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        });
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.AbsLifecycleUiComponent
    public void onComponentStart() {
        super.onComponentStart();
        PLog.logI(this.TAG, "\u0005\u00074YQ", "0");
        if (this.isEnableFixInsertDanMuAfterPause && !com.xunmeng.pinduoduo.social.common.util.a.c(this.pendingCommentList)) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.pendingCommentList);
            while (V.hasNext()) {
                final Comment comment = (Comment) V.next();
                com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.danMuContainer).h(b.f21887a).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(comment) { // from class: com.xunmeng.pinduoduo.social.common.media_browser.c
                    private final Comment b;

                    @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                    public void a(Object obj) {
                        ((com.xunmeng.pinduoduo.timeline.widget.danmu.l) obj).g(this.b);
                    }

                    /* JADX INFO: Access modifiers changed from: package-private */
                    {
                        this.b = comment;
                    }
                });
            }
            this.pendingCommentList.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$14$DanMuComponent(Object obj) {
        return obj instanceof Boolean;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleBroadcastEvent$17$DanMuComponent(Object obj) {
        return obj instanceof Boolean;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ boolean lambda$handleSingleEvent$4$DanMuComponent(Object obj) {
        return obj instanceof Boolean;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static final /* synthetic */ Boolean lambda$handleSingleEvent$5$DanMuComponent(Object obj) {
        return (Boolean) obj;
    }

    @Override // com.xunmeng.pinduoduo.social.common.component.b
    public String getName() {
        return "DanMuComponent";
    }
}
