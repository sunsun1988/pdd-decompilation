package com.xunmeng.pinduoduo.chat.datasdk.sdk.orm.db.b;

import android.content.ContentValues;
import android.util.Log;
import com.orm.dsl.Ignore;
import com.orm.dsl.Table;
import com.tencent.mars.xlog.PLog;
import com.tencent.wcdb.Cursor;
import com.xunmeng.pinduoduo.aop_defensor.l;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class g {
    public static void b(ContentValues contentValues, Field field, Object obj, Map<Object, Long> map) {
        String str;
        String str2;
        field.setAccessible(true);
        Class<?> type = field.getType();
        try {
            String b = com.orm.a.c.b(field);
            Object obj2 = field.get(obj);
            if (type.isAnnotationPresent(Table.class)) {
                try {
                    Field declaredField = type.getDeclaredField("id");
                    declaredField.setAccessible(true);
                    if (declaredField != null) {
                        str = String.valueOf(declaredField.get(obj2));
                    } else {
                        str = "0";
                    }
                    contentValues.put(b, str);
                    return;
                } catch (NoSuchFieldException unused) {
                    if (map.containsKey(obj2)) {
                        contentValues.put(b, (Long) l.h(map, obj2));
                        return;
                    }
                    return;
                }
            } else if (com.orm.e.class.isAssignableFrom(type)) {
                if (obj2 != null) {
                    str2 = String.valueOf(((com.orm.e) obj2).getId());
                } else {
                    str2 = "0";
                }
                contentValues.put(b, str2);
                return;
            } else {
                if (!type.equals(Short.class) && !type.equals(Short.TYPE)) {
                    if (!type.equals(Integer.class) && !type.equals(Integer.TYPE)) {
                        if (!type.equals(Long.class) && !type.equals(Long.TYPE)) {
                            if (!type.equals(Float.class) && !type.equals(Float.TYPE)) {
                                if (!type.equals(Double.class) && !type.equals(Double.TYPE)) {
                                    if (!type.equals(Boolean.class) && !type.equals(Boolean.TYPE)) {
                                        if (type.equals(BigDecimal.class)) {
                                            try {
                                                contentValues.put(b, field.get(obj).toString());
                                                return;
                                            } catch (NullPointerException unused2) {
                                                contentValues.putNull(b);
                                                return;
                                            }
                                        } else if (Timestamp.class.equals(type)) {
                                            try {
                                                contentValues.put(b, Long.valueOf(((Timestamp) field.get(obj)).getTime()));
                                                return;
                                            } catch (NullPointerException unused3) {
                                                contentValues.put(b, (Long) null);
                                                return;
                                            }
                                        } else if (Date.class.equals(type)) {
                                            try {
                                                contentValues.put(b, Long.valueOf(((Date) field.get(obj)).getTime()));
                                                return;
                                            } catch (NullPointerException unused4) {
                                                contentValues.put(b, (Long) null);
                                                return;
                                            }
                                        } else if (Calendar.class.equals(type)) {
                                            try {
                                                contentValues.put(b, Long.valueOf(((Calendar) field.get(obj)).getTimeInMillis()));
                                                return;
                                            } catch (NullPointerException unused5) {
                                                contentValues.put(b, (Long) null);
                                                return;
                                            }
                                        } else if (type.equals(byte[].class)) {
                                            if (obj2 == null) {
                                                contentValues.put(b, com.pushsdk.a.d.getBytes());
                                                return;
                                            } else {
                                                contentValues.put(b, (byte[]) obj2);
                                                return;
                                            }
                                        } else if (obj2 == null) {
                                            contentValues.putNull(b);
                                            return;
                                        } else if (type.isEnum()) {
                                            contentValues.put(b, ((Enum) obj2).name());
                                            return;
                                        } else {
                                            contentValues.put(b, String.valueOf(obj2));
                                            return;
                                        }
                                    }
                                    contentValues.put(b, (Boolean) obj2);
                                    return;
                                }
                                contentValues.put(b, (Double) obj2);
                                return;
                            }
                            contentValues.put(b, (Float) obj2);
                            return;
                        }
                        contentValues.put(b, (Long) obj2);
                        return;
                    }
                    contentValues.put(b, (Integer) obj2);
                    return;
                }
                contentValues.put(b, (Short) obj2);
                return;
            }
        } catch (IllegalAccessException e) {
            PLog.logE("Sugar", Log.getStackTraceString(e), "0");
        }
        PLog.logE("Sugar", Log.getStackTraceString(e), "0");
    }

    public static void c(Cursor cursor, Field field, Object obj) {
        field.setAccessible(true);
        try {
            Class<?> type = field.getType();
            String b = com.orm.a.c.b(field);
            int columnIndex = cursor.getColumnIndex(b);
            if (columnIndex < 0) {
                PLog.logE(com.pushsdk.a.d, "\u0005\u0007hx", "0");
            } else if (cursor.isNull(columnIndex)) {
            } else {
                if (l.S(b, "id")) {
                    field.set(obj, Long.valueOf(cursor.getLong(columnIndex)));
                    return;
                }
                if (!type.equals(Long.TYPE) && !type.equals(Long.class)) {
                    Object obj2 = null;
                    if (type.equals(String.class)) {
                        String string = cursor.getString(columnIndex);
                        if (string == null || !l.R(string, "null")) {
                            obj2 = string;
                        }
                        field.set(obj, obj2);
                        return;
                    }
                    if (!type.equals(Double.TYPE) && !type.equals(Double.class)) {
                        if (!type.equals(Boolean.TYPE) && !type.equals(Boolean.class)) {
                            if (!type.equals(Integer.TYPE) && !type.equals(Integer.class)) {
                                if (!type.equals(Float.TYPE) && !type.equals(Float.class)) {
                                    if (!type.equals(Short.TYPE) && !type.equals(Short.class)) {
                                        if (type.equals(BigDecimal.class)) {
                                            String string2 = cursor.getString(columnIndex);
                                            if (string2 == null || !l.R(string2, "null")) {
                                                obj2 = new BigDecimal(string2);
                                            }
                                            field.set(obj, obj2);
                                            return;
                                        } else if (type.equals(Timestamp.class)) {
                                            field.set(obj, new Timestamp(cursor.getLong(columnIndex)));
                                            return;
                                        } else if (type.equals(Date.class)) {
                                            field.set(obj, new Date(cursor.getLong(columnIndex)));
                                            return;
                                        } else if (type.equals(Calendar.class)) {
                                            long j = cursor.getLong(columnIndex);
                                            Calendar calendar = Calendar.getInstance();
                                            calendar.setTimeInMillis(j);
                                            field.set(obj, calendar);
                                            return;
                                        } else if (type.equals(byte[].class)) {
                                            if (cursor.getBlob(columnIndex) == null) {
                                                field.set(obj, com.pushsdk.a.d.getBytes());
                                                return;
                                            } else {
                                                field.set(obj, cursor.getBlob(columnIndex));
                                                return;
                                            }
                                        } else if (Enum.class.isAssignableFrom(type)) {
                                            try {
                                                field.set(obj, field.getType().getMethod("valueOf", String.class).invoke(field.getType(), cursor.getString(columnIndex)));
                                                return;
                                            } catch (Exception unused) {
                                                PLog.logE("Sugar", "Enum cannot be read from Sqlite3 database. Please check the type of field " + field.getName(), "0");
                                                return;
                                            }
                                        } else {
                                            PLog.logE("Sugar", "Class cannot be read from Sqlite3 database. Please check the type of field " + field.getName() + "(" + field.getType().getName() + ")", "0");
                                            return;
                                        }
                                    }
                                    field.set(obj, Short.valueOf(cursor.getShort(columnIndex)));
                                    return;
                                }
                                field.set(obj, Float.valueOf(cursor.getFloat(columnIndex)));
                                return;
                            }
                            field.set(obj, Integer.valueOf(cursor.getInt(columnIndex)));
                            return;
                        }
                        field.set(obj, Boolean.valueOf(l.R(cursor.getString(columnIndex), "1")));
                        return;
                    }
                    field.set(obj, Double.valueOf(cursor.getDouble(columnIndex)));
                    return;
                }
                field.set(obj, Long.valueOf(cursor.getLong(columnIndex)));
            }
        } catch (IllegalAccessException e) {
            PLog.logE("field set error", e.getMessage(), "0");
        } catch (IllegalArgumentException e2) {
            PLog.logE("field set error", e2.getMessage(), "0");
        }
    }

    public static List<Field> a(Class cls) {
        List<Field> c = com.orm.a.g.c(cls);
        if (c != null) {
            return c;
        }
        Log.d("Sugar", "Fetching properties");
        ArrayList arrayList = new ArrayList();
        d(arrayList, cls);
        ArrayList arrayList2 = new ArrayList();
        Iterator V = l.V(arrayList);
        while (V.hasNext()) {
            Field field = (Field) V.next();
            if (!field.isAnnotationPresent(Ignore.class) && !Modifier.isStatic(field.getModifiers()) && !Modifier.isTransient(field.getModifiers())) {
                arrayList2.add(field);
            }
        }
        com.orm.a.g.b(cls, arrayList2);
        return arrayList2;
    }

    private static List<Field> d(List<Field> list, Class<?> cls) {
        Collections.addAll(list, cls.getDeclaredFields());
        if (cls.getSuperclass() != null) {
            return d(list, cls.getSuperclass());
        }
        return list;
    }
}
