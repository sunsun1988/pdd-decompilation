package com.xunmeng.pinduoduo.goods.m;

import android.content.Context;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.glide.GlideUtils;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class a implements GlideUtils.b {

    /* renamed from: a  reason: collision with root package name */
    private Context f16040a;
    private b b;
    private boolean c = false;

    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
    public void d(com.xunmeng.pinduoduo.glide.monitor.c cVar, Object obj, Object obj2, Target target, boolean z, boolean z2) {
        String str;
        String str2;
        if (!this.c) {
            boolean z3 = true;
            this.c = true;
            if (cVar != null) {
                str = cVar.c();
            } else {
                str = null;
            }
            z3 = (cVar == null || !cVar.b()) ? false : false;
            com.xunmeng.pinduoduo.goods.m.a.b.e(str, z3);
            b bVar = this.b;
            if (bVar != null) {
                if (z3) {
                    str2 = "1";
                } else {
                    str2 = "0";
                }
                bVar.B("is_combine", str2);
                this.b.B("resource_type", str);
            }
        }
    }

    public a(Context context, b bVar) {
        this.f16040a = context;
        this.b = bVar;
    }

    @Override // com.xunmeng.pinduoduo.glide.GlideUtils.b
    public void e(com.xunmeng.pinduoduo.glide.monitor.c cVar, Exception exc, Object obj, Target target, boolean z) {
    }
}
