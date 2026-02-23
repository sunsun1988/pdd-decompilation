package com.xunmeng.pinduoduo.bolts;

import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class AggregateException extends Exception {
    private static final long serialVersionUID = 1;
    private List<Throwable> innerThrowables;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public AggregateException(java.lang.String r2, java.util.List<? extends java.lang.Throwable> r3) {
        /*
            r1 = this;
            if (r3 == 0) goto L10
            int r0 = com.xunmeng.pinduoduo.aop_defensor.l.u(r3)
            if (r0 <= 0) goto L10
            r0 = 0
            java.lang.Object r0 = com.xunmeng.pinduoduo.aop_defensor.l.y(r3, r0)
            java.lang.Throwable r0 = (java.lang.Throwable) r0
            goto L11
        L10:
            r0 = 0
        L11:
            r1.<init>(r2, r0)
            java.util.List r2 = java.util.Collections.unmodifiableList(r3)
            r1.innerThrowables = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xunmeng.pinduoduo.bolts.AggregateException.<init>(java.lang.String, java.util.List):void");
    }

    public AggregateException(List<? extends Throwable> list) {
        this("There were multiple errors.", list);
    }

    @Deprecated
    public Throwable[] getCauses() {
        List<Throwable> list = this.innerThrowables;
        return (Throwable[]) list.toArray(new Throwable[com.xunmeng.pinduoduo.aop_defensor.l.u(list)]);
    }

    @Deprecated
    public List<Exception> getErrors() {
        ArrayList arrayList = new ArrayList();
        List<Throwable> list = this.innerThrowables;
        if (list == null) {
            return arrayList;
        }
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(list);
        while (V.hasNext()) {
            Throwable th = (Throwable) V.next();
            if (th instanceof Exception) {
                arrayList.add((Exception) th);
            } else {
                arrayList.add(new Exception(th));
            }
        }
        return arrayList;
    }

    public AggregateException(String str, Throwable[] thArr) {
        this(str, Arrays.asList(thArr));
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        super.printStackTrace(printStream);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.innerThrowables);
        int i = -1;
        while (V.hasNext()) {
            printStream.append("\n");
            printStream.append("  Inner throwable #");
            i++;
            printStream.append((CharSequence) Integer.toString(i));
            printStream.append(": ");
            ThrowableExtension.printStackTrace((Throwable) V.next(), printStream);
            printStream.append("\n");
        }
    }

    @Override // java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        super.printStackTrace(printWriter);
        Iterator V = com.xunmeng.pinduoduo.aop_defensor.l.V(this.innerThrowables);
        int i = -1;
        while (V.hasNext()) {
            printWriter.append("\n");
            printWriter.append("  Inner throwable #");
            i++;
            printWriter.append((CharSequence) Integer.toString(i));
            printWriter.append(": ");
            ThrowableExtension.printStackTrace((Throwable) V.next(), printWriter);
            printWriter.append("\n");
        }
    }

    public List<Throwable> getInnerThrowables() {
        return this.innerThrowables;
    }
}
