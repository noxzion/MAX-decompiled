package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class cw8 {
    public final aec a;
    public final xp2 b;
    public p29 c;
    public final bw8 d;
    public final bw8 e;
    public final bw8 f;
    public final yv8 g;
    public final yv8 h;
    public final th i;
    public final th j;
    public final th k;
    public final th l;
    public final yv8 m;
    public final yv8 n;
    public final yv8 o;
    public final yv8 p;
    public final yv8 q;
    public final yv8 r;
    public final yv8 s;

    public cw8(OneMeRoomDatabase oneMeRoomDatabase) {
        this.a = oneMeRoomDatabase;
        this.b = new xp2(this, oneMeRoomDatabase, 1);
        this.d = new bw8(this, oneMeRoomDatabase, 0);
        new bw8(this, oneMeRoomDatabase, 1);
        new f74(oneMeRoomDatabase, 1);
        this.e = new bw8(this, oneMeRoomDatabase, 2);
        new f74(oneMeRoomDatabase, 2);
        this.f = new bw8(this, oneMeRoomDatabase, 3);
        this.g = new yv8(oneMeRoomDatabase, 9);
        this.h = new yv8(oneMeRoomDatabase, 10);
        this.i = new th(oneMeRoomDatabase, 26);
        this.j = new th(oneMeRoomDatabase, 27);
        this.k = new th(oneMeRoomDatabase, 28);
        this.l = new th(oneMeRoomDatabase, 29);
        new yv8(oneMeRoomDatabase, 0);
        this.m = new yv8(oneMeRoomDatabase, 1);
        this.n = new yv8(oneMeRoomDatabase, 2);
        this.o = new yv8(oneMeRoomDatabase, 3);
        this.p = new yv8(oneMeRoomDatabase, 4);
        this.q = new yv8(oneMeRoomDatabase, 5);
        this.r = new yv8(oneMeRoomDatabase, 6);
        this.s = new yv8(oneMeRoomDatabase, 7);
        new yv8(oneMeRoomDatabase, 8);
    }

    public static or8 g(cw8 cw8Var, jp8 jp8Var, or8 or8Var, long j, Long l, Long l2, int i) {
        String str;
        Long l3 = (i & 8) != 0 ? null : l;
        Long l4 = (i & 16) == 0 ? l2 : null;
        String str2 = or8Var.h;
        String str3 = ((str2 != null && str2.length() != 0) || (str = jp8Var.g) == null || str.length() == 0) ? str2 : str;
        long j2 = or8Var.l;
        if (j2 == 0) {
            j2 = jp8Var.q;
        }
        long j3 = j2;
        int i2 = or8Var.k;
        if (i2 == 0) {
            i2 = jp8Var.p;
        }
        int i3 = i2;
        long j4 = or8Var.n;
        if (j4 == 0) {
            j4 = jp8Var.s;
        }
        long j5 = j4;
        String str4 = or8Var.p;
        if (str4 == null) {
            str4 = jp8Var.u;
        }
        String str5 = str4;
        String str6 = or8Var.o;
        if (str6 == null) {
            str6 = jp8Var.t;
        }
        String str7 = str6;
        yr8 yr8Var = or8Var.j;
        if (yr8Var == null) {
            yr8Var = jp8Var.G;
        }
        return new or8(jp8Var.a, l3 != null ? l3.longValue() : or8Var.b, or8Var.c, j, or8Var.e, or8Var.f, l4 != null ? l4.longValue() : or8Var.g, str3, or8Var.i, yr8Var, i3, j3, jp8Var.r && or8Var.m, j5, str7, str5, or8Var.q, or8Var.r, or8Var.s, or8Var.t, or8Var.u, or8Var.v, or8Var.w, or8Var.x, or8Var.y);
    }

    public static ArrayList j(cw8 cw8Var, long j) throws Throwable {
        pec pecVar;
        int i;
        boolean z;
        String string;
        int i2;
        String string2;
        int i3;
        int i4;
        byte[] blob;
        int i5;
        Long lValueOf;
        int i6;
        Boolean boolValueOf;
        cw8Var.getClass();
        pec pecVarA = pec.a(3, "SELECT * FROM messages WHERE chat_id = ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NOT NULL AND delayed_attrs_notify_sender IS NOT NULL ORDER BY delayed_attrs_time_to_fire ASC LIMIT ?");
        us8.n(pecVarA, 1, j, cw8Var);
        pecVarA.j(2, 10);
        pecVarA.j(3, 1L);
        aec aecVar = cw8Var.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "server_id");
            int iO3 = gp0.o(cursorO, "time");
            int iO4 = gp0.o(cursorO, "update_time");
            int iO5 = gp0.o(cursorO, "sender");
            int iO6 = gp0.o(cursorO, "cid");
            int iO7 = gp0.o(cursorO, "text");
            int iO8 = gp0.o(cursorO, "delivery_status");
            int iO9 = gp0.o(cursorO, "status");
            int iO10 = gp0.o(cursorO, "time_local");
            int iO11 = gp0.o(cursorO, "error");
            int iO12 = gp0.o(cursorO, "localized_error");
            int iO13 = gp0.o(cursorO, "attaches");
            int iO14 = gp0.o(cursorO, "media_type");
            pecVar = pecVarA;
            try {
                int iO15 = gp0.o(cursorO, "detect_share");
                int iO16 = gp0.o(cursorO, "msg_link_type");
                int iO17 = gp0.o(cursorO, "msg_link_id");
                int iO18 = gp0.o(cursorO, "inserted_from_msg_link");
                int iO19 = gp0.o(cursorO, "msg_link_chat_id");
                int iO20 = gp0.o(cursorO, "msg_link_chat_name");
                int iO21 = gp0.o(cursorO, "msg_link_chat_link");
                int iO22 = gp0.o(cursorO, "msg_link_out_chat_id");
                int iO23 = gp0.o(cursorO, "msg_link_out_msg_id");
                int iO24 = gp0.o(cursorO, "type");
                int iO25 = gp0.o(cursorO, "chat_id");
                int iO26 = gp0.o(cursorO, "ttl");
                int iO27 = gp0.o(cursorO, "channel_views");
                int iO28 = gp0.o(cursorO, "channel_forwards");
                int iO29 = gp0.o(cursorO, "view_time");
                int iO30 = gp0.o(cursorO, "zoom");
                int iO31 = gp0.o(cursorO, "options");
                int iO32 = gp0.o(cursorO, "live_until");
                int iO33 = gp0.o(cursorO, "elements");
                int iO34 = gp0.o(cursorO, "reactions");
                int iO35 = gp0.o(cursorO, "delayed_attrs_time_to_fire");
                int iO36 = gp0.o(cursorO, "delayed_attrs_notify_sender");
                int i7 = iO14;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j2 = cursorO.getLong(iO);
                    long j3 = cursorO.getLong(iO2);
                    long j4 = cursorO.getLong(iO3);
                    long j5 = cursorO.getLong(iO4);
                    long j6 = cursorO.getLong(iO5);
                    long j7 = cursorO.getLong(iO6);
                    String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i8 = cursorO.getInt(iO8);
                    cw8Var.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i8);
                    int i9 = cursorO.getInt(iO9);
                    cw8Var.a().getClass();
                    ls8 ls8VarB = p29.b(i9);
                    long j8 = cursorO.getLong(iO10);
                    String string4 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    String string5 = cursorO.isNull(iO12) ? null : cursorO.getString(iO12);
                    byte[] blob2 = cursorO.isNull(iO13) ? null : cursorO.getBlob(iO13);
                    cw8Var.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    int i10 = i7;
                    int i11 = cursorO.getInt(i10);
                    i7 = i10;
                    int i12 = iO15;
                    int i13 = cursorO.getInt(i12);
                    iO15 = i12;
                    int i14 = iO16;
                    boolean z2 = i13 != 0;
                    int i15 = cursorO.getInt(i14);
                    int i16 = iO17;
                    long j9 = cursorO.getLong(i16);
                    iO17 = i16;
                    int i17 = iO18;
                    if (cursorO.getInt(i17) != 0) {
                        iO18 = i17;
                        i = iO19;
                        z = true;
                    } else {
                        iO18 = i17;
                        i = iO19;
                        z = false;
                    }
                    long j10 = cursorO.getLong(i);
                    iO19 = i;
                    int i18 = iO20;
                    if (cursorO.isNull(i18)) {
                        iO20 = i18;
                        i2 = iO21;
                        string = null;
                    } else {
                        string = cursorO.getString(i18);
                        iO20 = i18;
                        i2 = iO21;
                    }
                    if (cursorO.isNull(i2)) {
                        iO21 = i2;
                        i3 = iO22;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i2);
                        iO21 = i2;
                        i3 = iO22;
                    }
                    long j11 = cursorO.getLong(i3);
                    iO22 = i3;
                    int i19 = iO23;
                    long j12 = cursorO.getLong(i19);
                    iO23 = i19;
                    int i20 = iO24;
                    int i21 = cursorO.getInt(i20);
                    cw8Var.a().getClass();
                    int iA = us8.a(i21);
                    iO24 = i20;
                    int i22 = iO25;
                    long j13 = cursorO.getLong(i22);
                    iO25 = i22;
                    int i23 = iO26;
                    int i24 = cursorO.getInt(i23);
                    iO26 = i23;
                    int i25 = iO27;
                    int i26 = cursorO.getInt(i25);
                    iO27 = i25;
                    int i27 = iO28;
                    int i28 = cursorO.getInt(i27);
                    iO28 = i27;
                    int i29 = iO29;
                    long j14 = cursorO.getLong(i29);
                    iO29 = i29;
                    int i30 = iO30;
                    int i31 = cursorO.getInt(i30);
                    iO30 = i30;
                    int i32 = iO31;
                    int i33 = cursorO.getInt(i32);
                    iO31 = i32;
                    int i34 = iO32;
                    long j15 = cursorO.getLong(i34);
                    iO32 = i34;
                    int i35 = iO33;
                    byte[] blob3 = cursorO.isNull(i35) ? null : cursorO.getBlob(i35);
                    cw8Var.a().getClass();
                    List listA = p29.a(blob3);
                    iO33 = i35;
                    int i36 = iO34;
                    if (cursorO.isNull(i36)) {
                        i4 = i36;
                        i5 = iO12;
                        blob = null;
                    } else {
                        i4 = i36;
                        blob = cursorO.getBlob(i36);
                        i5 = iO12;
                    }
                    yr8 yr8VarC = cw8Var.a().c(blob);
                    int i37 = iO35;
                    if (cursorO.isNull(i37)) {
                        i6 = iO36;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i37));
                        i6 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i6) ? null : Integer.valueOf(cursorO.getInt(i6));
                    if (numValueOf == null) {
                        iO35 = i37;
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i37;
                    }
                    arrayList.add(new jp8(j2, j3, j4, j5, j6, j7, string3, bp8VarT, ls8VarB, j8, string4, string5, jj7VarB, i11, z2, i15, j9, z, j10, string, string2, j11, j12, iA, j13, i24, i26, i28, j14, i31, i33, j15, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i6;
                    iO12 = i5;
                    iO16 = i14;
                    iO34 = i4;
                }
                cursorO.close();
                pecVar.m();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                cursorO.close();
                pecVar.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            pecVar = pecVarA;
        }
    }

    public final synchronized p29 a() {
        try {
            if (this.c == null) {
                this.c = (p29) this.a.l.get(p29.class);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.c;
    }

    public final jp8 b(long j, long j2) throws Throwable {
        pec pecVar;
        int iO;
        int iO2;
        int iO3;
        int iO4;
        int iO5;
        int iO6;
        int iO7;
        int iO8;
        int iO9;
        int iO10;
        int iO11;
        int iO12;
        int iO13;
        int iO14;
        jp8 jp8Var;
        int i;
        boolean z;
        boolean z2;
        int i2;
        String string;
        int i3;
        String string2;
        int i4;
        Boolean boolValueOf;
        pec pecVarA = pec.a(2, "SELECT * FROM messages WHERE chat_id = ? AND server_id = ?");
        pecVarA.j(1, j);
        pecVarA.j(2, j2);
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            iO = gp0.o(cursorO, "id");
            iO2 = gp0.o(cursorO, "server_id");
            iO3 = gp0.o(cursorO, "time");
            iO4 = gp0.o(cursorO, "update_time");
            iO5 = gp0.o(cursorO, "sender");
            iO6 = gp0.o(cursorO, "cid");
            iO7 = gp0.o(cursorO, "text");
            iO8 = gp0.o(cursorO, "delivery_status");
            iO9 = gp0.o(cursorO, "status");
            iO10 = gp0.o(cursorO, "time_local");
            iO11 = gp0.o(cursorO, "error");
            iO12 = gp0.o(cursorO, "localized_error");
            iO13 = gp0.o(cursorO, "attaches");
            iO14 = gp0.o(cursorO, "media_type");
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO15 = gp0.o(cursorO, "detect_share");
            int iO16 = gp0.o(cursorO, "msg_link_type");
            int iO17 = gp0.o(cursorO, "msg_link_id");
            int iO18 = gp0.o(cursorO, "inserted_from_msg_link");
            int iO19 = gp0.o(cursorO, "msg_link_chat_id");
            int iO20 = gp0.o(cursorO, "msg_link_chat_name");
            int iO21 = gp0.o(cursorO, "msg_link_chat_link");
            int iO22 = gp0.o(cursorO, "msg_link_out_chat_id");
            int iO23 = gp0.o(cursorO, "msg_link_out_msg_id");
            int iO24 = gp0.o(cursorO, "type");
            int iO25 = gp0.o(cursorO, "chat_id");
            int iO26 = gp0.o(cursorO, "ttl");
            int iO27 = gp0.o(cursorO, "channel_views");
            int iO28 = gp0.o(cursorO, "channel_forwards");
            int iO29 = gp0.o(cursorO, "view_time");
            int iO30 = gp0.o(cursorO, "zoom");
            int iO31 = gp0.o(cursorO, "options");
            int iO32 = gp0.o(cursorO, "live_until");
            int iO33 = gp0.o(cursorO, "elements");
            int iO34 = gp0.o(cursorO, "reactions");
            int iO35 = gp0.o(cursorO, "delayed_attrs_time_to_fire");
            int iO36 = gp0.o(cursorO, "delayed_attrs_notify_sender");
            if (cursorO.moveToFirst()) {
                long j3 = cursorO.getLong(iO);
                long j4 = cursorO.getLong(iO2);
                long j5 = cursorO.getLong(iO3);
                long j6 = cursorO.getLong(iO4);
                long j7 = cursorO.getLong(iO5);
                long j8 = cursorO.getLong(iO6);
                String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i5 = cursorO.getInt(iO8);
                a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i5);
                int i6 = cursorO.getInt(iO9);
                a().getClass();
                ls8 ls8VarB = p29.b(i6);
                long j9 = cursorO.getLong(iO10);
                String string4 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                String string5 = cursorO.isNull(iO12) ? null : cursorO.getString(iO12);
                byte[] blob = cursorO.isNull(iO13) ? null : cursorO.getBlob(iO13);
                a().getClass();
                jj7 jj7VarB = fu7.b(blob);
                int i7 = cursorO.getInt(iO14);
                if (cursorO.getInt(iO15) != 0) {
                    i = iO16;
                    z = true;
                } else {
                    i = iO16;
                    z = false;
                }
                int i8 = cursorO.getInt(i);
                long j10 = cursorO.getLong(iO17);
                if (cursorO.getInt(iO18) != 0) {
                    i2 = iO19;
                    z2 = true;
                } else {
                    z2 = false;
                    i2 = iO19;
                }
                long j11 = cursorO.getLong(i2);
                if (cursorO.isNull(iO20)) {
                    i3 = iO21;
                    string = null;
                } else {
                    string = cursorO.getString(iO20);
                    i3 = iO21;
                }
                if (cursorO.isNull(i3)) {
                    i4 = iO22;
                    string2 = null;
                } else {
                    string2 = cursorO.getString(i3);
                    i4 = iO22;
                }
                long j12 = cursorO.getLong(i4);
                long j13 = cursorO.getLong(iO23);
                int i9 = cursorO.getInt(iO24);
                a().getClass();
                int iA = us8.a(i9);
                long j14 = cursorO.getLong(iO25);
                int i10 = cursorO.getInt(iO26);
                int i11 = cursorO.getInt(iO27);
                int i12 = cursorO.getInt(iO28);
                long j15 = cursorO.getLong(iO29);
                int i13 = cursorO.getInt(iO30);
                int i14 = cursorO.getInt(iO31);
                long j16 = cursorO.getLong(iO32);
                byte[] blob2 = cursorO.isNull(iO33) ? null : cursorO.getBlob(iO33);
                a().getClass();
                List listA = p29.a(blob2);
                yr8 yr8VarC = a().c(cursorO.isNull(iO34) ? null : cursorO.getBlob(iO34));
                Long lValueOf = cursorO.isNull(iO35) ? null : Long.valueOf(cursorO.getLong(iO35));
                Integer numValueOf = cursorO.isNull(iO36) ? null : Integer.valueOf(cursorO.getInt(iO36));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                jp8Var = new jp8(j3, j4, j5, j6, j7, j8, string3, bp8VarT, ls8VarB, j9, string4, string5, jj7VarB, i7, z, i8, j10, z2, j11, string, string2, j12, j13, iA, j14, i10, i11, i12, j15, i13, i14, j16, listA, yr8VarC, lValueOf, boolValueOf);
            } else {
                jp8Var = null;
            }
            cursorO.close();
            pecVar.m();
            return jp8Var;
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    public final jp8 c(long j) throws Throwable {
        pec pecVar;
        jp8 jp8Var;
        boolean z;
        int i;
        boolean z2;
        int i2;
        String string;
        int i3;
        String string2;
        int i4;
        Boolean boolValueOf;
        pec pecVarA = pec.a(1, "SELECT * FROM messages WHERE id = ?");
        pecVarA.j(1, j);
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "server_id");
            int iO3 = gp0.o(cursorO, "time");
            int iO4 = gp0.o(cursorO, "update_time");
            int iO5 = gp0.o(cursorO, "sender");
            int iO6 = gp0.o(cursorO, "cid");
            int iO7 = gp0.o(cursorO, "text");
            int iO8 = gp0.o(cursorO, "delivery_status");
            int iO9 = gp0.o(cursorO, "status");
            int iO10 = gp0.o(cursorO, "time_local");
            int iO11 = gp0.o(cursorO, "error");
            int iO12 = gp0.o(cursorO, "localized_error");
            int iO13 = gp0.o(cursorO, "attaches");
            int iO14 = gp0.o(cursorO, "media_type");
            pecVar = pecVarA;
            try {
                int iO15 = gp0.o(cursorO, "detect_share");
                int iO16 = gp0.o(cursorO, "msg_link_type");
                int iO17 = gp0.o(cursorO, "msg_link_id");
                int iO18 = gp0.o(cursorO, "inserted_from_msg_link");
                int iO19 = gp0.o(cursorO, "msg_link_chat_id");
                int iO20 = gp0.o(cursorO, "msg_link_chat_name");
                int iO21 = gp0.o(cursorO, "msg_link_chat_link");
                int iO22 = gp0.o(cursorO, "msg_link_out_chat_id");
                int iO23 = gp0.o(cursorO, "msg_link_out_msg_id");
                int iO24 = gp0.o(cursorO, "type");
                int iO25 = gp0.o(cursorO, "chat_id");
                int iO26 = gp0.o(cursorO, "ttl");
                int iO27 = gp0.o(cursorO, "channel_views");
                int iO28 = gp0.o(cursorO, "channel_forwards");
                int iO29 = gp0.o(cursorO, "view_time");
                int iO30 = gp0.o(cursorO, "zoom");
                int iO31 = gp0.o(cursorO, "options");
                int iO32 = gp0.o(cursorO, "live_until");
                int iO33 = gp0.o(cursorO, "elements");
                int iO34 = gp0.o(cursorO, "reactions");
                int iO35 = gp0.o(cursorO, "delayed_attrs_time_to_fire");
                int iO36 = gp0.o(cursorO, "delayed_attrs_notify_sender");
                if (cursorO.moveToFirst()) {
                    long j2 = cursorO.getLong(iO);
                    long j3 = cursorO.getLong(iO2);
                    long j4 = cursorO.getLong(iO3);
                    long j5 = cursorO.getLong(iO4);
                    long j6 = cursorO.getLong(iO5);
                    long j7 = cursorO.getLong(iO6);
                    String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i5 = cursorO.getInt(iO8);
                    a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i5);
                    int i6 = cursorO.getInt(iO9);
                    a().getClass();
                    ls8 ls8VarB = p29.b(i6);
                    long j8 = cursorO.getLong(iO10);
                    String string4 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    String string5 = cursorO.isNull(iO12) ? null : cursorO.getString(iO12);
                    byte[] blob = cursorO.isNull(iO13) ? null : cursorO.getBlob(iO13);
                    a().getClass();
                    jj7 jj7VarB = fu7.b(blob);
                    int i7 = cursorO.getInt(iO14);
                    if (cursorO.getInt(iO15) != 0) {
                        i = iO16;
                        z = true;
                    } else {
                        z = false;
                        i = iO16;
                    }
                    int i8 = cursorO.getInt(i);
                    long j9 = cursorO.getLong(iO17);
                    if (cursorO.getInt(iO18) != 0) {
                        i2 = iO19;
                        z2 = true;
                    } else {
                        z2 = false;
                        i2 = iO19;
                    }
                    long j10 = cursorO.getLong(i2);
                    if (cursorO.isNull(iO20)) {
                        i3 = iO21;
                        string = null;
                    } else {
                        string = cursorO.getString(iO20);
                        i3 = iO21;
                    }
                    if (cursorO.isNull(i3)) {
                        i4 = iO22;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i3);
                        i4 = iO22;
                    }
                    long j11 = cursorO.getLong(i4);
                    long j12 = cursorO.getLong(iO23);
                    int i9 = cursorO.getInt(iO24);
                    a().getClass();
                    int iA = us8.a(i9);
                    long j13 = cursorO.getLong(iO25);
                    int i10 = cursorO.getInt(iO26);
                    int i11 = cursorO.getInt(iO27);
                    int i12 = cursorO.getInt(iO28);
                    long j14 = cursorO.getLong(iO29);
                    int i13 = cursorO.getInt(iO30);
                    int i14 = cursorO.getInt(iO31);
                    long j15 = cursorO.getLong(iO32);
                    byte[] blob2 = cursorO.isNull(iO33) ? null : cursorO.getBlob(iO33);
                    a().getClass();
                    List listA = p29.a(blob2);
                    yr8 yr8VarC = a().c(cursorO.isNull(iO34) ? null : cursorO.getBlob(iO34));
                    Long lValueOf = cursorO.isNull(iO35) ? null : Long.valueOf(cursorO.getLong(iO35));
                    Integer numValueOf = cursorO.isNull(iO36) ? null : Integer.valueOf(cursorO.getInt(iO36));
                    if (numValueOf == null) {
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    jp8Var = new jp8(j2, j3, j4, j5, j6, j7, string3, bp8VarT, ls8VarB, j8, string4, string5, jj7VarB, i7, z, i8, j9, z2, j10, string, string2, j11, j12, iA, j13, i10, i11, i12, j14, i13, i14, j15, listA, yr8VarC, lValueOf, boolValueOf);
                } else {
                    jp8Var = null;
                }
                cursorO.close();
                pecVar.m();
                return jp8Var;
            } catch (Throwable th) {
                th = th;
                cursorO.close();
                pecVar.m();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            pecVar = pecVarA;
        }
    }

    public final ArrayList d(long j, long j2, boolean z, long j3) throws Throwable {
        pec pecVar;
        ArrayList arrayList;
        int i;
        String str;
        String string;
        int i2;
        int i3;
        byte[] blob;
        int i4;
        Long lValueOf;
        int i5;
        Boolean boolValueOf;
        pec pecVar2;
        int i6;
        String str2;
        String string2;
        int i7;
        int i8;
        byte[] blob2;
        int i9;
        Long lValueOf2;
        int i10;
        Boolean boolValueOf2;
        aec aecVar = this.a;
        if (z) {
            pec pecVarA = pec.a(5, "SELECT * FROM messages WHERE chat_id = ? AND time >= ? AND time <= ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NULL AND delayed_attrs_notify_sender IS NULL ORDER BY time DESC, time_local DESC LIMIT ?");
            pecVarA.j(1, j);
            pecVarA.j(2, j2);
            us8.n(pecVarA, 3, j3, this);
            pecVarA.j(4, 10);
            pecVarA.j(5, 40);
            aecVar.b();
            Cursor cursorO = aecVar.o(pecVarA, null);
            try {
                int iO = gp0.o(cursorO, "id");
                int iO2 = gp0.o(cursorO, "server_id");
                int iO3 = gp0.o(cursorO, "time");
                int iO4 = gp0.o(cursorO, "update_time");
                int iO5 = gp0.o(cursorO, "sender");
                int iO6 = gp0.o(cursorO, "cid");
                int iO7 = gp0.o(cursorO, "text");
                int iO8 = gp0.o(cursorO, "delivery_status");
                int iO9 = gp0.o(cursorO, "status");
                int iO10 = gp0.o(cursorO, "time_local");
                int iO11 = gp0.o(cursorO, "error");
                int iO12 = gp0.o(cursorO, "localized_error");
                int iO13 = gp0.o(cursorO, "attaches");
                int iO14 = gp0.o(cursorO, "media_type");
                pecVar2 = pecVarA;
                try {
                    int iO15 = gp0.o(cursorO, "detect_share");
                    int iO16 = gp0.o(cursorO, "msg_link_type");
                    int iO17 = gp0.o(cursorO, "msg_link_id");
                    int iO18 = gp0.o(cursorO, "inserted_from_msg_link");
                    int iO19 = gp0.o(cursorO, "msg_link_chat_id");
                    int iO20 = gp0.o(cursorO, "msg_link_chat_name");
                    int iO21 = gp0.o(cursorO, "msg_link_chat_link");
                    int iO22 = gp0.o(cursorO, "msg_link_out_chat_id");
                    int iO23 = gp0.o(cursorO, "msg_link_out_msg_id");
                    int iO24 = gp0.o(cursorO, "type");
                    int iO25 = gp0.o(cursorO, "chat_id");
                    int iO26 = gp0.o(cursorO, "ttl");
                    int iO27 = gp0.o(cursorO, "channel_views");
                    int iO28 = gp0.o(cursorO, "channel_forwards");
                    int iO29 = gp0.o(cursorO, "view_time");
                    int iO30 = gp0.o(cursorO, "zoom");
                    int iO31 = gp0.o(cursorO, "options");
                    int iO32 = gp0.o(cursorO, "live_until");
                    int iO33 = gp0.o(cursorO, "elements");
                    int iO34 = gp0.o(cursorO, "reactions");
                    int iO35 = gp0.o(cursorO, "delayed_attrs_time_to_fire");
                    int iO36 = gp0.o(cursorO, "delayed_attrs_notify_sender");
                    int i11 = iO14;
                    arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        long j4 = cursorO.getLong(iO);
                        long j5 = cursorO.getLong(iO2);
                        long j6 = cursorO.getLong(iO3);
                        long j7 = cursorO.getLong(iO4);
                        long j8 = cursorO.getLong(iO5);
                        long j9 = cursorO.getLong(iO6);
                        String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                        int i12 = cursorO.getInt(iO8);
                        a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT = s59.t(i12);
                        int i13 = cursorO.getInt(iO9);
                        a().getClass();
                        ls8 ls8VarB = p29.b(i13);
                        long j10 = cursorO.getLong(iO10);
                        String string4 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                        String string5 = cursorO.isNull(iO12) ? null : cursorO.getString(iO12);
                        byte[] blob3 = cursorO.isNull(iO13) ? null : cursorO.getBlob(iO13);
                        a().getClass();
                        jj7 jj7VarB = fu7.b(blob3);
                        int i14 = i11;
                        int i15 = cursorO.getInt(i14);
                        i11 = i14;
                        int i16 = iO15;
                        iO15 = i16;
                        boolean z2 = cursorO.getInt(i16) != 0;
                        int i17 = iO16;
                        int i18 = cursorO.getInt(i17);
                        iO16 = i17;
                        int i19 = iO17;
                        long j11 = cursorO.getLong(i19);
                        iO17 = i19;
                        int i20 = iO18;
                        iO18 = i20;
                        boolean z3 = cursorO.getInt(i20) != 0;
                        int i21 = iO19;
                        long j12 = cursorO.getLong(i21);
                        iO19 = i21;
                        int i22 = iO20;
                        if (cursorO.isNull(i22)) {
                            iO20 = i22;
                            i6 = iO21;
                            str2 = null;
                        } else {
                            String string6 = cursorO.getString(i22);
                            iO20 = i22;
                            i6 = iO21;
                            str2 = string6;
                        }
                        if (cursorO.isNull(i6)) {
                            iO21 = i6;
                            i7 = iO22;
                            string2 = null;
                        } else {
                            string2 = cursorO.getString(i6);
                            iO21 = i6;
                            i7 = iO22;
                        }
                        long j13 = cursorO.getLong(i7);
                        iO22 = i7;
                        int i23 = iO23;
                        long j14 = cursorO.getLong(i23);
                        iO23 = i23;
                        int i24 = iO24;
                        int i25 = cursorO.getInt(i24);
                        a().getClass();
                        int iA = us8.a(i25);
                        iO24 = i24;
                        int i26 = iO25;
                        long j15 = cursorO.getLong(i26);
                        iO25 = i26;
                        int i27 = iO26;
                        int i28 = cursorO.getInt(i27);
                        iO26 = i27;
                        int i29 = iO27;
                        int i30 = cursorO.getInt(i29);
                        iO27 = i29;
                        int i31 = iO28;
                        int i32 = cursorO.getInt(i31);
                        iO28 = i31;
                        int i33 = iO29;
                        long j16 = cursorO.getLong(i33);
                        iO29 = i33;
                        int i34 = iO30;
                        int i35 = cursorO.getInt(i34);
                        iO30 = i34;
                        int i36 = iO31;
                        int i37 = cursorO.getInt(i36);
                        iO31 = i36;
                        int i38 = iO32;
                        long j17 = cursorO.getLong(i38);
                        iO32 = i38;
                        int i39 = iO33;
                        byte[] blob4 = cursorO.isNull(i39) ? null : cursorO.getBlob(i39);
                        a().getClass();
                        List listA = p29.a(blob4);
                        iO33 = i39;
                        int i40 = iO34;
                        if (cursorO.isNull(i40)) {
                            i8 = i40;
                            i9 = iO;
                            blob2 = null;
                        } else {
                            i8 = i40;
                            blob2 = cursorO.getBlob(i40);
                            i9 = iO;
                        }
                        yr8 yr8VarC = a().c(blob2);
                        int i41 = iO35;
                        if (cursorO.isNull(i41)) {
                            i10 = iO36;
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(cursorO.getLong(i41));
                            i10 = iO36;
                        }
                        Integer numValueOf = cursorO.isNull(i10) ? null : Integer.valueOf(cursorO.getInt(i10));
                        if (numValueOf == null) {
                            iO35 = i41;
                            boolValueOf2 = null;
                        } else {
                            iO35 = i41;
                            boolValueOf2 = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        arrayList.add(new jp8(j4, j5, j6, j7, j8, j9, string3, bp8VarT, ls8VarB, j10, string4, string5, jj7VarB, i15, z2, i18, j11, z3, j12, str2, string2, j13, j14, iA, j15, i28, i30, i32, j16, i35, i37, j17, listA, yr8VarC, lValueOf2, boolValueOf2));
                        iO36 = i10;
                        iO = i9;
                        iO34 = i8;
                    }
                    cursorO.close();
                    pecVar2.m();
                } catch (Throwable th) {
                    th = th;
                    cursorO.close();
                    pecVar2.m();
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                pecVar2 = pecVarA;
            }
        } else {
            pec pecVarA2 = pec.a(5, "SELECT * FROM messages WHERE chat_id = ? AND time >= ? AND time <= ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NULL AND delayed_attrs_notify_sender IS NULL ORDER BY time ASC, time_local ASC LIMIT ?");
            pecVarA2.j(1, j);
            pecVarA2.j(2, j2);
            us8.n(pecVarA2, 3, j3, this);
            pecVarA2.j(4, 10);
            pecVarA2.j(5, 40);
            aecVar.b();
            Cursor cursorO2 = aecVar.o(pecVarA2, null);
            try {
                int iO37 = gp0.o(cursorO2, "id");
                int iO38 = gp0.o(cursorO2, "server_id");
                int iO39 = gp0.o(cursorO2, "time");
                int iO40 = gp0.o(cursorO2, "update_time");
                int iO41 = gp0.o(cursorO2, "sender");
                int iO42 = gp0.o(cursorO2, "cid");
                int iO43 = gp0.o(cursorO2, "text");
                int iO44 = gp0.o(cursorO2, "delivery_status");
                int iO45 = gp0.o(cursorO2, "status");
                int iO46 = gp0.o(cursorO2, "time_local");
                int iO47 = gp0.o(cursorO2, "error");
                int iO48 = gp0.o(cursorO2, "localized_error");
                int iO49 = gp0.o(cursorO2, "attaches");
                int iO50 = gp0.o(cursorO2, "media_type");
                pecVar = pecVarA2;
                try {
                    int iO51 = gp0.o(cursorO2, "detect_share");
                    int iO52 = gp0.o(cursorO2, "msg_link_type");
                    int iO53 = gp0.o(cursorO2, "msg_link_id");
                    int iO54 = gp0.o(cursorO2, "inserted_from_msg_link");
                    int iO55 = gp0.o(cursorO2, "msg_link_chat_id");
                    int iO56 = gp0.o(cursorO2, "msg_link_chat_name");
                    int iO57 = gp0.o(cursorO2, "msg_link_chat_link");
                    int iO58 = gp0.o(cursorO2, "msg_link_out_chat_id");
                    int iO59 = gp0.o(cursorO2, "msg_link_out_msg_id");
                    int iO60 = gp0.o(cursorO2, "type");
                    int iO61 = gp0.o(cursorO2, "chat_id");
                    int iO62 = gp0.o(cursorO2, "ttl");
                    int iO63 = gp0.o(cursorO2, "channel_views");
                    int iO64 = gp0.o(cursorO2, "channel_forwards");
                    int iO65 = gp0.o(cursorO2, "view_time");
                    int iO66 = gp0.o(cursorO2, "zoom");
                    int iO67 = gp0.o(cursorO2, "options");
                    int iO68 = gp0.o(cursorO2, "live_until");
                    int iO69 = gp0.o(cursorO2, "elements");
                    int iO70 = gp0.o(cursorO2, "reactions");
                    int iO71 = gp0.o(cursorO2, "delayed_attrs_time_to_fire");
                    int iO72 = gp0.o(cursorO2, "delayed_attrs_notify_sender");
                    int i42 = iO50;
                    arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        long j18 = cursorO2.getLong(iO37);
                        long j19 = cursorO2.getLong(iO38);
                        long j20 = cursorO2.getLong(iO39);
                        long j21 = cursorO2.getLong(iO40);
                        long j22 = cursorO2.getLong(iO41);
                        long j23 = cursorO2.getLong(iO42);
                        String string7 = cursorO2.isNull(iO43) ? null : cursorO2.getString(iO43);
                        int i43 = cursorO2.getInt(iO44);
                        a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT2 = s59.t(i43);
                        int i44 = cursorO2.getInt(iO45);
                        a().getClass();
                        ls8 ls8VarB2 = p29.b(i44);
                        long j24 = cursorO2.getLong(iO46);
                        String string8 = cursorO2.isNull(iO47) ? null : cursorO2.getString(iO47);
                        String string9 = cursorO2.isNull(iO48) ? null : cursorO2.getString(iO48);
                        byte[] blob5 = cursorO2.isNull(iO49) ? null : cursorO2.getBlob(iO49);
                        a().getClass();
                        jj7 jj7VarB2 = fu7.b(blob5);
                        int i45 = i42;
                        int i46 = cursorO2.getInt(i45);
                        int i47 = iO47;
                        int i48 = iO51;
                        iO51 = i48;
                        boolean z4 = cursorO2.getInt(i48) != 0;
                        int i49 = iO52;
                        int i50 = cursorO2.getInt(i49);
                        iO52 = i49;
                        int i51 = iO53;
                        long j25 = cursorO2.getLong(i51);
                        iO53 = i51;
                        int i52 = iO54;
                        iO54 = i52;
                        boolean z5 = cursorO2.getInt(i52) != 0;
                        int i53 = iO55;
                        long j26 = cursorO2.getLong(i53);
                        iO55 = i53;
                        int i54 = iO56;
                        if (cursorO2.isNull(i54)) {
                            iO56 = i54;
                            i = iO57;
                            str = null;
                        } else {
                            String string10 = cursorO2.getString(i54);
                            iO56 = i54;
                            i = iO57;
                            str = string10;
                        }
                        if (cursorO2.isNull(i)) {
                            iO57 = i;
                            i2 = iO58;
                            string = null;
                        } else {
                            string = cursorO2.getString(i);
                            iO57 = i;
                            i2 = iO58;
                        }
                        long j27 = cursorO2.getLong(i2);
                        iO58 = i2;
                        int i55 = iO59;
                        long j28 = cursorO2.getLong(i55);
                        iO59 = i55;
                        int i56 = iO60;
                        int i57 = cursorO2.getInt(i56);
                        a().getClass();
                        int iA2 = us8.a(i57);
                        iO60 = i56;
                        int i58 = iO61;
                        long j29 = cursorO2.getLong(i58);
                        iO61 = i58;
                        int i59 = iO62;
                        int i60 = cursorO2.getInt(i59);
                        iO62 = i59;
                        int i61 = iO63;
                        int i62 = cursorO2.getInt(i61);
                        iO63 = i61;
                        int i63 = iO64;
                        int i64 = cursorO2.getInt(i63);
                        iO64 = i63;
                        int i65 = iO65;
                        long j30 = cursorO2.getLong(i65);
                        iO65 = i65;
                        int i66 = iO66;
                        int i67 = cursorO2.getInt(i66);
                        iO66 = i66;
                        int i68 = iO67;
                        int i69 = cursorO2.getInt(i68);
                        iO67 = i68;
                        int i70 = iO68;
                        long j31 = cursorO2.getLong(i70);
                        iO68 = i70;
                        int i71 = iO69;
                        byte[] blob6 = cursorO2.isNull(i71) ? null : cursorO2.getBlob(i71);
                        a().getClass();
                        List listA2 = p29.a(blob6);
                        iO69 = i71;
                        int i72 = iO70;
                        if (cursorO2.isNull(i72)) {
                            i3 = i72;
                            i4 = iO49;
                            blob = null;
                        } else {
                            i3 = i72;
                            blob = cursorO2.getBlob(i72);
                            i4 = iO49;
                        }
                        yr8 yr8VarC2 = a().c(blob);
                        int i73 = iO71;
                        if (cursorO2.isNull(i73)) {
                            i5 = iO72;
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorO2.getLong(i73));
                            i5 = iO72;
                        }
                        Integer numValueOf2 = cursorO2.isNull(i5) ? null : Integer.valueOf(cursorO2.getInt(i5));
                        if (numValueOf2 == null) {
                            iO71 = i73;
                            boolValueOf = null;
                        } else {
                            iO71 = i73;
                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                        }
                        arrayList.add(new jp8(j18, j19, j20, j21, j22, j23, string7, bp8VarT2, ls8VarB2, j24, string8, string9, jj7VarB2, i46, z4, i50, j25, z5, j26, str, string, j27, j28, iA2, j29, i60, i62, i64, j30, i67, i69, j31, listA2, yr8VarC2, lValueOf, boolValueOf));
                        iO72 = i5;
                        iO49 = i4;
                        iO47 = i47;
                        iO70 = i3;
                        i42 = i45;
                    }
                    cursorO2.close();
                    pecVar.m();
                } catch (Throwable th3) {
                    th = th3;
                    cursorO2.close();
                    pecVar.m();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                pecVar = pecVarA2;
            }
        }
        return arrayList;
    }

    public final void e(long j) {
        aec aecVar = this.a;
        aecVar.b();
        yv8 yv8Var = this.o;
        yz5 yz5VarF = yv8Var.f();
        yz5VarF.j(1, j);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            yv8Var.u(yz5VarF);
        }
    }

    public final long f(jp8 jp8Var) {
        aec aecVar = this.a;
        aecVar.b();
        aecVar.c();
        try {
            long jD = this.b.D(jp8Var);
            aecVar.r();
            return jD;
        } finally {
            aecVar.l();
        }
    }

    public final jp8 h(long j, long j2) throws Throwable {
        pec pecVar;
        int iO;
        int iO2;
        int iO3;
        int iO4;
        int iO5;
        int iO6;
        int iO7;
        int iO8;
        int iO9;
        int iO10;
        int iO11;
        int iO12;
        int iO13;
        int iO14;
        jp8 jp8Var;
        int i;
        boolean z;
        boolean z2;
        int i2;
        String string;
        int i3;
        String string2;
        int i4;
        Boolean boolValueOf;
        pec pecVarA = pec.a(2, "SELECT * FROM messages WHERE chat_id = ? AND cid = ?");
        pecVarA.j(1, j);
        pecVarA.j(2, j2);
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            iO = gp0.o(cursorO, "id");
            iO2 = gp0.o(cursorO, "server_id");
            iO3 = gp0.o(cursorO, "time");
            iO4 = gp0.o(cursorO, "update_time");
            iO5 = gp0.o(cursorO, "sender");
            iO6 = gp0.o(cursorO, "cid");
            iO7 = gp0.o(cursorO, "text");
            iO8 = gp0.o(cursorO, "delivery_status");
            iO9 = gp0.o(cursorO, "status");
            iO10 = gp0.o(cursorO, "time_local");
            iO11 = gp0.o(cursorO, "error");
            iO12 = gp0.o(cursorO, "localized_error");
            iO13 = gp0.o(cursorO, "attaches");
            iO14 = gp0.o(cursorO, "media_type");
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO15 = gp0.o(cursorO, "detect_share");
            int iO16 = gp0.o(cursorO, "msg_link_type");
            int iO17 = gp0.o(cursorO, "msg_link_id");
            int iO18 = gp0.o(cursorO, "inserted_from_msg_link");
            int iO19 = gp0.o(cursorO, "msg_link_chat_id");
            int iO20 = gp0.o(cursorO, "msg_link_chat_name");
            int iO21 = gp0.o(cursorO, "msg_link_chat_link");
            int iO22 = gp0.o(cursorO, "msg_link_out_chat_id");
            int iO23 = gp0.o(cursorO, "msg_link_out_msg_id");
            int iO24 = gp0.o(cursorO, "type");
            int iO25 = gp0.o(cursorO, "chat_id");
            int iO26 = gp0.o(cursorO, "ttl");
            int iO27 = gp0.o(cursorO, "channel_views");
            int iO28 = gp0.o(cursorO, "channel_forwards");
            int iO29 = gp0.o(cursorO, "view_time");
            int iO30 = gp0.o(cursorO, "zoom");
            int iO31 = gp0.o(cursorO, "options");
            int iO32 = gp0.o(cursorO, "live_until");
            int iO33 = gp0.o(cursorO, "elements");
            int iO34 = gp0.o(cursorO, "reactions");
            int iO35 = gp0.o(cursorO, "delayed_attrs_time_to_fire");
            int iO36 = gp0.o(cursorO, "delayed_attrs_notify_sender");
            if (cursorO.moveToFirst()) {
                long j3 = cursorO.getLong(iO);
                long j4 = cursorO.getLong(iO2);
                long j5 = cursorO.getLong(iO3);
                long j6 = cursorO.getLong(iO4);
                long j7 = cursorO.getLong(iO5);
                long j8 = cursorO.getLong(iO6);
                String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i5 = cursorO.getInt(iO8);
                a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i5);
                int i6 = cursorO.getInt(iO9);
                a().getClass();
                ls8 ls8VarB = p29.b(i6);
                long j9 = cursorO.getLong(iO10);
                String string4 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                String string5 = cursorO.isNull(iO12) ? null : cursorO.getString(iO12);
                byte[] blob = cursorO.isNull(iO13) ? null : cursorO.getBlob(iO13);
                a().getClass();
                jj7 jj7VarB = fu7.b(blob);
                int i7 = cursorO.getInt(iO14);
                if (cursorO.getInt(iO15) != 0) {
                    i = iO16;
                    z = true;
                } else {
                    i = iO16;
                    z = false;
                }
                int i8 = cursorO.getInt(i);
                long j10 = cursorO.getLong(iO17);
                if (cursorO.getInt(iO18) != 0) {
                    i2 = iO19;
                    z2 = true;
                } else {
                    z2 = false;
                    i2 = iO19;
                }
                long j11 = cursorO.getLong(i2);
                if (cursorO.isNull(iO20)) {
                    i3 = iO21;
                    string = null;
                } else {
                    string = cursorO.getString(iO20);
                    i3 = iO21;
                }
                if (cursorO.isNull(i3)) {
                    i4 = iO22;
                    string2 = null;
                } else {
                    string2 = cursorO.getString(i3);
                    i4 = iO22;
                }
                long j12 = cursorO.getLong(i4);
                long j13 = cursorO.getLong(iO23);
                int i9 = cursorO.getInt(iO24);
                a().getClass();
                int iA = us8.a(i9);
                long j14 = cursorO.getLong(iO25);
                int i10 = cursorO.getInt(iO26);
                int i11 = cursorO.getInt(iO27);
                int i12 = cursorO.getInt(iO28);
                long j15 = cursorO.getLong(iO29);
                int i13 = cursorO.getInt(iO30);
                int i14 = cursorO.getInt(iO31);
                long j16 = cursorO.getLong(iO32);
                byte[] blob2 = cursorO.isNull(iO33) ? null : cursorO.getBlob(iO33);
                a().getClass();
                List listA = p29.a(blob2);
                yr8 yr8VarC = a().c(cursorO.isNull(iO34) ? null : cursorO.getBlob(iO34));
                Long lValueOf = cursorO.isNull(iO35) ? null : Long.valueOf(cursorO.getLong(iO35));
                Integer numValueOf = cursorO.isNull(iO36) ? null : Integer.valueOf(cursorO.getInt(iO36));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                jp8Var = new jp8(j3, j4, j5, j6, j7, j8, string3, bp8VarT, ls8VarB, j9, string4, string5, jj7VarB, i7, z, i8, j10, z2, j11, string, string2, j12, j13, iA, j14, i10, i11, i12, j15, i13, i14, j16, listA, yr8VarC, lValueOf, boolValueOf);
            } else {
                jp8Var = null;
            }
            cursorO.close();
            pecVar.m();
            return jp8Var;
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    public final Long i(long j, long j2) {
        pec pecVarA = pec.a(2, "SELECT id FROM messages WHERE chat_id = ? AND server_id = ?");
        pecVarA.j(1, j);
        pecVarA.j(2, j2);
        aec aecVar = this.a;
        aecVar.b();
        Long lValueOf = null;
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            if (cursorO.moveToFirst() && !cursorO.isNull(0)) {
                lValueOf = Long.valueOf(cursorO.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final long k(long j) {
        pec pecVarA = pec.a(1, "SELECT time FROM messages WHERE id = ?");
        pecVarA.j(1, j);
        aec aecVar = this.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            return cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final int l(or8 or8Var) {
        aec aecVar = this.a;
        aecVar.b();
        aecVar.c();
        try {
            int iB = this.d.B(or8Var);
            aecVar.r();
            return iB;
        } finally {
            aecVar.l();
        }
    }

    public final int m(eve eveVar) {
        aec aecVar = this.a;
        aecVar.b();
        aecVar.c();
        try {
            int iB = this.e.B(eveVar);
            aecVar.r();
            return iB;
        } finally {
            aecVar.l();
        }
    }

    public final void n(long j, bp8 bp8Var) {
        aec aecVar = this.a;
        aecVar.b();
        yv8 yv8Var = this.g;
        yz5 yz5VarF = yv8Var.f();
        a().getClass();
        yz5VarF.j(1, bp8Var.a);
        yz5VarF.j(2, j);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            yv8Var.u(yz5VarF);
        }
    }

    public final void o(long j, List list, ls8 ls8Var) {
        aec aecVar = this.a;
        aecVar.b();
        StringBuilder sb = new StringBuilder();
        sb.append("UPDATE messages SET status = ? WHERE chat_id = ? AND id in (");
        a06.e(sb, list.size());
        sb.append(")");
        yz5 yz5VarD = aecVar.d(sb.toString());
        a().getClass();
        yz5VarD.j(1, ls8Var.a);
        yz5VarD.j(2, j);
        Iterator it = list.iterator();
        int i = 3;
        while (it.hasNext()) {
            Long l = (Long) it.next();
            if (l == null) {
                yz5VarD.W(i);
            } else {
                yz5VarD.j(i, l.longValue());
            }
            i++;
        }
        aecVar.c();
        try {
            yz5VarD.n();
            aecVar.r();
        } finally {
            aecVar.l();
        }
    }
}
