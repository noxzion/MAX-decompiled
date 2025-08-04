package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes2.dex */
public final class v1a implements og6 {
    public final long b;
    public final lh6 c;
    public final t97 d;
    public final t97 e;
    public boolean f;
    public final xb4 g = new xb4(11);

    public v1a(t97 t97Var, t97 t97Var2, long j, lh6 lh6Var) {
        this.b = j;
        this.c = lh6Var;
        this.d = t97Var;
        this.e = t97Var2;
    }

    @Override // defpackage.og6
    public final boolean a() {
        return false;
    }

    @Override // defpackage.og6
    public final void b() {
        this.f = true;
    }

    @Override // defpackage.og6
    public final Comparator c() {
        return new xb4(12);
    }

    @Override // defpackage.og6
    public final yx2 d(long j) {
        return swb.o(j, i());
    }

    @Override // defpackage.og6
    public final Comparator e() {
        return this.g;
    }

    @Override // defpackage.og6
    public final yx2 f(long j) {
        return swb.n(j, i());
    }

    @Override // defpackage.og6
    public final long g() throws Throwable {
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
        nd4 nd4Var;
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
        if (!this.f) {
            return 0L;
        }
        nec necVar = ((b29) this.e.getValue()).a;
        cw8 cw8VarD = necVar.d();
        cw8VarD.getClass();
        pec pecVarA = pec.a(3, "SELECT * FROM messages WHERE chat_id = ? AND inserted_from_msg_link = 0 AND status <> ? AND delayed_attrs_time_to_fire IS NOT NULL AND delayed_attrs_notify_sender IS NOT NULL ORDER BY delayed_attrs_time_to_fire DESC LIMIT ?");
        us8.n(pecVarA, 1, this.b, cw8VarD);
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
                long j = cursorO.getLong(iO);
                long j2 = cursorO.getLong(iO2);
                long j3 = cursorO.getLong(iO3);
                long j4 = cursorO.getLong(iO4);
                long j5 = cursorO.getLong(iO5);
                long j6 = cursorO.getLong(iO6);
                String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i10 = cursorO.getInt(iO8);
                cw8VarD.a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i10);
                int i11 = cursorO.getInt(iO9);
                cw8VarD.a().getClass();
                ls8 ls8VarB = p29.b(i11);
                long j7 = cursorO.getLong(iO10);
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
                int i12 = iO12;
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
                long j8 = cursorO.getLong(i17);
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
                long j9 = cursorO.getLong(i3);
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
                long j10 = cursorO.getLong(i5);
                iO22 = i5;
                int i20 = iO23;
                long j11 = cursorO.getLong(i20);
                iO23 = i20;
                int i21 = iO24;
                int i22 = cursorO.getInt(i21);
                cw8VarD.a().getClass();
                int iA = us8.a(i22);
                iO24 = i21;
                int i23 = iO25;
                long j12 = cursorO.getLong(i23);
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
                long j13 = cursorO.getLong(i30);
                iO29 = i30;
                int i31 = iO30;
                int i32 = cursorO.getInt(i31);
                iO30 = i31;
                int i33 = iO31;
                int i34 = cursorO.getInt(i33);
                iO31 = i33;
                int i35 = iO32;
                long j14 = cursorO.getLong(i35);
                iO32 = i35;
                int i36 = iO33;
                byte[] blob3 = cursorO.isNull(i36) ? null : cursorO.getBlob(i36);
                cw8VarD.a().getClass();
                List listA = p29.a(blob3);
                iO33 = i36;
                int i37 = iO34;
                if (cursorO.isNull(i37)) {
                    i6 = i37;
                    i7 = i;
                    blob = null;
                } else {
                    i6 = i37;
                    blob = cursorO.getBlob(i37);
                    i7 = i;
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
                arrayList.add(new jp8(j, j2, j3, j4, j5, j6, string4, bp8VarT, ls8VarB, j7, string5, string, jj7VarB, i14, z, i16, j8, z2, j9, string2, string3, j10, j11, iA, j12, i25, i27, i29, j13, i32, i34, j14, listA, yr8VarC, lValueOf, boolValueOf));
                iO36 = i8;
                iO12 = i12;
                i9 = i7;
                iO34 = i6;
            }
            cursorO.close();
            pecVar.m();
            jp8 jp8Var = (jp8) o23.X(arrayList);
            vo8 vo8VarB = jp8Var != null ? necVar.b(jp8Var) : null;
            if (vo8VarB == null || (nd4Var = vo8VarB.X0) == null || !this.c.n(nd4Var.a)) {
                return 0L;
            }
            return vo8VarB.b;
        } catch (Throwable th2) {
            th = th2;
            cursorO.close();
            pecVar.m();
            throw th;
        }
    }

    @Override // defpackage.og6
    public final long h() {
        nd4 nd4Var;
        nec necVar = ((b29) this.e.getValue()).a;
        jp8 jp8Var = (jp8) o23.X(cw8.j(necVar.d(), this.b));
        vo8 vo8VarB = jp8Var != null ? necVar.b(jp8Var) : null;
        if (vo8VarB == null || (nd4Var = vo8VarB.X0) == null || !this.c.n(nd4Var.a)) {
            return 0L;
        }
        return vo8VarB.b;
    }

    @Override // defpackage.og6
    public final List i() {
        return ((i22) xs7.M(bw4.a, new u1a(this, null))).b.n.d(md4.DELAYED);
    }
}
