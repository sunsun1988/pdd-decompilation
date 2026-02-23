package com.xunmeng.pinduoduo.social.topic.a;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.interfaces.ICondition;
import com.xunmeng.pinduoduo.social.common.util.cf;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class aj extends h {
    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int M(int i) {
        TopicMoment topicMoment;
        if (i < 0 || i >= com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) || (topicMoment = (TopicMoment) com.xunmeng.pinduoduo.aop_defensor.l.y(this.b, i)) == null) {
            return 0;
        }
        return com.xunmeng.pinduoduo.aop_defensor.l.u(topicMoment.getFinalUniversalDetailConDefList());
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e, com.xunmeng.pinduoduo.app_base_ui.adapter.BaseLoadingListAdapter
    public RecyclerView.ViewHolder onCreateHolder(ViewGroup viewGroup, int i) {
        if (i == 4) {
            return com.xunmeng.pinduoduo.social.topic.c.at.m(viewGroup);
        }
        return super.onCreateHolder(viewGroup, i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ boolean K() {
        if (this.c && !this.b.isEmpty()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ int L(int i) {
        if (i != com.xunmeng.pinduoduo.aop_defensor.l.u(this.b) - 1) {
            return 1;
        }
        return 0;
    }

    public aj(Context context) {
        super(context);
        this.d.i(9999).g(3, this.b).m(3, 4).l(3, 5, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.ak
            private final aj b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.M(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).m(3, 6).m(3, 7).m(3, 8).l(3, 1000, new cf.d(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.al
            private final aj b;

            @Override // com.xunmeng.pinduoduo.social.common.util.cf.d
            public int a(int i) {
                return this.b.L(i);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.b = this;
            }
        }).h(9998, new ICondition(this) { // from class: com.xunmeng.pinduoduo.social.topic.a.am

            /* renamed from: a  reason: collision with root package name */
            private final aj f22334a;

            @Override // com.xunmeng.pinduoduo.interfaces.ICondition
            public boolean accept() {
                return this.f22334a.K();
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f22334a = this;
            }
        }).q();
    }

    @Override // com.xunmeng.pinduoduo.social.topic.a.e
    public int e() {
        return 14;
    }
}
