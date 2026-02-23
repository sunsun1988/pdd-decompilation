package com.xunmeng.pinduoduo.deprecated.chat.entity;

import com.xunmeng.pinduoduo.deprecated.chat.a;
import java.io.Serializable;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class Faq implements a, Serializable {
    private static final long serialVersionUID = -3003387743758000013L;
    private String question;
    private String question_id;

    public String toString() {
        return "Faq{question='" + this.question + "', question_id='" + this.question_id + "'}";
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.a
    public String getText() {
        return this.question;
    }

    @Override // com.xunmeng.pinduoduo.deprecated.chat.a
    public int getType() {
        return 0;
    }
}
