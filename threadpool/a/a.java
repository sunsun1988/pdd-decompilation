package com.xunmeng.pinduoduo.threadpool.a;

import com.xunmeng.pinduoduo.threadpool.SubThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadBiz;
import com.xunmeng.pinduoduo.threadpool.ThreadType;
import com.xunmeng.pinduoduo.threadpool.v2.f;
import com.xunmeng.pinduoduo.threadpool.v2.g;
import com.xunmeng.pinduoduo.threadpool.w;
import java.util.Iterator;
import java.util.LinkedList;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class a extends d {
    private final byte x;
    private final byte[] y;

    public a(ThreadType threadType, b bVar, SubThreadBiz subThreadBiz, String str, int i, byte b) {
        super(threadType, bVar, subThreadBiz, str, i, false);
        this.y = new byte[ThreadBiz.values().length];
        this.x = b;
    }

    @Override // com.xunmeng.pinduoduo.threadpool.a.d
    protected boolean j(f fVar) {
        synchronized (this.q) {
            this.t++;
            if (this.p < this.o && this.y[fVar.h.ordinal()] < this.x) {
                this.p = (byte) (this.p + 1);
                byte[] bArr = this.y;
                int ordinal = fVar.h.ordinal();
                bArr[ordinal] = (byte) (bArr[ordinal] + 1);
                return false;
            }
            w.b(this.l, fVar.l + " shouldWait currency:" + ((int) this.p) + ",bizConcurrency:" + ((int) this.y[fVar.h.ordinal()]));
            if (this.s == null) {
                this.s = new LinkedList();
            }
            this.s.offer(fVar);
            return true;
        }
    }

    @Override // com.xunmeng.pinduoduo.threadpool.a.d
    protected void k(g gVar) {
        byte[] bArr;
        int ordinal;
        f fVar;
        synchronized (this.q) {
            this.u++;
            this.p = (byte) (this.p - 1);
            this.y[gVar.h.ordinal()] = (byte) (bArr[ordinal] - 1);
            if (this.p < 0 || this.y[gVar.h.ordinal()] < 0) {
                w.e(this.l, this.n.getName() + " concurrency:" + ((int) this.p) + gVar.h + " bizConcurrency:" + ((int) this.y[gVar.h.ordinal()]));
            }
            if (this.s != null && !this.s.isEmpty()) {
                Iterator<f> it = this.s.iterator();
                while (it.hasNext()) {
                    fVar = it.next();
                    if (this.y[fVar.h.ordinal()] < this.x) {
                        it.remove();
                        break;
                    }
                }
            }
            fVar = null;
            if (fVar != null) {
                byte[] bArr2 = this.y;
                int ordinal2 = fVar.h.ordinal();
                bArr2[ordinal2] = (byte) (bArr2[ordinal2] + 1);
                this.p = (byte) (this.p + 1);
            }
        }
        if (fVar != null) {
            this.r.execute(fVar);
        }
    }
}
