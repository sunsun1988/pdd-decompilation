package com.xunmeng.pinduoduo.pddmap;

import android.os.Build;
import android.util.ArrayMap;
import android.util.SparseArray;
import android.util.Xml;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.aop_defensor.h;
import com.xunmeng.pinduoduo.aop_defensor.i;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.msg_floating.data.FloatingData;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: Pdd */
/* loaded from: classes5.dex */
public class a {
    private static boolean f = false;
    private static Map<String, String> g = null;
    private static SparseArray<List<String>> h = null;
    private static String i = "";

    private static void o(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        int i2 = 1;
        while (i2 > 0) {
            int next = xmlPullParser.next();
            if (next != 2) {
                if (next == 3) {
                    i2--;
                }
            } else {
                i2++;
            }
        }
    }

    public static synchronized void a(String str) {
        synchronized (a.class) {
            i = str;
        }
    }

    public static synchronized void b() {
        synchronized (a.class) {
            if (f) {
                return;
            }
            f = true;
            long currentTimeMillis = System.currentTimeMillis();
            if (Build.VERSION.SDK_INT > 18) {
                g = new ArrayMap();
            } else {
                g = new HashMap();
            }
            h = new SparseArray<>();
            c();
            j();
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            com.xunmeng.pinduoduo.pddmap.e.a.e("map_init_fonts", (float) currentTimeMillis2);
            com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", "FontConfig init took " + currentTimeMillis2 + "ms");
        }
    }

    public static void c() {
        File file = new File("/system/etc/fonts.xml");
        if (l.G(file)) {
            p(file, false);
            return;
        }
        File file2 = new File("/system/etc/system_fonts.xml");
        if (l.G(file2)) {
            p(file2, true);
        }
        File file3 = new File("/system/etc/fallback_fonts.xml");
        if (l.G(file3)) {
            p(file3, true);
        }
    }

    public static synchronized String d(String str) {
        String str2;
        synchronized (a.class) {
            if (!f) {
                b();
            }
            if (g.containsKey(str)) {
                str2 = (String) l.h(g, str);
            } else {
                str2 = com.pushsdk.a.d;
            }
            com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", "getFontFile " + str + ": " + str2);
        }
        return str2;
    }

    public static synchronized String e(int i2, int i3) {
        String str;
        synchronized (a.class) {
            if (!f) {
                b();
            }
            int i4 = Integer.MAX_VALUE;
            str = com.pushsdk.a.d;
            com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", h.h("fallbackFontDict size:%d", Integer.valueOf(h.size())));
            for (int i5 = 0; i5 < h.size(); i5++) {
                int abs = Math.abs(h.keyAt(i5) - i3);
                if (abs < i4) {
                    List<String> valueAt = h.valueAt(i5);
                    if (i2 < l.u(valueAt)) {
                        str = (String) l.y(valueAt, i2);
                        i4 = abs;
                    }
                }
            }
            if (l.l(str).isEmpty() && i2 == 0) {
                str = i;
                com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", h.h("getFontFallback %d %d: %s [backup]", Integer.valueOf(i2), Integer.valueOf(i3), str));
            } else {
                com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", h.h("getFontFallback %d %d: %s", Integer.valueOf(i2), Integer.valueOf(i3), str));
            }
        }
        return str;
    }

    private static void j() {
        List<String> list = h.get(400);
        if (list != null && l.u(list) > 0 && list.contains("/system/fonts/NotoSansCJK-Regular.ttc")) {
            list.remove("/system/fonts/NotoSansCJK-Regular.ttc");
            l.C(list, 0, "/system/fonts/NotoSansCJK-Regular.ttc");
        }
    }

