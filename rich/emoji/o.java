package com.xunmeng.pinduoduo.rich.emoji;

import android.arch.lifecycle.DefaultLifecycleObserver;
import android.arch.lifecycle.LifecycleOwner;
import android.content.Context;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mars.xlog.PLog;
import com.xunmeng.core.ab.AbTest;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public static final List<LifecycleOwner> f19953a = new CopyOnWriteArrayList();
    private static boolean g = AbTest.instance().isFlowControl("app_rich_enable_emoji_watcher_5860", true);
    public static boolean b = AbTest.instance().isFlowControl("app_rich_enable_update_cache_text_5920", true);
    public static final Map<LifecycleOwner, List<a>> c = new ConcurrentHashMap();
    public static final DefaultLifecycleObserver d = new DefaultLifecycleObserver() { // from class: com.xunmeng.pinduoduo.rich.emoji.EmojiWatcher$1
        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onDestroy(LifecycleOwner lifecycleOwner) {
            PLog.logI("EmojiWatcher", "onDestroy owner is " + lifecycleOwner, "0");
            o.c.remove(lifecycleOwner);
            o.f19953a.remove(lifecycleOwner);
            lifecycleOwner.getLifecycle().b(o.d);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onCreate(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.a(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onPause(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.d(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onResume(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.c(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStart(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.b(this, lifecycleOwner);
        }

        @Override // android.arch.lifecycle.DefaultLifecycleObserver, android.arch.lifecycle.FullLifecycleObserver
        public void onStop(LifecycleOwner lifecycleOwner) {
            android.arch.lifecycle.c.e(this, lifecycleOwner);
        }
    };

    /* compiled from: Pdd */
    /* loaded from: classes5.dex */
    public static class a {

        /* renamed from: a  reason: collision with root package name */
        public TextView f19954a;
        public com.xunmeng.pinduoduo.rich.d b;
        public CharSequence c;

        public int hashCode() {
            return com.xunmeng.pinduoduo.basekit.util.q.c(this.f19954a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && getClass() == obj.getClass()) {
                return this.f19954a.equals(((a) obj).f19954a);
            }
            return false;
        }

        public a(TextView textView, com.xunmeng.pinduoduo.rich.d dVar, CharSequence charSequence) {
            this.f19954a = textView;
            this.b = dVar;
            this.c = charSequence;
        }
    }

    public static void e(TextView textView, CharSequence charSequence, com.xunmeng.pinduoduo.rich.d dVar) {
        if (charSequence == null) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074G2", "0");
        } else if (!g) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074G3", "0");
        } else if (i.h(dVar.f)) {
        } else {
            if (com.xunmeng.pinduoduo.rich.e.e(charSequence, dVar).isEmpty()) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Ge", "0");
            } else if (!i.f19949a) {
                PLog.logI(com.pushsdk.a.d, "\u0005\u00074Gf", "0");
            } else {
                Context context = textView.getContext();
                PLog.logI("EmojiWatcher", "checkEmoji content is " + ((Object) charSequence) + "textView is " + textView, "0");
                if (context instanceof LifecycleOwner) {
                    LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
                    h(lifecycleOwner);
                    Map<LifecycleOwner, List<a>> map = c;
                    List list = (List) com.xunmeng.pinduoduo.aop_defensor.l.h(map, lifecycleOwner);
                    if (list == null) {
                        list = new ArrayList();
                    }
                    a aVar = new a(textView, dVar, charSequence);
                    int indexOf = list.indexOf(aVar);
                    if (indexOf > -1) {
                        list.set(indexOf, aVar);
                    } else {
                        list.add(aVar);
                    }
                    com.xunmeng.pinduoduo.aop_defensor.l.I(map, lifecycleOwner, list);
                    PLog.logI("EmojiWatcher", "textEntities size is " + com.xunmeng.pinduoduo.aop_defensor.l.u(list), "0");
                    return;
                }
                PLog.logI("EmojiWatcher", "formatEmojiSpan context is not LifecycleOwner context is " + context, "0");
            }
        }
    }

    public static void f() {
        for (List<a> list : c.values()) {
            Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
            while (V.hasNext()) {
                a aVar = (a) V.next();
                TextView textView = aVar.f19954a;
                CharSequence text = textView.getText();
                CharSequence charSequence = aVar.c;
                if (text != null && !TextUtils.isEmpty(com.xunmeng.pinduoduo.aop_defensor.l.l(text.toString()))) {
                    PLog.logI("EmojiWatcher", "getText is textViewContent is " + ((Object) text), "0");
                } else if (b && !TextUtils.isEmpty(charSequence)) {
                    PLog.logI("EmojiWatcher", "getText is cacheContent content is " + ((Object) charSequence), "0");
                    text = charSequence;
                } else {
                    text = null;
                }
                if (!TextUtils.isEmpty(text)) {
                    PLog.logI("EmojiWatcher", "updateEmoji finalContent is " + ((Object) text), "0");
                    com.xunmeng.pinduoduo.rich.g.b(text).a(aVar.b).q(textView);
                }
            }
        }
        PLog.logI(com.pushsdk.a.d, "\u0005\u00074GT", "0");
        c.clear();
        f19953a.clear();
    }

    private static void h(LifecycleOwner lifecycleOwner) {
        PLog.logI("EmojiWatcher", "addLifeCycleOwner owner is " + lifecycleOwner, "0");
        if (lifecycleOwner == null) {
            return;
        }
        List<LifecycleOwner> list = f19953a;
        if (list.contains(lifecycleOwner)) {
            PLog.logI(com.pushsdk.a.d, "\u0005\u00074GH", "0");
            return;
        }
        lifecycleOwner.getLifecycle().a(d);
        list.add(lifecycleOwner);
    }
}
