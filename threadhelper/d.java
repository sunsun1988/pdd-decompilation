package com.xunmeng.pinduoduo.threadhelper;

import android.content.Context;
import android.util.Log;
import android.util.Pair;
import com.xunmeng.core.log.Logger;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class d {
    private static b h;
    private static Class<? extends b> i;

    private static synchronized b j() {
        b bVar;
        synchronized (d.class) {
            b bVar2 = h;
            if (bVar2 == null) {
                try {
                    try {
                        bVar = i.newInstance();
                        if (bVar == null) {
                            bVar = new b() { // from class: com.xunmeng.pinduoduo.threadhelper.d.1
                                @Override // com.xunmeng.pinduoduo.threadhelper.b
                                public List b(int i2) {
                                    return c.b(this, i2);
                                }

                                @Override // com.xunmeng.pinduoduo.threadhelper.b
                                public List c(int i2) {
                                    return c.c(this, i2);
                                }

                                @Override // com.xunmeng.pinduoduo.threadhelper.b
                                public String d(int i2) {
                                    return c.d(this, i2);
                                }

                                @Override // com.xunmeng.pinduoduo.threadhelper.b
                                public List e(int i2) {
                                    return c.e(this, i2);
                                }

                                @Override // com.xunmeng.pinduoduo.threadhelper.b
                                public void g() {
                                    c.g(this);
                                }

                                @Override // com.xunmeng.pinduoduo.threadhelper.b
                                public void a(Context context) {
                                    c.a(this, context);
                                }

                                @Override // com.xunmeng.pinduoduo.threadhelper.b
                                public void f(int i2) {
                                    c.f(this, i2);
                                }
                            };
                        }
                    } catch (IllegalAccessException e) {
                        Logger.logE("NativeThreadNameHelper", Log.getStackTraceString(e), "0");
                        bVar = new b() { // from class: com.xunmeng.pinduoduo.threadhelper.d.1
                            @Override // com.xunmeng.pinduoduo.threadhelper.b
                            public List b(int i2) {
                                return c.b(this, i2);
                            }

                            @Override // com.xunmeng.pinduoduo.threadhelper.b
                            public List c(int i2) {
                                return c.c(this, i2);
                            }

                            @Override // com.xunmeng.pinduoduo.threadhelper.b
                            public String d(int i2) {
                                return c.d(this, i2);
                            }

                            @Override // com.xunmeng.pinduoduo.threadhelper.b
                            public List e(int i2) {
                                return c.e(this, i2);
                            }

                            @Override // com.xunmeng.pinduoduo.threadhelper.b
                            public void g() {
                                c.g(this);
                            }

                            @Override // com.xunmeng.pinduoduo.threadhelper.b
                            public void a(Context context) {
                                c.a(this, context);
                            }

                            @Override // com.xunmeng.pinduoduo.threadhelper.b
                            public void f(int i2) {
                                c.f(this, i2);
                            }
                        };
                    }
                } catch (InstantiationException e2) {
                    Logger.logE("NativeThreadNameHelper", Log.getStackTraceString(e2), "0");
                    bVar = new b() { // from class: com.xunmeng.pinduoduo.threadhelper.d.1
                        @Override // com.xunmeng.pinduoduo.threadhelper.b
                        public List b(int i2) {
                            return c.b(this, i2);
                        }

                        @Override // com.xunmeng.pinduoduo.threadhelper.b
                        public List c(int i2) {
                            return c.c(this, i2);
                        }

                        @Override // com.xunmeng.pinduoduo.threadhelper.b
                        public String d(int i2) {
                            return c.d(this, i2);
                        }

                        @Override // com.xunmeng.pinduoduo.threadhelper.b
                        public List e(int i2) {
                            return c.e(this, i2);
                        }

                        @Override // com.xunmeng.pinduoduo.threadhelper.b
                        public void g() {
                            c.g(this);
                        }

                        @Override // com.xunmeng.pinduoduo.threadhelper.b
                        public void a(Context context) {
                            c.a(this, context);
                        }

                        @Override // com.xunmeng.pinduoduo.threadhelper.b
                        public void f(int i2) {
                            c.f(this, i2);
                        }
                    };
                }
                h = bVar;
                return bVar;
            }
            return bVar2;
        }
    }

    private static void k() {
        i = com.xunmeng.pinduoduo.native_thread_monitor.a.class;
    }

    public static void a(Context context) {
        j().a(context);
    }

    public static List<Pair<Long, String>> b(int i2) {
        return j().b(i2);
    }

    public static List<String> c(int i2) {
        return j().c(i2);
    }

    public static String d(int i2) {
        return j().d(i2);
    }

    public static List<String> e(int i2) {
        return j().e(i2);
    }

    public static void f(int i2) {
        j().f(i2);
    }

    public static void g() {
        j().g();
    }

    static {
        k();
    }
}
