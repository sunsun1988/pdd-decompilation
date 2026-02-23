package com.xunmeng.pinduoduo.timeline.work;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.timeline.work.room.WorkSpec;
import java.lang.reflect.InvocationTargetException;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b {
    private static b d;

    public static b c() {
        if (d == null) {
            d = new b();
        }
        return d;
    }

    public Worker a(WorkSpec workSpec) {
        return b(workSpec.workerName, workSpec);
    }

    public Worker b(String str, WorkSpec workSpec) {
        try {
            return (Worker) Class.forName(str).asSubclass(Worker.class).getDeclaredConstructor(WorkSpec.class).newInstance(workSpec);
        } catch (ClassNotFoundException e) {
            ThrowableExtension.printStackTrace(e);
            return null;
        } catch (IllegalAccessException e2) {
            ThrowableExtension.printStackTrace(e2);
            return null;
        } catch (InstantiationException e3) {
            ThrowableExtension.printStackTrace(e3);
            return null;
        } catch (NoSuchMethodException e4) {
            ThrowableExtension.printStackTrace(e4);
            return null;
        } catch (InvocationTargetException e5) {
            ThrowableExtension.printStackTrace(e5);
            return null;
        }
    }

    private b() {
    }
}
