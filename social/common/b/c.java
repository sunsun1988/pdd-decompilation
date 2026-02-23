package com.xunmeng.pinduoduo.social.common.b;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import android.support.v4.view.g;
import android.support.v7.app.AppCompatActivity;
import android.support.v7.app.d;
import android.util.AttributeSet;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewStub;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.social.common.util.ci;
import com.xunmeng.pinduoduo.timeline.extension.customize.ConcurrentHashMapImpl;
import java.lang.reflect.Constructor;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class c extends LayoutInflater {
    private static Boolean f;
    private Map<String, Boolean> g;
    private Map<Integer, Object> h;
    private static final StackTraceElement[] b = new StackTraceElement[0];
    private static final Map<String, Constructor<? extends View>> c = new ConcurrentHashMapImpl();
    private static final String[] d = {"android.widget.", "android.webkit.", "android.app."};
    private static final Class<?>[] e = {Context.class, AttributeSet.class};
    private static final ClassLoader i = LayoutInflater.class.getClassLoader();

    private void k(String str, String str2, Context context, AttributeSet attributeSet) {
        StringBuilder sb = new StringBuilder();
        sb.append(l(context, attributeSet));
        sb.append(": Class not allowed to be inflated ");
        if (str2 != null) {
            str = str2 + str;
        }
        sb.append(str);
        throw new InflateException(sb.toString());
    }

    private static String l(Context context, AttributeSet attributeSet) {
        if (Build.VERSION.SDK_INT >= 29) {
            int attributeSetSourceResId = Resources.getAttributeSetSourceResId(attributeSet);
            if (attributeSetSourceResId == 0) {
                return attributeSet.getPositionDescription();
            }
            return attributeSet.getPositionDescription() + " in " + context.getResources().getResourceName(attributeSetSourceResId);
        }
        return attributeSet.getPositionDescription();
    }

    private static boolean m() {
        if (f == null) {
            f = Boolean.valueOf(ci.aK());
        }
        return p.g(f);
    }

    public final View a(String str, String str2, AttributeSet attributeSet) throws ClassNotFoundException, InflateException {
        String name;
        String str3;
        boolean z;
        String str4;
        Context context = (Context) l.h(this.h, 0);
        if (context == null) {
            context = getContext();
        }
        context.getClass();
        str.getClass();
        Map<String, Constructor<? extends View>> map = c;
        Constructor<? extends View> constructor = (Constructor) l.h(map, str);
        Class cls = null;
        if (constructor != null && !j(constructor)) {
            map.remove(str);
            constructor = null;
        }
        try {
            LayoutInflater.Filter filter = getFilter();
            Context context2 = getContext();
            if (constructor == null) {
                if (str2 != null) {
                    str4 = str2 + str;
                } else {
                    str4 = str;
                }
                Class asSubclass = Class.forName(str4, false, context2.getClassLoader()).asSubclass(View.class);
                if (filter != null && asSubclass != null && !filter.onLoadClass(asSubclass)) {
                    k(str, str2, context, attributeSet);
                }
                constructor = asSubclass.getConstructor(e);
                constructor.setAccessible(true);
                map.put(str, constructor);
            } else if (filter != null) {
                Boolean bool = (Boolean) l.h(this.g, str);
                if (bool == null) {
                    if (str2 != null) {
                        str3 = str2 + str;
                    } else {
                        str3 = str;
                    }
                    Class asSubclass2 = Class.forName(str3, false, context2.getClassLoader()).asSubclass(View.class);
                    if (asSubclass2 != null && filter.onLoadClass(asSubclass2)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    this.g.put(str, Boolean.valueOf(z));
                    if (!z) {
                        k(str, str2, context, attributeSet);
                    }
                } else if (bool.equals(Boolean.FALSE)) {
                    k(str, str2, context, attributeSet);
                }
            }
            Object h = l.h(this.h, 0);
            this.h.put(0, context);
            Object[] objArr = {context, attributeSet};
            try {
                View newInstance = constructor.newInstance(objArr);
                if (newInstance instanceof ViewStub) {
                    ViewStub viewStub = (ViewStub) newInstance;
                    if (Build.VERSION.SDK_INT >= 16) {
                        viewStub.setLayoutInflater(cloneInContext((Context) objArr[0]));
                    }
                }
                return newInstance;
            } finally {
                this.h.put(0, h);
            }
        } catch (ClassCastException e2) {
            StringBuilder sb = new StringBuilder();
            sb.append(l(context, attributeSet));
            sb.append(": Class is not a View ");
            if (str2 != null) {
                str = str2 + str;
            }
            sb.append(str);
            InflateException inflateException = new InflateException(sb.toString(), e2);
            inflateException.setStackTrace(b);
            throw inflateException;
        } catch (ClassNotFoundException e3) {
            throw e3;
        } catch (NoSuchMethodException e4) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(l(context, attributeSet));
            sb2.append(": Error inflating class ");
            if (str2 != null) {
                str = str2 + str;
            }
            sb2.append(str);
            InflateException inflateException2 = new InflateException(sb2.toString(), e4);
            inflateException2.setStackTrace(b);
            throw inflateException2;
        } catch (Exception e5) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(l(context, attributeSet));
            sb3.append(": Error inflating class ");
            if (0 == 0) {
                name = "<unknown>";
            } else {
                name = cls.getName();
            }
            sb3.append(name);
            InflateException inflateException3 = new InflateException(sb3.toString(), e5);
            inflateException3.setStackTrace(b);
            throw inflateException3;
        }
    }

    @Override // android.view.LayoutInflater
    public LayoutInflater cloneInContext(Context context) {
        return new c(context);
    }

    public c(Context context) {
        super(context);
        this.g = new ConcurrentHashMapImpl();
        this.h = new ConcurrentHashMapImpl();
        if (context instanceof AppCompatActivity) {
            d v = ((AppCompatActivity) context).v();
            if (v instanceof LayoutInflater.Factory2) {
                g.a(this, (LayoutInflater.Factory2) v);
            }
        }
    }

    private boolean j(Constructor<? extends View> constructor) {
        ClassLoader classLoader = constructor.getDeclaringClass().getClassLoader();
        if (classLoader == i) {
            return true;
        }
        ClassLoader classLoader2 = getContext().getClassLoader();
        while (classLoader != classLoader2) {
            classLoader2 = classLoader2.getParent();
            if (classLoader2 == null) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.LayoutInflater
    protected View onCreateView(String str, AttributeSet attributeSet) throws ClassNotFoundException {
        View createView;
        View a2;
        int i2 = 0;
        if (m()) {
            String[] strArr = d;
            int length = strArr.length;
            while (i2 < length) {
                try {
                    a2 = a(str, strArr[i2], attributeSet);
                } catch (ClassNotFoundException unused) {
                }
                if (a2 != null) {
                    return a2;
                }
                i2++;
            }
            return a(str, "android.view.", attributeSet);
        }
        String[] strArr2 = d;
        int length2 = strArr2.length;
        while (i2 < length2) {
            try {
                createView = createView(str, strArr2[i2], attributeSet);
            } catch (ClassNotFoundException unused2) {
            }
            if (createView != null) {
                return createView;
            }
            i2++;
        }
        return super.onCreateView(str, attributeSet);
    }
}
