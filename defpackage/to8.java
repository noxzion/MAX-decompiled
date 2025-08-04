package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class to8 {
    public final a04 a;
    public final tt0 b;
    public final g2b c;
    public final eha d;
    public final luf e;
    public final n1b f;
    public final nj4 g;
    public final qmc h;
    public of3 i;

    public to8(a04 a04Var, tt0 tt0Var, g2b g2bVar, eha ehaVar, luf lufVar, n1b n1bVar, nj4 nj4Var, qmc qmcVar) {
        this.a = a04Var;
        this.b = tt0Var;
        this.c = g2bVar;
        this.d = ehaVar;
        this.e = lufVar;
        this.f = n1bVar;
        this.g = nj4Var;
        this.h = qmcVar;
    }

    public final void A(long j, long j2) {
        cw8 cw8VarD = ((hz3) this.a).c.d();
        aec aecVar = cw8VarD.a;
        aecVar.b();
        th thVar = cw8VarD.j;
        yz5 yz5VarF = thVar.f();
        yz5VarF.j(1, j2);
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
            thVar.u(yz5VarF);
        }
    }

    public final long a(long j, long j2) {
        udd.p("to8", "countMessagesFrom chatId = %d, timeFrom = %d", Long.valueOf(j), Long.valueOf(j2));
        cw8 cw8VarD = ((hz3) this.a).c.d();
        cw8VarD.getClass();
        pec pecVarA = pec.a(4, "SELECT COUNT(*) FROM messages WHERE chat_id = ? AND time >= ? AND inserted_from_msg_link = ? AND status <> ?");
        pecVarA.j(1, j);
        pecVarA.j(2, j2);
        us8.n(pecVarA, 3, 0, cw8VarD);
        pecVarA.j(4, 10);
        aec aecVar = cw8VarD.a;
        aecVar.b();
        Cursor cursorO = aecVar.o(pecVarA, null);
        try {
            return cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
        } finally {
            cursorO.close();
            pecVarA.m();
        }
    }

    public final void b(long j, long j2, long j3) throws Throwable {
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
        aec aecVar;
        String string;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        String string2;
        int i4;
        String string3;
        int i5;
        int i6;
        byte[] blob;
        int i7;
        Long lValueOf;
        int i8;
        Boolean boolValueOf;
        hz3 hz3Var = (hz3) this.a;
        nec necVar = hz3Var.c;
        cw8 cw8VarD = necVar.d();
        cw8VarD.getClass();
        pec pecVarA = pec.a(2, "SELECT * FROM messages WHERE time >= ? AND time <= ? AND msg_link_id > 0");
        pecVarA.j(1, j2);
        pecVarA.j(2, Long.MAX_VALUE);
        aec aecVar2 = cw8VarD.a;
        aecVar2.b();
        Cursor cursorO = aecVar2.o(pecVarA, null);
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
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO14 = gp0.o(cursorO, "media_type");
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
            int i9 = iO13;
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j4 = cursorO.getLong(iO);
                long j5 = cursorO.getLong(iO2);
                long j6 = cursorO.getLong(iO3);
                long j7 = cursorO.getLong(iO4);
                long j8 = cursorO.getLong(iO5);
                long j9 = cursorO.getLong(iO6);
                String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i10 = cursorO.getInt(iO8);
                cw8VarD.a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i10);
                int i11 = cursorO.getInt(iO9);
                cw8VarD.a().getClass();
                ls8 ls8VarB = p29.b(i11);
                long j10 = cursorO.getLong(iO10);
                String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                if (cursorO.isNull(iO12)) {
                    i = i9;
                    string = null;
                } else {
                    string = cursorO.getString(iO12);
                    i = i9;
                }
                byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                cw8VarD.a().getClass();
                jj7 jj7VarB = fu7.b(blob2);
                int i12 = iO5;
                int i13 = iO14;
                int i14 = cursorO.getInt(i13);
                iO14 = i13;
                int i15 = iO15;
                if (cursorO.getInt(i15) != 0) {
                    iO15 = i15;
                    i2 = iO16;
                    z = true;
                } else {
                    iO15 = i15;
                    i2 = iO16;
                    z = false;
                }
                int i16 = cursorO.getInt(i2);
                iO16 = i2;
                int i17 = iO17;
                long j11 = cursorO.getLong(i17);
                iO17 = i17;
                int i18 = iO18;
                if (cursorO.getInt(i18) != 0) {
                    iO18 = i18;
                    i3 = iO19;
                    z2 = true;
                } else {
                    iO18 = i18;
                    i3 = iO19;
                    z2 = false;
                }
                long j12 = cursorO.getLong(i3);
                iO19 = i3;
                int i19 = iO20;
                if (cursorO.isNull(i19)) {
                    iO20 = i19;
                    i4 = iO21;
                    string2 = null;
                } else {
                    string2 = cursorO.getString(i19);
                    iO20 = i19;
                    i4 = iO21;
                }
                if (cursorO.isNull(i4)) {
                    iO21 = i4;
                    i5 = iO22;
                    string3 = null;
                } else {
                    string3 = cursorO.getString(i4);
                    iO21 = i4;
                    i5 = iO22;
                }
                long j13 = cursorO.getLong(i5);
                iO22 = i5;
                int i20 = iO23;
                long j14 = cursorO.getLong(i20);
                iO23 = i20;
                int i21 = iO24;
                int i22 = cursorO.getInt(i21);
                cw8VarD.a().getClass();
                int iA = us8.a(i22);
                iO24 = i21;
                int i23 = iO25;
                long j15 = cursorO.getLong(i23);
                iO25 = i23;
                int i24 = iO26;
                int i25 = cursorO.getInt(i24);
                iO26 = i24;
                int i26 = iO27;
                int i27 = cursorO.getInt(i26);
                iO27 = i26;
                int i28 = iO28;
                int i29 = cursorO.getInt(i28);
                iO28 = i28;
                int i30 = iO29;
                long j16 = cursorO.getLong(i30);
                iO29 = i30;
                int i31 = iO30;
                int i32 = cursorO.getInt(i31);
                iO30 = i31;
                int i33 = iO31;
                int i34 = cursorO.getInt(i33);
                iO31 = i33;
                int i35 = iO32;
                long j17 = cursorO.getLong(i35);
                iO32 = i35;
                int i36 = iO33;
                byte[] blob3 = cursorO.isNull(i36) ? null : cursorO.getBlob(i36);
                cw8VarD.a().getClass();
                List listA = p29.a(blob3);
                iO33 = i36;
                int i37 = iO34;
                if (cursorO.isNull(i37)) {
                    i6 = i37;
                    i7 = iO12;
                    blob = null;
                } else {
                    i6 = i37;
                    blob = cursorO.getBlob(i37);
                    i7 = iO12;
                }
                yr8 yr8VarC = cw8VarD.a().c(blob);
                int i38 = iO35;
                if (cursorO.isNull(i38)) {
                    i8 = iO36;
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorO.getLong(i38));
                    i8 = iO36;
                }
                Integer numValueOf = cursorO.isNull(i8) ? null : Integer.valueOf(cursorO.getInt(i8));
                if (numValueOf == null) {
                    iO35 = i38;
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    iO35 = i38;
                }
                arrayList.add(new jp8(j4, j5, j6, j7, j8, j9, string4, bp8VarT, ls8VarB, j10, string5, string, jj7VarB, i14, z, i16, j11, z2, j12, string2, string3, j13, j14, iA, j15, i25, i27, i29, j16, i32, i34, j17, listA, yr8VarC, lValueOf, boolValueOf));
                iO36 = i8;
                iO12 = i7;
                iO5 = i12;
                iO34 = i6;
                i9 = i;
            }
            cursorO.close();
            pecVar.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(necVar.b((jp8) it.next()));
            }
            ArrayList arrayList3 = new ArrayList(arrayList2.size());
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                try {
                    vo8 vo8Var = ((vo8) it2.next()).G0;
                    arrayList3.add(Long.valueOf(vo8Var != null ? vo8Var.b : 0L));
                } catch (Throwable th2) {
                    throw new RuntimeException(th2);
                }
            }
            nec necVar2 = hz3Var.c;
            md4 md4Var = md4.REGULAR;
            necVar2.getClass();
            int iOrdinal = md4Var.ordinal();
            int i39 = 4;
            if (iOrdinal == 0) {
                aecVar = necVar2.d().a;
                aecVar.b();
                StringBuilder sb = new StringBuilder();
                sb.append("DELETE FROM messages WHERE chat_id = ? AND time >= ? AND time <= ? AND id NOT IN (");
                a06.e(sb, arrayList3.size());
                sb.append(")");
                yz5 yz5VarD = aecVar.d(sb.toString());
                yz5VarD.j(1, j);
                yz5VarD.j(2, j2);
                yz5VarD.j(3, j3);
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Long l = (Long) it3.next();
                    if (l == null) {
                        yz5VarD.W(i39);
                    } else {
                        yz5VarD.j(i39, l.longValue());
                    }
                    i39++;
                }
                aecVar.c();
                try {
                    yz5VarD.n();
                    aecVar.r();
                } finally {
                }
            } else {
                if (iOrdinal != 1) {
                    throw new NoWhenBranchMatchedException();
                }
                aecVar = necVar2.d().a;
                aecVar.b();
                StringBuilder sb2 = new StringBuilder();
                sb2.append("DELETE FROM messages WHERE chat_id = ? AND delayed_attrs_time_to_fire >= ? AND delayed_attrs_time_to_fire <= ? AND id NOT IN (");
                a06.e(sb2, arrayList3.size());
                sb2.append(")");
                yz5 yz5VarD2 = aecVar.d(sb2.toString());
                yz5VarD2.j(1, j);
                yz5VarD2.j(2, j2);
                yz5VarD2.j(3, j3);
                Iterator it4 = arrayList3.iterator();
                while (it4.hasNext()) {
                    Long l2 = (Long) it4.next();
                    if (l2 == null) {
                        yz5VarD2.W(i39);
                    } else {
                        yz5VarD2.j(i39, l2.longValue());
                    }
                    i39++;
                }
                aecVar.c();
                try {
                    yz5VarD2.n();
                    aecVar.r();
                    aecVar.l();
                } finally {
                }
            }
            this.b.c(new l89(j, j2, j3, md4.REGULAR));
        } catch (Throwable th3) {
            th = th3;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    public final void c(long j, Collection collection) {
        Long lValueOf = Long.valueOf(j);
        gw2 gw2Var = new gw2(26, new be8(11));
        StringBuilder sb = new StringBuilder();
        o23.a0(collection, sb, ",", "[", "]", -1, "", gw2Var);
        udd.p("to8", "deleteMessages %d ids = %s", lValueOf, sb.toString());
        this.d.getClass();
        if (j != 0) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                eha.b(j, ((Long) it.next()).longValue());
            }
        }
        n1b n1bVar = this.f;
        n1bVar.getClass();
        Iterator it2 = o23.s0(collection).iterator();
        while (it2.hasNext()) {
            n1bVar.c.remove(Long.valueOf(((Number) it2.next()).longValue()));
        }
        cw8 cw8VarD = ((hz3) this.a).c.d();
        List<Long> listS0 = o23.s0(collection);
        aec aecVar = cw8VarD.a;
        aecVar.b();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("DELETE FROM messages WHERE chat_id = ? AND id in (");
        a06.e(sb2, listS0.size());
        sb2.append(")");
        yz5 yz5VarD = aecVar.d(sb2.toString());
        yz5VarD.j(1, j);
        int i = 2;
        for (Long l : listS0) {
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

    public final int d(long j, long j2, md4 md4Var) {
        ConcurrentHashMap concurrentHashMap = this.f.c;
        Iterator it = o23.s0(concurrentHashMap.values()).iterator();
        int i = 0;
        while (it.hasNext()) {
            vo8 vo8Var = ((o1b) it.next()).d;
            if (vo8Var.x0 == j) {
                int i2 = md4Var == null ? -1 : m1b.$EnumSwitchMapping$0[md4Var.ordinal()];
                long j3 = vo8Var.b;
                if (i2 == -1 || i2 == 1) {
                    if (vo8Var.o <= j2) {
                        concurrentHashMap.remove(Long.valueOf(j3));
                        i++;
                    }
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    nd4 nd4Var = vo8Var.X0;
                    if (nd4Var != null && nd4Var.a <= j2) {
                        concurrentHashMap.remove(Long.valueOf(j3));
                        i++;
                    }
                }
            }
        }
        if (i > 0) {
            udd.p("n1b", "clearPreprocessedDataInChat: chatId = %d, itemType = %s, count = %d", Long.valueOf(j), md4Var, Integer.valueOf(i));
        }
        return ((hz3) this.a).c.a(j, j2, md4Var);
    }

    public final boolean e(long j, long j2) {
        return ((hz3) this.a).c.d().i(j, j2) != null;
    }

    public final long f(long j, long j2, ym8 ym8Var) {
        List listSingletonList = Collections.singletonList(ym8Var);
        of3 of3Var = this.i;
        if (of3Var != null) {
            try {
                of3Var.accept(listSingletonList);
            } catch (Throwable th) {
                udd.s("to8", "validateMessages: exception", th);
            }
        }
        return ((hz3) this.a).c.e(j, j2, ym8Var);
    }

    public final void g(long j, long j2, List list) {
        of3 of3Var = this.i;
        if (of3Var != null) {
            try {
                of3Var.accept(list);
            } catch (Throwable th) {
                udd.s("to8", "validateMessages: exception", th);
            }
        }
        nec necVar = ((hz3) this.a).c;
        ((OneMeRoomDatabase) necVar.a.m()).q(new u50(list, necVar, j, j2, 2));
    }

    public final void h(Map map) {
        nec necVar = ((hz3) this.a).c;
        ((OneMeRoomDatabase) necVar.a.m()).q(new sbc(map, 2, necVar));
    }

    public final ArrayList i(long j) throws Throwable {
        nec necVar;
        pec pecVar;
        ArrayList arrayList;
        String string;
        int i;
        int i2;
        boolean z;
        String string2;
        int i3;
        String string3;
        int i4;
        int i5;
        byte[] blob;
        int i6;
        Long lValueOf;
        int i7;
        Boolean boolValueOf;
        pec pecVar2;
        String string4;
        int i8;
        int i9;
        boolean z2;
        String string5;
        int i10;
        String string6;
        int i11;
        int i12;
        byte[] blob2;
        int i13;
        Long lValueOf2;
        int i14;
        Boolean boolValueOf2;
        nec necVar2 = ((hz3) this.a).c;
        necVar2.getClass();
        int iOrdinal = md4.REGULAR.ordinal();
        if (iOrdinal == 0) {
            necVar = necVar2;
            cw8 cw8VarD = necVar.d();
            cw8VarD.getClass();
            pec pecVarA = pec.a(2, "SELECT * FROM messages WHERE chat_id = ? AND delayed_attrs_time_to_fire IS NULL AND delayed_attrs_notify_sender IS NULL ORDER BY time ASC LIMIT ?");
            pecVarA.j(1, j);
            pecVarA.j(2, -1);
            aec aecVar = cw8VarD.a;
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
                pecVar = pecVarA;
                try {
                    int iO14 = gp0.o(cursorO, "media_type");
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
                    int i15 = iO13;
                    ArrayList arrayList2 = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        long j2 = cursorO.getLong(iO);
                        long j3 = cursorO.getLong(iO2);
                        long j4 = cursorO.getLong(iO3);
                        long j5 = cursorO.getLong(iO4);
                        long j6 = cursorO.getLong(iO5);
                        long j7 = cursorO.getLong(iO6);
                        String string7 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                        int i16 = cursorO.getInt(iO8);
                        cw8VarD.a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT = s59.t(i16);
                        int i17 = cursorO.getInt(iO9);
                        cw8VarD.a().getClass();
                        ls8 ls8VarB = p29.b(i17);
                        long j8 = cursorO.getLong(iO10);
                        String string8 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                        if (cursorO.isNull(iO12)) {
                            i = i15;
                            string = null;
                        } else {
                            string = cursorO.getString(iO12);
                            i = i15;
                        }
                        byte[] blob3 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                        cw8VarD.a().getClass();
                        jj7 jj7VarB = fu7.b(blob3);
                        int i18 = iO;
                        int i19 = iO14;
                        int i20 = cursorO.getInt(i19);
                        iO14 = i19;
                        int i21 = iO15;
                        int i22 = cursorO.getInt(i21);
                        iO15 = i21;
                        int i23 = iO16;
                        boolean z3 = i22 != 0;
                        int i24 = cursorO.getInt(i23);
                        iO16 = i23;
                        int i25 = iO17;
                        long j9 = cursorO.getLong(i25);
                        iO17 = i25;
                        int i26 = iO18;
                        if (cursorO.getInt(i26) != 0) {
                            iO18 = i26;
                            i2 = iO19;
                            z = true;
                        } else {
                            iO18 = i26;
                            i2 = iO19;
                            z = false;
                        }
                        long j10 = cursorO.getLong(i2);
                        iO19 = i2;
                        int i27 = iO20;
                        if (cursorO.isNull(i27)) {
                            iO20 = i27;
                            i3 = iO21;
                            string2 = null;
                        } else {
                            string2 = cursorO.getString(i27);
                            iO20 = i27;
                            i3 = iO21;
                        }
                        if (cursorO.isNull(i3)) {
                            iO21 = i3;
                            i4 = iO22;
                            string3 = null;
                        } else {
                            string3 = cursorO.getString(i3);
                            iO21 = i3;
                            i4 = iO22;
                        }
                        long j11 = cursorO.getLong(i4);
                        iO22 = i4;
                        int i28 = iO23;
                        long j12 = cursorO.getLong(i28);
                        iO23 = i28;
                        int i29 = iO24;
                        int i30 = cursorO.getInt(i29);
                        cw8VarD.a().getClass();
                        int iA = us8.a(i30);
                        iO24 = i29;
                        int i31 = iO25;
                        long j13 = cursorO.getLong(i31);
                        iO25 = i31;
                        int i32 = iO26;
                        int i33 = cursorO.getInt(i32);
                        iO26 = i32;
                        int i34 = iO27;
                        int i35 = cursorO.getInt(i34);
                        iO27 = i34;
                        int i36 = iO28;
                        int i37 = cursorO.getInt(i36);
                        iO28 = i36;
                        int i38 = iO29;
                        long j14 = cursorO.getLong(i38);
                        iO29 = i38;
                        int i39 = iO30;
                        int i40 = cursorO.getInt(i39);
                        iO30 = i39;
                        int i41 = iO31;
                        int i42 = cursorO.getInt(i41);
                        iO31 = i41;
                        int i43 = iO32;
                        long j15 = cursorO.getLong(i43);
                        iO32 = i43;
                        int i44 = iO33;
                        byte[] blob4 = cursorO.isNull(i44) ? null : cursorO.getBlob(i44);
                        cw8VarD.a().getClass();
                        List listA = p29.a(blob4);
                        iO33 = i44;
                        int i45 = iO34;
                        if (cursorO.isNull(i45)) {
                            i5 = i45;
                            i6 = i;
                            blob = null;
                        } else {
                            i5 = i45;
                            blob = cursorO.getBlob(i45);
                            i6 = i;
                        }
                        yr8 yr8VarC = cw8VarD.a().c(blob);
                        int i46 = iO35;
                        if (cursorO.isNull(i46)) {
                            i7 = iO36;
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorO.getLong(i46));
                            i7 = iO36;
                        }
                        Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                        if (numValueOf == null) {
                            iO35 = i46;
                            boolValueOf = null;
                        } else {
                            iO35 = i46;
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        arrayList2.add(new jp8(j2, j3, j4, j5, j6, j7, string7, bp8VarT, ls8VarB, j8, string8, string, jj7VarB, i20, z3, i24, j9, z, j10, string2, string3, j11, j12, iA, j13, i33, i35, i37, j14, i40, i42, j15, listA, yr8VarC, lValueOf, boolValueOf));
                        iO36 = i7;
                        iO = i18;
                        i15 = i6;
                        iO34 = i5;
                    }
                    cursorO.close();
                    pecVar.m();
                    arrayList = arrayList2;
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
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            cw8 cw8VarD2 = necVar2.d();
            cw8VarD2.getClass();
            necVar = necVar2;
            pec pecVarA2 = pec.a(2, "SELECT * FROM messages WHERE chat_id = ? AND delayed_attrs_time_to_fire IS NOT NULL AND delayed_attrs_notify_sender IS NOT NULL ORDER BY delayed_attrs_time_to_fire DESC LIMIT ?");
            pecVarA2.j(1, j);
            pecVarA2.j(2, -1);
            aec aecVar2 = cw8VarD2.a;
            aecVar2.b();
            Cursor cursorO2 = aecVar2.o(pecVarA2, null);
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
                pecVar2 = pecVarA2;
                try {
                    int iO50 = gp0.o(cursorO2, "media_type");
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
                    int i47 = iO49;
                    arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        long j16 = cursorO2.getLong(iO37);
                        long j17 = cursorO2.getLong(iO38);
                        long j18 = cursorO2.getLong(iO39);
                        long j19 = cursorO2.getLong(iO40);
                        long j20 = cursorO2.getLong(iO41);
                        long j21 = cursorO2.getLong(iO42);
                        String string9 = cursorO2.isNull(iO43) ? null : cursorO2.getString(iO43);
                        int i48 = cursorO2.getInt(iO44);
                        cw8VarD2.a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT2 = s59.t(i48);
                        int i49 = cursorO2.getInt(iO45);
                        cw8VarD2.a().getClass();
                        ls8 ls8VarB2 = p29.b(i49);
                        long j22 = cursorO2.getLong(iO46);
                        String string10 = cursorO2.isNull(iO47) ? null : cursorO2.getString(iO47);
                        if (cursorO2.isNull(iO48)) {
                            i8 = i47;
                            string4 = null;
                        } else {
                            string4 = cursorO2.getString(iO48);
                            i8 = i47;
                        }
                        byte[] blob5 = cursorO2.isNull(i8) ? null : cursorO2.getBlob(i8);
                        cw8VarD2.a().getClass();
                        jj7 jj7VarB2 = fu7.b(blob5);
                        int i50 = iO37;
                        int i51 = iO50;
                        int i52 = cursorO2.getInt(i51);
                        iO50 = i51;
                        int i53 = iO51;
                        int i54 = cursorO2.getInt(i53);
                        iO51 = i53;
                        int i55 = iO52;
                        boolean z4 = i54 != 0;
                        int i56 = cursorO2.getInt(i55);
                        iO52 = i55;
                        int i57 = iO53;
                        long j23 = cursorO2.getLong(i57);
                        iO53 = i57;
                        int i58 = iO54;
                        if (cursorO2.getInt(i58) != 0) {
                            iO54 = i58;
                            i9 = iO55;
                            z2 = true;
                        } else {
                            iO54 = i58;
                            i9 = iO55;
                            z2 = false;
                        }
                        long j24 = cursorO2.getLong(i9);
                        iO55 = i9;
                        int i59 = iO56;
                        if (cursorO2.isNull(i59)) {
                            iO56 = i59;
                            i10 = iO57;
                            string5 = null;
                        } else {
                            string5 = cursorO2.getString(i59);
                            iO56 = i59;
                            i10 = iO57;
                        }
                        if (cursorO2.isNull(i10)) {
                            iO57 = i10;
                            i11 = iO58;
                            string6 = null;
                        } else {
                            string6 = cursorO2.getString(i10);
                            iO57 = i10;
                            i11 = iO58;
                        }
                        long j25 = cursorO2.getLong(i11);
                        iO58 = i11;
                        int i60 = iO59;
                        long j26 = cursorO2.getLong(i60);
                        iO59 = i60;
                        int i61 = iO60;
                        int i62 = cursorO2.getInt(i61);
                        cw8VarD2.a().getClass();
                        int iA2 = us8.a(i62);
                        iO60 = i61;
                        int i63 = iO61;
                        long j27 = cursorO2.getLong(i63);
                        iO61 = i63;
                        int i64 = iO62;
                        int i65 = cursorO2.getInt(i64);
                        iO62 = i64;
                        int i66 = iO63;
                        int i67 = cursorO2.getInt(i66);
                        iO63 = i66;
                        int i68 = iO64;
                        int i69 = cursorO2.getInt(i68);
                        iO64 = i68;
                        int i70 = iO65;
                        long j28 = cursorO2.getLong(i70);
                        iO65 = i70;
                        int i71 = iO66;
                        int i72 = cursorO2.getInt(i71);
                        iO66 = i71;
                        int i73 = iO67;
                        int i74 = cursorO2.getInt(i73);
                        iO67 = i73;
                        int i75 = iO68;
                        long j29 = cursorO2.getLong(i75);
                        iO68 = i75;
                        int i76 = iO69;
                        byte[] blob6 = cursorO2.isNull(i76) ? null : cursorO2.getBlob(i76);
                        cw8VarD2.a().getClass();
                        List listA2 = p29.a(blob6);
                        iO69 = i76;
                        int i77 = iO70;
                        if (cursorO2.isNull(i77)) {
                            i12 = i77;
                            i13 = iO38;
                            blob2 = null;
                        } else {
                            i12 = i77;
                            blob2 = cursorO2.getBlob(i77);
                            i13 = iO38;
                        }
                        yr8 yr8VarC2 = cw8VarD2.a().c(blob2);
                        int i78 = iO71;
                        if (cursorO2.isNull(i78)) {
                            i14 = iO72;
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(cursorO2.getLong(i78));
                            i14 = iO72;
                        }
                        Integer numValueOf2 = cursorO2.isNull(i14) ? null : Integer.valueOf(cursorO2.getInt(i14));
                        if (numValueOf2 == null) {
                            iO71 = i78;
                            boolValueOf2 = null;
                        } else {
                            iO71 = i78;
                            boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                        }
                        arrayList.add(new jp8(j16, j17, j18, j19, j20, j21, string9, bp8VarT2, ls8VarB2, j22, string10, string4, jj7VarB2, i52, z4, i56, j23, z2, j24, string5, string6, j25, j26, iA2, j27, i65, i67, i69, j28, i72, i74, j29, listA2, yr8VarC2, lValueOf2, boolValueOf2));
                        iO72 = i14;
                        iO38 = i13;
                        iO37 = i50;
                        iO70 = i12;
                        i47 = i8;
                    }
                    cursorO2.close();
                    pecVar2.m();
                } catch (Throwable th3) {
                    th = th3;
                    cursorO2.close();
                    pecVar2.m();
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
                pecVar2 = pecVarA2;
            }
        }
        ArrayList arrayList3 = new ArrayList(q23.H(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(necVar.b((jp8) it.next()));
        }
        return arrayList3;
    }

    public final vo8 j(long j, long j2) {
        nec necVar = ((hz3) this.a).c;
        jp8 jp8VarB = necVar.d().b(j, j2);
        if (jp8VarB != null) {
            return necVar.b(jp8VarB);
        }
        return null;
    }

    public final ArrayList k(long j, Collection collection) throws Throwable {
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
        String string;
        int i;
        int i2;
        boolean z;
        String string2;
        int i3;
        String string3;
        int i4;
        int i5;
        byte[] blob;
        int i6;
        Long lValueOf;
        int i7;
        Boolean boolValueOf;
        nec necVar = ((hz3) this.a).c;
        cw8 cw8VarD = necVar.d();
        List<Long> listS0 = o23.s0(collection);
        cw8VarD.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM messages WHERE chat_id = ? AND server_id in (");
        int size = listS0.size();
        a06.e(sb, size);
        sb.append(")");
        pec pecVarA = pec.a(size + 1, sb.toString());
        pecVarA.j(1, j);
        int i8 = 2;
        for (Long l : listS0) {
            if (l == null) {
                pecVarA.W(i8);
            } else {
                pecVarA.j(i8, l.longValue());
            }
            i8++;
        }
        aec aecVar = cw8VarD.a;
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
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO14 = gp0.o(cursorO, "media_type");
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
            int i9 = iO13;
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j2 = cursorO.getLong(iO);
                long j3 = cursorO.getLong(iO2);
                long j4 = cursorO.getLong(iO3);
                long j5 = cursorO.getLong(iO4);
                long j6 = cursorO.getLong(iO5);
                long j7 = cursorO.getLong(iO6);
                String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i10 = cursorO.getInt(iO8);
                cw8VarD.a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i10);
                int i11 = cursorO.getInt(iO9);
                cw8VarD.a().getClass();
                ls8 ls8VarB = p29.b(i11);
                long j8 = cursorO.getLong(iO10);
                String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                if (cursorO.isNull(iO12)) {
                    i = i9;
                    string = null;
                } else {
                    string = cursorO.getString(iO12);
                    i = i9;
                }
                byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                cw8VarD.a().getClass();
                jj7 jj7VarB = fu7.b(blob2);
                i9 = i;
                int i12 = iO14;
                int i13 = cursorO.getInt(i12);
                iO14 = i12;
                int i14 = iO15;
                int i15 = cursorO.getInt(i14);
                iO15 = i14;
                int i16 = iO16;
                boolean z2 = i15 != 0;
                int i17 = cursorO.getInt(i16);
                int i18 = iO17;
                long j9 = cursorO.getLong(i18);
                iO17 = i18;
                int i19 = iO18;
                if (cursorO.getInt(i19) != 0) {
                    iO18 = i19;
                    i2 = iO19;
                    z = true;
                } else {
                    iO18 = i19;
                    i2 = iO19;
                    z = false;
                }
                long j10 = cursorO.getLong(i2);
                iO19 = i2;
                int i20 = iO20;
                if (cursorO.isNull(i20)) {
                    iO20 = i20;
                    i3 = iO21;
                    string2 = null;
                } else {
                    string2 = cursorO.getString(i20);
                    iO20 = i20;
                    i3 = iO21;
                }
                if (cursorO.isNull(i3)) {
                    iO21 = i3;
                    i4 = iO22;
                    string3 = null;
                } else {
                    string3 = cursorO.getString(i3);
                    iO21 = i3;
                    i4 = iO22;
                }
                long j11 = cursorO.getLong(i4);
                iO22 = i4;
                int i21 = iO23;
                long j12 = cursorO.getLong(i21);
                iO23 = i21;
                int i22 = iO24;
                int i23 = cursorO.getInt(i22);
                cw8VarD.a().getClass();
                int iA = us8.a(i23);
                iO24 = i22;
                int i24 = iO25;
                long j13 = cursorO.getLong(i24);
                iO25 = i24;
                int i25 = iO26;
                int i26 = cursorO.getInt(i25);
                iO26 = i25;
                int i27 = iO27;
                int i28 = cursorO.getInt(i27);
                iO27 = i27;
                int i29 = iO28;
                int i30 = cursorO.getInt(i29);
                iO28 = i29;
                int i31 = iO29;
                long j14 = cursorO.getLong(i31);
                iO29 = i31;
                int i32 = iO30;
                int i33 = cursorO.getInt(i32);
                iO30 = i32;
                int i34 = iO31;
                int i35 = cursorO.getInt(i34);
                iO31 = i34;
                int i36 = iO32;
                long j15 = cursorO.getLong(i36);
                iO32 = i36;
                int i37 = iO33;
                byte[] blob3 = cursorO.isNull(i37) ? null : cursorO.getBlob(i37);
                cw8VarD.a().getClass();
                List listA = p29.a(blob3);
                iO33 = i37;
                int i38 = iO34;
                if (cursorO.isNull(i38)) {
                    i5 = i38;
                    i6 = iO11;
                    blob = null;
                } else {
                    i5 = i38;
                    blob = cursorO.getBlob(i38);
                    i6 = iO11;
                }
                yr8 yr8VarC = cw8VarD.a().c(blob);
                int i39 = iO35;
                if (cursorO.isNull(i39)) {
                    i7 = iO36;
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorO.getLong(i39));
                    i7 = iO36;
                }
                Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                if (numValueOf == null) {
                    iO35 = i39;
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    iO35 = i39;
                }
                arrayList.add(new jp8(j2, j3, j4, j5, j6, j7, string4, bp8VarT, ls8VarB, j8, string5, string, jj7VarB, i13, z2, i17, j9, z, j10, string2, string3, j11, j12, iA, j13, i26, i28, i30, j14, i33, i35, j15, listA, yr8VarC, lValueOf, boolValueOf));
                iO36 = i7;
                iO11 = i6;
                iO16 = i16;
                iO34 = i5;
            }
            cursorO.close();
            pecVar.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(necVar.b((jp8) it.next()));
            }
            return arrayList2;
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    public final yr l(ArrayList arrayList) throws Throwable {
        nec necVar = ((hz3) this.a).c;
        necVar.getClass();
        es esVar = new es(2, arrayList);
        pfa.c(200, 200);
        xi5 xi5VarP = myc.P(new vqe(new yjd(esVar, 200, 200), new e98(28, necVar)), x51.x0);
        yr yrVar = new yr(0);
        rg5 rg5Var = new rg5(xi5VarP);
        while (rg5Var.hasNext()) {
            vo8 vo8VarB = necVar.b((jp8) rg5Var.next());
            yrVar.put(Long.valueOf(vo8VarB.b), vo8VarB);
        }
        return yrVar;
    }

    public final ArrayList m(long j, long j2) {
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
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        int i3;
        int i4;
        byte[] blob;
        int i5;
        Long lValueOf;
        int i6;
        Boolean boolValueOf;
        rp8 rp8Var = (rp8) this.g.get();
        nec necVar = ((hz3) this.a).c;
        cw8 cw8VarD = necVar.d();
        Set setSingleton = Collections.singleton(8);
        cw8VarD.getClass();
        StringBuilder sbL = hr1.l("SELECT * FROM messages WHERE media_type in (");
        int size = setSingleton.size();
        a06.e(sbL, size);
        sbL.append(") AND time >= ");
        sbL.append("?");
        sbL.append(" AND time <= ");
        sbL.append("?");
        sbL.append(" AND inserted_from_msg_link = 0 AND status <> ");
        sbL.append("?");
        sbL.append(" ORDER BY time DESC LIMIT ");
        sbL.append("?");
        int i7 = size + 4;
        pec pecVarA = pec.a(i7, sbL.toString());
        Iterator it = setSingleton.iterator();
        int i8 = 1;
        while (it.hasNext()) {
            if (((Integer) it.next()) == null) {
                pecVarA.W(i8);
            } else {
                pecVarA.j(i8, r9.intValue());
            }
            i8++;
        }
        pecVarA.j(size + 1, j);
        pecVarA.j(size + 2, j2);
        cw8VarD.a().getClass();
        pecVarA.j(size + 3, 10);
        pecVarA.j(i7, 100);
        aec aecVar = cw8VarD.a;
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
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO14 = gp0.o(cursorO, "media_type");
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
            int i9 = iO13;
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j3 = cursorO.getLong(iO);
                long j4 = cursorO.getLong(iO2);
                long j5 = cursorO.getLong(iO3);
                long j6 = cursorO.getLong(iO4);
                long j7 = cursorO.getLong(iO5);
                long j8 = cursorO.getLong(iO6);
                String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i10 = cursorO.getInt(iO8);
                cw8VarD.a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i10);
                int i11 = cursorO.getInt(iO9);
                cw8VarD.a().getClass();
                ls8 ls8VarB = p29.b(i11);
                long j9 = cursorO.getLong(iO10);
                String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                if (cursorO.isNull(iO12)) {
                    i = i9;
                    string = null;
                } else {
                    string = cursorO.getString(iO12);
                    i = i9;
                }
                byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                cw8VarD.a().getClass();
                jj7 jj7VarB = fu7.b(blob2);
                i9 = i;
                int i12 = iO14;
                int i13 = cursorO.getInt(i12);
                iO14 = i12;
                int i14 = iO15;
                iO15 = i14;
                boolean z = cursorO.getInt(i14) != 0;
                int i15 = iO16;
                int i16 = cursorO.getInt(i15);
                iO16 = i15;
                int i17 = iO17;
                long j10 = cursorO.getLong(i17);
                iO17 = i17;
                int i18 = iO18;
                boolean z2 = cursorO.getInt(i18) != 0;
                int i19 = iO19;
                long j11 = cursorO.getLong(i19);
                int i20 = iO20;
                if (cursorO.isNull(i20)) {
                    iO20 = i20;
                    i2 = iO21;
                    string2 = null;
                } else {
                    string2 = cursorO.getString(i20);
                    iO20 = i20;
                    i2 = iO21;
                }
                if (cursorO.isNull(i2)) {
                    iO21 = i2;
                    i3 = iO22;
                    string3 = null;
                } else {
                    string3 = cursorO.getString(i2);
                    iO21 = i2;
                    i3 = iO22;
                }
                long j12 = cursorO.getLong(i3);
                iO22 = i3;
                int i21 = iO23;
                long j13 = cursorO.getLong(i21);
                iO23 = i21;
                int i22 = iO24;
                int i23 = cursorO.getInt(i22);
                cw8VarD.a().getClass();
                int iA = us8.a(i23);
                iO24 = i22;
                int i24 = iO25;
                long j14 = cursorO.getLong(i24);
                iO25 = i24;
                int i25 = iO26;
                int i26 = cursorO.getInt(i25);
                iO26 = i25;
                int i27 = iO27;
                int i28 = cursorO.getInt(i27);
                iO27 = i27;
                int i29 = iO28;
                int i30 = cursorO.getInt(i29);
                iO28 = i29;
                int i31 = iO29;
                long j15 = cursorO.getLong(i31);
                iO29 = i31;
                int i32 = iO30;
                int i33 = cursorO.getInt(i32);
                iO30 = i32;
                int i34 = iO31;
                int i35 = cursorO.getInt(i34);
                iO31 = i34;
                int i36 = iO32;
                long j16 = cursorO.getLong(i36);
                iO32 = i36;
                int i37 = iO33;
                byte[] blob3 = cursorO.isNull(i37) ? null : cursorO.getBlob(i37);
                cw8VarD.a().getClass();
                List listA = p29.a(blob3);
                iO33 = i37;
                int i38 = iO34;
                if (cursorO.isNull(i38)) {
                    i4 = i38;
                    i5 = iO12;
                    blob = null;
                } else {
                    i4 = i38;
                    blob = cursorO.getBlob(i38);
                    i5 = iO12;
                }
                yr8 yr8VarC = cw8VarD.a().c(blob);
                int i39 = iO35;
                if (cursorO.isNull(i39)) {
                    i6 = iO36;
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorO.getLong(i39));
                    i6 = iO36;
                }
                Integer numValueOf = cursorO.isNull(i6) ? null : Integer.valueOf(cursorO.getInt(i6));
                if (numValueOf == null) {
                    iO35 = i39;
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    iO35 = i39;
                }
                arrayList.add(new jp8(j3, j4, j5, j6, j7, j8, string4, bp8VarT, ls8VarB, j9, string5, string, jj7VarB, i13, z, i16, j10, z2, j11, string2, string3, j12, j13, iA, j14, i26, i28, i30, j15, i33, i35, j16, listA, yr8VarC, lValueOf, boolValueOf));
                iO36 = i6;
                iO18 = i18;
                iO12 = i5;
                iO19 = i19;
                iO34 = i4;
            }
            cursorO.close();
            pecVar.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(necVar.b((jp8) it2.next()));
            }
            return rp8Var.b(arrayList2);
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    public final ArrayList n(long j, long j2, long j3, boolean z, md4 md4Var) throws Throwable {
        nec necVar;
        ArrayList arrayListD;
        pec pecVar;
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        int i3;
        int i4;
        byte[] blob;
        int i5;
        Long lValueOf;
        int i6;
        Boolean boolValueOf;
        pec pecVar2;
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
        String string4;
        int i7;
        String string5;
        int i8;
        String string6;
        int i9;
        int i10;
        byte[] blob2;
        int i11;
        Long lValueOf2;
        int i12;
        Boolean boolValueOf2;
        StringBuilder sbK = hr1.k(j, "selectFromTo chatId = ", "; timeFrom = ");
        sbK.append(j2);
        hr1.s(sbK, "; timeTo = ", j3, "; backwards = ");
        sbK.append(z);
        udd.q("to8", sbK.toString());
        nec necVar2 = ((hz3) this.a).c;
        necVar2.getClass();
        int iOrdinal = md4Var.ordinal();
        if (iOrdinal == 0) {
            necVar = necVar2;
            arrayListD = necVar.d().d(j, j2, z, j3);
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            cw8 cw8VarD = necVar2.d();
            aec aecVar = cw8VarD.a;
            necVar = necVar2;
            if (z) {
                pec pecVarA = pec.a(5, "SELECT * FROM messages WHERE chat_id = ? AND delayed_attrs_time_to_fire >= ? AND delayed_attrs_time_to_fire <= ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NOT NULL AND delayed_attrs_notify_sender IS NOT NULL ORDER BY delayed_attrs_time_to_fire ASC LIMIT ?");
                pecVarA.j(1, j);
                pecVarA.j(2, j2);
                us8.n(pecVarA, 3, j3, cw8VarD);
                pecVarA.j(4, 10);
                pecVarA.j(5, 40);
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
                    pecVar2 = pecVarA;
                } catch (Throwable th) {
                    th = th;
                    pecVar2 = pecVarA;
                }
                try {
                    int iO14 = gp0.o(cursorO, "media_type");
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
                    int i13 = iO13;
                    arrayListD = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        long j4 = cursorO.getLong(iO);
                        long j5 = cursorO.getLong(iO2);
                        long j6 = cursorO.getLong(iO3);
                        long j7 = cursorO.getLong(iO4);
                        long j8 = cursorO.getLong(iO5);
                        long j9 = cursorO.getLong(iO6);
                        String string7 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                        int i14 = cursorO.getInt(iO8);
                        cw8VarD.a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT = s59.t(i14);
                        int i15 = cursorO.getInt(iO9);
                        cw8VarD.a().getClass();
                        ls8 ls8VarB = p29.b(i15);
                        long j10 = cursorO.getLong(iO10);
                        String string8 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                        if (cursorO.isNull(iO12)) {
                            i7 = i13;
                            string4 = null;
                        } else {
                            string4 = cursorO.getString(iO12);
                            i7 = i13;
                        }
                        byte[] blob3 = cursorO.isNull(i7) ? null : cursorO.getBlob(i7);
                        cw8VarD.a().getClass();
                        jj7 jj7VarB = fu7.b(blob3);
                        int i16 = iO;
                        int i17 = iO14;
                        int i18 = cursorO.getInt(i17);
                        iO14 = i17;
                        int i19 = iO15;
                        iO15 = i19;
                        boolean z2 = cursorO.getInt(i19) != 0;
                        int i20 = iO16;
                        int i21 = cursorO.getInt(i20);
                        iO16 = i20;
                        int i22 = iO17;
                        long j11 = cursorO.getLong(i22);
                        iO17 = i22;
                        int i23 = iO18;
                        iO18 = i23;
                        boolean z3 = cursorO.getInt(i23) != 0;
                        int i24 = iO19;
                        long j12 = cursorO.getLong(i24);
                        iO19 = i24;
                        int i25 = iO20;
                        if (cursorO.isNull(i25)) {
                            iO20 = i25;
                            i8 = iO21;
                            string5 = null;
                        } else {
                            string5 = cursorO.getString(i25);
                            iO20 = i25;
                            i8 = iO21;
                        }
                        if (cursorO.isNull(i8)) {
                            iO21 = i8;
                            i9 = iO22;
                            string6 = null;
                        } else {
                            string6 = cursorO.getString(i8);
                            iO21 = i8;
                            i9 = iO22;
                        }
                        long j13 = cursorO.getLong(i9);
                        iO22 = i9;
                        int i26 = iO23;
                        long j14 = cursorO.getLong(i26);
                        iO23 = i26;
                        int i27 = iO24;
                        int i28 = cursorO.getInt(i27);
                        cw8VarD.a().getClass();
                        int iA = us8.a(i28);
                        iO24 = i27;
                        int i29 = iO25;
                        long j15 = cursorO.getLong(i29);
                        iO25 = i29;
                        int i30 = iO26;
                        int i31 = cursorO.getInt(i30);
                        iO26 = i30;
                        int i32 = iO27;
                        int i33 = cursorO.getInt(i32);
                        iO27 = i32;
                        int i34 = iO28;
                        int i35 = cursorO.getInt(i34);
                        iO28 = i34;
                        int i36 = iO29;
                        long j16 = cursorO.getLong(i36);
                        iO29 = i36;
                        int i37 = iO30;
                        int i38 = cursorO.getInt(i37);
                        iO30 = i37;
                        int i39 = iO31;
                        int i40 = cursorO.getInt(i39);
                        iO31 = i39;
                        int i41 = iO32;
                        long j17 = cursorO.getLong(i41);
                        iO32 = i41;
                        int i42 = iO33;
                        byte[] blob4 = cursorO.isNull(i42) ? null : cursorO.getBlob(i42);
                        cw8VarD.a().getClass();
                        List listA = p29.a(blob4);
                        iO33 = i42;
                        int i43 = iO34;
                        if (cursorO.isNull(i43)) {
                            i10 = i43;
                            i11 = iO2;
                            blob2 = null;
                        } else {
                            i10 = i43;
                            blob2 = cursorO.getBlob(i43);
                            i11 = iO2;
                        }
                        yr8 yr8VarC = cw8VarD.a().c(blob2);
                        int i44 = iO35;
                        if (cursorO.isNull(i44)) {
                            i12 = iO36;
                            lValueOf2 = null;
                        } else {
                            lValueOf2 = Long.valueOf(cursorO.getLong(i44));
                            i12 = iO36;
                        }
                        Integer numValueOf = cursorO.isNull(i12) ? null : Integer.valueOf(cursorO.getInt(i12));
                        if (numValueOf == null) {
                            iO35 = i44;
                            boolValueOf2 = null;
                        } else {
                            iO35 = i44;
                            boolValueOf2 = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        arrayListD.add(new jp8(j4, j5, j6, j7, j8, j9, string7, bp8VarT, ls8VarB, j10, string8, string4, jj7VarB, i18, z2, i21, j11, z3, j12, string5, string6, j13, j14, iA, j15, i31, i33, i35, j16, i38, i40, j17, listA, yr8VarC, lValueOf2, boolValueOf2));
                        iO36 = i12;
                        iO2 = i11;
                        iO = i16;
                        iO34 = i10;
                        i13 = i7;
                    }
                    cursorO.close();
                    pecVar2.m();
                } catch (Throwable th2) {
                    th = th2;
                    cursorO.close();
                    pecVar2.m();
                    throw th;
                }
            } else {
                pec pecVarA2 = pec.a(5, "SELECT * FROM messages WHERE chat_id = ? AND delayed_attrs_time_to_fire >= ? AND delayed_attrs_time_to_fire <= ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NOT NULL AND delayed_attrs_notify_sender IS NOT NULL ORDER BY delayed_attrs_time_to_fire DESC LIMIT ?");
                pecVarA2.j(1, j);
                pecVarA2.j(2, j2);
                us8.n(pecVarA2, 3, j3, cw8VarD);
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
                    pecVar = pecVarA2;
                    try {
                        int iO50 = gp0.o(cursorO2, "media_type");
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
                        int i45 = iO49;
                        arrayListD = new ArrayList(cursorO2.getCount());
                        while (cursorO2.moveToNext()) {
                            long j18 = cursorO2.getLong(iO37);
                            long j19 = cursorO2.getLong(iO38);
                            long j20 = cursorO2.getLong(iO39);
                            long j21 = cursorO2.getLong(iO40);
                            long j22 = cursorO2.getLong(iO41);
                            long j23 = cursorO2.getLong(iO42);
                            String string9 = cursorO2.isNull(iO43) ? null : cursorO2.getString(iO43);
                            int i46 = cursorO2.getInt(iO44);
                            cw8VarD.a().getClass();
                            bp8.b.getClass();
                            bp8 bp8VarT2 = s59.t(i46);
                            int i47 = cursorO2.getInt(iO45);
                            cw8VarD.a().getClass();
                            ls8 ls8VarB2 = p29.b(i47);
                            long j24 = cursorO2.getLong(iO46);
                            String string10 = cursorO2.isNull(iO47) ? null : cursorO2.getString(iO47);
                            if (cursorO2.isNull(iO48)) {
                                i = i45;
                                string = null;
                            } else {
                                string = cursorO2.getString(iO48);
                                i = i45;
                            }
                            byte[] blob5 = cursorO2.isNull(i) ? null : cursorO2.getBlob(i);
                            cw8VarD.a().getClass();
                            jj7 jj7VarB2 = fu7.b(blob5);
                            int i48 = iO48;
                            int i49 = iO50;
                            int i50 = cursorO2.getInt(i49);
                            iO50 = i49;
                            int i51 = iO51;
                            iO51 = i51;
                            boolean z4 = cursorO2.getInt(i51) != 0;
                            int i52 = iO52;
                            int i53 = cursorO2.getInt(i52);
                            iO52 = i52;
                            int i54 = iO53;
                            long j25 = cursorO2.getLong(i54);
                            iO53 = i54;
                            int i55 = iO54;
                            iO54 = i55;
                            boolean z5 = cursorO2.getInt(i55) != 0;
                            int i56 = iO55;
                            long j26 = cursorO2.getLong(i56);
                            iO55 = i56;
                            int i57 = iO56;
                            if (cursorO2.isNull(i57)) {
                                iO56 = i57;
                                i2 = iO57;
                                string2 = null;
                            } else {
                                string2 = cursorO2.getString(i57);
                                iO56 = i57;
                                i2 = iO57;
                            }
                            if (cursorO2.isNull(i2)) {
                                iO57 = i2;
                                i3 = iO58;
                                string3 = null;
                            } else {
                                string3 = cursorO2.getString(i2);
                                iO57 = i2;
                                i3 = iO58;
                            }
                            long j27 = cursorO2.getLong(i3);
                            iO58 = i3;
                            int i58 = iO59;
                            long j28 = cursorO2.getLong(i58);
                            iO59 = i58;
                            int i59 = iO60;
                            int i60 = cursorO2.getInt(i59);
                            cw8VarD.a().getClass();
                            int iA2 = us8.a(i60);
                            iO60 = i59;
                            int i61 = iO61;
                            long j29 = cursorO2.getLong(i61);
                            iO61 = i61;
                            int i62 = iO62;
                            int i63 = cursorO2.getInt(i62);
                            iO62 = i62;
                            int i64 = iO63;
                            int i65 = cursorO2.getInt(i64);
                            iO63 = i64;
                            int i66 = iO64;
                            int i67 = cursorO2.getInt(i66);
                            iO64 = i66;
                            int i68 = iO65;
                            long j30 = cursorO2.getLong(i68);
                            iO65 = i68;
                            int i69 = iO66;
                            int i70 = cursorO2.getInt(i69);
                            iO66 = i69;
                            int i71 = iO67;
                            int i72 = cursorO2.getInt(i71);
                            iO67 = i71;
                            int i73 = iO68;
                            long j31 = cursorO2.getLong(i73);
                            iO68 = i73;
                            int i74 = iO69;
                            byte[] blob6 = cursorO2.isNull(i74) ? null : cursorO2.getBlob(i74);
                            cw8VarD.a().getClass();
                            List listA2 = p29.a(blob6);
                            iO69 = i74;
                            int i75 = iO70;
                            if (cursorO2.isNull(i75)) {
                                i4 = i75;
                                i5 = i;
                                blob = null;
                            } else {
                                i4 = i75;
                                blob = cursorO2.getBlob(i75);
                                i5 = i;
                            }
                            yr8 yr8VarC2 = cw8VarD.a().c(blob);
                            int i76 = iO71;
                            if (cursorO2.isNull(i76)) {
                                i6 = iO72;
                                lValueOf = null;
                            } else {
                                lValueOf = Long.valueOf(cursorO2.getLong(i76));
                                i6 = iO72;
                            }
                            Integer numValueOf2 = cursorO2.isNull(i6) ? null : Integer.valueOf(cursorO2.getInt(i6));
                            if (numValueOf2 == null) {
                                iO71 = i76;
                                boolValueOf = null;
                            } else {
                                iO71 = i76;
                                boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                            }
                            arrayListD.add(new jp8(j18, j19, j20, j21, j22, j23, string9, bp8VarT2, ls8VarB2, j24, string10, string, jj7VarB2, i50, z4, i53, j25, z5, j26, string2, string3, j27, j28, iA2, j29, i63, i65, i67, j30, i70, i72, j31, listA2, yr8VarC2, lValueOf, boolValueOf));
                            iO72 = i6;
                            iO48 = i48;
                            i45 = i5;
                            iO70 = i4;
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
        }
        ArrayList arrayList = new ArrayList(q23.H(arrayListD, 10));
        Iterator it = arrayListD.iterator();
        while (it.hasNext()) {
            arrayList.add(necVar.b((jp8) it.next()));
        }
        if (z) {
            Collections.reverse(arrayList);
        }
        return arrayList;
    }

    public final vo8 o(long j) throws Throwable {
        pec pecVar;
        String string;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        String string2;
        int i4;
        String string3;
        int i5;
        int i6;
        byte[] blob;
        int i7;
        Long lValueOf;
        int i8;
        Boolean boolValueOf;
        nec necVar = ((hz3) this.a).c;
        cw8 cw8VarD = necVar.d();
        cw8VarD.getClass();
        pec pecVarA = pec.a(3, "SELECT * FROM messages WHERE chat_id = ? AND server_id > 0 AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NULL AND delayed_attrs_notify_sender IS NULL ORDER BY time DESC LIMIT ?");
        us8.n(pecVarA, 1, j, cw8VarD);
        pecVarA.j(2, 10);
        pecVarA.j(3, 1);
        aec aecVar = cw8VarD.a;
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
            pecVar = pecVarA;
            try {
                int iO14 = gp0.o(cursorO, "media_type");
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
                int i9 = iO13;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j2 = cursorO.getLong(iO);
                    long j3 = cursorO.getLong(iO2);
                    long j4 = cursorO.getLong(iO3);
                    long j5 = cursorO.getLong(iO4);
                    long j6 = cursorO.getLong(iO5);
                    long j7 = cursorO.getLong(iO6);
                    String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i10 = cursorO.getInt(iO8);
                    cw8VarD.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i10);
                    int i11 = cursorO.getInt(iO9);
                    cw8VarD.a().getClass();
                    ls8 ls8VarB = p29.b(i11);
                    long j8 = cursorO.getLong(iO10);
                    String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i9;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i9;
                    }
                    byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8VarD.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    i9 = i;
                    int i12 = iO14;
                    int i13 = cursorO.getInt(i12);
                    iO14 = i12;
                    int i14 = iO15;
                    if (cursorO.getInt(i14) != 0) {
                        iO15 = i14;
                        i2 = iO16;
                        z = true;
                    } else {
                        iO15 = i14;
                        i2 = iO16;
                        z = false;
                    }
                    int i15 = cursorO.getInt(i2);
                    iO16 = i2;
                    int i16 = iO17;
                    long j9 = cursorO.getLong(i16);
                    iO17 = i16;
                    int i17 = iO18;
                    if (cursorO.getInt(i17) != 0) {
                        iO18 = i17;
                        i3 = iO19;
                        z2 = true;
                    } else {
                        iO18 = i17;
                        i3 = iO19;
                        z2 = false;
                    }
                    long j10 = cursorO.getLong(i3);
                    iO19 = i3;
                    int i18 = iO20;
                    if (cursorO.isNull(i18)) {
                        iO20 = i18;
                        i4 = iO21;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i18);
                        iO20 = i18;
                        i4 = iO21;
                    }
                    if (cursorO.isNull(i4)) {
                        iO21 = i4;
                        i5 = iO22;
                        string3 = null;
                    } else {
                        string3 = cursorO.getString(i4);
                        iO21 = i4;
                        i5 = iO22;
                    }
                    long j11 = cursorO.getLong(i5);
                    iO22 = i5;
                    int i19 = iO23;
                    long j12 = cursorO.getLong(i19);
                    iO23 = i19;
                    int i20 = iO24;
                    int i21 = cursorO.getInt(i20);
                    cw8VarD.a().getClass();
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
                    cw8VarD.a().getClass();
                    List listA = p29.a(blob3);
                    iO33 = i35;
                    int i36 = iO34;
                    if (cursorO.isNull(i36)) {
                        i6 = i36;
                        i7 = iO11;
                        blob = null;
                    } else {
                        i6 = i36;
                        blob = cursorO.getBlob(i36);
                        i7 = iO11;
                    }
                    yr8 yr8VarC = cw8VarD.a().c(blob);
                    int i37 = iO35;
                    if (cursorO.isNull(i37)) {
                        i8 = iO36;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i37));
                        i8 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i8) ? null : Integer.valueOf(cursorO.getInt(i8));
                    if (numValueOf == null) {
                        iO35 = i37;
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i37;
                    }
                    arrayList.add(new jp8(j2, j3, j4, j5, j6, j7, string4, bp8VarT, ls8VarB, j8, string5, string, jj7VarB, i13, z, i15, j9, z2, j10, string2, string3, j11, j12, iA, j13, i24, i26, i28, j14, i31, i33, j15, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i8;
                    iO11 = i7;
                    iO34 = i6;
                }
                cursorO.close();
                pecVar.m();
                jp8 jp8Var = (jp8) o23.X(arrayList);
                if (jp8Var != null) {
                    return necVar.b(jp8Var);
                }
                return null;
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

    public final vo8 p(long j, md4 md4Var) throws Throwable {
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
        nec necVar;
        int iO13;
        ArrayList arrayListJ;
        String string;
        int i;
        int i2;
        boolean z;
        String string2;
        int i3;
        String string3;
        int i4;
        int i5;
        byte[] blob;
        int i6;
        Long lValueOf;
        int i7;
        Boolean boolValueOf;
        nec necVar2 = ((hz3) this.a).c;
        necVar2.getClass();
        int iOrdinal = md4Var.ordinal();
        if (iOrdinal == 0) {
            cw8 cw8VarD = necVar2.d();
            cw8VarD.getClass();
            pec pecVarA = pec.a(3, "SELECT * FROM messages WHERE chat_id = ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NULL AND delayed_attrs_notify_sender IS NULL ORDER BY time DESC LIMIT ?");
            us8.n(pecVarA, 1, j, cw8VarD);
            pecVarA.j(2, 10);
            pecVarA.j(3, 1L);
            aec aecVar = cw8VarD.a;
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
                necVar = necVar2;
                iO13 = gp0.o(cursorO, "attaches");
                pecVar = pecVarA;
            } catch (Throwable th) {
                th = th;
                pecVar = pecVarA;
            }
            try {
                int iO14 = gp0.o(cursorO, "media_type");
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
                int i8 = iO13;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j2 = cursorO.getLong(iO);
                    long j3 = cursorO.getLong(iO2);
                    long j4 = cursorO.getLong(iO3);
                    long j5 = cursorO.getLong(iO4);
                    long j6 = cursorO.getLong(iO5);
                    long j7 = cursorO.getLong(iO6);
                    String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i9 = cursorO.getInt(iO8);
                    cw8VarD.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i9);
                    int i10 = cursorO.getInt(iO9);
                    cw8VarD.a().getClass();
                    ls8 ls8VarB = p29.b(i10);
                    long j8 = cursorO.getLong(iO10);
                    String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i8;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i8;
                    }
                    byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8VarD.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    int i11 = iO;
                    int i12 = iO14;
                    int i13 = cursorO.getInt(i12);
                    iO14 = i12;
                    int i14 = iO15;
                    int i15 = cursorO.getInt(i14);
                    iO15 = i14;
                    int i16 = iO16;
                    boolean z2 = i15 != 0;
                    int i17 = cursorO.getInt(i16);
                    int i18 = iO17;
                    long j9 = cursorO.getLong(i18);
                    iO17 = i18;
                    int i19 = iO18;
                    if (cursorO.getInt(i19) != 0) {
                        iO18 = i19;
                        i2 = iO19;
                        z = true;
                    } else {
                        iO18 = i19;
                        i2 = iO19;
                        z = false;
                    }
                    long j10 = cursorO.getLong(i2);
                    iO19 = i2;
                    int i20 = iO20;
                    if (cursorO.isNull(i20)) {
                        iO20 = i20;
                        i3 = iO21;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i20);
                        iO20 = i20;
                        i3 = iO21;
                    }
                    if (cursorO.isNull(i3)) {
                        iO21 = i3;
                        i4 = iO22;
                        string3 = null;
                    } else {
                        string3 = cursorO.getString(i3);
                        iO21 = i3;
                        i4 = iO22;
                    }
                    long j11 = cursorO.getLong(i4);
                    iO22 = i4;
                    int i21 = iO23;
                    long j12 = cursorO.getLong(i21);
                    iO23 = i21;
                    int i22 = iO24;
                    int i23 = cursorO.getInt(i22);
                    cw8VarD.a().getClass();
                    int iA = us8.a(i23);
                    iO24 = i22;
                    int i24 = iO25;
                    long j13 = cursorO.getLong(i24);
                    iO25 = i24;
                    int i25 = iO26;
                    int i26 = cursorO.getInt(i25);
                    iO26 = i25;
                    int i27 = iO27;
                    int i28 = cursorO.getInt(i27);
                    iO27 = i27;
                    int i29 = iO28;
                    int i30 = cursorO.getInt(i29);
                    iO28 = i29;
                    int i31 = iO29;
                    long j14 = cursorO.getLong(i31);
                    iO29 = i31;
                    int i32 = iO30;
                    int i33 = cursorO.getInt(i32);
                    iO30 = i32;
                    int i34 = iO31;
                    int i35 = cursorO.getInt(i34);
                    iO31 = i34;
                    int i36 = iO32;
                    long j15 = cursorO.getLong(i36);
                    iO32 = i36;
                    int i37 = iO33;
                    byte[] blob3 = cursorO.isNull(i37) ? null : cursorO.getBlob(i37);
                    cw8VarD.a().getClass();
                    List listA = p29.a(blob3);
                    iO33 = i37;
                    int i38 = iO34;
                    if (cursorO.isNull(i38)) {
                        i5 = i38;
                        i6 = iO10;
                        blob = null;
                    } else {
                        i5 = i38;
                        blob = cursorO.getBlob(i38);
                        i6 = iO10;
                    }
                    yr8 yr8VarC = cw8VarD.a().c(blob);
                    int i39 = iO35;
                    if (cursorO.isNull(i39)) {
                        i7 = iO36;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i39));
                        i7 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                    if (numValueOf == null) {
                        iO35 = i39;
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i39;
                    }
                    arrayList.add(new jp8(j2, j3, j4, j5, j6, j7, string4, bp8VarT, ls8VarB, j8, string5, string, jj7VarB, i13, z2, i17, j9, z, j10, string2, string3, j11, j12, iA, j13, i26, i28, i30, j14, i33, i35, j15, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i7;
                    iO10 = i6;
                    iO = i11;
                    iO16 = i16;
                    iO34 = i5;
                    i8 = i;
                }
                cursorO.close();
                pecVar.m();
                arrayListJ = arrayList;
            } catch (Throwable th2) {
                th = th2;
                cursorO.close();
                pecVar.m();
                throw th;
            }
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            arrayListJ = cw8.j(necVar2.d(), j);
            necVar = necVar2;
        }
        ArrayList arrayList2 = new ArrayList(q23.H(arrayListJ, 10));
        Iterator it = arrayListJ.iterator();
        while (it.hasNext()) {
            arrayList2.add(necVar.b((jp8) it.next()));
        }
        return (vo8) o23.X(arrayList2);
    }

    public final vo8 q(long j) {
        nec necVar = ((hz3) this.a).c;
        jp8 jp8VarC = necVar.d().c(j);
        if (jp8VarC != null) {
            return necVar.b(jp8VarC);
        }
        return null;
    }

    public final vo8 r(long j, long j2) {
        nec necVar;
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
        ArrayList arrayList;
        String string;
        int i;
        int i2;
        boolean z;
        String string2;
        int i3;
        String string3;
        int i4;
        int i5;
        byte[] blob;
        int i6;
        Long lValueOf;
        int i7;
        Boolean boolValueOf;
        pec pecVar2;
        int iO14;
        int iO15;
        int iO16;
        int iO17;
        int iO18;
        int iO19;
        int iO20;
        int iO21;
        int iO22;
        int iO23;
        int iO24;
        int iO25;
        int iO26;
        String string4;
        int i8;
        int i9;
        boolean z2;
        String string5;
        int i10;
        String string6;
        int i11;
        int i12;
        byte[] blob2;
        int i13;
        Long lValueOf2;
        int i14;
        Boolean boolValueOf2;
        md4 md4Var = md4.REGULAR;
        nec necVar2 = ((hz3) this.a).c;
        necVar2.getClass();
        int iOrdinal = md4Var.ordinal();
        if (iOrdinal == 0) {
            necVar = necVar2;
            cw8 cw8VarD = necVar.d();
            cw8VarD.getClass();
            pec pecVarA = pec.a(4, "SELECT * FROM messages WHERE chat_id = ? AND time >= ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NULL AND delayed_attrs_notify_sender IS NULL ORDER BY time ASC LIMIT ?");
            pecVarA.j(1, j);
            us8.n(pecVarA, 2, j2, cw8VarD);
            pecVarA.j(3, 10);
            pecVarA.j(4, 1);
            aec aecVar = cw8VarD.a;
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
                pecVar = pecVarA;
            } catch (Throwable th) {
                th = th;
                pecVar = pecVarA;
            }
            try {
                int iO27 = gp0.o(cursorO, "media_type");
                int iO28 = gp0.o(cursorO, "detect_share");
                int iO29 = gp0.o(cursorO, "msg_link_type");
                int iO30 = gp0.o(cursorO, "msg_link_id");
                int iO31 = gp0.o(cursorO, "inserted_from_msg_link");
                int iO32 = gp0.o(cursorO, "msg_link_chat_id");
                int iO33 = gp0.o(cursorO, "msg_link_chat_name");
                int iO34 = gp0.o(cursorO, "msg_link_chat_link");
                int iO35 = gp0.o(cursorO, "msg_link_out_chat_id");
                int iO36 = gp0.o(cursorO, "msg_link_out_msg_id");
                int iO37 = gp0.o(cursorO, "type");
                int iO38 = gp0.o(cursorO, "chat_id");
                int iO39 = gp0.o(cursorO, "ttl");
                int iO40 = gp0.o(cursorO, "channel_views");
                int iO41 = gp0.o(cursorO, "channel_forwards");
                int iO42 = gp0.o(cursorO, "view_time");
                int iO43 = gp0.o(cursorO, "zoom");
                int iO44 = gp0.o(cursorO, "options");
                int iO45 = gp0.o(cursorO, "live_until");
                int iO46 = gp0.o(cursorO, "elements");
                int iO47 = gp0.o(cursorO, "reactions");
                int iO48 = gp0.o(cursorO, "delayed_attrs_time_to_fire");
                int iO49 = gp0.o(cursorO, "delayed_attrs_notify_sender");
                int i15 = iO13;
                arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j3 = cursorO.getLong(iO);
                    long j4 = cursorO.getLong(iO2);
                    long j5 = cursorO.getLong(iO3);
                    long j6 = cursorO.getLong(iO4);
                    long j7 = cursorO.getLong(iO5);
                    long j8 = cursorO.getLong(iO6);
                    String string7 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i16 = cursorO.getInt(iO8);
                    cw8VarD.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i16);
                    int i17 = cursorO.getInt(iO9);
                    cw8VarD.a().getClass();
                    ls8 ls8VarB = p29.b(i17);
                    long j9 = cursorO.getLong(iO10);
                    String string8 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i15;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i15;
                    }
                    byte[] blob3 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8VarD.a().getClass();
                    jj7 jj7VarB = fu7.b(blob3);
                    int i18 = iO;
                    int i19 = iO27;
                    int i20 = cursorO.getInt(i19);
                    iO27 = i19;
                    int i21 = iO28;
                    iO28 = i21;
                    boolean z3 = cursorO.getInt(i21) != 0;
                    int i22 = iO29;
                    int i23 = cursorO.getInt(i22);
                    iO29 = i22;
                    int i24 = iO30;
                    long j10 = cursorO.getLong(i24);
                    iO30 = i24;
                    int i25 = iO31;
                    if (cursorO.getInt(i25) != 0) {
                        iO31 = i25;
                        i2 = iO32;
                        z = true;
                    } else {
                        iO31 = i25;
                        i2 = iO32;
                        z = false;
                    }
                    long j11 = cursorO.getLong(i2);
                    iO32 = i2;
                    int i26 = iO33;
                    if (cursorO.isNull(i26)) {
                        iO33 = i26;
                        i3 = iO34;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i26);
                        iO33 = i26;
                        i3 = iO34;
                    }
                    if (cursorO.isNull(i3)) {
                        iO34 = i3;
                        i4 = iO35;
                        string3 = null;
                    } else {
                        string3 = cursorO.getString(i3);
                        iO34 = i3;
                        i4 = iO35;
                    }
                    long j12 = cursorO.getLong(i4);
                    iO35 = i4;
                    int i27 = iO36;
                    long j13 = cursorO.getLong(i27);
                    iO36 = i27;
                    int i28 = iO37;
                    int i29 = cursorO.getInt(i28);
                    cw8VarD.a().getClass();
                    int iA = us8.a(i29);
                    iO37 = i28;
                    int i30 = iO38;
                    long j14 = cursorO.getLong(i30);
                    iO38 = i30;
                    int i31 = iO39;
                    int i32 = cursorO.getInt(i31);
                    iO39 = i31;
                    int i33 = iO40;
                    int i34 = cursorO.getInt(i33);
                    iO40 = i33;
                    int i35 = iO41;
                    int i36 = cursorO.getInt(i35);
                    iO41 = i35;
                    int i37 = iO42;
                    long j15 = cursorO.getLong(i37);
                    iO42 = i37;
                    int i38 = iO43;
                    int i39 = cursorO.getInt(i38);
                    iO43 = i38;
                    int i40 = iO44;
                    int i41 = cursorO.getInt(i40);
                    iO44 = i40;
                    int i42 = iO45;
                    long j16 = cursorO.getLong(i42);
                    iO45 = i42;
                    int i43 = iO46;
                    byte[] blob4 = cursorO.isNull(i43) ? null : cursorO.getBlob(i43);
                    cw8VarD.a().getClass();
                    List listA = p29.a(blob4);
                    iO46 = i43;
                    int i44 = iO47;
                    if (cursorO.isNull(i44)) {
                        i5 = i44;
                        i6 = iO12;
                        blob = null;
                    } else {
                        i5 = i44;
                        blob = cursorO.getBlob(i44);
                        i6 = iO12;
                    }
                    yr8 yr8VarC = cw8VarD.a().c(blob);
                    int i45 = iO48;
                    if (cursorO.isNull(i45)) {
                        i7 = iO49;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i45));
                        i7 = iO49;
                    }
                    Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                    if (numValueOf == null) {
                        iO48 = i45;
                        boolValueOf = null;
                    } else {
                        iO48 = i45;
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    }
                    arrayList.add(new jp8(j3, j4, j5, j6, j7, j8, string7, bp8VarT, ls8VarB, j9, string8, string, jj7VarB, i20, z3, i23, j10, z, j11, string2, string3, j12, j13, iA, j14, i32, i34, i36, j15, i39, i41, j16, listA, yr8VarC, lValueOf, boolValueOf));
                    iO49 = i7;
                    iO12 = i6;
                    iO = i18;
                    iO47 = i5;
                    i15 = i;
                }
                cursorO.close();
                pecVar.m();
            } catch (Throwable th2) {
                th = th2;
                cursorO.close();
                pecVar.m();
                throw th;
            }
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            cw8 cw8VarD2 = necVar2.d();
            cw8VarD2.getClass();
            necVar = necVar2;
            pec pecVarA2 = pec.a(4, "SELECT * FROM messages WHERE chat_id = ? AND time >= ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NOT NULL AND delayed_attrs_notify_sender IS NOT NULL ORDER BY time ASC LIMIT ?");
            pecVarA2.j(1, j);
            us8.n(pecVarA2, 2, j2, cw8VarD2);
            pecVarA2.j(3, 10);
            pecVarA2.j(4, 1);
            aec aecVar2 = cw8VarD2.a;
            aecVar2.b();
            Cursor cursorO2 = aecVar2.o(pecVarA2, null);
            try {
                iO14 = gp0.o(cursorO2, "id");
                iO15 = gp0.o(cursorO2, "server_id");
                iO16 = gp0.o(cursorO2, "time");
                iO17 = gp0.o(cursorO2, "update_time");
                iO18 = gp0.o(cursorO2, "sender");
                iO19 = gp0.o(cursorO2, "cid");
                iO20 = gp0.o(cursorO2, "text");
                iO21 = gp0.o(cursorO2, "delivery_status");
                iO22 = gp0.o(cursorO2, "status");
                iO23 = gp0.o(cursorO2, "time_local");
                iO24 = gp0.o(cursorO2, "error");
                iO25 = gp0.o(cursorO2, "localized_error");
                iO26 = gp0.o(cursorO2, "attaches");
                pecVar2 = pecVarA2;
            } catch (Throwable th3) {
                th = th3;
                pecVar2 = pecVarA2;
            }
            try {
                int iO50 = gp0.o(cursorO2, "media_type");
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
                int i46 = iO26;
                arrayList = new ArrayList(cursorO2.getCount());
                while (cursorO2.moveToNext()) {
                    long j17 = cursorO2.getLong(iO14);
                    long j18 = cursorO2.getLong(iO15);
                    long j19 = cursorO2.getLong(iO16);
                    long j20 = cursorO2.getLong(iO17);
                    long j21 = cursorO2.getLong(iO18);
                    long j22 = cursorO2.getLong(iO19);
                    String string9 = cursorO2.isNull(iO20) ? null : cursorO2.getString(iO20);
                    int i47 = cursorO2.getInt(iO21);
                    cw8VarD2.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT2 = s59.t(i47);
                    int i48 = cursorO2.getInt(iO22);
                    cw8VarD2.a().getClass();
                    ls8 ls8VarB2 = p29.b(i48);
                    long j23 = cursorO2.getLong(iO23);
                    String string10 = cursorO2.isNull(iO24) ? null : cursorO2.getString(iO24);
                    if (cursorO2.isNull(iO25)) {
                        i8 = i46;
                        string4 = null;
                    } else {
                        string4 = cursorO2.getString(iO25);
                        i8 = i46;
                    }
                    byte[] blob5 = cursorO2.isNull(i8) ? null : cursorO2.getBlob(i8);
                    cw8VarD2.a().getClass();
                    jj7 jj7VarB2 = fu7.b(blob5);
                    int i49 = iO14;
                    int i50 = iO50;
                    int i51 = cursorO2.getInt(i50);
                    iO50 = i50;
                    int i52 = iO51;
                    iO51 = i52;
                    boolean z4 = cursorO2.getInt(i52) != 0;
                    int i53 = iO52;
                    int i54 = cursorO2.getInt(i53);
                    iO52 = i53;
                    int i55 = iO53;
                    long j24 = cursorO2.getLong(i55);
                    iO53 = i55;
                    int i56 = iO54;
                    if (cursorO2.getInt(i56) != 0) {
                        iO54 = i56;
                        i9 = iO55;
                        z2 = true;
                    } else {
                        iO54 = i56;
                        i9 = iO55;
                        z2 = false;
                    }
                    long j25 = cursorO2.getLong(i9);
                    iO55 = i9;
                    int i57 = iO56;
                    if (cursorO2.isNull(i57)) {
                        iO56 = i57;
                        i10 = iO57;
                        string5 = null;
                    } else {
                        string5 = cursorO2.getString(i57);
                        iO56 = i57;
                        i10 = iO57;
                    }
                    if (cursorO2.isNull(i10)) {
                        iO57 = i10;
                        i11 = iO58;
                        string6 = null;
                    } else {
                        string6 = cursorO2.getString(i10);
                        iO57 = i10;
                        i11 = iO58;
                    }
                    long j26 = cursorO2.getLong(i11);
                    iO58 = i11;
                    int i58 = iO59;
                    long j27 = cursorO2.getLong(i58);
                    iO59 = i58;
                    int i59 = iO60;
                    int i60 = cursorO2.getInt(i59);
                    cw8VarD2.a().getClass();
                    int iA2 = us8.a(i60);
                    iO60 = i59;
                    int i61 = iO61;
                    long j28 = cursorO2.getLong(i61);
                    iO61 = i61;
                    int i62 = iO62;
                    int i63 = cursorO2.getInt(i62);
                    iO62 = i62;
                    int i64 = iO63;
                    int i65 = cursorO2.getInt(i64);
                    iO63 = i64;
                    int i66 = iO64;
                    int i67 = cursorO2.getInt(i66);
                    iO64 = i66;
                    int i68 = iO65;
                    long j29 = cursorO2.getLong(i68);
                    iO65 = i68;
                    int i69 = iO66;
                    int i70 = cursorO2.getInt(i69);
                    iO66 = i69;
                    int i71 = iO67;
                    int i72 = cursorO2.getInt(i71);
                    iO67 = i71;
                    int i73 = iO68;
                    long j30 = cursorO2.getLong(i73);
                    iO68 = i73;
                    int i74 = iO69;
                    byte[] blob6 = cursorO2.isNull(i74) ? null : cursorO2.getBlob(i74);
                    cw8VarD2.a().getClass();
                    List listA2 = p29.a(blob6);
                    iO69 = i74;
                    int i75 = iO70;
                    if (cursorO2.isNull(i75)) {
                        i12 = i75;
                        i13 = iO15;
                        blob2 = null;
                    } else {
                        i12 = i75;
                        blob2 = cursorO2.getBlob(i75);
                        i13 = iO15;
                    }
                    yr8 yr8VarC2 = cw8VarD2.a().c(blob2);
                    int i76 = iO71;
                    if (cursorO2.isNull(i76)) {
                        i14 = iO72;
                        lValueOf2 = null;
                    } else {
                        lValueOf2 = Long.valueOf(cursorO2.getLong(i76));
                        i14 = iO72;
                    }
                    Integer numValueOf2 = cursorO2.isNull(i14) ? null : Integer.valueOf(cursorO2.getInt(i14));
                    if (numValueOf2 == null) {
                        iO71 = i76;
                        boolValueOf2 = null;
                    } else {
                        iO71 = i76;
                        boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                    }
                    arrayList.add(new jp8(j17, j18, j19, j20, j21, j22, string9, bp8VarT2, ls8VarB2, j23, string10, string4, jj7VarB2, i51, z4, i54, j24, z2, j25, string5, string6, j26, j27, iA2, j28, i63, i65, i67, j29, i70, i72, j30, listA2, yr8VarC2, lValueOf2, boolValueOf2));
                    iO72 = i14;
                    iO15 = i13;
                    iO14 = i49;
                    iO70 = i12;
                    i46 = i8;
                }
                cursorO2.close();
                pecVar2.m();
            } catch (Throwable th4) {
                th = th4;
                cursorO2.close();
                pecVar2.m();
                throw th;
            }
        }
        jp8 jp8Var = (jp8) o23.X(arrayList);
        if (jp8Var != null) {
            return necVar.b(jp8Var);
        }
        return null;
    }

    public final ArrayList s() throws Throwable {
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
        String string;
        int i;
        int i2;
        boolean z;
        int i3;
        boolean z2;
        String string2;
        int i4;
        String string3;
        int i5;
        int i6;
        byte[] blob;
        int i7;
        Long lValueOf;
        int i8;
        Boolean boolValueOf;
        s59 s59Var = bp8.b;
        nec necVar = ((hz3) this.a).c;
        cw8 cw8VarD = necVar.d();
        cw8VarD.getClass();
        pec pecVarA = pec.a(2, "SELECT * FROM messages WHERE delivery_status = ? AND inserted_from_msg_link = 0 AND status <> ?");
        cw8VarD.a().getClass();
        long j = 10;
        us8.n(pecVarA, 1, j, cw8VarD);
        pecVarA.j(2, j);
        aec aecVar = cw8VarD.a;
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
            pecVar = pecVarA;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVarA;
        }
        try {
            int iO14 = gp0.o(cursorO, "media_type");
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
            int i9 = iO13;
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                long j2 = cursorO.getLong(iO);
                long j3 = cursorO.getLong(iO2);
                long j4 = cursorO.getLong(iO3);
                long j5 = cursorO.getLong(iO4);
                long j6 = cursorO.getLong(iO5);
                long j7 = cursorO.getLong(iO6);
                String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i10 = cursorO.getInt(iO8);
                cw8VarD.a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i10);
                int i11 = cursorO.getInt(iO9);
                cw8VarD.a().getClass();
                ls8 ls8VarB = p29.b(i11);
                long j8 = cursorO.getLong(iO10);
                String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                if (cursorO.isNull(iO12)) {
                    i = i9;
                    string = null;
                } else {
                    string = cursorO.getString(iO12);
                    i = i9;
                }
                byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                cw8VarD.a().getClass();
                jj7 jj7VarB = fu7.b(blob2);
                i9 = i;
                int i12 = iO14;
                int i13 = cursorO.getInt(i12);
                iO14 = i12;
                int i14 = iO15;
                if (cursorO.getInt(i14) != 0) {
                    iO15 = i14;
                    i2 = iO16;
                    z = true;
                } else {
                    iO15 = i14;
                    i2 = iO16;
                    z = false;
                }
                int i15 = cursorO.getInt(i2);
                iO16 = i2;
                int i16 = iO17;
                long j9 = cursorO.getLong(i16);
                iO17 = i16;
                int i17 = iO18;
                if (cursorO.getInt(i17) != 0) {
                    iO18 = i17;
                    i3 = iO19;
                    z2 = true;
                } else {
                    iO18 = i17;
                    i3 = iO19;
                    z2 = false;
                }
                long j10 = cursorO.getLong(i3);
                iO19 = i3;
                int i18 = iO20;
                if (cursorO.isNull(i18)) {
                    iO20 = i18;
                    i4 = iO21;
                    string2 = null;
                } else {
                    string2 = cursorO.getString(i18);
                    iO20 = i18;
                    i4 = iO21;
                }
                if (cursorO.isNull(i4)) {
                    iO21 = i4;
                    i5 = iO22;
                    string3 = null;
                } else {
                    string3 = cursorO.getString(i4);
                    iO21 = i4;
                    i5 = iO22;
                }
                long j11 = cursorO.getLong(i5);
                iO22 = i5;
                int i19 = iO23;
                long j12 = cursorO.getLong(i19);
                iO23 = i19;
                int i20 = iO24;
                int i21 = cursorO.getInt(i20);
                cw8VarD.a().getClass();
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
                cw8VarD.a().getClass();
                List listA = p29.a(blob3);
                iO33 = i35;
                int i36 = iO34;
                if (cursorO.isNull(i36)) {
                    i6 = i36;
                    i7 = iO12;
                    blob = null;
                } else {
                    i6 = i36;
                    blob = cursorO.getBlob(i36);
                    i7 = iO12;
                }
                yr8 yr8VarC = cw8VarD.a().c(blob);
                int i37 = iO35;
                if (cursorO.isNull(i37)) {
                    i8 = iO36;
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorO.getLong(i37));
                    i8 = iO36;
                }
                Integer numValueOf = cursorO.isNull(i8) ? null : Integer.valueOf(cursorO.getInt(i8));
                if (numValueOf == null) {
                    iO35 = i37;
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    iO35 = i37;
                }
                arrayList.add(new jp8(j2, j3, j4, j5, j6, j7, string4, bp8VarT, ls8VarB, j8, string5, string, jj7VarB, i13, z, i15, j9, z2, j10, string2, string3, j11, j12, iA, j13, i24, i26, i28, j14, i31, i33, j15, listA, yr8VarC, lValueOf, boolValueOf));
                iO36 = i8;
                iO12 = i7;
                iO34 = i6;
            }
            cursorO.close();
            pecVar.m();
            ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(necVar.b((jp8) it.next()));
            }
            return arrayList2;
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    public final vo8 t(final vo8 vo8Var, final String str, final of3 of3Var) {
        tic.a(new j6() { // from class: qo8
            public final /* synthetic */ boolean e = true;

            @Override // defpackage.j6
            public final void run() {
                to8 to8Var = this.a;
                to8Var.getClass();
                vo8 vo8Var2 = vo8Var;
                to8Var.v(vo8Var2.b, str, of3Var);
                if (this.e) {
                    to8Var.b.c(new ove(vo8Var2.x0, vo8Var2.b));
                }
            }
        }, (qmc) tic.a.b, null, new q52(str, 3), null);
        try {
            p10 p10VarI = vo8Var.D0.I();
            urd.N(p10VarI, str, of3Var);
            uo8 uo8VarE = vo8Var.E();
            uo8VarE.n = p10VarI.c();
            return uo8VarE.a();
        } catch (Throwable unused) {
            udd.s("to8", "Can't update attach localId = " + str, null);
            return vo8Var;
        }
    }

    public final xm8 u(vo8 vo8Var, String str, g10 g10Var) {
        vo8 vo8VarT = t(vo8Var, str, new w48(this, 9, g10Var));
        rp8 rp8Var = (rp8) this.g.get();
        vo8 vo8VarA = vo8VarT.E().a();
        rp8Var.getClass();
        return rp8.a(rp8Var, vo8VarA);
    }

    public final void v(long j, String str, of3 of3Var) {
        ((hz3) this.a).c.n(j, new w48(str, 8, of3Var));
    }

    public final void w(vo8 vo8Var, jj7 jj7Var) {
        ((hz3) this.a).c.n(vo8Var.b, new ro8(vo8Var, jj7Var, 0));
    }

    public final void x(vo8 vo8Var, bp8 bp8Var) {
        hz3 hz3Var = (hz3) this.a;
        nec necVar = hz3Var.c;
        necVar.d().n(vo8Var.b, bp8Var);
        if (bp8Var == bp8.w0 && vo8Var.m()) {
            hz3Var.c.n(vo8Var.b, new hy5(29, this));
        }
    }

    public final void y(long j, long j2, ls8 ls8Var) {
        cw8 cw8VarD = ((hz3) this.a).c.d();
        aec aecVar = cw8VarD.a;
        aecVar.b();
        th thVar = cw8VarD.k;
        yz5 yz5VarF = thVar.f();
        cw8VarD.a().getClass();
        yz5VarF.j(1, ls8Var.a);
        yz5VarF.j(2, j);
        yz5VarF.j(3, j2);
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
            } finally {
                aecVar.l();
            }
        } finally {
            thVar.u(yz5VarF);
        }
    }

    public final void z(long j, String str, List list, t52 t52Var, ls8 ls8Var) {
        cw8 cw8VarD = ((hz3) this.a).c.d();
        uve uveVar = new uve(j, str, list, ls8Var);
        aec aecVar = cw8VarD.a;
        aecVar.b();
        aecVar.c();
        try {
            cw8VarD.f.B(uveVar);
            aecVar.r();
            aecVar.l();
            vo8 vo8VarQ = q(j);
            if (vo8VarQ != null) {
                this.f.b(t52Var.B(vo8VarQ.x0), vo8VarQ);
            }
        } catch (Throwable th) {
            aecVar.l();
            throw th;
        }
    }
}
