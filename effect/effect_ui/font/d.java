package com.xunmeng.pinduoduo.effect.effect_ui.font;

import com.google.gson.annotations.SerializedName;
import com.xunmeng.pinduoduo.pay_core.entity.pay.PayChannel;
import java.util.ArrayList;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class d {
    @SerializedName("tag")

    /* renamed from: a  reason: collision with root package name */
    public String f14445a;
    @SerializedName("image")
    public ArrayList<b> b;
    @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)
    public ArrayList<g> c;
    @SerializedName("hint")
    public a d;
    @SerializedName("lineStyle")
    public c e;

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class a {
        @SerializedName(PayChannel.IconContentVO.TYPE_TEXT)

        /* renamed from: a  reason: collision with root package name */
        public String f14446a;
        @SerializedName("color")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class b {
        @SerializedName("name")

        /* renamed from: a  reason: collision with root package name */
        public String f14447a;
        @SerializedName("scaleType")
        public int b;
        @SerializedName("sketch")
        public float[] c;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class c {
        @SerializedName("type")

        /* renamed from: a  reason: collision with root package name */
        public int f14448a;
        @SerializedName("resources")
        public ArrayList<String> b;
        @SerializedName("offset")
        public C0616d c;
    }

    /* compiled from: Pdd */
    /* renamed from: com.xunmeng.pinduoduo.effect.effect_ui.font.d$d  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static class C0616d {
        @SerializedName("headOffset")

        /* renamed from: a  reason: collision with root package name */
        public float f14449a;
        @SerializedName("tailOffset")
        public float b;
        @SerializedName("sketchLeftX")
        public float c;
        @SerializedName("sketchRightX")
        public float d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class e {
        @SerializedName("shadowX")

        /* renamed from: a  reason: collision with root package name */
        public float f14450a;
        @SerializedName("shadowY")
        public float b;
        @SerializedName("color")
        public String c;
        @SerializedName("radius")
        public float d;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class f {
        @SerializedName("width")

        /* renamed from: a  reason: collision with root package name */
        public float f14451a;
        @SerializedName("color")
        public String b;
    }

    /* compiled from: Pdd */
    /* loaded from: classes4.dex */
    public static class g {
        @SerializedName("align")

        /* renamed from: a  reason: collision with root package name */
        public int f14452a;
        @SerializedName("color")
        public String b;
        @SerializedName("maxTextLength")
        public int c;
        @SerializedName("maxLineNumber")
        public int d;
        @SerializedName("lineSpace")
        public float f;
        @SerializedName("size")
        public float g;
        @SerializedName("leadingMargin")
        public int h;
        @SerializedName("isBold")
        public boolean i;
        @SerializedName("padding")
        public float[] j;
        @SerializedName("stroke")
        public ArrayList<f> k;
        @SerializedName("shadow")
        public e l;
        @SerializedName("defaultText")
        public String o;
        @SerializedName("fontPath")
        public String p;
        @SerializedName("lineSpaceMulti")
        public float e = 1.0f;
        @SerializedName("letterSpacing")
        public float m = 0.0f;
        @SerializedName("isItalic")
        public boolean n = false;
    }

    public static d f() {
        d dVar = new d();
        a aVar = new a();
        aVar.f14446a = "请输入内容";
        aVar.b = "#80E02E24";
        dVar.d = aVar;
        g gVar = new g();
        f fVar = new f();
        fVar.f14451a = 4.0f;
        fVar.b = "#ffE02E24";
        ArrayList<f> arrayList = new ArrayList<>();
        arrayList.add(fVar);
        gVar.k = arrayList;
        gVar.c = 30;
        gVar.g = 26.0f;
        gVar.f14452a = 0;
        gVar.i = true;
        gVar.j = new float[]{15.0f, 7.0f, 15.0f, 7.0f};
        ArrayList<g> arrayList2 = new ArrayList<>();
        arrayList2.add(gVar);
        dVar.c = arrayList2;
        return dVar;
    }
}
