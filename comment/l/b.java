package com.xunmeng.pinduoduo.comment.l;

import android.app.Activity;
import android.content.Context;
import com.xunmeng.pinduoduo.comment.j.p;
import com.xunmeng.pinduoduo.comment.utils.f;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class b implements p.a {

    /* renamed from: a  reason: collision with root package name */
    public f.a f13622a;
    private p.a b;
    private Context c;

    @Override // com.xunmeng.pinduoduo.comment.j.p.a
    public void aJ(int i, boolean z, int i2) {
        this.b.aJ(i, z, i2);
        if (i != i2) {
            Context context = this.c;
            if (context instanceof Activity) {
                Activity activity = (Activity) context;
                if (i == 0) {
                    f.a(activity, new f.a() { // from class: com.xunmeng.pinduoduo.comment.l.b.1
                        @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                        public void a(boolean z2) {
                            b.this.f13622a.a(z2);
                        }
                    });
                } else if (i == 1) {
                    f.c(activity, new f.a() { // from class: com.xunmeng.pinduoduo.comment.l.b.2
                        @Override // com.xunmeng.pinduoduo.comment.utils.f.a
                        public void a(boolean z2) {
                            b.this.f13622a.a(z2);
                        }
                    });
                }
            }
        }
    }

    public b(Context context, f.a aVar, p.a aVar2) {
        this.b = aVar2;
        this.f13622a = aVar;
        this.c = context;
    }
}
