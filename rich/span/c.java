package com.xunmeng.pinduoduo.rich.span;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.Lifecycle;
import android.arch.lifecycle.LifecycleOwner;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.style.ReplacementSpan;
import android.view.View;
import android.widget.TextView;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.resource.bitmap.CenterCrop;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.pinduoduo.basekit.common.NewAppConfig;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.rich.span.j;
import com.xunmeng.pinduoduo.rich.span.m;
import java.lang.ref.WeakReference;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public abstract class c extends ReplacementSpan {

    /* renamed from: a  reason: collision with root package name */
    public static com.android.efix.a f19962a;
    private static final boolean m = com.xunmeng.pinduoduo.rich.d.b.h();
    protected int b;
    protected int c;
    public int d;
    protected WeakReference<TextView> e;
    protected Drawable f;
    private final int n;
    private final DefaultLifecycleObserver o;
    private final View.OnAttachStateChangeListener p;
    private final Drawable.Callback q;

    private Lifecycle r() {
        com.android.efix.e c = com.android.efix.d.c(new Object[0], this, f19962a, false, 11019);
        if (c.f1422a) {
            return (Lifecycle) c.b;
        }
        WeakReference<TextView> weakReference = this.e;
        if (weakReference != null && weakReference.get() != null) {
            TextView textView = this.e.get();
            if (textView.getContext() instanceof LifecycleOwner) {
                return ((LifecycleOwner) textView.getContext()).getLifecycle();
            }
            return null;
        }
        return null;
    }

    private void s() {
        Lifecycle r;
        if (!com.android.efix.d.c(new Object[0], this, f19962a, false, 11024).f1422a && (r = r()) != null) {
            r.a(this.o);
        }
    }

    private void t() {
        WeakReference<TextView> weakReference;
        if (!com.android.efix.d.c(new Object[0], this, f19962a, false, 11030).f1422a && (weakReference = this.e) != null && weakReference.get() != null) {
            this.e.get().addOnAttachStateChangeListener(this.p);
        }
    }

    private boolean u(String str) {
        com.android.efix.e c = com.android.efix.d.c(new Object[]{str}, this, f19962a, false, 11042);
        if (c.f1422a) {
            return ((Boolean) c.b).booleanValue();
        }
        return str != null && str.endsWith(".gif");
    }

    public void g() {
        Lifecycle r;
        if (!com.android.efix.d.c(new Object[0], this, f19962a, false, 11026).f1422a && (r = r()) != null) {
            r.b(this.o);
        }
    }

    public void h() {
        WeakReference<TextView> weakReference;
        if (!com.android.efix.d.c(new Object[0], this, f19962a, false, 11031).f1422a && (weakReference = this.e) != null && weakReference.get() != null) {
            this.e.get().removeOnAttachStateChangeListener(this.p);
        }
    }

    public void i(boolean z) {
        Drawable drawable;
        if (!com.android.efix.d.c(new Object[]{new Byte(z ? (byte) 1 : (byte) 0)}, this, f19962a, false, 11034).f1422a && (drawable = this.f) != null) {
            drawable.setCallback(this.q);
            Drawable drawable2 = this.f;
            if (drawable2 instanceof com.bumptech.glide.load.resource.c.c) {
                com.bumptech.glide.load.resource.c.c cVar = (com.bumptech.glide.load.resource.c.c) drawable2;
                if (m) {
                    int i = this.n;
                    if (i == -1) {
                        cVar.b(-1);
                        cVar.start();
                        return;
                    } else if (i > 0 && z && !cVar.isRunning()) {
                        cVar.b(this.n);
                        cVar.start();
                        return;
                    } else {
                        return;
                    }
                }
                cVar.b(-1);
                cVar.start();
            }
        }
    }

    public void j() {
        Drawable drawable;
        if (!com.android.efix.d.c(new Object[0], this, f19962a, false, 11038).f1422a && (drawable = this.f) != null) {
            drawable.setCallback(null);
            Drawable drawable2 = this.f;
            if (drawable2 instanceof com.bumptech.glide.load.resource.c.c) {
                ((com.bumptech.glide.load.resource.c.c) drawable2).stop();
            }
        }
    }

    public void l(Drawable drawable, int i, int i2) {
        if (com.android.efix.d.c(new Object[]{drawable, new Integer(i), new Integer(i2)}, this, f19962a, false, 11056).f1422a) {
            return;
        }
        if (drawable == null) {
            drawable = new ColorDrawable();
        }
        this.f = drawable;
        drawable.setBounds(0, 0, i, i2);
    }

    public c(TextView textView, String str, int i, int i2, Transformation transformation) {
        this(textView, new j.a().c(str).d(i).e(i2).h(transformation).k(-1).j(true).o());
    }

    public void k(int i, int i2) {
        this.b = i;
        this.c = i2;
    }

    public c(final TextView textView, j jVar) {
        String id;
        Object obj;
        this.o = new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.rich.span.BaseCenterNetSpan$2
            public static com.android.efix.a efixTag;

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onCreate(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 11006).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.a(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onDestroy(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 11005).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.f(this, lifecycleOwner);
                c.this.j();
                c.this.g();
                c.this.h();
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onPause(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 11010).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.d(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onResume(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 11008).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.c(this, lifecycleOwner);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onStart(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 10997).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.b(this, lifecycleOwner);
                c.this.i(false);
            }

            @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
            public void onStop(LifecycleOwner lifecycleOwner) {
                if (com.android.efix.d.c(new Object[]{lifecycleOwner}, this, efixTag, false, 11003).f1422a) {
                    return;
                }
                android.arch.lifecycle.c.e(this, lifecycleOwner);
                c.this.j();
            }
        };
        this.p = new View.OnAttachStateChangeListener() { // from class: com.xunmeng.pinduoduo.rich.span.c.2

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f19964a;

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f19964a, false, 10995).f1422a) {
                    return;
                }
                c.this.i(false);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                if (com.android.efix.d.c(new Object[]{view}, this, f19964a, false, 10999).f1422a) {
                    return;
                }
                c.this.j();
            }
        };
        this.q = new Drawable.Callback() { // from class: com.xunmeng.pinduoduo.rich.span.c.3

            /* renamed from: a  reason: collision with root package name */
            public static com.android.efix.a f19965a;

            @Override // android.graphics.drawable.Drawable.Callback
            public void invalidateDrawable(Drawable drawable) {
                if (!com.android.efix.d.c(new Object[]{drawable}, this, f19965a, false, 11001).f1422a && c.this.e != null && c.this.e.get() != null) {
                    TextView textView2 = c.this.e.get();
                    if (Build.VERSION.SDK_INT >= 19) {
                        if (textView2.isAttachedToWindow()) {
                            textView2.invalidate();
                            return;
                        }
                        return;
                    }
                    textView2.invalidate();
                }
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void scheduleDrawable(Drawable drawable, Runnable runnable, long j) {
            }

            @Override // android.graphics.drawable.Drawable.Callback
            public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            }
        };
        final String str = jVar.f19969a;
        final int i = jVar.b;
        final int i2 = jVar.c;
        Transformation<Bitmap> transformation = jVar.f;
        Transformation<Bitmap> transformation2 = jVar.g;
        int i3 = jVar.h;
        final boolean z = jVar.m;
        this.b = jVar.d;
        this.c = jVar.e;
        this.d = jVar.i;
        this.n = jVar.l;
        if (u(str)) {
            this.e = new WeakReference<>(textView);
            s();
            t();
        }
        StringBuilder sb = new StringBuilder();
        if (transformation == null) {
            id = "-1";
        } else {
            id = transformation.getId();
        }
        sb.append(id);
        sb.append(transformation2 != null ? transformation2.getId() : "-1");
        final String sb2 = sb.toString();
        if (z && !u(str)) {
            this.f = m.a.f19972a.e(str, i, i2, sb2);
        } else {
            this.f = null;
        }
        if (NewAppConfig.debuggable()) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append("getDrawable drawable is ");
            sb3.append(this.f);
            sb3.append(", transId is ");
            sb3.append(sb2);
            sb3.append(", bounds is ");
            Drawable drawable = this.f;
            if (drawable != null) {
                obj = drawable.getBounds();
            } else {
                obj = "null";
            }
            sb3.append(obj);
            PLog.logI("BaseCenterNetSpan", sb3.toString(), "0");
        }
        if (this.f == null) {
            l(null, i, i2);
            GlideUtils.Builder with = GlideUtils.with(textView.getContext());
            if (i3 != -1) {
                with.placeHolder(i3);
            }
            if (transformation2 != null) {
                with.transform(transformation2);
            } else if (transformation != null) {
                with.transform(new CenterCrop(textView.getContext()), transformation);
            } else {
                with.transform(new CenterCrop(textView.getContext()));
            }
            with.load(str).diskCacheStrategy(DiskCacheStrategy.SOURCE).override(i, i2).uniqueGifDecoder(true).into(new com.bumptech.glide.request.target.h<Drawable>() { // from class: com.xunmeng.pinduoduo.rich.span.c.1

                /* renamed from: a  reason: collision with root package name */
                public static com.android.efix.a f19963a;

                @Override // com.bumptech.glide.request.target.Target
                /* renamed from: i */
                public void onResourceReady(Drawable drawable2, com.bumptech.glide.request.a.e eVar) {
                    if (com.android.efix.d.c(new Object[]{drawable2, eVar}, this, f19963a, false, 10998).f1422a) {
                        return;
                    }
                    if (NewAppConfig.debuggable()) {
                        PLog.logI("BaseCenterNetSpan", "put Drawable is " + drawable2 + ", Drawable.Bound is " + drawable2.getBounds() + ", width is " + i + ", height is " + i2, "0");
                    }
                    c.this.l(drawable2, i, i2);
                    if (z) {
                        m.a.f19972a.f(textView.getContext(), str, i, i2, sb2, drawable2);
                    }
                    TextView textView2 = textView;
                    com.xunmeng.pinduoduo.aop_defensor.l.O(textView2, textView2.getText());
                    c.this.i(true);
                }
            });
        }
    }
}
