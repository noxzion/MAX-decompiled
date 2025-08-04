package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class p1d extends c0d {
    public final /* synthetic */ int b;
    public final long c;
    public final Object o;

    public p1d(long j) {
        this.b = 0;
        this.c = j;
        this.o = p1d.class.getName();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.c0d
    public final void x() throws Throwable {
        long j;
        String str;
        String str2;
        hw4<vo8> hw4Var;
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
        long j2 = 0;
        long j3 = this.c;
        switch (this.b) {
            case 0:
                hw4 hw4Var2 = hw4.a;
                i22 i22VarB = d().B(j3);
                String str3 = (String) this.o;
                if (i22VarB != null) {
                    o62 o62Var = i22VarB.b;
                    if (!o62Var.e.isEmpty()) {
                        for (Map.Entry entry : o62Var.e.entrySet()) {
                            long jLongValue = ((Number) entry.getKey()).longValue();
                            long jLongValue2 = ((Number) entry.getValue()).longValue();
                            if (jLongValue != ((j2b) p()).a.s() && jLongValue2 > j2) {
                                j2 = jLongValue2;
                            }
                        }
                    } else {
                        xm8 xm8Var = i22VarB.c;
                        if (xm8Var != null) {
                            j2 = xm8Var.a.o;
                        }
                    }
                    to8 to8VarO = o();
                    nec necVar = ((hz3) to8VarO.a).c;
                    long jS = ((j2b) to8VarO.c).a.s();
                    cw8 cw8VarD = necVar.d();
                    s59 s59Var = bp8.b;
                    cw8VarD.getClass();
                    pec pecVarA = pec.a(5, "SELECT * FROM messages WHERE chat_id = ? AND sender = ? AND time <= ? AND delivery_status = ? AND inserted_from_msg_link = 0 AND status <> ?");
                    pecVarA.j(1, j3);
                    pecVarA.j(2, jS);
                    us8.n(pecVarA, 3, j2, cw8VarD);
                    us8.n(pecVarA, 4, 20, cw8VarD);
                    pecVarA.j(5, 10);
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
                            int i12 = iO7;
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
                                i7 = iO6;
                                blob = null;
                            } else {
                                i6 = i37;
                                blob = cursorO.getBlob(i37);
                                i7 = iO6;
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
                            iO6 = i7;
                            iO7 = i12;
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
                        if (!arrayList2.isEmpty()) {
                            int size = arrayList2.size();
                            str2 = "messages for chat ";
                            StringBuilder sb = new StringBuilder(str2);
                            j = j3;
                            sb.append(j);
                            str = " to update = ";
                            sb.append(str);
                            sb.append(size);
                            str3 = str3;
                            udd.q(str3, sb.toString());
                            hw4Var = arrayList2;
                        } else {
                            str3 = str3;
                            str = " to update = ";
                            j = j3;
                            str2 = "messages for chat ";
                            hw4Var = arrayList2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        cursorO.close();
                        pecVar.m();
                        throw th;
                    }
                } else {
                    j = j3;
                    str = " to update = ";
                    str2 = "messages for chat ";
                    hw4Var = hw4Var2;
                }
                udd.q(str3, str2 + j + str + hw4Var.size());
                if (!hw4Var.isEmpty()) {
                    to8 to8VarO2 = o();
                    s59 s59Var2 = bp8.b;
                    nec necVar2 = ((hz3) to8VarO2.a).c;
                    ((OneMeRoomDatabase) necVar2.a.m()).q(new px4(hw4Var, necVar2));
                    i22 i22VarB2 = d().B(j);
                    for (vo8 vo8Var : hw4Var) {
                        if ((i22VarB2 != null ? i22VarB2.c : null) != null && i22VarB2.c.a.b == vo8Var.b) {
                            d().k0(j, vo8Var, false);
                        }
                        d0d d0dVar = this.a;
                        if (d0dVar == null) {
                            d0dVar = null;
                        }
                        ((tt0) d0dVar.c.getValue()).c(new ove(vo8Var.x0, vo8Var.b, 0));
                    }
                    udd.q(str3, "records updated " + hw4Var.size());
                    return;
                }
                return;
            default:
                if (j3 > 0) {
                    y(b().B(j3));
                    return;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i39 = 0;
                for (i22 i22Var : b().D(t52.I)) {
                    if (jCurrentTimeMillis - i22Var.b.k < 1209600000) {
                        if (y(i22Var)) {
                            i39++;
                        }
                        if (i39 >= 10) {
                            return;
                        }
                    }
                }
                return;
        }
    }

    public boolean y(i22 i22Var) throws Throwable {
        long jM;
        Iterable<xm8> iterableB;
        Object obj = this.o;
        if (i22Var == null) {
            return false;
        }
        o62 o62Var = i22Var.b;
        md4 md4Var = (md4) obj;
        if (o62Var.n.c(md4Var) == 0) {
            return false;
        }
        int iOrdinal = md4Var.ordinal();
        if (iOrdinal == 0) {
            b().getClass();
            jM = i22Var.m();
            xm8 xm8Var = i22Var.c;
            if (xm8Var != null) {
                long j = xm8Var.a.o;
                if (jM > j) {
                    jM = j;
                }
            }
        } else {
            if (iOrdinal != 1) {
                throw new IllegalStateException("Unexpected value: " + md4Var);
            }
            jM = System.currentTimeMillis();
        }
        to8 to8VarN = n();
        ArrayList arrayListD = o62Var.n.d(md4Var);
        to8VarN.getClass();
        udd.q("to8", "loadInitialToReadMark " + ez3.T(Long.valueOf(jM)) + "; chunks count = " + arrayListD.size());
        h62 h62Var = (h62) oyb.x(jM, arrayListD).b;
        md4 md4Var2 = (md4) obj;
        nj4 nj4Var = to8VarN.g;
        if (h62Var == null) {
            h62 h62VarY = oyb.y(jM, arrayListD);
            iterableB = h62VarY != null ? ((rp8) nj4Var.get()).b(to8VarN.n(i22Var.a, h62VarY.a, h62VarY.b, true, md4Var2)) : null;
        } else {
            ArrayList arrayListN = to8VarN.n(i22Var.a, h62Var.a, jM, true, md4Var2);
            ArrayList arrayListN2 = to8VarN.n(i22Var.a, jM, h62Var.b, false, md4Var2);
            HashSet hashSet = new HashSet();
            ArrayList arrayList = new ArrayList();
            Iterator it = arrayListN.iterator();
            while (it.hasNext()) {
                vo8 vo8Var = (vo8) it.next();
                arrayList.add(vo8Var);
                hashSet.add(Long.valueOf(vo8Var.b));
            }
            Iterator it2 = arrayListN2.iterator();
            while (it2.hasNext()) {
                vo8 vo8Var2 = (vo8) it2.next();
                if (!hashSet.contains(Long.valueOf(vo8Var2.b))) {
                    arrayList.add(vo8Var2);
                    hashSet.add(Long.valueOf(vo8Var2.b));
                }
            }
            udd.q("to8", "result record count = " + hashSet.size());
            iterableB = ((rp8) nj4Var.get()).b(arrayList);
        }
        if (iterableB == null) {
            iterableB = hw4.a;
        }
        for (xm8 xm8Var2 : iterableB) {
            d0d d0dVar = this.a;
            if (d0dVar == null) {
                d0dVar = null;
            }
            n1b n1bVar = (n1b) d0dVar.H.getValue();
            vo8 vo8Var3 = xm8Var2.a;
            ((o1b) n1bVar.c.computeIfAbsent(Long.valueOf(vo8Var3.b), new di(15, new to1(n1bVar, vo8Var3, i22Var, 11)))).h(i22Var);
            vo8 vo8Var4 = xm8Var2.a;
            if (vo8Var4.m()) {
                jj7 jj7Var = vo8Var4.D0;
                int iV = jj7Var.v();
                for (int i = 0; i < iV; i++) {
                    d0d d0dVar2 = this.a;
                    if (d0dVar2 == null) {
                        d0dVar2 = null;
                    }
                    u98 u98Var = (u98) d0dVar2.A.getValue();
                    jj7Var.u(i);
                    u98Var.getClass();
                }
            }
        }
        return true;
    }

    public p1d(long j, md4 md4Var) {
        this.b = 1;
        this.c = j;
        this.o = md4Var;
    }
}
