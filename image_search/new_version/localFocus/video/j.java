package com.xunmeng.pinduoduo.image_search.new_version.localFocus.video;

import android.graphics.BitmapFactory;
import com.xunmeng.pinduoduo.image_search.new_version.bj;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class j {
    private VideoSearchOutput f;
    private final Map<String, bj> g;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        public static final j f16585a = new j();
    }

    public void c(VideoSearchOutput videoSearchOutput) {
        this.f = videoSearchOutput;
        List<String> urls = videoSearchOutput.getUrls();
        if (urls == null) {
            return;
        }
        int u = com.xunmeng.pinduoduo.aop_defensor.l.u(urls);
        List<byte[]> images = videoSearchOutput.getImages();
        if (images != null && com.xunmeng.pinduoduo.aop_defensor.l.u(images) == u) {
            for (int i = 0; i < u; i++) {
                byte[] bArr = (byte[]) com.xunmeng.pinduoduo.aop_defensor.l.y(images, i);
                com.xunmeng.pinduoduo.aop_defensor.l.I(this.g, (String) com.xunmeng.pinduoduo.aop_defensor.l.y(urls, i), new bj(BitmapFactory.decodeByteArray(bArr, 0, bArr.length), (String) com.xunmeng.pinduoduo.aop_defensor.l.y(urls, i)));
            }
        }
    }

    public bj d(String str) {
        return (bj) com.xunmeng.pinduoduo.aop_defensor.l.h(this.g, str);
    }

    public void e() {
        this.g.clear();
    }

    private j() {
        this.g = new HashMap();
    }

    public static j a() {
        return a.f16585a;
    }

    public VideoSearchOutput b() {
        return this.f;
    }
}
