package com.xunmeng.pinduoduo.goods.model.a;

import android.widget.ImageView;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.goods.b.t;
import com.xunmeng.pinduoduo.goods.entity.c;
import com.xunmeng.pinduoduo.goods.share.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public abstract class a implements b {
    public String b;
    public String c;
    public c.a d;
    public int e = 1;
    public int f = 1;
    public boolean g = true;
    public boolean h = true;

    /* renamed from: a  reason: collision with root package name */
    public int f16047a = j();

    abstract int j();

    public static ArrayList<r> i(List<a> list) {
        boolean z;
        boolean z2;
        boolean z3;
        c.b bVar;
        ArrayList<r> arrayList = new ArrayList<>();
        if (list == null) {
            return arrayList;
        }
        Iterator V = l.V(list);
        while (V.hasNext()) {
            a aVar = (a) V.next();
            if (aVar != null && aVar.f16047a != 2) {
                boolean z4 = false;
                if (aVar instanceof c) {
                    c.a aVar2 = ((c) aVar).d;
                    if (aVar2 != null && t.r(aVar2.d) == ImageView.ScaleType.CENTER_CROP) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (aVar2 != null && (bVar = aVar2.d) != null) {
                        if (bVar.b != 0) {
                            z4 = true;
                        }
                        z2 = z4;
                        z = z3;
                        arrayList.add(new r(aVar.c, aVar.e, aVar.f, aVar.g, z, z2, aVar.h));
                    } else {
                        z = z3;
                    }
                } else {
                    z = false;
                }
                z2 = false;
                arrayList.add(new r(aVar.c, aVar.e, aVar.f, aVar.g, z, z2, aVar.h));
            }
        }
        return arrayList;
    }
}
