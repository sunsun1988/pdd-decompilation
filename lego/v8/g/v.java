package com.xunmeng.pinduoduo.lego.v8.g;

import android.graphics.BitmapFactory;
import android.text.TextUtils;
import com.bumptech.glide.request.target.Target;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.el.v8.core.Parser;
import com.xunmeng.pinduoduo.base.fragment.BaseFragment;
import com.xunmeng.pinduoduo.glide.GlideUtils;
import com.xunmeng.pinduoduo.lego.v8.utils.promise.LePromise;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class v {
    public static Parser.Node a(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node;
        List<Parser.Node> list2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).q;
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
        } else {
            node = null;
        }
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list2));
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list2); i++) {
            arrayList.add(new Parser.Node(e(cVar, new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.1
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.fchImg", "fetchImage success: " + obj2);
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    return false;
                }
            }, (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i), node)));
        }
        return Parser.Node.b(arrayList);
    }

    public static Parser.Node c(List<Parser.Node> list, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        final Parser.Node node;
        Parser.Node node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.L(((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).getHashMap(), new Parser.Node(BaseFragment.EXTRA_KEY_PUSH_URL));
        if (node2 == null) {
            return Parser.Node.undefinedNode();
        }
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 1) {
            node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
        } else {
            node = null;
        }
        final String string = node2.getString();
        if (node != null) {
            com.xunmeng.pinduoduo.lego.a.a(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.3
                @Override // java.lang.Runnable
                public void run() {
                    String resourceFromSourceCache = GlideUtils.getResourceFromSourceCache(com.xunmeng.pinduoduo.lego.v8.core.c.this.bI(), string);
                    if (!TextUtils.isEmpty(resourceFromSourceCache) && com.xunmeng.pinduoduo.aop_defensor.l.G(new File(resourceFromSourceCache))) {
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        options.inJustDecodeBounds = true;
                        BitmapFactory.decodeFile(resourceFromSourceCache, options);
                        HashMap hashMap = new HashMap();
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node("width"), new Parser.Node(options.outWidth));
                        com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node("height"), new Parser.Node(options.outHeight));
                        final ArrayList arrayList = new ArrayList();
                        arrayList.add(Parser.Node.newMapNode(hashMap));
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.3.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    com.xunmeng.pinduoduo.lego.v8.core.c.this.cf().s(node, arrayList);
                                } catch (Exception e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                            }
                        });
                        return;
                    }
                    final ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Parser.Node.undefinedNode());
                    com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.3.1
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                com.xunmeng.pinduoduo.lego.v8.core.c.this.cf().s(node, arrayList2);
                            } catch (Exception e) {
                                ThrowableExtension.printStackTrace(e);
                            }
                        }
                    });
                }
            });
        }
        com.bumptech.glide.a.a isInMemoryCache = GlideUtils.isInMemoryCache(cVar.bI(), string);
        if (isInMemoryCache.a()) {
            HashMap hashMap = new HashMap();
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node("width"), new Parser.Node(isInMemoryCache.b()));
            com.xunmeng.pinduoduo.aop_defensor.l.K(hashMap, new Parser.Node("height"), new Parser.Node(isInMemoryCache.c()));
            return Parser.Node.newMapNode(hashMap);
        }
        return Parser.Node.undefinedNode();
    }

    public static Parser.Node d(List<Parser.Node> list, com.xunmeng.el.v8.core.f fVar, com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        List<Parser.Node> list2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).q;
        final x xVar = new x(com.xunmeng.pinduoduo.aop_defensor.l.u(list2));
        com.xunmeng.pinduoduo.lego.v8.utils.promise.p pVar = new com.xunmeng.pinduoduo.lego.v8.utils.promise.p() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.4
            @Override // com.xunmeng.pinduoduo.lego.v8.utils.promise.p
            public void c(LePromise lePromise) {
                x.this.a(lePromise);
            }
        };
        for (int i = 0; i < com.xunmeng.pinduoduo.aop_defensor.l.u(list2); i++) {
            e(cVar, xVar, (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i), null);
        }
        return Parser.Node.a(LePromise.r(pVar));
    }

    public static Parser.Node b(List<Parser.Node> list, final com.xunmeng.pinduoduo.lego.v8.core.c cVar) {
        Parser.Node node;
        int i = 0;
        List<Parser.Node> list2 = ((Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 0)).q;
        final Parser.Node node2 = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 1);
        if (com.xunmeng.pinduoduo.aop_defensor.l.u(list) > 2) {
            node = (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list, 2);
        } else {
            node = null;
        }
        ArrayList arrayList = new ArrayList(com.xunmeng.pinduoduo.aop_defensor.l.u(list2));
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        final CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        final AtomicInteger atomicInteger = new AtomicInteger(0);
        final int u = com.xunmeng.pinduoduo.aop_defensor.l.u(list2);
        while (i < com.xunmeng.pinduoduo.aop_defensor.l.u(list2)) {
            final CopyOnWriteArrayList copyOnWriteArrayList3 = copyOnWriteArrayList;
            arrayList.add(new Parser.Node(e(cVar, new GlideUtils.Listener() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.2
                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onException(Exception exc, Object obj, Target target, boolean z) {
                    if (obj instanceof String) {
                        copyOnWriteArrayList2.add(new Parser.Node((String) obj));
                    }
                    if (atomicInteger.addAndGet(1) == u) {
                        Parser.Node b = Parser.Node.b(copyOnWriteArrayList3);
                        Parser.Node b2 = Parser.Node.b(copyOnWriteArrayList2);
                        final ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b);
                        arrayList2.add(b2);
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.2.1
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    cVar.cf().s(node2, arrayList2);
                                } catch (Exception e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                            }
                        });
                        return false;
                    }
                    return false;
                }

                @Override // com.xunmeng.pinduoduo.glide.GlideUtils.Listener
                public boolean onResourceReady(Object obj, Object obj2, Target target, boolean z, boolean z2) {
                    com.xunmeng.pinduoduo.lego.log.d.f("LegoV8.fchImg", "fetchImage success: " + obj2);
                    if (obj2 instanceof String) {
                        copyOnWriteArrayList3.add(new Parser.Node((String) obj2));
                    }
                    if (atomicInteger.addAndGet(1) == u) {
                        Parser.Node b = Parser.Node.b(copyOnWriteArrayList3);
                        Parser.Node b2 = Parser.Node.b(copyOnWriteArrayList2);
                        final ArrayList arrayList2 = new ArrayList();
                        arrayList2.add(b);
                        arrayList2.add(b2);
                        com.xunmeng.pinduoduo.lego.a.f(new Runnable() { // from class: com.xunmeng.pinduoduo.lego.v8.g.v.2.2
                            @Override // java.lang.Runnable
                            public void run() {
                                try {
                                    cVar.cf().s(node2, arrayList2);
                                } catch (Exception e) {
                                    ThrowableExtension.printStackTrace(e);
                                }
                            }
                        });
                        return false;
                    }
                    return false;
                }
            }, (Parser.Node) com.xunmeng.pinduoduo.aop_defensor.l.y(list2, i), node)));
            i++;
            copyOnWriteArrayList = copyOnWriteArrayList;
        }
        return Parser.Node.b(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:72:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x015c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String e(com.xunmeng.pinduoduo.lego.v8.core.c r16, com.xunmeng.pinduoduo.glide.GlideUtils.Listener r17, com.xunmeng.el.v8.core.Parser.Node r18, com.xunmeng.el.v8.core.Parser.Node r19) {
        /*
            Method dump skipped, instructions count: 402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.lego.v8.g.v.e(com.xunmeng.pinduoduo.lego.v8.core.c, com.xunmeng.pinduoduo.glide.GlideUtils$Listener, com.xunmeng.el.v8.core.Parser$Node, com.xunmeng.el.v8.core.Parser$Node):java.lang.String");
    }
}
