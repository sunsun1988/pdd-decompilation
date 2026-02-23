package com.xunmeng.pinduoduo.chat.biz.emotion.b.a;

import com.xunmeng.pinduoduo.chat.api.foundation.m;
import com.xunmeng.pinduoduo.chat.biz.emotion.entity.AssociateGif;
import com.xunmeng.pinduoduo.chat.foundation.utils.as;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f9108a;
    private as.a<String> g = as.b(new as.a(this) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.b.a.b
        private final a b;

        @Override // com.xunmeng.pinduoduo.chat.foundation.utils.as.a
        public void a(Object obj) {
            this.b.e((String) obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        {
            this.b = this;
        }
    }, 50);
    private com.xunmeng.pinduoduo.chat.foundation.b.c<String, List<AssociateGif>> h;

    public void c(final String str) {
        if (com.android.efix.d.c(new Object[]{str}, this, f9108a, false, 21316).f1422a) {
            return;
        }
        m.a(this.g, new com.xunmeng.pinduoduo.chat.api.foundation.c(str) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.b.a.c

            /* renamed from: a  reason: collision with root package name */
            private final String f9109a;

            @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
            public void accept(Object obj) {
                ((as.a) obj).a(this.f9109a);
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            {
                this.f9109a = str;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final /* synthetic */ void e(final String str) {
        if (str != null) {
            final List<AssociateGif> b = e.a().b(str);
            m.a(this.h, new com.xunmeng.pinduoduo.chat.api.foundation.c(str, b) { // from class: com.xunmeng.pinduoduo.chat.biz.emotion.b.a.d

                /* renamed from: a  reason: collision with root package name */
                private final String f9110a;
                private final List b;

                @Override // com.xunmeng.pinduoduo.chat.api.foundation.c
                public void accept(Object obj) {
                    ((com.xunmeng.pinduoduo.chat.foundation.b.c) obj).a(this.f9110a, this.b);
                }

                /* JADX INFO: Access modifiers changed from: package-private */
                {
                    this.f9110a = str;
                    this.b = b;
                }
            });
        }
    }

    public void b(com.xunmeng.pinduoduo.chat.foundation.b.c<String, List<AssociateGif>> cVar) {
        this.h = cVar;
    }
}
