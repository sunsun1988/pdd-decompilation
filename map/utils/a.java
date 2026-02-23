package com.xunmeng.pinduoduo.map.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.android.efix.d;
import com.android.efix.e;
import com.bumptech.glide.request.target.Target;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.glide.target.EmptyTarget;
import com.xunmeng.pinduoduo.util.x;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f18045a;

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.map.utils.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public interface InterfaceC0733a {
        void a(Bitmap bitmap, Exception exc);
    }

    public static void b(Context context, String str, final InterfaceC0733a interfaceC0733a, ImageView imageView) {
        if (!d.c(new Object[]{context, str, interfaceC0733a, imageView}, null, f18045a, true, 9894).f1422a && x.a(context) && !TextUtils.isEmpty(str)) {
            GlideUtils.Builder listener = GlideUtils.with(context).load(str).asBitmap().listener(new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.map.utils.a.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f18046a;

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    e c = d.c(new Object[]{exc, obj, target, new Byte(z ? (byte) 1 : (byte) 0)}, this, f18046a, false, 9895);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    InterfaceC0733a interfaceC0733a2 = InterfaceC0733a.this;
                    if (interfaceC0733a2 != null) {
                        interfaceC0733a2.a(null, exc);
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    InterfaceC0733a interfaceC0733a2;
                    e c = d.c(new Object[]{obj, obj2, target, new Byte(z ? (byte) 1 : (byte) 0), new Byte(z2 ? (byte) 1 : (byte) 0)}, this, f18046a, false, 9896);
                    if (c.f1422a) {
                        return ((Boolean) c.b).booleanValue();
                    }
                    if ((obj instanceof Bitmap) && (interfaceC0733a2 = InterfaceC0733a.this) != null) {
                        interfaceC0733a2.a((Bitmap) obj, null);
                    }
                    return false;
                }
            });
            if (imageView != null) {
                listener.into(imageView);
            } else {
                listener.into(new EmptyTarget());
            }
        }
    }
}
