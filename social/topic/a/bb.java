package com.xunmeng.pinduoduo.social.topic.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.topic.c.bi;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import com.xunmeng.pinduoduo.util.ImString;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class bb extends h {
    public boolean K;

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int N(int i) {
        TopicMoment topicMoment;
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) || (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i)) == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(topicMoment.getFinalUniversalDetailConDefList());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean L() {
        if (this.c && !this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int M(int i) {
        if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) - 1) {
            return 1;
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean O() {
        if (this.K && !this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h, com.xunmeng.pinduoduo.social.topic.a.e
    public RecyclerView.ViewHolder g(ViewGroup viewGroup, int i) {
        if (i == 20) {
            return bi.a(viewGroup);
        }
        return super.g(viewGroup, i);
    }

    public bb(Context context) {
        super(context);
        this.d.i(9999).h(20, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.bc

            /* renamed from: a  reason: collision with root package name */
            private final bb f22344a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22344a.O();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22344a = this;
            }
        }).g(3, this.b).m(3, 4).l(3, 5, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.bd
            private final bb b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.N(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).m(3, 6).m(3, 7).m(3, 8).l(3, 1000, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.be
            private final bb b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.M(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.bf

            /* renamed from: a  reason: collision with root package name */
            private final bb f22345a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22345a.L();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22345a = this;
            }
        }).q();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.h, com.xunmeng.pinduoduo.social.topic.a.e
    public void f(RecyclerView.ViewHolder viewHolder, int i) {
        super.f(viewHolder, i);
        if (viewHolder instanceof bi) {
            ((bi) viewHolder).m(ImString.getString((int) R.string.app_social_topic_banner_hint_v2));
        }
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public int e() {
        return 12;
    }
}
