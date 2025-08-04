package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;

/* loaded from: classes2.dex */
public final class nec {
    public final bec a;
    public final zpc b;
    public final t97 c;
    public final t97 d;
    public final r7e e = new r7e(new u5b(10, this));

    public nec(bec becVar, zpc zpcVar, rw6 rw6Var, t97 t97Var) {
        this.a = becVar;
        this.b = zpcVar;
        this.c = rw6Var;
        this.d = t97Var;
    }

    public static uo8 m(jp8 jp8Var) {
        uo8 uo8Var = new uo8();
        uo8Var.a = jp8Var.a;
        uo8Var.b = jp8Var.b;
        uo8Var.c = jp8Var.c;
        uo8Var.d = jp8Var.d;
        uo8Var.e = jp8Var.e;
        uo8Var.f = jp8Var.f;
        uo8Var.g = jp8Var.g;
        uo8Var.h = jp8Var.x;
        uo8Var.i = jp8Var.h;
        uo8Var.j = jp8Var.i;
        uo8Var.k = jp8Var.j;
        uo8Var.l = jp8Var.k;
        uo8Var.m = jp8Var.l;
        uo8Var.n = jp8Var.m;
        uo8Var.o = jp8Var.n;
        uo8Var.p = jp8Var.p;
        uo8Var.q = jp8Var.s;
        uo8Var.s = jp8Var.t;
        uo8Var.t = jp8Var.u;
        uo8Var.y = jp8Var.w;
        uo8Var.x = jp8Var.v;
        uo8Var.u = jp8Var.o;
        uo8Var.v = jp8Var.z;
        uo8Var.w = jp8Var.A;
        uo8Var.I = jp8Var.J;
        uo8Var.A = jp8Var.y;
        uo8Var.B = jp8Var.B;
        uo8Var.C = jp8Var.C;
        uo8Var.D = jp8Var.D;
        uo8Var.E = jp8Var.E;
        uo8Var.F = jp8Var.F;
        uo8Var.G = jp8Var.G;
        return uo8Var;
    }

    public final int a(long j, long j2, md4 md4Var) {
        aec aecVar;
        int iN;
        int iOrdinal = md4Var.ordinal();
        if (iOrdinal == 0) {
            cw8 cw8VarD = d();
            aecVar = cw8VarD.a;
            aecVar.b();
            yv8 yv8Var = cw8VarD.q;
            yz5 yz5VarF = yv8Var.f();
            yz5VarF.j(1, j);
            yz5VarF.j(2, j2);
            try {
                aecVar.c();
                try {
                    iN = yz5VarF.n();
                    aecVar.r();
                } finally {
                }
            } finally {
                yv8Var.u(yz5VarF);
            }
        } else {
            if (iOrdinal != 1) {
                throw new NoWhenBranchMatchedException();
            }
            cw8 cw8VarD2 = d();
            aecVar = cw8VarD2.a;
            aecVar.b();
            yv8 yv8Var2 = cw8VarD2.r;
            yz5 yz5VarF2 = yv8Var2.f();
            yz5VarF2.j(1, j);
            yz5VarF2.j(2, j2);
            try {
                aecVar.c();
                try {
                    iN = yz5VarF2.n();
                    aecVar.r();
                } finally {
                }
            } finally {
                yv8Var2.u(yz5VarF2);
            }
        }
        return iN;
    }

    public final vo8 b(jp8 jp8Var) throws Throwable {
        Boolean bool;
        o10 o10VarX;
        t00 t00Var;
        uo8 uo8VarM = m(jp8Var);
        long j = jp8Var.q;
        nd4 nd4Var = null;
        if (j > 0) {
            jp8 jp8VarC = d().c(j);
            uo8VarM.r = jp8VarC != null ? b(jp8VarC) : null;
        }
        jj7 jj7Var = jp8Var.m;
        long j2 = (jj7Var == null || (o10VarX = jj7Var.x(j10.b)) == null || (t00Var = o10VarX.c) == null) ? 0L : t00Var.m;
        if (j2 > 0) {
            jp8 jp8VarC2 = d().c(j2);
            uo8VarM.z = jp8VarC2 != null ? b(jp8VarC2) : null;
        }
        Long l = jp8Var.H;
        if (l != null && (bool = jp8Var.I) != null) {
            nd4Var = new nd4(l.longValue(), bool.booleanValue());
        }
        uo8VarM.H = nd4Var;
        return uo8VarM.a();
    }

