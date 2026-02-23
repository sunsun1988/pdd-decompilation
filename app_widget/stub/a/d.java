package com.xunmeng.pinduoduo.app_widget.stub.a;

import android.app.Application;
import android.app.PddActivityThread;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.widget.RemoteViews;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.app_widget.stub.entity.StubInfo;
import com.xunmeng.pinduoduo.app_widget.utils.i;
import java.util.Iterator;
import java.util.List;
import xmg.mobilebase.kenit.loader.R;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d {
    private static int b;
    private static String[] c = {"#33ff0000", "#3300ff00", "#330000ff", "#33ffff00", "#33ff00ff", "#3300ffff"};

    public static RemoteViews a(List<b> list, int i, String str, a aVar, Bitmap bitmap, String str2, c cVar) {
        b bVar = null;
        if (list == null || bitmap == null) {
            return null;
        }
        Application application = PddActivityThread.getApplication();
        RemoteViews remoteViews = new RemoteViews(l.F(application), (int) R.layout.pdd_res_0x7f0c004c);
        remoteViews.removeAllViews(R.id.root);
        remoteViews.setImageViewBitmap(R.id.image, bitmap);
        StubInfo g = com.xunmeng.pinduoduo.app_widget.stub.e.g(str2);
        if (g == null) {
            return null;
        }
        int spanX = g.getSpanX() * i;
        int spanY = g.getSpanY() * i;
        b = 0;
        int i2 = 0;
        while (i2 < spanY) {
            RemoteViews remoteViews2 = new RemoteViews(l.F(application), (int) R.layout.pdd_res_0x7f0c004a);
            remoteViews.addView(R.id.root, remoteViews2);
            int i3 = 0;
            while (i3 < spanX) {
                RemoteViews remoteViews3 = new RemoteViews(l.F(application), (int) R.layout.pdd_res_0x7f0c004b);
                Iterator V = l.V(list);
                b bVar2 = bVar;
                while (V.hasNext()) {
                    b bVar3 = (b) V.next();
                    if (bVar3 != null) {
                        if (bVar3.f8044a <= i3 && bVar3.f8044a + bVar3.c > i3 && bVar3.b <= i2 && bVar3.b + bVar3.d > i2) {
                            bVar2 = bVar3;
                        }
                    }
                }
                if (bVar2 != null) {
                    remoteViews3.setOnClickPendingIntent(R.id.image, cVar.d(bVar2.e, bVar2.g, bVar2.f, bVar2.h));
                    if (i.ae()) {
                        remoteViews3.setImageViewBitmap(R.id.image, d(bVar2));
                    }
                } else {
                    remoteViews3.setOnClickPendingIntent(R.id.image, cVar.d(str, aVar, com.pushsdk.a.d, com.pushsdk.a.d));
                }
                remoteViews2.addView(R.id.root, remoteViews3);
                i3++;
                bVar = null;
            }
            i2++;
            bVar = null;
        }
        return remoteViews;
    }

    private static Bitmap d(b bVar) {
        int c2 = com.xunmeng.pinduoduo.x.a.c(c[b], 0);
        if (bVar.i == 0) {
            bVar.i = c2;
            int i = b + 1;
            b = i;
            if (i >= c.length) {
                b = 0;
            }
        } else {
            c2 = bVar.i;
        }
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas();
        canvas.setBitmap(createBitmap);
        canvas.drawColor(c2);
        return createBitmap;
    }
}
