package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes.dex */
public final /* synthetic */ class px4 implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object o;

    public /* synthetic */ px4(Object obj, Object obj2, Object obj3, int i) {
        this.a = i;
        this.c = obj;
        this.o = obj2;
        this.b = obj3;
    }

    private final void a() throws Throwable {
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
        nec necVar = (nec) this.c;
        cw8 cw8VarD = necVar.d();
        cw8VarD.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append("SELECT * FROM messages WHERE media_type in (");
        Set set = (Set) this.o;
        int size = set.size();
        a06.e(sb, size);
        sb.append(")");
        pec pecVarA = pec.a(size, sb.toString());
        Iterator it = set.iterator();
        int i9 = 1;
        while (it.hasNext()) {
            if (((Integer) it.next()) == null) {
                pecVarA.W(i9);
            } else {
                pecVarA.j(i9, r7.intValue());
            }
            i9++;
        }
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
                int i10 = iO13;
                ArrayList arrayList = new ArrayList(cursorO.getCount());
                while (cursorO.moveToNext()) {
                    long j = cursorO.getLong(iO);
                    long j2 = cursorO.getLong(iO2);
                    long j3 = cursorO.getLong(iO3);
                    long j4 = cursorO.getLong(iO4);
                    long j5 = cursorO.getLong(iO5);
                    long j6 = cursorO.getLong(iO6);
                    String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i11 = cursorO.getInt(iO8);
                    cw8VarD.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i11);
                    int i12 = cursorO.getInt(iO9);
                    cw8VarD.a().getClass();
                    ls8 ls8VarB = p29.b(i12);
                    long j7 = cursorO.getLong(iO10);
                    String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i10;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i10;
                    }
                    byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8VarD.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    i10 = i;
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
                    arrayList.add(new jp8(j, j2, j3, j4, j5, j6, string4, bp8VarT, ls8VarB, j7, string5, string, jj7VarB, i14, z, i16, j8, z2, j9, string2, string3, j10, j11, iA, j12, i25, i27, i29, j13, i32, i34, j14, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i8;
                    iO12 = i7;
                    iO34 = i6;
                }
                cursorO.close();
                pecVar.m();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    jp8 jp8Var = (jp8) it2.next();
                    p10 p10VarI = jp8Var.m.I();
                    ((of3) this.b).accept(p10VarI);
                    jj7 jj7VarC = p10VarI.c();
                    necVar.d().m(new eve(jp8Var.a, jj7VarC, fu7.c(jj7VarC)));
                }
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

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00d4, code lost:
    
        if (r6.o() == false) goto L36;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0356  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2124
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.px4.run():void");
    }

    public /* synthetic */ px4(Object obj, Executor executor, Object obj2, int i) {
        this.a = i;
        this.c = obj;
        this.b = executor;
        this.o = obj2;
    }

    public /* synthetic */ px4(List list, nec necVar) {
        this.a = 27;
        bp8 bp8Var = bp8.Z;
        this.c = list;
        this.o = necVar;
        this.b = bp8Var;
    }
}