    public final pae c() {
        return (pae) this.c.getValue();
    }

    public final cw8 d() {
        return (cw8) this.e.getValue();
    }

    public final long e(final long j, final long j2, final ym8 ym8Var) {
        return ((Number) ((OneMeRoomDatabase) this.a.m()).p(new Callable() { // from class: eec
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return Long.valueOf(this.a.f(j, j2, ym8Var, false));
            }
        })).longValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final long f(long r90, long r92, defpackage.ym8 r94, boolean r95) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nec.f(long, long, ym8, boolean):long");
    }

    public final void g(xga xgaVar, long j) {
        long j2 = xgaVar.a;
        jj7 jj7VarC = new p10().c();
        xhd xhdVar = md4.o;
        hw4 hw4Var = hw4.a;
        int iC = fu7.c(jj7VarC);
        d().f(new jp8(0L, 0L, 0L, 0L, 0L, j2, xgaVar.b, bp8.X, ls8.ACTIVE, 0L, null, null, jj7VarC, iC, xgaVar.e, 0, 0L, false, 0L, null, null, 0L, 0L, 1, j, xgaVar.f, 0, 0, 0L, 0, 0, 0L, hw4Var, null, null, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(defpackage.jp8 r11, kotlin.coroutines.Continuation r12) {
        /*
            Method dump skipped, instructions count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nec.h(jp8, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.or8 i(long r44, defpackage.ym8 r46, long r47, boolean r49, long r50, defpackage.ls8 r52) {
        /*
            Method dump skipped, instructions count: 312
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nec.i(long, ym8, long, boolean, long, ls8):or8");
    }

    public final Object j(long j, long j2, Continuation continuation) {
        return xs7.U(((n3a) c()).b(), new kec(this, j, j2, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object k(long r6, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof defpackage.mec
            if (r0 == 0) goto L13
            r0 = r8
            mec r0 = (defpackage.mec) r0
            int r1 = r0.Z
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.Z = r1
            goto L18
        L13:
            mec r0 = new mec
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.X
            pu3 r1 = defpackage.pu3.a
            int r2 = r0.Z
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L38
            if (r2 == r3) goto L32
            if (r2 != r4) goto L2a
            defpackage.wx3.H(r8)
            goto L73
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            nec r5 = r0.o
            defpackage.wx3.H(r8)
            goto L63
        L38:
            defpackage.wx3.H(r8)
            cw8 r8 = r5.d()
            r0.o = r5
            r0.Z = r3
            r8.getClass()
            java.lang.String r2 = "SELECT * FROM messages WHERE id = ?"
            pec r2 = defpackage.pec.a(r3, r2)
            r2.j(r3, r6)
            android.os.CancellationSignal r6 = new android.os.CancellationSignal
            r6.<init>()
            aw8 r7 = new aw8
            r3 = 0
            r7.<init>(r8, r2, r3)
            aec r8 = r8.a
            java.lang.Object r8 = defpackage.r1g.g(r8, r6, r7, r0)
            if (r8 != r1) goto L63
            return r1
        L63:
            jp8 r8 = (defpackage.jp8) r8
            r6 = 0
            if (r8 == 0) goto L76
            r0.o = r6
            r0.Z = r4
            java.lang.Object r8 = r5.h(r8, r0)
            if (r8 != r1) goto L73
            return r1
        L73:
            r6 = r8
            vo8 r6 = (defpackage.vo8) r6
        L76:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nec.k(long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final ArrayList l(long j, long j2, Set set, Integer num, boolean z) {
        pec pecVar;
        ArrayList arrayList;
        String string;
        int i;
        int i2;
        boolean z2;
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
        String str;
        String str2;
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
        int i8;
        int i9;
        boolean z3;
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
        String str3;
        String str4;
        List listSingletonList = Collections.singletonList(Long.valueOf(j));
        cw8 cw8VarD = d();
        List<Long> listS0 = o23.s0(listSingletonList);
        int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
        aec aecVar = cw8VarD.a;
        String str5 = "update_time";
        String str6 = "time";
        if (z) {
            StringBuilder sbL = hr1.l("SELECT * FROM messages WHERE chat_id in (");
            int size = listS0.size();
            a06.e(sbL, size);
            sbL.append(") AND media_type in (");
            int size2 = set.size();
            a06.e(sbL, size2);
            sbL.append(") AND time <= ");
            sbL.append("?");
            sbL.append(" AND inserted_from_msg_link = 0 AND status <> ");
            sbL.append("?");
            sbL.append(" ORDER BY time DESC LIMIT ");
            sbL.append("?");
            int i15 = size + 3 + size2;
            pec pecVarA = pec.a(i15, sbL.toString());
            int i16 = 1;
            for (Long l : listS0) {
                if (l == null) {
                    pecVarA.W(i16);
                    str3 = str5;
                    str4 = str6;
                } else {
                    str3 = str5;
                    str4 = str6;
                    pecVarA.j(i16, l.longValue());
                }
                i16++;
                str5 = str3;
                str6 = str4;
            }
            String str7 = str5;
            String str8 = str6;
            int i17 = size + 1;
            Iterator it = set.iterator();
            int i18 = i17;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    pecVarA.W(i18);
                } else {
                    pecVarA.j(i18, r14.intValue());
                }
                i18++;
            }
            pecVarA.j(i17 + size2, j2);
            cw8VarD.a().getClass();
            pecVarA.j(size + 2 + size2, 10);
            pecVarA.j(i15, iIntValue);
            aecVar.b();
            Cursor cursorO = aecVar.o(pecVarA, null);
            try {
                iO = gp0.o(cursorO, "id");
                iO2 = gp0.o(cursorO, "server_id");
                iO3 = gp0.o(cursorO, str8);
                iO4 = gp0.o(cursorO, str7);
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
                int i19 = iO13;
                arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j3 = cursorO.getLong(iO);
                    long j4 = cursorO.getLong(iO2);
                    long j5 = cursorO.getLong(iO3);
                    long j6 = cursorO.getLong(iO4);
                    long j7 = cursorO.getLong(iO5);
                    long j8 = cursorO.getLong(iO6);
                    String string7 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i20 = cursorO.getInt(iO8);
                    cw8VarD.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i20);
                    int i21 = cursorO.getInt(iO9);
                    cw8VarD.a().getClass();
                    ls8 ls8VarB = p29.b(i21);
                    long j9 = cursorO.getLong(iO10);
                    String string8 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i8 = i19;
                        string4 = null;
                    } else {
                        string4 = cursorO.getString(iO12);
                        i8 = i19;
                    }
                    byte[] blob3 = cursorO.isNull(i8) ? null : cursorO.getBlob(i8);
                    cw8VarD.a().getClass();
                    jj7 jj7VarB = fu7.b(blob3);
                    int i22 = iO;
                    int i23 = iO14;
                    int i24 = cursorO.getInt(i23);
                    iO14 = i23;
                    int i25 = iO15;
                    iO15 = i25;
                    boolean z4 = cursorO.getInt(i25) != 0;
                    int i26 = iO16;
                    int i27 = cursorO.getInt(i26);
                    iO16 = i26;
                    int i28 = iO17;
                    long j10 = cursorO.getLong(i28);
                    iO17 = i28;
                    int i29 = iO18;
                    if (cursorO.getInt(i29) != 0) {
                        iO18 = i29;
                        i9 = iO19;
                        z3 = true;
                    } else {
                        iO18 = i29;
                        i9 = iO19;
                        z3 = false;
                    }
                    long j11 = cursorO.getLong(i9);
                    iO19 = i9;
                    int i30 = iO20;
                    if (cursorO.isNull(i30)) {
                        iO20 = i30;
                        i10 = iO21;
                        string5 = null;
                    } else {
                        string5 = cursorO.getString(i30);
                        iO20 = i30;
                        i10 = iO21;
                    }
                    if (cursorO.isNull(i10)) {
                        iO21 = i10;
                        i11 = iO22;
                        string6 = null;
                    } else {
                        string6 = cursorO.getString(i10);
                        iO21 = i10;
                        i11 = iO22;
                    }
                    long j12 = cursorO.getLong(i11);
                    iO22 = i11;
                    int i31 = iO23;
                    long j13 = cursorO.getLong(i31);
                    iO23 = i31;
                    int i32 = iO24;
                    int i33 = cursorO.getInt(i32);
                    cw8VarD.a().getClass();
                    int iA = us8.a(i33);
                    iO24 = i32;
                    int i34 = iO25;
                    long j14 = cursorO.getLong(i34);
                    iO25 = i34;
                    int i35 = iO26;
                    int i36 = cursorO.getInt(i35);
                    iO26 = i35;
                    int i37 = iO27;
                    int i38 = cursorO.getInt(i37);
                    iO27 = i37;
                    int i39 = iO28;
                    int i40 = cursorO.getInt(i39);
                    iO28 = i39;
                    int i41 = iO29;
                    long j15 = cursorO.getLong(i41);
                    iO29 = i41;
                    int i42 = iO30;
                    int i43 = cursorO.getInt(i42);
                    iO30 = i42;
                    int i44 = iO31;
                    int i45 = cursorO.getInt(i44);
                    iO31 = i44;
                    int i46 = iO32;
                    long j16 = cursorO.getLong(i46);
                    iO32 = i46;
                    int i47 = iO33;
                    byte[] blob4 = cursorO.isNull(i47) ? null : cursorO.getBlob(i47);
                    cw8VarD.a().getClass();
                    List listA = p29.a(blob4);
                    iO33 = i47;
                    int i48 = iO34;
                    if (cursorO.isNull(i48)) {
                        i12 = i48;
                        i13 = iO2;
                        blob2 = null;
                    } else {
                        i12 = i48;
                        blob2 = cursorO.getBlob(i48);
                        i13 = iO2;
                    }
                    yr8 yr8VarC = cw8VarD.a().c(blob2);
                    int i49 = iO35;
                    if (cursorO.isNull(i49)) {
                        i14 = iO36;
                        lValueOf2 = null;
                    } else {
                        lValueOf2 = Long.valueOf(cursorO.getLong(i49));
                        i14 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i14) ? null : Integer.valueOf(cursorO.getInt(i14));
                    if (numValueOf == null) {
                        iO35 = i49;
                        boolValueOf2 = null;
                    } else {
                        boolValueOf2 = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i49;
                    }
                    arrayList.add(new jp8(j3, j4, j5, j6, j7, j8, string7, bp8VarT, ls8VarB, j9, string8, string4, jj7VarB, i24, z4, i27, j10, z3, j11, string5, string6, j12, j13, iA, j14, i36, i38, i40, j15, i43, i45, j16, listA, yr8VarC, lValueOf2, boolValueOf2));
                    iO36 = i14;
                    iO2 = i13;
                    iO = i22;
                    iO34 = i12;
                    i19 = i8;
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
            String str9 = "time";
            String str10 = "update_time";
            StringBuilder sbL2 = hr1.l("SELECT * FROM messages WHERE chat_id in (");
            int size3 = listS0.size();
            a06.e(sbL2, size3);
            sbL2.append(") AND media_type in (");
            int size4 = set.size();
            a06.e(sbL2, size4);
            sbL2.append(") AND time >= ");
            sbL2.append("?");
            sbL2.append(" AND inserted_from_msg_link = 0 AND status <> ");
            sbL2.append("?");
            sbL2.append(" ORDER BY time ASC LIMIT ");
            sbL2.append("?");
            int i50 = size3 + 3 + size4;
            pec pecVarA2 = pec.a(i50, sbL2.toString());
            int i51 = 1;
            for (Long l2 : listS0) {
                if (l2 == null) {
                    pecVarA2.W(i51);
                    str = str9;
                    str2 = str10;
                } else {
                    str = str9;
                    str2 = str10;
                    pecVarA2.j(i51, l2.longValue());
                }
                i51++;
                str10 = str2;
                str9 = str;
            }
            String str11 = str9;
            String str12 = str10;
            int i52 = size3 + 1;
            Iterator it2 = set.iterator();
            int i53 = i52;
            while (it2.hasNext()) {
                if (((Integer) it2.next()) == null) {
                    pecVarA2.W(i53);
                } else {
                    pecVarA2.j(i53, r14.intValue());
                }
                i53++;
            }
            pecVarA2.j(i52 + size4, j2);
            cw8VarD.a().getClass();
            pecVarA2.j(size3 + 2 + size4, 10);
            pecVarA2.j(i50, iIntValue);
            aecVar.b();
            Cursor cursorO2 = aecVar.o(pecVarA2, null);
            try {
                int iO37 = gp0.o(cursorO2, "id");
                int iO38 = gp0.o(cursorO2, "server_id");
                int iO39 = gp0.o(cursorO2, str11);
                int iO40 = gp0.o(cursorO2, str12);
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
                    int i54 = iO49;
                    arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        long j17 = cursorO2.getLong(iO37);
                        long j18 = cursorO2.getLong(iO38);
                        long j19 = cursorO2.getLong(iO39);
                        long j20 = cursorO2.getLong(iO40);
                        long j21 = cursorO2.getLong(iO41);
                        long j22 = cursorO2.getLong(iO42);
                        String string9 = cursorO2.isNull(iO43) ? null : cursorO2.getString(iO43);
                        int i55 = cursorO2.getInt(iO44);
                        cw8VarD.a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT2 = s59.t(i55);
                        int i56 = cursorO2.getInt(iO45);
                        cw8VarD.a().getClass();
                        ls8 ls8VarB2 = p29.b(i56);
                        long j23 = cursorO2.getLong(iO46);
                        String string10 = cursorO2.isNull(iO47) ? null : cursorO2.getString(iO47);
                        if (cursorO2.isNull(iO48)) {
                            i = i54;
                            string = null;
                        } else {
                            string = cursorO2.getString(iO48);
                            i = i54;
                        }
                        byte[] blob5 = cursorO2.isNull(i) ? null : cursorO2.getBlob(i);
                        cw8VarD.a().getClass();
                        jj7 jj7VarB2 = fu7.b(blob5);
                        i54 = i;
                        int i57 = iO50;
                        int i58 = cursorO2.getInt(i57);
                        iO50 = i57;
                        int i59 = iO51;
                        iO51 = i59;
                        boolean z5 = cursorO2.getInt(i59) != 0;
                        int i60 = iO52;
                        int i61 = cursorO2.getInt(i60);
                        iO52 = i60;
                        int i62 = iO53;
                        long j24 = cursorO2.getLong(i62);
                        iO53 = i62;
                        int i63 = iO54;
                        if (cursorO2.getInt(i63) != 0) {
                            iO54 = i63;
                            i2 = iO55;
                            z2 = true;
                        } else {
                            iO54 = i63;
                            i2 = iO55;
                            z2 = false;
                        }
                        long j25 = cursorO2.getLong(i2);
                        iO55 = i2;
                        int i64 = iO56;
                        if (cursorO2.isNull(i64)) {
                            iO56 = i64;
                            i3 = iO57;
                            string2 = null;
                        } else {
                            string2 = cursorO2.getString(i64);
                            iO56 = i64;
                            i3 = iO57;
                        }
                        if (cursorO2.isNull(i3)) {
                            iO57 = i3;
                            i4 = iO58;
                            string3 = null;
                        } else {
                            string3 = cursorO2.getString(i3);
                            iO57 = i3;
                            i4 = iO58;
                        }
                        long j26 = cursorO2.getLong(i4);
                        iO58 = i4;
                        int i65 = iO59;
                        long j27 = cursorO2.getLong(i65);
                        iO59 = i65;
                        int i66 = iO60;
                        int i67 = cursorO2.getInt(i66);
                        cw8VarD.a().getClass();
                        int iA2 = us8.a(i67);
                        iO60 = i66;
                        int i68 = iO61;
                        long j28 = cursorO2.getLong(i68);
                        iO61 = i68;
                        int i69 = iO62;
                        int i70 = cursorO2.getInt(i69);
                        iO62 = i69;
                        int i71 = iO63;
                        int i72 = cursorO2.getInt(i71);
                        iO63 = i71;
                        int i73 = iO64;
                        int i74 = cursorO2.getInt(i73);
                        iO64 = i73;
                        int i75 = iO65;
                        long j29 = cursorO2.getLong(i75);
                        iO65 = i75;
                        int i76 = iO66;
                        int i77 = cursorO2.getInt(i76);
                        iO66 = i76;
                        int i78 = iO67;
                        int i79 = cursorO2.getInt(i78);
                        iO67 = i78;
                        int i80 = iO68;
                        long j30 = cursorO2.getLong(i80);
                        iO68 = i80;
                        int i81 = iO69;
                        byte[] blob6 = cursorO2.isNull(i81) ? null : cursorO2.getBlob(i81);
                        cw8VarD.a().getClass();
                        List listA2 = p29.a(blob6);
                        iO69 = i81;
                        int i82 = iO70;
                        if (cursorO2.isNull(i82)) {
                            i5 = i82;
                            i6 = iO37;
                            blob = null;
                        } else {
                            i5 = i82;
                            blob = cursorO2.getBlob(i82);
                            i6 = iO37;
                        }
                        yr8 yr8VarC2 = cw8VarD.a().c(blob);
                        int i83 = iO71;
                        if (cursorO2.isNull(i83)) {
                            i7 = iO72;
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorO2.getLong(i83));
                            i7 = iO72;
                        }
                        Integer numValueOf2 = cursorO2.isNull(i7) ? null : Integer.valueOf(cursorO2.getInt(i7));
                        if (numValueOf2 == null) {
                            iO71 = i83;
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf2.intValue() != 0);
                            iO71 = i83;
                        }
                        arrayList.add(new jp8(j17, j18, j19, j20, j21, j22, string9, bp8VarT2, ls8VarB2, j23, string10, string, jj7VarB2, i58, z5, i61, j24, z2, j25, string2, string3, j26, j27, iA2, j28, i70, i72, i74, j29, i77, i79, j30, listA2, yr8VarC2, lValueOf, boolValueOf));
                        iO72 = i7;
                        iO37 = i6;
                        iO70 = i5;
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
        ArrayList arrayList2 = new ArrayList(q23.H(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            arrayList2.add(b((jp8) it3.next()));
        }
        return arrayList2;
    }

    public final void n(long j, of3 of3Var) {
        try {
            ((Number) ((OneMeRoomDatabase) this.a.m()).p(new l36(this, j, of3Var))).intValue();
        } catch (Throwable th) {
            udd.s("RoomMessagesDatabase", "Can't update attach", th);
        }
    }

    public final int o(ym8 ym8Var, long j, boolean z, ls8 ls8Var) {
        int iL;
        bp8 bp8Var = bp8.Y;
        or8 or8VarI = i(j, ym8Var, 0L, z, 0L, ls8Var);
        cw8 cw8VarD = d();
        long j2 = ym8Var.Y;
        aec aecVar = cw8VarD.a;
        aecVar.c();
        try {
            jp8 jp8VarH = cw8VarD.h(j, j2);
            if (jp8VarH == null) {
                iL = 0;
            } else {
                or8 or8VarG = cw8.g(cw8VarD, jp8VarH, or8VarI, j, null, Long.valueOf(j2), 8);
                cw8VarD.n(jp8VarH.a, bp8Var);
                iL = cw8VarD.l(or8VarG);
            }
            aecVar.r();
            return iL;
        } finally {
            aecVar.l();
        }
    }

    public final int p(long j, long j2, ym8 ym8Var, boolean z) {
        or8 or8VarI = i(j, ym8Var, j2, z, 0L, null);
        cw8 cw8VarD = d();
        long j3 = ym8Var.a;
        aec aecVar = cw8VarD.a;
        aecVar.c();
        try {
            jp8 jp8VarB = cw8VarD.b(j, j3);
            int iL = jp8VarB == null ? 0 : cw8VarD.l(cw8.g(cw8VarD, jp8VarB, or8VarI, j, Long.valueOf(j3), null, 16));
            aecVar.r();
            return iL;
        } finally {
            aecVar.l();
        }
    }

    public final void q(long j, Long l, Boolean bool) {
        cw8 cw8VarD = d();
        aec aecVar = cw8VarD.a;
        aecVar.b();
        yv8 yv8Var = cw8VarD.n;
        yz5 yz5VarF = yv8Var.f();
        if (l == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.j(1, l.longValue());
        }
        if ((bool == null ? null : Integer.valueOf(bool.booleanValue() ? 1 : 0)) == null) {
            yz5VarF.W(2);
        } else {
            yz5VarF.j(2, r8.intValue());
        }
        yz5VarF.j(3, j);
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
}
