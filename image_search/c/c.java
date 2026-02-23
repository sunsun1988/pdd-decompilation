package com.xunmeng.pinduoduo.image_search.c;

import android.content.Context;
import com.xunmeng.pinduoduo.image_search.entity.box.ImageSearchBox;
import com.xunmeng.pinduoduo.image_search.new_version.localFocus.ImageSearchOutput;
import com.xunmeng.pinduoduo.image_search.new_version.x;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public interface c extends com.aimi.android.common.mvp.a {
    void a();

    void b(com.xunmeng.pinduoduo.image_search.entity.f fVar, ImageSearchBox imageSearchBox);

    void c(com.xunmeng.pinduoduo.image_search.entity.f fVar, ImageSearchBox imageSearchBox, List<ImageSearchOutput.QRCode> list, boolean z);

    void d(x xVar);

    void e();

    String f();

    String g();

    Context getContext();

    String h();

    String i();

    boolean j();

    boolean k();
}
