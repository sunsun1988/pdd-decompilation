package com.xunmeng.pinduoduo.social.topic.view;

import android.content.Context;
import android.support.constraint.ConstraintLayout;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleTextView;
import com.xunmeng.pinduoduo.amui.flexibleview.FlexibleView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.basekit.util.ScreenUtil;
import com.xunmeng.pinduoduo.rich.emoji.i;
import com.xunmeng.pinduoduo.social.common.view.q;
import com.xunmeng.pinduoduo.social.common.view.r;
import com.xunmeng.pinduoduo.social.topic.entity.CommentReadyResource;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.social.topic.viewmodel.BaseTopicViewModel;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadPool;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class TopicQuicklyCommentView extends ConstraintLayout implements q, com.xunmeng.pinduoduo.social.topic.interfaces.a {
    protected boolean A;
    protected int B;
    private BaseTopicViewModel<?> n;
    private FlexibleView o;
    private final Runnable q;
    protected FlexibleTextView w;
    protected FlexibleTextView x;
    protected View y;
    protected TopicMoment z;

    public TopicQuicklyCommentView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void D() {
        this.A = true;
        ThreadPool.getInstance().uiTaskDelay(ThreadBiz.PXQ, "TopicQuicklyCommentView#setQuickCommentEmojiEnable", this.q, 2000L);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void E(TopicMoment topicMoment, BaseTopicViewModel baseTopicViewModel) {
        PLog.logI(com.pushsdk.a.d, "\u0005\u000755W\u0005\u0007%s", "0", topicMoment.getPostSn());
        CommentReadyResource commentReadyResource = new CommentReadyResource();
        commentReadyResource.setTopicMoment(topicMoment).setInitShowEmojiPanel(false).setLocationFetchListener(this).setScene(this.B).setSource(10).setCommentLevel(1);
        baseTopicViewModel.O().postValue(commentReadyResource);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void G() {
        this.A = false;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.interfaces.a
    public int b() {
        int[] iArr = new int[2];
        getLocationOnScreen(iArr);
        return l.b(iArr, 1);
    }

    private void setViewInDialog(a aVar) {
        FlexibleView flexibleView = this.o;
        if (flexibleView != null && this.y != null) {
            flexibleView.getRender().T(getContext().getResources().getColor(aVar.b));
            this.o.getRender().ai(ScreenUtil.dip2px(aVar.e));
            this.y.setBackgroundColor(getContext().getResources().getColor(aVar.f22689a));
            if (aVar.f) {
                this.o.getRender().ab(getContext().getResources().getColor(aVar.c));
                this.o.getRender().aa(ScreenUtil.dip2px(aVar.d));
            }
        }
    }

    public void C(TopicMoment topicMoment, a aVar, int i) {
        int i2;
        int i3;
        if (topicMoment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000755l", "0");
            return;
        }
        this.z = topicMoment;
        this.B = i;
        int i4 = 0;
        this.A = false;
        com.xunmeng.pinduoduo.rich.g.a(ImString.getString((int) R.string.app_social_topic_emoji_flower)).a(com.xunmeng.pinduoduo.rich.d.m().q(aVar.g)).q(this.x);
        com.xunmeng.pinduoduo.rich.g.a(ImString.getString((int) R.string.app_social_topic_emoji)).a(com.xunmeng.pinduoduo.rich.d.m().q(aVar.g)).q(this.w);
        FlexibleTextView flexibleTextView = this.x;
        if (i.g()) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        flexibleTextView.setVisibility(i2);
        FlexibleTextView flexibleTextView2 = this.w;
        if (i.g()) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        flexibleTextView2.setVisibility(i3);
        View view = this.y;
        if (view != null) {
            if (!i.g()) {
                i4 = 8;
            }
            l.T(view, i4);
        }
        setViewInDialog(aVar);
    }

    protected void s(final String str, final TopicMoment topicMoment) {
        if (this.A) {
            return;
        }
        com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.n).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, topicMoment, str) { // from class: com.xunmeng.pinduoduo.social.topic.view.g
            private final TopicQuicklyCommentView b;
            private final TopicMoment c;
            private final String d;

            @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
            public void a(Object obj) {
                this.b.F(this.c, this.d, (BaseTopicViewModel) obj);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
                this.c = topicMoment;
                this.d = str;
            }
        });
    }

    protected void t(final TopicMoment topicMoment) {
        if (topicMoment == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u000755I", "0");
        } else {
            com.xunmeng.pinduoduo.arch.foundation.b.f.c(this.n).f(new com.xunmeng.pinduoduo.arch.foundation.a.a(this, topicMoment) { // from class: com.xunmeng.pinduoduo.social.topic.view.h
                private final TopicQuicklyCommentView b;
                private final TopicMoment c;

                @Override // com.xunmeng.pinduoduo.arch.foundation.a.a
                public void a(Object obj) {
                    this.b.E(this.c, (BaseTopicViewModel) obj);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.b = this;
                    this.c = topicMoment;
                }
            });
        }
    }

    public TopicQuicklyCommentView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.q = new Runnable(this) { // from class: com.xunmeng.pinduoduo.social.topic.view.f

            /* renamed from: a  reason: collision with root package name */
            private final TopicQuicklyCommentView f22693a;

            @Override // java.lang.Runnable
            public void run() {
                this.f22693a.G();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22693a = this;
            }
        };
        p(LayoutInflater.from(context).inflate(getLayoutId(), (ViewGroup) this, true));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void F(TopicMoment topicMoment, String str, BaseTopicViewModel baseTopicViewModel) {
        D();
        baseTopicViewModel.P().postValue(new com.xunmeng.pinduoduo.social.topic.entity.a(topicMoment, str, 11, this.B));
    }

    public void a(View view) {
        if (view.getId() == R.id.pdd_res_0x7f0917c1) {
            t(this.z);
        } else if (view.getId() == R.id.pdd_res_0x7f090a65) {
            s(ImString.getString((int) R.string.app_social_topic_emoji), this.z);
        } else if (view.getId() == R.id.pdd_res_0x7f090a66) {
            s(ImString.getString((int) R.string.app_social_topic_emoji_flower), this.z);
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q
    public long getFastClickInterval() {
        return r.b(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ThreadPool.getInstance().removeUiTask(this.q);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void p(View view) {
        this.x = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090a66);
        this.w = (FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f090a65);
        this.y = view.findViewById(R.id.pdd_res_0x7f091df4);
        this.o = (FlexibleView) view.findViewById(R.id.pdd_res_0x7f091e0b);
        ((FlexibleTextView) view.findViewById(R.id.pdd_res_0x7f0917c1)).setOnClickListener(this);
        this.x.setOnClickListener(this);
        this.w.setOnClickListener(this);
    }

    /* compiled from: Pdd */
    /* loaded from: classes6.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public int f22689a;
        public int b;
        public int c;
        public float d;
        public int e;
        public boolean f;
        public int g = 22;
        public String h;
        public String i;

        public a j(String str) {
            this.i = str;
            return this;
        }

        public a k(String str) {
            this.h = str;
            return this;
        }

        public a l(int i) {
            this.f22689a = i;
            return this;
        }

        public a m(int i) {
            this.b = i;
            return this;
        }

        public a n(int i) {
            this.c = i;
            return this;
        }

        public a o(float f) {
            this.d = f;
            return this;
        }

        public a p(boolean z) {
            this.f = z;
            return this;
        }

        public a q(int i) {
            this.e = i;
            return this;
        }

        public a r(int i) {
            this.g = i;
            return this;
        }
    }

    @Override // com.xunmeng.pinduoduo.social.common.view.q, android.view.View.OnClickListener
    public void onClick(View view) {
        r.a(this, view);
    }

    public void setViewModel(BaseTopicViewModel<?> baseTopicViewModel) {
        this.n = baseTopicViewModel;
    }

    protected int getLayoutId() {
        return R.layout.pdd_res_0x7f0c05b3;
    }
}