    private static void l(Integer num, String str) {
        String str2 = "/system/fonts/" + l.l(str);
        if (!l.G(new File(str2))) {
            com.xunmeng.pinduoduo.pddmap.c.b.b("FontConfig", h.h("Weight: %d, fallback font(%s) not exists!", num, str2));
            return;
        }
        if (h.indexOfKey(p.b(num)) < 0) {
            h.put(p.b(num), new ArrayList());
        }
        if (!h.get(p.b(num)).contains(str2)) {
            com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", h.h("Weight: %d, addFallback font path: %s", num, str2));
            h.get(p.b(num)).add(str2);
        }
    }

    private static void n(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        List singletonList;
        ArrayList arrayList = new ArrayList();
        xmlPullParser.nextTag();
        xmlPullParser.require(2, null, "familyset");
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                if (l.R("family", xmlPullParser.getName())) {
                    arrayList.clear();
                    String attributeValue = xmlPullParser.getAttributeValue(null, "name");
                    String attributeValue2 = xmlPullParser.getAttributeValue(null, "lang");
                    if (attributeValue2 != null && (l.S(attributeValue2, "zh-Hans") || l.S(attributeValue2, "zh-Hant"))) {
                        if (attributeValue == null) {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    try {
                                        if (l.R("font", xmlPullParser.getName())) {
                                            String attributeValue3 = xmlPullParser.getAttributeValue(null, "weight");
                                            if (attributeValue3 == null) {
                                                attributeValue3 = "400";
                                            } else {
                                                arrayList.add(attributeValue3);
                                            }
                                            xmlPullParser.next();
                                            String text = xmlPullParser.getText();
                                            if (!text.contains("UI-") && !text.contains("Emoji")) {
                                                com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", h.h("%s: %s", attributeValue3, text));
                                                l(Integer.valueOf(attributeValue3), text);
                                            }
                                        } else {
                                            o(xmlPullParser);
                                        }
                                        do {
                                        } while (xmlPullParser.next() != 3);
                                    } catch (XmlPullParserException e) {
                                        com.xunmeng.pinduoduo.pddmap.c.b.b("FontConfig", "Error in font.xml parsing: " + e.getMessage());
                                    }
                                }
                            }
                        } else {
                            while (xmlPullParser.next() != 3) {
                                if (xmlPullParser.getEventType() == 2) {
                                    if (l.R("font", xmlPullParser.getName())) {
                                        String attributeValue4 = xmlPullParser.getAttributeValue(null, "weight");
                                        if (attributeValue4 == null) {
                                            attributeValue4 = "400";
                                        } else {
                                            arrayList.add(attributeValue4);
                                        }
                                        String attributeValue5 = xmlPullParser.getAttributeValue(null, "style");
                                        if (attributeValue5 == null) {
                                            attributeValue5 = FloatingData.BIZ_TYPE_NORMAL;
                                        }
                                        xmlPullParser.next();
                                        String text2 = xmlPullParser.getText();
                                        k(attributeValue + "_" + attributeValue4 + "_" + attributeValue5, "/system/fonts/" + text2);
                                        l(Integer.valueOf(attributeValue4), text2);
                                    } else {
                                        o(xmlPullParser);
                                    }
                                    do {
                                    } while (xmlPullParser.next() != 3);
                                }
                            }
                        }
                    } else {
                        do {
                        } while (xmlPullParser.next() != 3);
                    }
                } else if (l.R("alias", xmlPullParser.getName())) {
                    String attributeValue6 = xmlPullParser.getAttributeValue(null, "name");
                    String attributeValue7 = xmlPullParser.getAttributeValue(null, "to");
                    String attributeValue8 = xmlPullParser.getAttributeValue(null, "weight");
                    if (attributeValue8 == null) {
                        singletonList = arrayList;
                    } else {
                        singletonList = Collections.singletonList(attributeValue8);
                    }
                    Iterator V = l.V(singletonList);
                    while (V.hasNext()) {
                        String str = (String) V.next();
                        String str2 = (String) l.h(g, attributeValue7 + "_" + str + "_normal");
                        if (str2 != null) {
                            k(attributeValue6 + "_" + str + "_normal", str2);
                        }
                        String str3 = (String) l.h(g, attributeValue7 + "_" + str + "_italic");
                        if (str3 != null) {
                            k(attributeValue6 + "_" + str + "_italic", str3);
                        }
                    }
                } else {
                    o(xmlPullParser);
                }
            }
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x001a -> B:22:0x005e). Please submit an issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x0037 -> B:22:0x005e). Please submit an issue!!! */
    private static void p(File file, boolean z) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            XmlPullParser newPullParser = Xml.newPullParser();
            try {
                newPullParser.setInput(fileInputStream, null);
                if (z) {
                    m(newPullParser);
                    file = file;
                } else {
                    n(newPullParser);
                    file = file;
                }
            } catch (IOException e) {
                String str = "Could not read file: " + file.getAbsolutePath();
                com.xunmeng.pinduoduo.pddmap.c.b.b("FontConfig", str);
                ThrowableExtension.printStackTrace(e);
                file = str;
            } catch (XmlPullParserException e2) {
                String str2 = "Could not parse file: " + file.getAbsolutePath() + " " + e2.getMessage();
                com.xunmeng.pinduoduo.pddmap.c.b.b("FontConfig", str2);
                ThrowableExtension.printStackTrace(e2);
                file = str2;
            }
            try {
                fileInputStream.close();
            } catch (IOException e3) {
                ThrowableExtension.printStackTrace(e3);
            }
        } catch (FileNotFoundException e4) {
            com.xunmeng.pinduoduo.pddmap.c.b.b("FontConfig", "Mot exist file: " + file.getAbsolutePath());
            ThrowableExtension.printStackTrace(e4);
        }
    }

    private static void k(String str, String str2) {
        String l = l.l(str2);
        com.xunmeng.pinduoduo.pddmap.c.b.d("FontConfig", h.h("font: %s: %s", str, l));
        l.I(g, str, l);
    }

    private static void m(XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        xmlPullParser.nextTag();
        xmlPullParser.require(2, null, "familyset");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (xmlPullParser.next() != 1) {
            if (xmlPullParser.getEventType() == 2) {
                if (!l.R("family", xmlPullParser.getName())) {
                    o(xmlPullParser);
                } else {
                    arrayList.clear();
                    arrayList2.clear();
                    while (xmlPullParser.next() != 3) {
                        if (xmlPullParser.getEventType() == 2) {
                            if (l.R("nameset", xmlPullParser.getName())) {
                                while (xmlPullParser.next() != 3) {
                                    if (xmlPullParser.getEventType() == 2) {
                                        arrayList.add(xmlPullParser.nextText().toLowerCase());
                                    }
                                }
                            } else {
                                if (l.R("fileset", xmlPullParser.getName())) {
                                    while (xmlPullParser.next() != 3) {
                                        if (xmlPullParser.getEventType() == 2) {
                                            String nextText = xmlPullParser.nextText();
                                            if (!nextText.contains("UI-") && !nextText.contains("Emoji")) {
                                                arrayList2.add(nextText);
                                            }
                                        }
                                    }
                                } else {
                                    o(xmlPullParser);
                                }
                                if (arrayList.isEmpty()) {
                                    arrayList.add("sans-serif");
                                }
                                Iterator V = l.V(arrayList2);
                                while (V.hasNext()) {
                                    String str = (String) V.next();
                                    Iterator V2 = l.V(arrayList);
                                    while (V2.hasNext()) {
                                        String str2 = (String) V2.next();
                                        String[] k = l.k(str, "-");
                                        int length = k.length;
                                        String str3 = FloatingData.BIZ_TYPE_NORMAL;
                                        if (length > 1) {
                                            String lowerCase = k[k.length - 1].toLowerCase();
                                            String b = i.b(lowerCase, 0, l.n(lowerCase, 46));
                                            if (!l.R("regular", b)) {
                                                str3 = b;
                                            }
                                        }
                                        k(str2 + "_400_" + str3, "/system/fonts/" + str);
                                        l(400, str);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
