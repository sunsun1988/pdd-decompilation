package com.xunmeng.pinduoduo.effect.e_component.report;

import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMember;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberNullValue;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportMemberType;
import com.xunmeng.pinduoduo.effect.e_component.report.annotations.ReportTransient;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: Pdd */
/* loaded from: classes4.dex */
public class ReportMemberParseHelper {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<Class<?>, List<ReportMemberEntry>> f14411a = new ConcurrentHashMap();

    private static List<ReportMemberEntry> b(Class<?> cls) {
        Method[] declaredMethods;
        ReportMember reportMember;
        ReportMemberType.MemberType value;
        String value2;
        ReportMemberType.MemberType value3;
        ArrayList arrayList = new ArrayList();
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            String str = null;
            if (i < length) {
                Field field = declaredFields[i];
                if (!field.isSynthetic() && !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers()) && field.getAnnotation(ReportTransient.class) == null) {
                    ReportMember reportMember2 = (ReportMember) field.getAnnotation(ReportMember.class);
                    if (reportMember2 != null) {
                        ReportMemberNullValue reportMemberNullValue = (ReportMemberNullValue) field.getAnnotation(ReportMemberNullValue.class);
                        ReportMemberType reportMemberType = (ReportMemberType) field.getAnnotation(ReportMemberType.class);
                        field.setAccessible(true);
                        Class<?> type = field.getType();
                        String value4 = reportMember2.value();
                        if (reportMemberType == null) {
                            value3 = ReportMemberType.MemberType.AUTO;
                        } else {
                            value3 = reportMemberType.value();
                        }
                        ReportMemberType.MemberType memberType = value3;
                        if (reportMemberNullValue != null) {
                            str = reportMemberNullValue.value();
                        }
                        arrayList.add(new ReportMemberEntry(cls, field, type, value4, memberType, str));
                    } else {
                        throw new IllegalArgumentException("Can not find annotation @ReportMember on Field " + field.toString());
                    }
                }
                i++;
            } else {
                for (Method method : cls.getDeclaredMethods()) {
                    if (!method.isSynthetic() && !Modifier.isStatic(method.getModifiers()) && method.getAnnotation(ReportTransient.class) == null && (reportMember = (ReportMember) method.getAnnotation(ReportMember.class)) != null) {
                        if (method.getParameterTypes().length == 0) {
                            ReportMemberNullValue reportMemberNullValue2 = (ReportMemberNullValue) method.getAnnotation(ReportMemberNullValue.class);
                            ReportMemberType reportMemberType2 = (ReportMemberType) method.getAnnotation(ReportMemberType.class);
                            method.setAccessible(true);
                            Class<?> returnType = method.getReturnType();
                            String value5 = reportMember.value();
                            if (reportMemberType2 == null) {
                                value = ReportMemberType.MemberType.AUTO;
                            } else {
                                value = reportMemberType2.value();
                            }
                            ReportMemberType.MemberType memberType2 = value;
                            if (reportMemberNullValue2 == null) {
                                value2 = null;
                            } else {
                                value2 = reportMemberNullValue2.value();
                            }
                            arrayList.add(new ReportMemberEntry(cls, method, returnType, value5, memberType2, value2));
                        } else {
                            throw new IllegalArgumentException("Annotated by @ReportMember can not contains any parameter " + method.toString());
                        }
                    }
                }
                return arrayList;
            }
        }
    }

    public static List<ReportMemberEntry> obtainReportMemberEntries(Class<? extends BasicReportStage> cls) {
        if (cls.getSuperclass() == BasicReportStage.class) {
            Map<Class<?>, List<ReportMemberEntry>> map = f14411a;
            List<ReportMemberEntry> list = (List) l.h(map, cls);
            if (list != null) {
                return list;
            }
            synchronized (cls) {
                List<ReportMemberEntry> list2 = (List) l.h(map, cls);
                if (list2 != null) {
                    return list2;
                }
                List<ReportMemberEntry> b = b(cls);
                l.I(map, cls, b);
                return b;
            }
        }
        throw new IllegalArgumentException(cls.getName() + " is not assignable from BasicReportStage");
    }

    ReportMemberParseHelper() {
    }
}
