package com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao;

import android.arch.persistence.a.f;
import android.arch.persistence.room.RoomDatabase;
import android.arch.persistence.room.h;
import android.arch.persistence.room.i;
import android.database.Cursor;
import com.xunmeng.pinduoduo.aop_defensor.l;
import com.xunmeng.pinduoduo.aop_defensor.p;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberFTSPO;
import com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.po.GroupMemberPO;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: Pdd */
/* loaded from: classes3.dex */
public class d extends IGroupMemberDao {
    private final RoomDatabase e;
    private final android.arch.persistence.room.c f;
    private final android.arch.persistence.room.b g;
    private final android.arch.persistence.room.b h;
    private final i i;
    private final i j;

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IBaseDao
    /* renamed from: a */
    public long insert(GroupMemberPO groupMemberPO) {
        this.e.beginTransaction();
        try {
            long insertAndReturnId = this.f.insertAndReturnId(groupMemberPO);
            this.e.setTransactionSuccessful();
            return insertAndReturnId;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IBaseDao
    /* renamed from: b */
    public int delete(GroupMemberPO groupMemberPO) {
        this.e.beginTransaction();
        try {
            int handle = this.g.handle(groupMemberPO) + 0;
            this.e.setTransactionSuccessful();
            return handle;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IBaseDao
    /* renamed from: c */
    public int update(GroupMemberPO groupMemberPO) {
        this.e.beginTransaction();
        try {
            int handle = this.h.handle(groupMemberPO) + 0;
            this.e.setTransactionSuccessful();
            return handle;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IBaseDao
    /* renamed from: d */
    public void upsert(GroupMemberPO groupMemberPO) {
        this.e.beginTransaction();
        try {
            super.upsert((d) groupMemberPO);
            this.e.setTransactionSuccessful();
        } finally {
            this.e.endTransaction();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IGroupMemberDao
    public int deleteGroupMemberByGroupId(String str) {
        f acquire = this.i.acquire();
        this.e.beginTransaction();
        try {
            if (str == null) {
                acquire.c(1);
            } else {
                acquire.f(1, str);
            }
            int a2 = acquire.a();
            this.e.setTransactionSuccessful();
            return a2;
        } finally {
            this.e.endTransaction();
            this.i.release(acquire);
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IGroupMemberDao
    int deleteGroupMemberById(String str, String str2) {
        f acquire = this.j.acquire();
        this.e.beginTransaction();
        try {
            if (str == null) {
                acquire.c(1);
            } else {
                acquire.f(1, str);
            }
            if (str2 == null) {
                acquire.c(2);
            } else {
                acquire.f(2, str2);
            }
            int a2 = acquire.a();
            this.e.setTransactionSuccessful();
            return a2;
        } finally {
            this.e.endTransaction();
            this.j.release(acquire);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IGroupMemberDao
    public List<GroupMemberPO> findGroupMemberByGroupIdUidList(String str, List<String> list) {
        Long valueOf;
        StringBuilder b = android.arch.persistence.room.b.a.b();
        b.append("SELECT * from groupMember where  groupId = ");
        b.append("?");
        b.append(" and uid in (");
        int u = l.u(list);
        android.arch.persistence.room.b.a.c(b, u);
        b.append(") ");
        h o = h.o(b.toString(), u + 1);
        if (str == null) {
            o.c(1);
        } else {
            o.f(1, str);
        }
        int i = 2;
        Iterator V = l.V(list);
        while (V.hasNext()) {
            String str2 = (String) V.next();
            if (str2 == null) {
                o.c(i);
            } else {
                o.f(i, str2);
            }
            i++;
        }
        Cursor query = this.e.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow(GroupMemberFTSPO.UID);
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow(GroupMemberFTSPO.GROUP_ID);
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow(GroupMemberFTSPO.GROUP_NAME);
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow(GroupMemberFTSPO.USER_NICK);
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow(GroupMemberFTSPO.REMARK_NAME);
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("avatar");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("groupRole");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("modifyTime");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("pingYin");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("groupExt");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                GroupMemberPO groupMemberPO = new GroupMemberPO();
                if (query.isNull(columnIndexOrThrow)) {
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(query.getLong(columnIndexOrThrow));
                }
                int i2 = columnIndexOrThrow;
                groupMemberPO.setId(valueOf);
                groupMemberPO.setUid(query.getString(columnIndexOrThrow2));
                groupMemberPO.setGroupId(query.getString(columnIndexOrThrow3));
                groupMemberPO.setGroupName(query.getString(columnIndexOrThrow4));
                groupMemberPO.setUserNick(query.getString(columnIndexOrThrow5));
                groupMemberPO.setRemarkName(query.getString(columnIndexOrThrow6));
                groupMemberPO.setAvatar(query.getString(columnIndexOrThrow7));
                groupMemberPO.setGroupRole(query.getString(columnIndexOrThrow8));
                int i3 = columnIndexOrThrow2;
                groupMemberPO.setModifyTime(query.getLong(columnIndexOrThrow9));
                groupMemberPO.setPingYin(query.getString(columnIndexOrThrow10));
                groupMemberPO.setGroupExt(query.getString(columnIndexOrThrow11));
                arrayList.add(groupMemberPO);
                columnIndexOrThrow = i2;
                columnIndexOrThrow2 = i3;
            }
            return arrayList;
        } finally {
            query.close();
            o.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IGroupMemberDao
    GroupMemberPO findGroupMemberByid(String str, String str2) {
        h o = h.o("SELECT * from groupMember where groupId = ? and uid = ? LIMIT 1", 2);
        if (str == null) {
            o.c(1);
        } else {
            o.f(1, str);
        }
        if (str2 == null) {
            o.c(2);
        } else {
            o.f(2, str2);
        }
        Cursor query = this.e.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow(GroupMemberFTSPO.UID);
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow(GroupMemberFTSPO.GROUP_ID);
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow(GroupMemberFTSPO.GROUP_NAME);
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow(GroupMemberFTSPO.USER_NICK);
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow(GroupMemberFTSPO.REMARK_NAME);
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("avatar");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("groupRole");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("modifyTime");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("pingYin");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("groupExt");
            GroupMemberPO groupMemberPO = null;
            Long valueOf = null;
            if (query.moveToFirst()) {
                GroupMemberPO groupMemberPO2 = new GroupMemberPO();
                if (!query.isNull(columnIndexOrThrow)) {
                    valueOf = Long.valueOf(query.getLong(columnIndexOrThrow));
                }
                groupMemberPO2.setId(valueOf);
                groupMemberPO2.setUid(query.getString(columnIndexOrThrow2));
                groupMemberPO2.setGroupId(query.getString(columnIndexOrThrow3));
                groupMemberPO2.setGroupName(query.getString(columnIndexOrThrow4));
                groupMemberPO2.setUserNick(query.getString(columnIndexOrThrow5));
                groupMemberPO2.setRemarkName(query.getString(columnIndexOrThrow6));
                groupMemberPO2.setAvatar(query.getString(columnIndexOrThrow7));
                groupMemberPO2.setGroupRole(query.getString(columnIndexOrThrow8));
                groupMemberPO2.setModifyTime(query.getLong(columnIndexOrThrow9));
                groupMemberPO2.setPingYin(query.getString(columnIndexOrThrow10));
                groupMemberPO2.setGroupExt(query.getString(columnIndexOrThrow11));
                groupMemberPO = groupMemberPO2;
            }
            return groupMemberPO;
        } finally {
            query.close();
            o.q();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IBaseDao
    public List<Long> insert(List<GroupMemberPO> list) {
        this.e.beginTransaction();
        try {
            List<Long> insertAndReturnIdsList = this.f.insertAndReturnIdsList(list);
            this.e.setTransactionSuccessful();
            return insertAndReturnIdsList;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IBaseDao
    public int update(List<GroupMemberPO> list) {
        this.e.beginTransaction();
        try {
            int handleMultiple = this.h.handleMultiple(list) + 0;
            this.e.setTransactionSuccessful();
            return handleMultiple;
        } finally {
            this.e.endTransaction();
        }
    }

    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IBaseDao
    public void upsert(List<GroupMemberPO> list) {
        this.e.beginTransaction();
        try {
            super.upsert((List) list);
            this.e.setTransactionSuccessful();
        } finally {
            this.e.endTransaction();
        }
    }

    public d(RoomDatabase roomDatabase) {
        this.e = roomDatabase;
        this.f = new android.arch.persistence.room.c<GroupMemberPO>(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.d.1
            @Override // android.arch.persistence.room.c
            /* renamed from: b */
            public void bind(f fVar, GroupMemberPO groupMemberPO) {
                if (groupMemberPO.getId() == null) {
                    fVar.c(1);
                } else {
                    fVar.d(1, p.c(groupMemberPO.getId()));
                }
                if (groupMemberPO.getUid() == null) {
                    fVar.c(2);
                } else {
                    fVar.f(2, groupMemberPO.getUid());
                }
                if (groupMemberPO.getGroupId() == null) {
                    fVar.c(3);
                } else {
                    fVar.f(3, groupMemberPO.getGroupId());
                }
                if (groupMemberPO.getGroupName() == null) {
                    fVar.c(4);
                } else {
                    fVar.f(4, groupMemberPO.getGroupName());
                }
                if (groupMemberPO.getUserNick() == null) {
                    fVar.c(5);
                } else {
                    fVar.f(5, groupMemberPO.getUserNick());
                }
                if (groupMemberPO.getRemarkName() == null) {
                    fVar.c(6);
                } else {
                    fVar.f(6, groupMemberPO.getRemarkName());
                }
                if (groupMemberPO.getAvatar() == null) {
                    fVar.c(7);
                } else {
                    fVar.f(7, groupMemberPO.getAvatar());
                }
                if (groupMemberPO.getGroupRole() == null) {
                    fVar.c(8);
                } else {
                    fVar.f(8, groupMemberPO.getGroupRole());
                }
                fVar.d(9, groupMemberPO.getModifyTime());
                if (groupMemberPO.getPingYin() == null) {
                    fVar.c(10);
                } else {
                    fVar.f(10, groupMemberPO.getPingYin());
                }
                if (groupMemberPO.getGroupExt() == null) {
                    fVar.c(11);
                } else {
                    fVar.f(11, groupMemberPO.getGroupExt());
                }
            }

            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "INSERT OR IGNORE INTO `groupMember`(`id`,`uid`,`groupId`,`groupName`,`userNick`,`remarkName`,`avatar`,`groupRole`,`modifyTime`,`pingYin`,`groupExt`) VALUES (?,?,?,?,?,?,?,?,?,?,?)";
            }
        };
        this.g = new android.arch.persistence.room.b<GroupMemberPO>(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.d.2
            @Override // android.arch.persistence.room.b
            /* renamed from: b */
            public void bind(f fVar, GroupMemberPO groupMemberPO) {
                if (groupMemberPO.getId() == null) {
                    fVar.c(1);
                } else {
                    fVar.d(1, p.c(groupMemberPO.getId()));
                }
            }

            @Override // android.arch.persistence.room.b, android.arch.persistence.room.i
            public String createQuery() {
                return "DELETE FROM `groupMember` WHERE `id` = ?";
            }
        };
        this.h = new android.arch.persistence.room.b<GroupMemberPO>(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.d.3
            @Override // android.arch.persistence.room.b
            /* renamed from: b */
            public void bind(f fVar, GroupMemberPO groupMemberPO) {
                if (groupMemberPO.getId() == null) {
                    fVar.c(1);
                } else {
                    fVar.d(1, p.c(groupMemberPO.getId()));
                }
                if (groupMemberPO.getUid() == null) {
                    fVar.c(2);
                } else {
                    fVar.f(2, groupMemberPO.getUid());
                }
                if (groupMemberPO.getGroupId() == null) {
                    fVar.c(3);
                } else {
                    fVar.f(3, groupMemberPO.getGroupId());
                }
                if (groupMemberPO.getGroupName() == null) {
                    fVar.c(4);
                } else {
                    fVar.f(4, groupMemberPO.getGroupName());
                }
                if (groupMemberPO.getUserNick() == null) {
                    fVar.c(5);
                } else {
                    fVar.f(5, groupMemberPO.getUserNick());
                }
                if (groupMemberPO.getRemarkName() == null) {
                    fVar.c(6);
                } else {
                    fVar.f(6, groupMemberPO.getRemarkName());
                }
                if (groupMemberPO.getAvatar() == null) {
                    fVar.c(7);
                } else {
                    fVar.f(7, groupMemberPO.getAvatar());
                }
                if (groupMemberPO.getGroupRole() == null) {
                    fVar.c(8);
                } else {
                    fVar.f(8, groupMemberPO.getGroupRole());
                }
                fVar.d(9, groupMemberPO.getModifyTime());
                if (groupMemberPO.getPingYin() == null) {
                    fVar.c(10);
                } else {
                    fVar.f(10, groupMemberPO.getPingYin());
                }
                if (groupMemberPO.getGroupExt() == null) {
                    fVar.c(11);
                } else {
                    fVar.f(11, groupMemberPO.getGroupExt());
                }
                if (groupMemberPO.getId() == null) {
                    fVar.c(12);
                } else {
                    fVar.d(12, p.c(groupMemberPO.getId()));
                }
            }

            @Override // android.arch.persistence.room.b, android.arch.persistence.room.i
            public String createQuery() {
                return "UPDATE OR ABORT `groupMember` SET `id` = ?,`uid` = ?,`groupId` = ?,`groupName` = ?,`userNick` = ?,`remarkName` = ?,`avatar` = ?,`groupRole` = ?,`modifyTime` = ?,`pingYin` = ?,`groupExt` = ? WHERE `id` = ?";
            }
        };
        this.i = new i(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.d.4
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "DELETE from groupMember where groupId = ?";
            }
        };
        this.j = new i(roomDatabase) { // from class: com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.d.5
            @Override // android.arch.persistence.room.i
            public String createQuery() {
                return "DELETE from groupMember where groupId = ? and uid = ?";
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.xunmeng.pinduoduo.chat.datasdk.sdk.groupOrm.dao.IGroupMemberDao
    public List<GroupMemberPO> findGroupMemberByUidList(List<String> list) {
        Long valueOf;
        StringBuilder b = android.arch.persistence.room.b.a.b();
        b.append("SELECT * from groupMember where uid in (");
        int u = l.u(list);
        android.arch.persistence.room.b.a.c(b, u);
        b.append(") ");
        h o = h.o(b.toString(), u + 0);
        Iterator V = l.V(list);
        int i = 1;
        while (V.hasNext()) {
            String str = (String) V.next();
            if (str == null) {
                o.c(i);
            } else {
                o.f(i, str);
            }
            i++;
        }
        Cursor query = this.e.query(o);
        try {
            int columnIndexOrThrow = query.getColumnIndexOrThrow("id");
            int columnIndexOrThrow2 = query.getColumnIndexOrThrow(GroupMemberFTSPO.UID);
            int columnIndexOrThrow3 = query.getColumnIndexOrThrow(GroupMemberFTSPO.GROUP_ID);
            int columnIndexOrThrow4 = query.getColumnIndexOrThrow(GroupMemberFTSPO.GROUP_NAME);
            int columnIndexOrThrow5 = query.getColumnIndexOrThrow(GroupMemberFTSPO.USER_NICK);
            int columnIndexOrThrow6 = query.getColumnIndexOrThrow(GroupMemberFTSPO.REMARK_NAME);
            int columnIndexOrThrow7 = query.getColumnIndexOrThrow("avatar");
            int columnIndexOrThrow8 = query.getColumnIndexOrThrow("groupRole");
            int columnIndexOrThrow9 = query.getColumnIndexOrThrow("modifyTime");
            int columnIndexOrThrow10 = query.getColumnIndexOrThrow("pingYin");
            int columnIndexOrThrow11 = query.getColumnIndexOrThrow("groupExt");
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                GroupMemberPO groupMemberPO = new GroupMemberPO();
                if (query.isNull(columnIndexOrThrow)) {
                    valueOf = null;
                } else {
                    valueOf = Long.valueOf(query.getLong(columnIndexOrThrow));
                }
                int i2 = columnIndexOrThrow;
                groupMemberPO.setId(valueOf);
                groupMemberPO.setUid(query.getString(columnIndexOrThrow2));
                groupMemberPO.setGroupId(query.getString(columnIndexOrThrow3));
                groupMemberPO.setGroupName(query.getString(columnIndexOrThrow4));
                groupMemberPO.setUserNick(query.getString(columnIndexOrThrow5));
                groupMemberPO.setRemarkName(query.getString(columnIndexOrThrow6));
                groupMemberPO.setAvatar(query.getString(columnIndexOrThrow7));
                groupMemberPO.setGroupRole(query.getString(columnIndexOrThrow8));
                int i3 = columnIndexOrThrow2;
                int i4 = columnIndexOrThrow3;
                groupMemberPO.setModifyTime(query.getLong(columnIndexOrThrow9));
                groupMemberPO.setPingYin(query.getString(columnIndexOrThrow10));
                groupMemberPO.setGroupExt(query.getString(columnIndexOrThrow11));
                arrayList.add(groupMemberPO);
                columnIndexOrThrow2 = i3;
                columnIndexOrThrow3 = i4;
                columnIndexOrThrow = i2;
            }
            return arrayList;
        } finally {
            query.close();
            o.q();
        }
    }
}
