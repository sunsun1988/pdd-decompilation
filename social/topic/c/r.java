package com.xunmeng.pinduoduo.social.topic.c;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.xunmeng.pinduoduo.social.common.entity.Comment;
import com.xunmeng.pinduoduo.social.topic.entity.TopicMoment;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class r extends g {
    public void F(Comment comment, com.xunmeng.pinduoduo.social.topic.service.m mVar, TopicMoment topicMoment, int i, String str) {
        if (comment == null) {
            g(false);
            return;
        }
        this.m = mVar;
        this.o = comment;
        this.p = topicMoment;
        u(i, false, str);
    }

    public static r E(ViewGroup viewGroup) {
        return new r(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.pdd_res_0x7f0c05ad, viewGroup, false));
    }

    protected r(View view) {
        super(view);
    }
}
