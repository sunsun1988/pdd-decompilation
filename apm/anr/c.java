package com.xunmeng.pinduoduo.apm.anr;

import android.text.TextUtils;
import android.util.Log;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.apm.common.protocol.g;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: Pdd */
/* loaded from: classes.dex */
public class c {
    private static Pattern c = Pattern.compile("\"(.*)\".*prio=\\d+\\s+tid=(\\d+).*");
    private static Pattern d = Pattern.compile("#\\d+\\s+pc\\s+([0-9a-zA-Z]+)\\s+(.*/([^/]+\\.so).*)");
    private static Pattern e = Pattern.compile("at\\s+(.+)");
    private static Pattern[] f = {Pattern.compile("^xcrash.*"), Pattern.compile("^Signal Catcher$"), Pattern.compile("^Jit thread pool.*"), Pattern.compile(".*Chrome.*"), Pattern.compile("^Profile Saver.*")};

    public static String a(String str) {
        StringBuilder sb = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(str.getBytes("UTF-8")), "UTF-8"));
            boolean z = false;
            while (true) {
                try {
                    try {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            String trim = readLine.trim();
                            boolean startsWith = trim.startsWith("\"");
                            boolean startsWith2 = trim.startsWith("|");
                            if (!TextUtils.isEmpty(trim)) {
                                if (!startsWith && !startsWith2) {
                                    if (!z) {
                                        z = true;
                                    }
                                } else if (startsWith) {
                                    Matcher matcher = c.matcher(trim);
                                    if (matcher.find()) {
                                        if (z) {
                                            z = false;
                                        }
                                        String group = matcher.group(1);
                                        if (!g(group)) {
                                            com.xunmeng.pinduoduo.apm.common.b.g("Papm.Anr.Parser", "thread : " + group + " ,not usable.");
                                        } else {
                                            sb.append("\n\n");
                                            sb.append(trim);
                                            sb.append("\n");
                                        }
                                    }
                                    z = true;
                                } else if (!z && startsWith2) {
                                    sb.append(trim);
                                    sb.append("\n");
                                }
                            }
                        } else {
                            try {
                                break;
                            } catch (IOException unused) {
                            }
                        }
                    } catch (Throwable th) {
                        try {
                            bufferedReader.close();
                        } catch (IOException unused2) {
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    com.xunmeng.pinduoduo.apm.common.b.e("Papm.Anr.Parser", com.pushsdk.a.d, e2);
                    try {
                        bufferedReader.close();
                    } catch (IOException unused3) {
                    }
                    return com.pushsdk.a.d;
                }
            }
            bufferedReader.close();
            return sb.toString();
        } catch (Exception e3) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Parser", l.s(e3));
            return com.pushsdk.a.d;
        }
    }

    public static List<e> b(String str, boolean z) {
        Matcher matcher;
        String group;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                InputStreamReader inputStreamReader = new InputStreamReader(new ByteArrayInputStream(str.getBytes("UTF-8")), "UTF-8");
                Map<String, String> l = com.xunmeng.pinduoduo.apm.crash.core.b.l();
                BufferedReader bufferedReader = new BufferedReader(inputStreamReader);
                e eVar = null;
                loop0: while (true) {
                    int i = 0;
                    while (true) {
                        try {
                            try {
                                String readLine = bufferedReader.readLine();
                                if (readLine != null) {
                                    if (z) {
                                        com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Parser", readLine);
                                    }
                                    String trim = readLine.trim();
                                    if (TextUtils.isEmpty(trim)) {
                                        if (eVar != null && eVar.j()) {
                                            if (eVar.f6483a.size() > 150) {
                                                eVar.f6483a = eVar.f6483a.subList(0, 150);
                                            }
                                            if (eVar.h()) {
                                                arrayList.add(0, eVar);
                                            } else {
                                                arrayList.add(eVar);
                                            }
                                            if (arrayList.size() > 200) {
                                                break loop0;
                                            }
                                            eVar = null;
                                        }
                                    } else {
                                        matcher = c.matcher(trim);
                                        if (matcher.find()) {
                                            group = matcher.group(1);
                                            if (!g(group)) {
                                                com.xunmeng.pinduoduo.apm.common.b.g("Papm.Anr.Parser", "thread : " + group + " ,usable.");
                                            }
                                        } else if (eVar != null) {
                                            Matcher matcher2 = d.matcher(trim);
                                            boolean find = matcher2.find();
                                            Matcher matcher3 = e.matcher(trim);
                                            boolean find2 = matcher3.find();
                                            if (find || find2 || trim.startsWith("-")) {
                                                g gVar = new g();
                                                eVar.f6483a.add(gVar);
                                                gVar.e = i;
                                                i++;
                                                if (find) {
                                                    gVar.c = com.xunmeng.pinduoduo.apm.common.c.b.b(matcher2.group(1), 16);
                                                    gVar.f6550a = matcher2.group(0);
                                                    String str2 = (String) l.h(l, matcher2.group(3));
                                                    if (str2 == null) {
                                                        str2 = com.pushsdk.a.d;
                                                    }
                                                    gVar.d = str2;
                                                    if (eVar.b == null) {
                                                        eVar.b = gVar.f6550a;
                                                    }
                                                } else if (find2) {
                                                    gVar.f6550a = matcher3.group(1);
                                                    if (eVar.b == null) {
                                                        eVar.b = gVar.f6550a;
                                                    }
                                                } else {
                                                    gVar.f6550a = trim;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Parser", Log.getStackTraceString(e2));
                                try {
                                    bufferedReader.close();
                                } catch (IOException unused) {
                                }
                                return arrayList;
                            }
                        } catch (Throwable th) {
                            try {
                                bufferedReader.close();
                            } catch (IOException unused2) {
                            }
                            throw th;
                        }
                    }
                    eVar = new e();
                    eVar.c = group;
                    eVar.d = com.xunmeng.pinduoduo.apm.common.c.a.a(matcher.group(2));
                }
                try {
                    bufferedReader.close();
                } catch (IOException unused3) {
                }
                return arrayList;
            } catch (Exception e3) {
                com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Parser", l.s(e3));
                return arrayList;
            }
        } catch (Exception e4) {
            com.xunmeng.pinduoduo.apm.common.b.d("Papm.Anr.Parser", l.s(e4));
            return arrayList;
        }
    }

    private static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        for (Pattern pattern : f) {
            if (pattern.matcher(str).find()) {
                return false;
            }
        }
        return true;
    }
}
