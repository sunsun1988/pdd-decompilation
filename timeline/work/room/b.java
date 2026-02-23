package com.xunmeng.pinduoduo.timeline.work.room;

import android.arch.lifecycle.LiveData;
import android.arch.persistence.a.f;
import android.arch.persistence.room.RoomDatabase;
import android.arch.persistence.room.c;
import android.arch.persistence.room.d;
import android.arch.persistence.room.h;
import android.arch.persistence.room.i;
import android.database.Cursor;
import com.google.devtools.build.android.desugar.runtime.ThrowableExtension;
import com.xunmeng.pinduoduo.deprecated.chat.entity.CommentInfo;
import java.util.Set;

/* compiled from: Pdd */
/* loaded from: classes6.dex */
public class b implements a {
    public final RoomDatabase j;
    private final c k;
    private final i l;
    private final i m;
    private final i n;
    private final i o;
    private final i p;

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public long a(WorkSpec workSpec) {
        this.j.beginTransaction();
        try {
            long insertAndReturnId = this.k.insertAndReturnId(workSpec);
            this.j.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            this.j.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public int b(String str) {
        f acquire = this.l.acquire();
        this.j.beginTransaction();
        try {
            if (str == null) {
                acquire.c(1);
            } else {
                acquire.f(1, str);
            }
            int a2 = acquire.a();
            this.j.setTransactionSuccessful();
            return a2;
        } finally {
            this.j.endTransaction();
            this.l.release(acquire);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public LiveData<WorkSpec> c(String str) {
        final h o = h.o("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            o.c(1);
        } else {
            o.f(1, str);
        }
        return new android.arch.lifecycle.b<WorkSpec>() { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.7
            private d.b m;

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // android.arch.lifecycle.b
            /* renamed from: l */
            public WorkSpec i() {
                WorkSpec workSpec;
                try {
                    try {
                        try {
                            if (this.m == null) {
                                this.m = new d.b("workspec", new String[0]) { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.7.1
                                    @Override // android.arch.persistence.room.d.b
                                    public void b(Set<String> set) {
                                        h();
                                    }
                                };
                                b.this.j.getInvalidationTracker().l(this.m);
                            }
                            b.this.j.beginTransaction();
                            try {
                                Cursor query = b.this.j.query(o);
                                try {
                                    int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
                                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
                                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("input");
                                    int columnIndexOrThrow4 = query.getColumnIndexOrThrow("output");
                                    int columnIndexOrThrow5 = query.getColumnIndexOrThrow(CommentInfo.CARD_COMMENT);
                                    int columnIndexOrThrow6 = query.getColumnIndexOrThrow("initial_delay");
                                    int columnIndexOrThrow7 = query.getColumnIndexOrThrow("schedule_requested_at");
                                    int columnIndexOrThrow8 = query.getColumnIndexOrThrow("work_name");
                                    if (query.moveToFirst()) {
                                        workSpec = new WorkSpec();
                                        workSpec.id = query.getString(columnIndexOrThrow);
                                        workSpec.state = query.getInt(columnIndexOrThrow2);
                                        workSpec.input = query.getString(columnIndexOrThrow3);
                                        workSpec.output = query.getString(columnIndexOrThrow4);
                                        workSpec.comment = query.getString(columnIndexOrThrow5);
                                        workSpec.initialDelay = query.getLong(columnIndexOrThrow6);
                                        workSpec.scheduleRequestedAt = query.getLong(columnIndexOrThrow7);
                                        workSpec.workerName = query.getString(columnIndexOrThrow8);
                                    } else {
                                        workSpec = null;
                                    }
                                    b.this.j.setTransactionSuccessful();
                                    if (query != null) {
                                        query.close();
                                    }
                                    try {
                                        b.this.j.endTransaction();
                                    } catch (Exception e) {
                                        ThrowableExtension.printStackTrace(e);
                                    }
                                    return workSpec;
                                } catch (Throwable th) {
                                    if (query != null) {
                                        try {
                                            query.close();
                                        } catch (Throwable th2) {
                                            ThrowableExtension.addSuppressed(th, th2);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Exception e2) {
                                ThrowableExtension.printStackTrace(e2);
                                b.this.j.endTransaction();
                                return null;
                            }
                        } catch (Throwable th3) {
                            try {
                                b.this.j.endTransaction();
                            } catch (Exception e3) {
                                ThrowableExtension.printStackTrace(e3);
                            }
                            throw th3;
                        }
                    } catch (Exception e4) {
                        ThrowableExtension.printStackTrace(e4);
                        b.this.j.endTransaction();
                    }
                } catch (Exception e5) {
                    ThrowableExtension.printStackTrace(e5);
                }
            }

            protected void finalize() {
                o.q();
            }
        }.g();
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public WorkSpec d(String str) {
        WorkSpec workSpec;
        h o = h.o("SELECT * FROM workspec WHERE id=?", 1);
        if (str == null) {
            o.c(1);
        } else {
            o.f(1, str);
        }
        Cursor query = this.j.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("input");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("output");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow(CommentInfo.CARD_COMMENT);
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("initial_delay");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("schedule_requested_at");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("work_name");
            if (query.moveToFirst()) {
                workSpec = new WorkSpec();
                workSpec.id = query.getString(columnIndexOrThrow);
                workSpec.state = query.getInt(columnIndexOrThrow2);
                workSpec.input = query.getString(columnIndexOrThrow3);
                workSpec.output = query.getString(columnIndexOrThrow4);
                workSpec.comment = query.getString(columnIndexOrThrow5);
                workSpec.initialDelay = query.getLong(columnIndexOrThrow6);
                workSpec.scheduleRequestedAt = query.getLong(columnIndexOrThrow7);
                workSpec.workerName = query.getString(columnIndexOrThrow8);
            } else {
                workSpec = null;
            }
            return workSpec;
        } finally {
            query.close();
            o.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public WorkSpec[] e(int i) {
        h o = h.o("SELECT * FROM workspec WHERE state=?", 1);
        o.d(1, i);
        Cursor query = this.j.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("input");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("output");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow(CommentInfo.CARD_COMMENT);
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("initial_delay");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("schedule_requested_at");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("work_name");
            WorkSpec[] workSpecArr = new WorkSpec[query.getCount()];
            int i2 = 0;
            while (query.moveToNext()) {
                WorkSpec workSpec = new WorkSpec();
                workSpec.id = query.getString(columnIndexOrThrow);
                workSpec.state = query.getInt(columnIndexOrThrow2);
                workSpec.input = query.getString(columnIndexOrThrow3);
                workSpec.output = query.getString(columnIndexOrThrow4);
                workSpec.comment = query.getString(columnIndexOrThrow5);
                workSpec.initialDelay = query.getLong(columnIndexOrThrow6);
                workSpec.scheduleRequestedAt = query.getLong(columnIndexOrThrow7);
                workSpec.workerName = query.getString(columnIndexOrThrow8);
                workSpecArr[i2] = workSpec;
                i2++;
            }
            return workSpecArr;
        } finally {
            query.close();
            o.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public WorkSpec[] f() {
        int i = 0;
        h o = h.o("SELECT * FROM workspec WHERE state= 1 or state= 5", 0);
        Cursor query = this.j.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow("state");
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow("input");
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow("output");
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow(CommentInfo.CARD_COMMENT);
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow("initial_delay");
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("schedule_requested_at");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("work_name");
            WorkSpec[] workSpecArr = new WorkSpec[query.getCount()];
            while (query.moveToNext()) {
                WorkSpec workSpec = new WorkSpec();
                workSpec.id = query.getString(columnIndexOrThrow);
                workSpec.state = query.getInt(columnIndexOrThrow2);
                workSpec.input = query.getString(columnIndexOrThrow3);
                workSpec.output = query.getString(columnIndexOrThrow4);
                workSpec.comment = query.getString(columnIndexOrThrow5);
                workSpec.initialDelay = query.getLong(columnIndexOrThrow6);
                workSpec.scheduleRequestedAt = query.getLong(columnIndexOrThrow7);
                workSpec.workerName = query.getString(columnIndexOrThrow8);
                workSpecArr[i] = workSpec;
                i++;
            }
            return workSpecArr;
        } finally {
            query.close();
            o.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public void g(int i, String str) {
        f acquire = this.m.acquire();
        this.j.beginTransaction();
        try {
            acquire.d(1, i);
            if (str == null) {
                acquire.c(2);
            } else {
                acquire.f(2, str);
            }
            acquire.a();
            this.j.setTransactionSuccessful();
        } finally {
            this.j.endTransaction();
            this.m.release(acquire);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public void h(int i, String str, String str2) {
        f acquire = this.o.acquire();
        this.j.beginTransaction();
        try {
            acquire.d(1, i);
            if (str == null) {
                acquire.c(2);
            } else {
                acquire.f(2, str);
            }
            if (str2 == null) {
                acquire.c(3);
            } else {
                acquire.f(3, str2);
            }
            acquire.a();
            this.j.setTransactionSuccessful();
        } finally {
            this.j.endTransaction();
            this.o.release(acquire);
        }
    }

    @Override // com.xunmeng.pinduoduo.timeline.work.room.a
    public void i(String str, String str2) {
        f acquire = this.p.acquire();
        this.j.beginTransaction();
        try {
            if (str2 == null) {
                acquire.c(1);
            } else {
                acquire.f(1, str2);
            }
            if (str == null) {
                acquire.c(2);
            } else {
                acquire.f(2, str);
            }
            acquire.a();
            this.j.setTransactionSuccessful();
        } finally {
            this.j.endTransaction();
            this.p.release(acquire);
        }
    }

    public b(RoomDatabase roomDatabase) {
        this.j = roomDatabase;
        this.k = new c<WorkSpec>(roomDatabase) { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.1
            @Override // android.arch.persistence.room.c
            /* renamed from: b */
            public void bind(f fVar, WorkSpec workSpec) {
                if (workSpec.id == null) {
                    fVar.c(1);
                } else {
                    fVar.f(1, workSpec.id);
                }
                fVar.d(2, workSpec.state);
                if (workSpec.input == null) {
                    fVar.c(3);
                } else {
                    fVar.f(3, workSpec.input);
                }
                if (workSpec.output == null) {
                    fVar.c(4);
                } else {
                    fVar.f(4, workSpec.output);
                }
                if (workSpec.comment == null) {
                    fVar.c(5);
                } else {
                    fVar.f(5, workSpec.comment);
                }
                fVar.d(6, workSpec.initialDelay);
                fVar.d(7, workSpec.scheduleRequestedAt);
                if (workSpec.workerName == null) {
                    fVar.c(8);
                } else {
                    fVar.f(8, workSpec.workerName);
                }
            }

            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "INSERT OR IGNORE INTO `WorkSpec`(`id`,`state`,`input`,`output`,`comment`,`initial_delay`,`schedule_requested_at`,`work_name`) VALUES (?,?,?,?,?,?,?,?)";
            }
        };
        this.l = new i(roomDatabase) { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.2
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "DELETE FROM workspec WHERE id=?";
            }
        };
        this.m = new i(roomDatabase) { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.3
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "UPDATE workspec SET state = (?) WHERE id=(?)";
            }
        };
        this.n = new i(roomDatabase) { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.4
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "UPDATE workspec SET output = (?) WHERE id=(?)";
            }
        };
        this.o = new i(roomDatabase) { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.5
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "UPDATE workspec SET state = (?), output =(?) WHERE id=(?)";
            }
        };
        this.p = new i(roomDatabase) { // from class: com.xunmeng.pinduoduo.timeline.work.room.b.6
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "UPDATE workspec SET comment = (?) WHERE id=(?)";
            }
        };
    }
}
