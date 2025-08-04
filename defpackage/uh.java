package defpackage;

import android.database.Cursor;
import android.os.Binder;
import android.os.Process;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class uh implements Callable {
    public final /* synthetic */ int a;
    public Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uh(Object obj, int i, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    private final Object a() {
        Cursor cursorO = ((mud) this.c).a.o((pec) this.b, null);
        try {
            int iO = gp0.o(cursorO, "id");
            int iO2 = gp0.o(cursorO, "name");
            int iO3 = gp0.o(cursorO, "icon_url");
            int iO4 = gp0.o(cursorO, "author_id");
            int iO5 = gp0.o(cursorO, "created_time");
            int iO6 = gp0.o(cursorO, "updated_time");
            int iO7 = gp0.o(cursorO, "link");
            int iO8 = gp0.o(cursorO, "stickers");
            int iO9 = gp0.o(cursorO, "draft");
            ArrayList arrayList = new ArrayList(cursorO.getCount());
            while (cursorO.moveToNext()) {
                cud cudVar = new cud();
                cudVar.a = cursorO.getLong(iO);
                if (cursorO.isNull(iO2)) {
                    cudVar.b = null;
                } else {
                    cudVar.b = cursorO.getString(iO2);
                }
                if (cursorO.isNull(iO3)) {
                    cudVar.c = null;
                } else {
                    cudVar.c = cursorO.getString(iO3);
                }
                cudVar.d = cursorO.getLong(iO4);
                cudVar.e = cursorO.getLong(iO5);
                cudVar.f = cursorO.getLong(iO6);
                if (cursorO.isNull(iO7)) {
                    cudVar.g = null;
                } else {
                    cudVar.g = cursorO.getString(iO7);
                }
                cudVar.h = js.G(cursorO.isNull(iO8) ? null : cursorO.getString(iO8));
                cudVar.i = cursorO.getInt(iO9) != 0;
                arrayList.add(cudVar);
            }
            cursorO.close();
            return arrayList;
        } catch (Throwable th) {
            cursorO.close();
            throw th;
        }
    }

    private final Object b() {
        yxe yxeVar = (yxe) this.c;
        tdc tdcVar = yxeVar.e;
        aec aecVar = yxeVar.a;
        yz5 yz5VarF = tdcVar.f();
        String str = (String) this.b;
        if (str == null) {
            yz5VarF.W(1);
        } else {
            yz5VarF.f(1, str);
        }
        try {
            aecVar.c();
            try {
                yz5VarF.n();
                aecVar.r();
                tdcVar.u(yz5VarF);
                return null;
            } finally {
                aecVar.l();
            }
        } catch (Throwable th) {
            tdcVar.u(yz5VarF);
            throw th;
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
        int i;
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
        ep4 ep4Var;
        jue jueVar = jue.a;
        rr9 rr9Var = null;
        String string = null;
        wzb wzbVar = null;
        Object obj = this.c;
        switch (this.a) {
            case 0:
                wh whVar = (wh) obj;
                aec aecVar = whVar.a;
                aecVar.c();
                try {
                    whVar.b.B((List) this.b);
                    aecVar.r();
                    return jueVar;
                } finally {
                    aecVar.l();
                }
            case 1:
                oj ojVar = (oj) obj;
                aec aecVar2 = ojVar.a;
                aecVar2.c();
                try {
                    ojVar.b.B((List) this.b);
                    aecVar2.r();
                    return jueVar;
                } finally {
                    aecVar2.l();
                }
            case 2:
                Cursor cursorO = ((oj) obj).a.o((pec) this.b, null);
                try {
                    int iO27 = gp0.o(cursorO, "id");
                    int iO28 = gp0.o(cursorO, "name");
                    int iO29 = gp0.o(cursorO, "icon_url");
                    int iO30 = gp0.o(cursorO, "icon_lottie_url");
                    int iO31 = gp0.o(cursorO, "update_time");
                    int iO32 = gp0.o(cursorO, "animoji_ids");
                    ArrayList arrayList = new ArrayList(cursorO.getCount());
                    while (cursorO.moveToNext()) {
                        arrayList.add(new nj(cursorO.getLong(iO27), cursorO.isNull(iO28) ? null : cursorO.getString(iO28), cursorO.isNull(iO29) ? null : cursorO.getString(iO29), cursorO.isNull(iO30) ? null : cursorO.getString(iO30), cursorO.getLong(iO31), js.G(cursorO.isNull(iO32) ? null : cursorO.getString(iO32))));
                    }
                    return arrayList;
                } finally {
                }
            case 3:
                kb1 kb1Var = (kb1) obj;
                th thVar = kb1Var.b;
                aec aecVar3 = kb1Var.a;
                yz5 yz5VarF = thVar.f();
                String str = (String) this.b;
                if (str == null) {
                    yz5VarF.W(1);
                } else {
                    yz5VarF.f(1, str);
                }
                try {
                    aecVar3.c();
                    try {
                        yz5VarF.n();
                        aecVar3.r();
                        thVar.u(yz5VarF);
                        return null;
                    } finally {
                        aecVar3.l();
                    }
                } catch (Throwable th) {
                    thVar.u(yz5VarF);
                    throw th;
                }
            case 4:
                Cursor cursorO2 = ((kb1) obj).a.o((pec) this.b, null);
                try {
                    int iO33 = gp0.o(cursorO2, "conversation_id");
                    int iO34 = gp0.o(cursorO2, ApiProtocol.KEY_JOIN_LINK);
                    int iO35 = gp0.o(cursorO2, "started_at");
                    ArrayList arrayList2 = new ArrayList(cursorO2.getCount());
                    while (cursorO2.moveToNext()) {
                        String string2 = cursorO2.isNull(iO33) ? null : cursorO2.getString(iO33);
                        String string3 = cursorO2.isNull(iO34) ? null : cursorO2.getString(iO34);
                        long j = cursorO2.getLong(iO35);
                        pa1 pa1Var = new pa1();
                        pa1Var.a = string2;
                        pa1Var.b = string3;
                        pa1Var.c = j;
                        arrayList2.add(pa1Var);
                    }
                    return arrayList2;
                } finally {
                }
            case 5:
                nm4 nm4Var = (nm4) obj;
                aec aecVar4 = nm4Var.a;
                aecVar4.c();
                try {
                    nm4Var.b.C((hm4) this.b);
                    aecVar4.r();
                    aecVar4.l();
                    return null;
                } catch (Throwable th2) {
                    aecVar4.l();
                    throw th2;
                }
            case 6:
                Cursor cursorO3 = ((y95) obj).a.o((pec) this.b, null);
                try {
                    ArrayList arrayList3 = new ArrayList(cursorO3.getCount());
                    while (cursorO3.moveToNext()) {
                        arrayList3.add(cursorO3.isNull(0) ? null : Long.valueOf(cursorO3.getLong(0)));
                    }
                    return arrayList3;
                } finally {
                }
            case 7:
                Cursor cursorO4 = ((ha5) obj).a.o((pec) this.b, null);
                try {
                    ArrayList arrayList4 = new ArrayList(cursorO4.getCount());
                    while (cursorO4.moveToNext()) {
                        arrayList4.add(cursorO4.isNull(0) ? null : Long.valueOf(cursorO4.getLong(0)));
                    }
                    return arrayList4;
                } finally {
                }
            case 8:
                na5 na5Var = (na5) obj;
                aec aecVar5 = na5Var.a;
                aecVar5.c();
                try {
                    na5Var.b.B((Iterable) this.b);
                    aecVar5.r();
                    return jueVar;
                } finally {
                    aecVar5.l();
                }
            case 9:
                aec aecVar6 = ((na5) obj).a;
                pec pecVar3 = (pec) this.b;
                Cursor cursorO5 = aecVar6.o(pecVar3, null);
                try {
                    iO = gp0.o(cursorO5, "push_id");
                    iO2 = gp0.o(cursorO5, "chat_id");
                    iO3 = gp0.o(cursorO5, "msg_id");
                    iO4 = gp0.o(cursorO5, "analytics_status");
                    iO5 = gp0.o(cursorO5, "suid");
                    iO6 = gp0.o(cursorO5, "content_length");
                    iO7 = gp0.o(cursorO5, "sent_time");
                    iO8 = gp0.o(cursorO5, "event_key");
                    iO9 = gp0.o(cursorO5, "fcm_sent_time");
                    iO10 = gp0.o(cursorO5, "received_time");
                    iO11 = gp0.o(cursorO5, "push_type");
                    iO12 = gp0.o(cursorO5, "time");
                    iO13 = gp0.o(cursorO5, "created_time");
                    pecVar = pecVar3;
                } catch (Throwable th3) {
                    th = th3;
                    pecVar = pecVar3;
                }
                try {
                    ArrayList arrayList5 = new ArrayList(cursorO5.getCount());
                    while (cursorO5.moveToNext()) {
                        long j2 = cursorO5.getLong(iO);
                        long j3 = cursorO5.getLong(iO2);
                        long j4 = cursorO5.getLong(iO3);
                        int i2 = cursorO5.getInt(iO4);
                        int i3 = iO;
                        int[] iArrW = hr1.w(3);
                        int i4 = iO2;
                        int length = iArrW.length;
                        int i5 = iO3;
                        int i6 = 0;
                        while (true) {
                            if (i6 < length) {
                                i = iArrW[i6];
                                int[] iArr = iArrW;
                                if (hr1.t(i) != i2) {
                                    i6++;
                                    iArrW = iArr;
                                }
                            } else {
                                i = 0;
                            }
                        }
                        arrayList5.add(new oa5(j2, j3, j4, i == 0 ? 1 : i, cursorO5.isNull(iO5) ? null : Long.valueOf(cursorO5.getLong(iO5)), cursorO5.getLong(iO6), cursorO5.isNull(iO7) ? null : Long.valueOf(cursorO5.getLong(iO7)), cursorO5.isNull(iO8) ? null : cursorO5.getString(iO8), cursorO5.getLong(iO9), cursorO5.getLong(iO10), cursorO5.isNull(iO11) ? null : cursorO5.getString(iO11), cursorO5.getLong(iO12), cursorO5.getLong(iO13)));
                        iO = i3;
                        iO2 = i4;
                        iO3 = i5;
                    }
                    cursorO5.close();
                    pecVar.m();
                    return arrayList5;
                } catch (Throwable th4) {
                    th = th4;
                    cursorO5.close();
                    pecVar.m();
                    throw th;
                }
            case 10:
                eb5 eb5Var = (eb5) obj;
                aec aecVar7 = eb5Var.a;
                aecVar7.c();
                try {
                    eb5Var.b.B((Iterable) this.b);
                    aecVar7.r();
                    return jueVar;
                } finally {
                    aecVar7.l();
                }
            case 11:
                Cursor cursorO6 = ((eb5) obj).a.o((pec) this.b, null);
                try {
                    int iO36 = gp0.o(cursorO6, "chat_id");
                    int iO37 = gp0.o(cursorO6, "last_notify_msg_id");
                    ArrayList arrayList6 = new ArrayList(cursorO6.getCount());
                    while (cursorO6.moveToNext()) {
                        arrayList6.add(new fb5(cursorO6.getLong(iO36), cursorO6.getLong(iO37)));
                    }
                    return arrayList6;
                } finally {
                }
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                et8 et8Var = (et8) obj;
                aec aecVar8 = et8Var.a;
                aecVar8.c();
                try {
                    et8Var.b.C((at8) this.b);
                    aecVar8.r();
                    aecVar8.l();
                    return null;
                } catch (Throwable th5) {
                    aecVar8.l();
                    throw th5;
                }
            case 13:
                ww wwVar = (ww) obj;
                wwVar.X.set(true);
                try {
                    Process.setThreadPriority(10);
                    wwVar.a();
                    Binder.flushPendingCommands();
                    return null;
                } finally {
                }
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                aec aecVar9 = ((xp9) obj).a;
                pec pecVar4 = (pec) this.b;
                Cursor cursorO7 = aecVar9.o(pecVar4, null);
                try {
                    iO14 = gp0.o(cursorO7, "chat_id");
                    iO15 = gp0.o(cursorO7, "message_id");
                    iO16 = gp0.o(cursorO7, "type");
                    iO17 = gp0.o(cursorO7, "chat_title");
                    iO18 = gp0.o(cursorO7, "sender_user_name");
                    iO19 = gp0.o(cursorO7, "sender_user_id");
                    iO20 = gp0.o(cursorO7, "time");
                    iO21 = gp0.o(cursorO7, "text");
                    iO22 = gp0.o(cursorO7, "push_id");
                    iO23 = gp0.o(cursorO7, "event_key");
                    iO24 = gp0.o(cursorO7, "large_image_url");
                    iO25 = gp0.o(cursorO7, "fire_m");
                    iO26 = gp0.o(cursorO7, "has_any_error");
                    pecVar2 = pecVar4;
                } catch (Throwable th6) {
                    th = th6;
                    pecVar2 = pecVar4;
                }
                try {
                    ArrayList arrayList7 = new ArrayList(cursorO7.getCount());
                    while (cursorO7.moveToNext()) {
                        long j5 = cursorO7.getLong(iO14);
                        long j6 = cursorO7.getLong(iO15);
                        String string4 = cursorO7.isNull(iO16) ? null : cursorO7.getString(iO16);
                        gb5[] gb5VarArr = gb5.b;
                        arrayList7.add(new cb5(j5, j6, udd.x(string4), cursorO7.isNull(iO17) ? null : cursorO7.getString(iO17), cursorO7.isNull(iO18) ? null : cursorO7.getString(iO18), cursorO7.getLong(iO19), cursorO7.getLong(iO20), cursorO7.isNull(iO21) ? null : cursorO7.getString(iO21), cursorO7.getLong(iO22), cursorO7.isNull(iO23) ? null : cursorO7.getString(iO23), cursorO7.isNull(iO24) ? null : cursorO7.getString(iO24), cursorO7.getInt(iO25) != 0, cursorO7.getInt(iO26) != 0));
                    }
                    cursorO7.close();
                    pecVar2.m();
                    return arrayList7;
                } catch (Throwable th7) {
                    th = th7;
                    cursorO7.close();
                    pecVar2.m();
                    throw th;
                }
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                xp9 xp9Var = (xp9) obj;
                aec aecVar10 = xp9Var.a;
                aecVar10.c();
                try {
                    xp9Var.b.C((cb5) this.b);
                    aecVar10.r();
                    return jueVar;
                } finally {
                    aecVar10.l();
                }
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                Cursor cursorO8 = ((dq9) obj).a.o((pec) this.b, null);
                try {
                    int iO38 = gp0.o(cursorO8, "chat_id");
                    int iO39 = gp0.o(cursorO8, "mark");
                    ArrayList arrayList8 = new ArrayList(cursorO8.getCount());
                    while (cursorO8.moveToNext()) {
                        arrayList8.add(new jp9(cursorO8.getLong(iO38), cursorO8.getLong(iO39)));
                    }
                    return arrayList8;
                } finally {
                }
            case LangUtils.HASH_SEED /* 17 */:
                Cursor cursorO9 = ((ur9) obj).a.o((pec) this.b, null);
                try {
                    int iO40 = gp0.o(cursorO9, "chat_id");
                    int iO41 = gp0.o(cursorO9, "message_id");
                    int iO42 = gp0.o(cursorO9, "time");
                    int iO43 = gp0.o(cursorO9, "fcm");
                    int iO44 = gp0.o(cursorO9, "drop_reason");
                    if (cursorO9.moveToFirst()) {
                        long j7 = cursorO9.getLong(iO40);
                        long j8 = cursorO9.getLong(iO41);
                        long j9 = cursorO9.getLong(iO42);
                        Integer numValueOf = cursorO9.isNull(iO43) ? null : Integer.valueOf(cursorO9.getInt(iO43));
                        Boolean boolValueOf = numValueOf == null ? null : Boolean.valueOf(numValueOf.intValue() != 0);
                        String string5 = cursorO9.isNull(iO44) ? null : cursorO9.getString(iO44);
                        ep4[] ep4VarArr = ep4.b;
                        if (string5 == null) {
                            ep4Var = null;
                            rr9Var = new rr9(j7, j8, j9, boolValueOf, ep4Var);
                        } else {
                            for (ep4 ep4Var2 : ep4.b) {
                                if (p0e.M(ep4Var2.a, string5, true)) {
                                    ep4Var = ep4Var2;
                                    rr9Var = new rr9(j7, j8, j9, boolValueOf, ep4Var);
                                }
                            }
                            ep4Var = null;
                            rr9Var = new rr9(j7, j8, j9, boolValueOf, ep4Var);
                        }
                    }
                    return rr9Var;
                } finally {
                }
            case 18:
                xzb xzbVar = (xzb) obj;
                aec aecVar11 = xzbVar.a;
                aecVar11.c();
                try {
                    xzbVar.b.C((wzb) this.b);
                    aecVar11.r();
                    return jueVar;
                } finally {
                    aecVar11.l();
                }
            case 19:
                Cursor cursorO10 = ((xzb) obj).a.o((pec) this.b, null);
                try {
                    int iO45 = gp0.o(cursorO10, "id");
                    int iO46 = gp0.o(cursorO10, "update_time");
                    int iO47 = gp0.o(cursorO10, "reactions");
                    if (cursorO10.moveToFirst()) {
                        String string6 = cursorO10.isNull(iO45) ? null : cursorO10.getString(iO45);
                        long j10 = cursorO10.getLong(iO46);
                        if (!cursorO10.isNull(iO47)) {
                            string = cursorO10.getString(iO47);
                        }
                        wzbVar = new wzb(j10, string6, js.G(string));
                    }
                    return wzbVar;
                } finally {
                }
            case 20:
                b2c b2cVar = (b2c) obj;
                aec aecVar12 = b2cVar.a;
                aecVar12.c();
                try {
                    b2cVar.b.C((c2c) this.b);
                    aecVar12.r();
                    return null;
                } finally {
                    aecVar12.l();
                }
            case 21:
                udc udcVar = (udc) obj;
                aec aecVar13 = udcVar.a;
                aecVar13.c();
                try {
                    Long lValueOf = Long.valueOf(udcVar.b.D((hdc) this.b));
                    aecVar13.r();
                    return lValueOf;
                } finally {
                }
            case 22:
                udc udcVar2 = (udc) obj;
                aec aecVar14 = udcVar2.a;
                aecVar14.c();
                try {
                    udcVar2.c.B((List) this.b);
                    aecVar14.r();
                    return jueVar;
                } finally {
                }
            case 23:
                Cursor cursorO11 = ((aec) ((wwc) obj).b).o((pec) this.b, null);
                try {
                    int iO48 = gp0.o(cursorO11, "id");
                    int iO49 = gp0.o(cursorO11, "selectedMentionType");
                    ArrayList arrayList9 = new ArrayList(cursorO11.getCount());
                    while (cursorO11.moveToNext()) {
                        long j11 = cursorO11.getLong(iO48);
                        int i7 = cursorO11.getInt(iO49);
                        arrayList9.add(new vwc(j11, (i7 != 0 && i7 == 1) ? 2 : 1));
                    }
                    return arrayList9;
                } finally {
                }
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                mud mudVar = (mud) obj;
                aec aecVar15 = mudVar.a;
                aecVar15.c();
                try {
                    mudVar.b.B((List) this.b);
                    aecVar15.r();
                    return null;
                } finally {
                    aecVar15.l();
                }
            case 25:
                return a();
            case 26:
                yxe yxeVar = (yxe) obj;
                aec aecVar16 = yxeVar.a;
                aecVar16.c();
                try {
                    yxeVar.b.C((gwe) this.b);
                    aecVar16.r();
                    return null;
                } finally {
                    aecVar16.l();
                }
            case 27:
                return b();
            default:
                e3f e3fVar = (e3f) obj;
                aec aecVar17 = e3fVar.a;
                aecVar17.c();
                try {
                    e3fVar.b.C((c3f) this.b);
                    aecVar17.r();
                    return null;
                } finally {
                    aecVar17.l();
                }
        }
    }

    public void finalize() throws Throwable {
        switch (this.a) {
            case 4:
                ((pec) this.b).m();
                break;
            case 6:
                ((pec) this.b).m();
                break;
            case 7:
                ((pec) this.b).m();
                break;
            case 23:
                ((pec) this.b).m();
                break;
            case 25:
                ((pec) this.b).m();
                break;
            default:
                super.finalize();
                break;
        }
    }

    public uh(ww wwVar) {
        this.a = 13;
        this.c = wwVar;
    }
}
