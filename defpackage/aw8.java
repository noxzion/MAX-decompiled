package defpackage;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;

/* loaded from: classes2.dex */
public final class aw8 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ pec b;
    public final /* synthetic */ cw8 c;

    public /* synthetic */ aw8(cw8 cw8Var, pec pecVar, int i) {
        this.a = i;
        this.c = cw8Var;
        this.b = pecVar;
    }

    private final Object a() throws Throwable {
        pec pecVar;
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
        cw8 cw8Var = this.c;
        aec aecVar = cw8Var.a;
        pec pecVar2 = this.b;
        Cursor cursorO = aecVar.o(pecVar2, null);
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
            pecVar = pecVar2;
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
                    long j = cursorO.getLong(iO);
                    long j2 = cursorO.getLong(iO2);
                    long j3 = cursorO.getLong(iO3);
                    long j4 = cursorO.getLong(iO4);
                    long j5 = cursorO.getLong(iO5);
                    long j6 = cursorO.getLong(iO6);
                    String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i9 = cursorO.getInt(iO8);
                    cw8Var.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i9);
                    int i10 = cursorO.getInt(iO9);
                    cw8Var.a().getClass();
                    ls8 ls8VarB = p29.b(i10);
                    long j7 = cursorO.getLong(iO10);
                    String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i8;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i8;
                    }
                    byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8Var.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    i8 = i;
                    int i11 = iO14;
                    int i12 = cursorO.getInt(i11);
                    iO14 = i11;
                    int i13 = iO15;
                    boolean z2 = cursorO.getInt(i13) != 0;
                    int i14 = iO16;
                    int i15 = cursorO.getInt(i14);
                    int i16 = iO17;
                    long j8 = cursorO.getLong(i16);
                    iO17 = i16;
                    int i17 = iO18;
                    if (cursorO.getInt(i17) != 0) {
                        iO18 = i17;
                        i2 = iO19;
                        z = true;
                    } else {
                        iO18 = i17;
                        i2 = iO19;
                        z = false;
                    }
                    long j9 = cursorO.getLong(i2);
                    iO19 = i2;
                    int i18 = iO20;
                    if (cursorO.isNull(i18)) {
                        iO20 = i18;
                        i3 = iO21;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i18);
                        iO20 = i18;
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
                    long j10 = cursorO.getLong(i4);
                    iO22 = i4;
                    int i19 = iO23;
                    long j11 = cursorO.getLong(i19);
                    iO23 = i19;
                    int i20 = iO24;
                    int i21 = cursorO.getInt(i20);
                    cw8Var.a().getClass();
                    int iA = us8.a(i21);
                    iO24 = i20;
                    int i22 = iO25;
                    long j12 = cursorO.getLong(i22);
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
                    long j13 = cursorO.getLong(i29);
                    iO29 = i29;
                    int i30 = iO30;
                    int i31 = cursorO.getInt(i30);
                    iO30 = i30;
                    int i32 = iO31;
                    int i33 = cursorO.getInt(i32);
                    iO31 = i32;
                    int i34 = iO32;
                    long j14 = cursorO.getLong(i34);
                    iO32 = i34;
                    int i35 = iO33;
                    byte[] blob3 = cursorO.isNull(i35) ? null : cursorO.getBlob(i35);
                    cw8Var.a().getClass();
                    List listA = p29.a(blob3);
                    iO33 = i35;
                    int i36 = iO34;
                    if (cursorO.isNull(i36)) {
                        i5 = i36;
                        i6 = iO;
                        blob = null;
                    } else {
                        i5 = i36;
                        blob = cursorO.getBlob(i36);
                        i6 = iO;
                    }
                    yr8 yr8VarC = cw8Var.a().c(blob);
                    int i37 = iO35;
                    if (cursorO.isNull(i37)) {
                        i7 = iO36;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i37));
                        i7 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                    if (numValueOf == null) {
                        iO35 = i37;
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i37;
                    }
                    arrayList.add(new jp8(j, j2, j3, j4, j5, j6, string4, bp8VarT, ls8VarB, j7, string5, string, jj7VarB, i12, z2, i15, j8, z, j9, string2, string3, j10, j11, iA, j12, i24, i26, i28, j13, i31, i33, j14, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i7;
                    iO15 = i13;
                    iO = i6;
                    iO16 = i14;
                    iO34 = i5;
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
            pecVar = pecVar2;
        }
    }

    private final Object b() throws Throwable {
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
        jp8 jp8Var;
        String string;
        int i;
        String string2;
        int i2;
        Boolean boolValueOf;
        cw8 cw8Var = this.c;
        aec aecVar = cw8Var.a;
        pec pecVar2 = this.b;
        Cursor cursorO = aecVar.o(pecVar2, null);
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
            pecVar = pecVar2;
        } catch (Throwable th) {
            th = th;
            pecVar = pecVar2;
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
            if (cursorO.moveToFirst()) {
                long j = cursorO.getLong(iO);
                long j2 = cursorO.getLong(iO2);
                long j3 = cursorO.getLong(iO3);
                long j4 = cursorO.getLong(iO4);
                long j5 = cursorO.getLong(iO5);
                long j6 = cursorO.getLong(iO6);
                String string3 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                int i3 = cursorO.getInt(iO8);
                cw8Var.a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i3);
                int i4 = cursorO.getInt(iO9);
                cw8Var.a().getClass();
                ls8 ls8VarB = p29.b(i4);
                long j7 = cursorO.getLong(iO10);
                String string4 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                String string5 = cursorO.isNull(iO12) ? null : cursorO.getString(iO12);
                byte[] blob = cursorO.isNull(iO13) ? null : cursorO.getBlob(iO13);
                cw8Var.a().getClass();
                jj7 jj7VarB = fu7.b(blob);
                int i5 = cursorO.getInt(iO14);
                boolean z = cursorO.getInt(iO15) != 0;
                int i6 = cursorO.getInt(iO16);
                long j8 = cursorO.getLong(iO17);
                boolean z2 = cursorO.getInt(iO18) != 0;
                long j9 = cursorO.getLong(iO19);
                if (cursorO.isNull(iO20)) {
                    i = iO21;
                    string = null;
                } else {
                    string = cursorO.getString(iO20);
                    i = iO21;
                }
                if (cursorO.isNull(i)) {
                    i2 = iO22;
                    string2 = null;
                } else {
                    string2 = cursorO.getString(i);
                    i2 = iO22;
                }
                long j10 = cursorO.getLong(i2);
                long j11 = cursorO.getLong(iO23);
                int i7 = cursorO.getInt(iO24);
                cw8Var.a().getClass();
                int iA = us8.a(i7);
                long j12 = cursorO.getLong(iO25);
                int i8 = cursorO.getInt(iO26);
                int i9 = cursorO.getInt(iO27);
                int i10 = cursorO.getInt(iO28);
                long j13 = cursorO.getLong(iO29);
                int i11 = cursorO.getInt(iO30);
                int i12 = cursorO.getInt(iO31);
                long j14 = cursorO.getLong(iO32);
                byte[] blob2 = cursorO.isNull(iO33) ? null : cursorO.getBlob(iO33);
                cw8Var.a().getClass();
                List listA = p29.a(blob2);
                yr8 yr8VarC = cw8Var.a().c(cursorO.isNull(iO34) ? null : cursorO.getBlob(iO34));
                Long lValueOf = cursorO.isNull(iO35) ? null : Long.valueOf(cursorO.getLong(iO35));
                Integer numValueOf = cursorO.isNull(iO36) ? null : Integer.valueOf(cursorO.getInt(iO36));
                if (numValueOf == null) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                }
                jp8Var = new jp8(j, j2, j3, j4, j5, j6, string3, bp8VarT, ls8VarB, j7, string4, string5, jj7VarB, i5, z, i6, j8, z2, j9, string, string2, j10, j11, iA, j12, i8, i9, i10, j13, i11, i12, j14, listA, yr8VarC, lValueOf, boolValueOf);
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

    private final Object c() throws Throwable {
        pec pecVar;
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
        cw8 cw8Var = this.c;
        aec aecVar = cw8Var.a;
        pec pecVar2 = this.b;
        Cursor cursorO = aecVar.o(pecVar2, null);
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
            pecVar = pecVar2;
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
                    long j = cursorO.getLong(iO);
                    long j2 = cursorO.getLong(iO2);
                    long j3 = cursorO.getLong(iO3);
                    long j4 = cursorO.getLong(iO4);
                    long j5 = cursorO.getLong(iO5);
                    long j6 = cursorO.getLong(iO6);
                    String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i9 = cursorO.getInt(iO8);
                    cw8Var.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i9);
                    int i10 = cursorO.getInt(iO9);
                    cw8Var.a().getClass();
                    ls8 ls8VarB = p29.b(i10);
                    long j7 = cursorO.getLong(iO10);
                    String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i8;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i8;
                    }
                    byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8Var.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    i8 = i;
                    int i11 = iO14;
                    int i12 = cursorO.getInt(i11);
                    iO14 = i11;
                    int i13 = iO15;
                    boolean z2 = cursorO.getInt(i13) != 0;
                    int i14 = iO16;
                    int i15 = cursorO.getInt(i14);
                    int i16 = iO17;
                    long j8 = cursorO.getLong(i16);
                    iO17 = i16;
                    int i17 = iO18;
                    if (cursorO.getInt(i17) != 0) {
                        iO18 = i17;
                        i2 = iO19;
                        z = true;
                    } else {
                        iO18 = i17;
                        i2 = iO19;
                        z = false;
                    }
                    long j9 = cursorO.getLong(i2);
                    iO19 = i2;
                    int i18 = iO20;
                    if (cursorO.isNull(i18)) {
                        iO20 = i18;
                        i3 = iO21;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i18);
                        iO20 = i18;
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
                    long j10 = cursorO.getLong(i4);
                    iO22 = i4;
                    int i19 = iO23;
                    long j11 = cursorO.getLong(i19);
                    iO23 = i19;
                    int i20 = iO24;
                    int i21 = cursorO.getInt(i20);
                    cw8Var.a().getClass();
                    int iA = us8.a(i21);
                    iO24 = i20;
                    int i22 = iO25;
                    long j12 = cursorO.getLong(i22);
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
                    long j13 = cursorO.getLong(i29);
                    iO29 = i29;
                    int i30 = iO30;
                    int i31 = cursorO.getInt(i30);
                    iO30 = i30;
                    int i32 = iO31;
                    int i33 = cursorO.getInt(i32);
                    iO31 = i32;
                    int i34 = iO32;
                    long j14 = cursorO.getLong(i34);
                    iO32 = i34;
                    int i35 = iO33;
                    byte[] blob3 = cursorO.isNull(i35) ? null : cursorO.getBlob(i35);
                    cw8Var.a().getClass();
                    List listA = p29.a(blob3);
                    iO33 = i35;
                    int i36 = iO34;
                    if (cursorO.isNull(i36)) {
                        i5 = i36;
                        i6 = iO;
                        blob = null;
                    } else {
                        i5 = i36;
                        blob = cursorO.getBlob(i36);
                        i6 = iO;
                    }
                    yr8 yr8VarC = cw8Var.a().c(blob);
                    int i37 = iO35;
                    if (cursorO.isNull(i37)) {
                        i7 = iO36;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i37));
                        i7 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                    if (numValueOf == null) {
                        iO35 = i37;
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i37;
                    }
                    arrayList.add(new jp8(j, j2, j3, j4, j5, j6, string4, bp8VarT, ls8VarB, j7, string5, string, jj7VarB, i12, z2, i15, j8, z, j9, string2, string3, j10, j11, iA, j12, i24, i26, i28, j13, i31, i33, j14, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i7;
                    iO15 = i13;
                    iO = i6;
                    iO16 = i14;
                    iO34 = i5;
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
            pecVar = pecVar2;
        }
    }

    private final Object d() throws Throwable {
        pec pecVar;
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
        cw8 cw8Var = this.c;
        aec aecVar = cw8Var.a;
        pec pecVar2 = this.b;
        Cursor cursorO = aecVar.o(pecVar2, null);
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
            pecVar = pecVar2;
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
                    long j = cursorO.getLong(iO);
                    long j2 = cursorO.getLong(iO2);
                    long j3 = cursorO.getLong(iO3);
                    long j4 = cursorO.getLong(iO4);
                    long j5 = cursorO.getLong(iO5);
                    long j6 = cursorO.getLong(iO6);
                    String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i9 = cursorO.getInt(iO8);
                    cw8Var.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i9);
                    int i10 = cursorO.getInt(iO9);
                    cw8Var.a().getClass();
                    ls8 ls8VarB = p29.b(i10);
                    long j7 = cursorO.getLong(iO10);
                    String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i8;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i8;
                    }
                    byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8Var.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    i8 = i;
                    int i11 = iO14;
                    int i12 = cursorO.getInt(i11);
                    iO14 = i11;
                    int i13 = iO15;
                    boolean z2 = cursorO.getInt(i13) != 0;
                    int i14 = iO16;
                    int i15 = cursorO.getInt(i14);
                    int i16 = iO17;
                    long j8 = cursorO.getLong(i16);
                    iO17 = i16;
                    int i17 = iO18;
                    if (cursorO.getInt(i17) != 0) {
                        iO18 = i17;
                        i2 = iO19;
                        z = true;
                    } else {
                        iO18 = i17;
                        i2 = iO19;
                        z = false;
                    }
                    long j9 = cursorO.getLong(i2);
                    iO19 = i2;
                    int i18 = iO20;
                    if (cursorO.isNull(i18)) {
                        iO20 = i18;
                        i3 = iO21;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i18);
                        iO20 = i18;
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
                    long j10 = cursorO.getLong(i4);
                    iO22 = i4;
                    int i19 = iO23;
                    long j11 = cursorO.getLong(i19);
                    iO23 = i19;
                    int i20 = iO24;
                    int i21 = cursorO.getInt(i20);
                    cw8Var.a().getClass();
                    int iA = us8.a(i21);
                    iO24 = i20;
                    int i22 = iO25;
                    long j12 = cursorO.getLong(i22);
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
                    long j13 = cursorO.getLong(i29);
                    iO29 = i29;
                    int i30 = iO30;
                    int i31 = cursorO.getInt(i30);
                    iO30 = i30;
                    int i32 = iO31;
                    int i33 = cursorO.getInt(i32);
                    iO31 = i32;
                    int i34 = iO32;
                    long j14 = cursorO.getLong(i34);
                    iO32 = i34;
                    int i35 = iO33;
                    byte[] blob3 = cursorO.isNull(i35) ? null : cursorO.getBlob(i35);
                    cw8Var.a().getClass();
                    List listA = p29.a(blob3);
                    iO33 = i35;
                    int i36 = iO34;
                    if (cursorO.isNull(i36)) {
                        i5 = i36;
                        i6 = iO;
                        blob = null;
                    } else {
                        i5 = i36;
                        blob = cursorO.getBlob(i36);
                        i6 = iO;
                    }
                    yr8 yr8VarC = cw8Var.a().c(blob);
                    int i37 = iO35;
                    if (cursorO.isNull(i37)) {
                        i7 = iO36;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i37));
                        i7 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                    if (numValueOf == null) {
                        iO35 = i37;
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i37;
                    }
                    arrayList.add(new jp8(j, j2, j3, j4, j5, j6, string4, bp8VarT, ls8VarB, j7, string5, string, jj7VarB, i12, z2, i15, j8, z, j9, string2, string3, j10, j11, iA, j12, i24, i26, i28, j13, i31, i33, j14, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i7;
                    iO15 = i13;
                    iO = i6;
                    iO16 = i14;
                    iO34 = i5;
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
            pecVar = pecVar2;
        }
    }

    private final Object e() throws Throwable {
        pec pecVar;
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
        cw8 cw8Var = this.c;
        aec aecVar = cw8Var.a;
        pec pecVar2 = this.b;
        Cursor cursorO = aecVar.o(pecVar2, null);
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
            pecVar = pecVar2;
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
                    long j = cursorO.getLong(iO);
                    long j2 = cursorO.getLong(iO2);
                    long j3 = cursorO.getLong(iO3);
                    long j4 = cursorO.getLong(iO4);
                    long j5 = cursorO.getLong(iO5);
                    long j6 = cursorO.getLong(iO6);
                    String string4 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                    int i9 = cursorO.getInt(iO8);
                    cw8Var.a().getClass();
                    bp8.b.getClass();
                    bp8 bp8VarT = s59.t(i9);
                    int i10 = cursorO.getInt(iO9);
                    cw8Var.a().getClass();
                    ls8 ls8VarB = p29.b(i10);
                    long j7 = cursorO.getLong(iO10);
                    String string5 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                    if (cursorO.isNull(iO12)) {
                        i = i8;
                        string = null;
                    } else {
                        string = cursorO.getString(iO12);
                        i = i8;
                    }
                    byte[] blob2 = cursorO.isNull(i) ? null : cursorO.getBlob(i);
                    cw8Var.a().getClass();
                    jj7 jj7VarB = fu7.b(blob2);
                    i8 = i;
                    int i11 = iO14;
                    int i12 = cursorO.getInt(i11);
                    iO14 = i11;
                    int i13 = iO15;
                    boolean z2 = cursorO.getInt(i13) != 0;
                    int i14 = iO16;
                    int i15 = cursorO.getInt(i14);
                    int i16 = iO17;
                    long j8 = cursorO.getLong(i16);
                    iO17 = i16;
                    int i17 = iO18;
                    if (cursorO.getInt(i17) != 0) {
                        iO18 = i17;
                        i2 = iO19;
                        z = true;
                    } else {
                        iO18 = i17;
                        i2 = iO19;
                        z = false;
                    }
                    long j9 = cursorO.getLong(i2);
                    iO19 = i2;
                    int i18 = iO20;
                    if (cursorO.isNull(i18)) {
                        iO20 = i18;
                        i3 = iO21;
                        string2 = null;
                    } else {
                        string2 = cursorO.getString(i18);
                        iO20 = i18;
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
                    long j10 = cursorO.getLong(i4);
                    iO22 = i4;
                    int i19 = iO23;
                    long j11 = cursorO.getLong(i19);
                    iO23 = i19;
                    int i20 = iO24;
                    int i21 = cursorO.getInt(i20);
                    cw8Var.a().getClass();
                    int iA = us8.a(i21);
                    iO24 = i20;
                    int i22 = iO25;
                    long j12 = cursorO.getLong(i22);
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
                    long j13 = cursorO.getLong(i29);
                    iO29 = i29;
                    int i30 = iO30;
                    int i31 = cursorO.getInt(i30);
                    iO30 = i30;
                    int i32 = iO31;
                    int i33 = cursorO.getInt(i32);
                    iO31 = i32;
                    int i34 = iO32;
                    long j14 = cursorO.getLong(i34);
                    iO32 = i34;
                    int i35 = iO33;
                    byte[] blob3 = cursorO.isNull(i35) ? null : cursorO.getBlob(i35);
                    cw8Var.a().getClass();
                    List listA = p29.a(blob3);
                    iO33 = i35;
                    int i36 = iO34;
                    if (cursorO.isNull(i36)) {
                        i5 = i36;
                        i6 = iO;
                        blob = null;
                    } else {
                        i5 = i36;
                        blob = cursorO.getBlob(i36);
                        i6 = iO;
                    }
                    yr8 yr8VarC = cw8Var.a().c(blob);
                    int i37 = iO35;
                    if (cursorO.isNull(i37)) {
                        i7 = iO36;
                        lValueOf = null;
                    } else {
                        lValueOf = Long.valueOf(cursorO.getLong(i37));
                        i7 = iO36;
                    }
                    Integer numValueOf = cursorO.isNull(i7) ? null : Integer.valueOf(cursorO.getInt(i7));
                    if (numValueOf == null) {
                        iO35 = i37;
                        boolValueOf = null;
                    } else {
                        boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        iO35 = i37;
                    }
                    arrayList.add(new jp8(j, j2, j3, j4, j5, j6, string4, bp8VarT, ls8VarB, j7, string5, string, jj7VarB, i12, z2, i15, j8, z, j9, string2, string3, j10, j11, iA, j12, i24, i26, i28, j13, i31, i33, j14, listA, yr8VarC, lValueOf, boolValueOf));
                    iO36 = i7;
                    iO15 = i13;
                    iO = i6;
                    iO16 = i14;
                    iO34 = i5;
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
            pecVar = pecVar2;
        }
    }

    @Override // java.util.concurrent.Callable
    public final Object call() throws Throwable {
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
        jp8 jp8Var;
        String string;
        int i;
        String string2;
        int i2;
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
        String string3;
        int i3;
        int i4;
        boolean z;
        String string4;
        int i5;
        String string5;
        int i6;
        int i7;
        byte[] blob;
        int i8;
        Long lValueOf;
        int i9;
        Boolean boolValueOf2;
        switch (this.a) {
            case 0:
                cw8 cw8Var = this.c;
                aec aecVar = cw8Var.a;
                pec pecVar3 = this.b;
                Cursor cursorO = aecVar.o(pecVar3, null);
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
                    pecVar = pecVar3;
                } catch (Throwable th) {
                    th = th;
                    pecVar = pecVar3;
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
                    if (cursorO.moveToFirst()) {
                        long j = cursorO.getLong(iO);
                        long j2 = cursorO.getLong(iO2);
                        long j3 = cursorO.getLong(iO3);
                        long j4 = cursorO.getLong(iO4);
                        long j5 = cursorO.getLong(iO5);
                        long j6 = cursorO.getLong(iO6);
                        String string6 = cursorO.isNull(iO7) ? null : cursorO.getString(iO7);
                        int i10 = cursorO.getInt(iO8);
                        cw8Var.a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT = s59.t(i10);
                        int i11 = cursorO.getInt(iO9);
                        cw8Var.a().getClass();
                        ls8 ls8VarB = p29.b(i11);
                        long j7 = cursorO.getLong(iO10);
                        String string7 = cursorO.isNull(iO11) ? null : cursorO.getString(iO11);
                        String string8 = cursorO.isNull(iO12) ? null : cursorO.getString(iO12);
                        byte[] blob2 = cursorO.isNull(iO13) ? null : cursorO.getBlob(iO13);
                        cw8Var.a().getClass();
                        jj7 jj7VarB = fu7.b(blob2);
                        int i12 = cursorO.getInt(iO27);
                        boolean z2 = cursorO.getInt(iO28) != 0;
                        int i13 = cursorO.getInt(iO29);
                        long j8 = cursorO.getLong(iO30);
                        boolean z3 = cursorO.getInt(iO31) != 0;
                        long j9 = cursorO.getLong(iO32);
                        if (cursorO.isNull(iO33)) {
                            i = iO34;
                            string = null;
                        } else {
                            string = cursorO.getString(iO33);
                            i = iO34;
                        }
                        if (cursorO.isNull(i)) {
                            i2 = iO35;
                            string2 = null;
                        } else {
                            string2 = cursorO.getString(i);
                            i2 = iO35;
                        }
                        long j10 = cursorO.getLong(i2);
                        long j11 = cursorO.getLong(iO36);
                        int i14 = cursorO.getInt(iO37);
                        cw8Var.a().getClass();
                        int iA = us8.a(i14);
                        long j12 = cursorO.getLong(iO38);
                        int i15 = cursorO.getInt(iO39);
                        int i16 = cursorO.getInt(iO40);
                        int i17 = cursorO.getInt(iO41);
                        long j13 = cursorO.getLong(iO42);
                        int i18 = cursorO.getInt(iO43);
                        int i19 = cursorO.getInt(iO44);
                        long j14 = cursorO.getLong(iO45);
                        byte[] blob3 = cursorO.isNull(iO46) ? null : cursorO.getBlob(iO46);
                        cw8Var.a().getClass();
                        List listA = p29.a(blob3);
                        yr8 yr8VarC = cw8Var.a().c(cursorO.isNull(iO47) ? null : cursorO.getBlob(iO47));
                        Long lValueOf2 = cursorO.isNull(iO48) ? null : Long.valueOf(cursorO.getLong(iO48));
                        Integer numValueOf = cursorO.isNull(iO49) ? null : Integer.valueOf(cursorO.getInt(iO49));
                        if (numValueOf == null) {
                            boolValueOf = null;
                        } else {
                            boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                        }
                        jp8Var = new jp8(j, j2, j3, j4, j5, j6, string6, bp8VarT, ls8VarB, j7, string7, string8, jj7VarB, i12, z2, i13, j8, z3, j9, string, string2, j10, j11, iA, j12, i15, i16, i17, j13, i18, i19, j14, listA, yr8VarC, lValueOf2, boolValueOf);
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
            case 1:
                return a();
            case 2:
                return b();
            case 3:
                return c();
            case 4:
                return d();
            case 5:
                return e();
            default:
                cw8 cw8Var2 = this.c;
                aec aecVar2 = cw8Var2.a;
                pec pecVar4 = this.b;
                Cursor cursorO2 = aecVar2.o(pecVar4, null);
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
                    pecVar2 = pecVar4;
                } catch (Throwable th3) {
                    th = th3;
                    pecVar2 = pecVar4;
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
                    int i20 = iO26;
                    ArrayList arrayList = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        long j15 = cursorO2.getLong(iO14);
                        long j16 = cursorO2.getLong(iO15);
                        long j17 = cursorO2.getLong(iO16);
                        long j18 = cursorO2.getLong(iO17);
                        long j19 = cursorO2.getLong(iO18);
                        long j20 = cursorO2.getLong(iO19);
                        String string9 = cursorO2.isNull(iO20) ? null : cursorO2.getString(iO20);
                        int i21 = cursorO2.getInt(iO21);
                        cw8Var2.a().getClass();
                        bp8.b.getClass();
                        bp8 bp8VarT2 = s59.t(i21);
                        int i22 = cursorO2.getInt(iO22);
                        cw8Var2.a().getClass();
                        ls8 ls8VarB2 = p29.b(i22);
                        long j21 = cursorO2.getLong(iO23);
                        String string10 = cursorO2.isNull(iO24) ? null : cursorO2.getString(iO24);
                        if (cursorO2.isNull(iO25)) {
                            i3 = i20;
                            string3 = null;
                        } else {
                            string3 = cursorO2.getString(iO25);
                            i3 = i20;
                        }
                        byte[] blob4 = cursorO2.isNull(i3) ? null : cursorO2.getBlob(i3);
                        cw8Var2.a().getClass();
                        jj7 jj7VarB2 = fu7.b(blob4);
                        i20 = i3;
                        int i23 = iO50;
                        int i24 = cursorO2.getInt(i23);
                        iO50 = i23;
                        int i25 = iO51;
                        boolean z4 = cursorO2.getInt(i25) != 0;
                        int i26 = iO52;
                        int i27 = cursorO2.getInt(i26);
                        int i28 = iO53;
                        long j22 = cursorO2.getLong(i28);
                        iO53 = i28;
                        int i29 = iO54;
                        if (cursorO2.getInt(i29) != 0) {
                            iO54 = i29;
                            i4 = iO55;
                            z = true;
                        } else {
                            iO54 = i29;
                            i4 = iO55;
                            z = false;
                        }
                        long j23 = cursorO2.getLong(i4);
                        iO55 = i4;
                        int i30 = iO56;
                        if (cursorO2.isNull(i30)) {
                            iO56 = i30;
                            i5 = iO57;
                            string4 = null;
                        } else {
                            string4 = cursorO2.getString(i30);
                            iO56 = i30;
                            i5 = iO57;
                        }
                        if (cursorO2.isNull(i5)) {
                            iO57 = i5;
                            i6 = iO58;
                            string5 = null;
                        } else {
                            string5 = cursorO2.getString(i5);
                            iO57 = i5;
                            i6 = iO58;
                        }
                        long j24 = cursorO2.getLong(i6);
                        iO58 = i6;
                        int i31 = iO59;
                        long j25 = cursorO2.getLong(i31);
                        iO59 = i31;
                        int i32 = iO60;
                        int i33 = cursorO2.getInt(i32);
                        cw8Var2.a().getClass();
                        int iA2 = us8.a(i33);
                        iO60 = i32;
                        int i34 = iO61;
                        long j26 = cursorO2.getLong(i34);
                        iO61 = i34;
                        int i35 = iO62;
                        int i36 = cursorO2.getInt(i35);
                        iO62 = i35;
                        int i37 = iO63;
                        int i38 = cursorO2.getInt(i37);
                        iO63 = i37;
                        int i39 = iO64;
                        int i40 = cursorO2.getInt(i39);
                        iO64 = i39;
                        int i41 = iO65;
                        long j27 = cursorO2.getLong(i41);
                        iO65 = i41;
                        int i42 = iO66;
                        int i43 = cursorO2.getInt(i42);
                        iO66 = i42;
                        int i44 = iO67;
                        int i45 = cursorO2.getInt(i44);
                        iO67 = i44;
                        int i46 = iO68;
                        long j28 = cursorO2.getLong(i46);
                        iO68 = i46;
                        int i47 = iO69;
                        byte[] blob5 = cursorO2.isNull(i47) ? null : cursorO2.getBlob(i47);
                        cw8Var2.a().getClass();
                        List listA2 = p29.a(blob5);
                        iO69 = i47;
                        int i48 = iO70;
                        if (cursorO2.isNull(i48)) {
                            i7 = i48;
                            i8 = iO14;
                            blob = null;
                        } else {
                            i7 = i48;
                            blob = cursorO2.getBlob(i48);
                            i8 = iO14;
                        }
                        yr8 yr8VarC2 = cw8Var2.a().c(blob);
                        int i49 = iO71;
                        if (cursorO2.isNull(i49)) {
                            i9 = iO72;
                            lValueOf = null;
                        } else {
                            lValueOf = Long.valueOf(cursorO2.getLong(i49));
                            i9 = iO72;
                        }
                        Integer numValueOf2 = cursorO2.isNull(i9) ? null : Integer.valueOf(cursorO2.getInt(i9));
                        if (numValueOf2 == null) {
                            iO71 = i49;
                            boolValueOf2 = null;
                        } else {
                            boolValueOf2 = Boolean.valueOf(numValueOf2.intValue() != 0);
                            iO71 = i49;
                        }
                        arrayList.add(new jp8(j15, j16, j17, j18, j19, j20, string9, bp8VarT2, ls8VarB2, j21, string10, string3, jj7VarB2, i24, z4, i27, j22, z, j23, string4, string5, j24, j25, iA2, j26, i36, i38, i40, j27, i43, i45, j28, listA2, yr8VarC2, lValueOf, boolValueOf2));
                        iO72 = i9;
                        iO51 = i25;
                        iO14 = i8;
                        iO52 = i26;
                        iO70 = i7;
                    }
                    cursorO2.close();
                    pecVar2.m();
                    return arrayList;
                } catch (Throwable th4) {
                    th = th4;
                    cursorO2.close();
                    pecVar2.m();
                    throw th;
                }
        }
    }
}
