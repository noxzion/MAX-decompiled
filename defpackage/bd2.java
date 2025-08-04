package defpackage;

import android.database.Cursor;
import android.os.Handler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import ru.ok.messages.media.attaches.ActAttachesView;
import ru.ok.messages.media.chat.FrgChatMediaLoader;

/* loaded from: classes2.dex */
public final class bd2 {
    public final long a;
    public final long b;
    public final boolean c;
    public final Set f;
    public final Set g;
    public final qmc h;
    public final qmc i;
    public final qmc j;
    public boolean k;
    public boolean l;
    public long m;
    public long n;
    public final tt0 p;
    public final t52 q;
    public final to8 r;
    public final hb2 s;
    public final n1b t;
    public final rp8 u;
    public final ArrayList d = new ArrayList();
    public final HashSet e = new HashSet();
    public final Set o = Collections.newSetFromMap(new WeakHashMap());

    public bd2(long j, Long l, boolean z, HashSet hashSet, tt0 tt0Var, t52 t52Var, to8 to8Var, hb2 hb2Var, n1b n1bVar, rp8 rp8Var, qmc qmcVar, qmc qmcVar2, qmc qmcVar3) {
        this.p = tt0Var;
        this.q = t52Var;
        this.r = to8Var;
        this.s = hb2Var;
        this.t = n1bVar;
        this.u = rp8Var;
        this.a = j;
        this.c = z;
        this.b = l.longValue();
        this.f = hashSet;
        this.g = d(hashSet);
        this.h = qmcVar;
        this.i = qmcVar2;
        this.j = qmcVar3;
        udd.q("bd2", "newInstance: chatId = " + j + ", initialMessageId = " + l);
    }

    public static Set d(Set set) {
        return kg8.a.equals(set) ? e00.G0 : kg8.b.equals(set) ? e00.J0 : kg8.c.equals(set) ? e00.K0 : kg8.d.equals(set) ? e00.H0 : kg8.g.equals(set) ? e00.L0 : kg8.f.equals(set) ? e00.I0 : kg8.h.equals(set) ? e00.M0 : Collections.emptySet();
    }

    public final ArrayList a(List list, boolean z) {
        HashSet hashSet;
        udd.q("bd2", "addMessages count = " + list.size());
        if (!this.c) {
            Collections.reverse(list);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            hashSet = this.e;
            if (!zHasNext) {
                break;
            }
            xm8 xm8Var = (xm8) it.next();
            if (!xm8Var.a.r() && !hashSet.contains(Long.valueOf(xm8Var.a.b))) {
                arrayList.add(xm8Var);
            }
        }
        udd.q("bd2", "addMessages count after checkExists = " + arrayList.size());
        if (arrayList.size() > 0) {
            ArrayList arrayList2 = this.d;
            if (z) {
                arrayList2.addAll(arrayList);
            } else {
                arrayList2.addAll(0, arrayList);
            }
            ArrayList arrayList3 = new ArrayList(arrayList.size());
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                try {
                    arrayList3.add(Long.valueOf(((xm8) it2.next()).a.b));
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            hashSet.addAll(arrayList3);
        }
        return arrayList;
    }

    public final void b(boolean z) {
        new mv9(1, new xc2(this, z)).m(this.j).i(this.h).k(new pn1(new xc2(this, z), 2, z3d.k));
    }

    public final void c() {
        Set<ad2> set = this.o;
        if (set != null) {
            for (ad2 ad2Var : set) {
            }
        }
    }

    public final yc2 e(boolean z) throws Throwable {
        h62 h62Var;
        pec pecVar;
        int iO;
        int iO2;
        int iO3;
        int iO4;
        int iO5;
        int iO6;
        int iO7;
        i22 i22Var;
        int iO8;
        int iO9;
        int iO10;
        int iO11;
        int iO12;
        int iO13;
        String string;
        int i;
        int i2;
        boolean z2;
        int i3;
        boolean z3;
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
        long j = this.a;
        t52 t52Var = this.q;
        i22 i22VarB = t52Var.B(j);
        if (i22VarB == null) {
            return new yc2(Collections.emptyList(), false, false, 0, 100, 0);
        }
        o62 o62Var = i22VarB.b;
        Set set = this.g;
        b62 b62VarH = t52.H(o62Var, set);
        boolean zK = t52.K(o62Var, set);
        hb2 hb2Var = this.s;
        if (zK && b62VarH.a != null) {
            hb2Var.getClass();
            h62 h62Var2 = b62VarH.a;
            long j2 = h62Var2.a;
            cw8 cw8VarD = ((hz3) hb2Var.c.a).c.d();
            cw8VarD.getClass();
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM messages WHERE chat_id = ? AND time >= ? AND time <= ? AND media_type in (");
            Set set2 = this.f;
            int size = set2.size();
            a06.e(sb, size);
            sb.append(") AND inserted_from_msg_link = 0 AND status <> ");
            sb.append("?");
            int i9 = size + 4;
            pec pecVarA = pec.a(i9, sb.toString());
            pecVarA.j(1, j);
            pecVarA.j(2, j2);
            pecVarA.j(3, h62Var2.b);
            Iterator it = set2.iterator();
            int i10 = 4;
            while (it.hasNext()) {
                if (((Integer) it.next()) == null) {
                    pecVarA.W(i10);
                } else {
                    pecVarA.j(i10, r10.intValue());
                }
                i10++;
            }
            cw8VarD.a().getClass();
            pecVarA.j(i9, 10);
            aec aecVar = cw8VarD.a;
            aecVar.b();
            Cursor cursorO = aecVar.o(pecVarA, null);
            try {
                long j3 = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
                cursorO.close();
                pecVarA.m();
                if (j3 == 0) {
                    udd.q("hb2", "clearMediaChunkIfEmpty: empty chunk removed");
                    t52 t52Var2 = hb2Var.b;
                    t52Var2.getClass();
                    t52Var2.h(j, false, new xz(t52Var2, set, (Object) null, 3));
                    i22 i22VarB2 = t52Var.B(j);
                    if (i22VarB2 == null) {
                        return null;
                    }
                    b62VarH = t52.H(i22VarB2.b, set);
                    i22VarB = i22VarB2;
                }
            } catch (Throwable th) {
                cursorO.close();
                pecVarA.m();
                throw th;
            }
        }
        if (!t52.K(i22VarB.b, set) || (h62Var = b62VarH.a) == null) {
            udd.q("bd2", "obsLoadNetwork: requestMediaBackward from last");
            this.n = hb2Var.a(i22VarB, null, false, set);
            return new yc2(Collections.emptyList(), false, true, 0, 100, 0);
        }
        to8 to8Var = this.r;
        if (z) {
            long j4 = b62VarH.c;
            if (j4 <= 0) {
                vo8 vo8VarR = to8Var.r(j, h62Var.a);
                udd.p("bd2", "obsLoadNetwork: requestMediaBackward from after chunk start %s, message=%s", oyb.N(h62Var), vo8VarR);
                this.n = hb2Var.a(i22VarB, vo8VarR, false, set);
                return new yc2(Collections.emptyList(), false, true, 0, 100, 0);
            }
            vo8 vo8VarQ = to8Var.q(j4);
            if (vo8VarQ != null && oyb.I(vo8VarQ.o, h62Var)) {
                return new yc2(Collections.emptyList(), false, false, 0, 100, 0);
            }
            vo8 vo8VarR2 = to8Var.r(j, h62Var.a);
            udd.p("bd2", "obsLoadNetwork: requestMediaBackward from after chunk start %s, message=%s", oyb.N(h62Var), vo8VarR2);
            this.n = hb2Var.a(i22VarB, vo8VarR2, false, set);
            return new yc2(Collections.emptyList(), false, true, 0, 100, 0);
        }
        vo8 vo8VarO = to8Var.o(j);
        if (vo8VarO != null && oyb.I(vo8VarO.o, h62Var)) {
            return new yc2(Collections.emptyList(), true, false, 100, 0, 0);
        }
        long j5 = h62Var.b;
        nec necVar = ((hz3) to8Var.a).c;
        cw8 cw8VarD2 = necVar.d();
        cw8VarD2.getClass();
        pec pecVarA2 = pec.a(4, "SELECT * FROM messages WHERE chat_id = ? AND time <= ? AND inserted_from_msg_link = 0 AND status <> ? ORDER BY time DESC LIMIT ?");
        pecVarA2.j(1, j);
        us8.n(pecVarA2, 2, j5, cw8VarD2);
        pecVarA2.j(3, 10);
        pecVarA2.j(4, 1);
        aec aecVar2 = cw8VarD2.a;
        aecVar2.b();
        Cursor cursorO2 = aecVar2.o(pecVarA2, null);
        try {
            iO = gp0.o(cursorO2, "id");
            iO2 = gp0.o(cursorO2, "server_id");
            iO3 = gp0.o(cursorO2, "time");
            iO4 = gp0.o(cursorO2, "update_time");
            iO5 = gp0.o(cursorO2, "sender");
            iO6 = gp0.o(cursorO2, "cid");
            iO7 = gp0.o(cursorO2, "text");
            i22Var = i22VarB;
            iO8 = gp0.o(cursorO2, "delivery_status");
            iO9 = gp0.o(cursorO2, "status");
            iO10 = gp0.o(cursorO2, "time_local");
            iO11 = gp0.o(cursorO2, "error");
            iO12 = gp0.o(cursorO2, "localized_error");
            iO13 = gp0.o(cursorO2, "attaches");
            pecVar = pecVarA2;
        } catch (Throwable th2) {
            th = th2;
            pecVar = pecVarA2;
        }
        try {
            int iO14 = gp0.o(cursorO2, "media_type");
            int iO15 = gp0.o(cursorO2, "detect_share");
            int iO16 = gp0.o(cursorO2, "msg_link_type");
            int iO17 = gp0.o(cursorO2, "msg_link_id");
            int iO18 = gp0.o(cursorO2, "inserted_from_msg_link");
            int iO19 = gp0.o(cursorO2, "msg_link_chat_id");
            int iO20 = gp0.o(cursorO2, "msg_link_chat_name");
            int iO21 = gp0.o(cursorO2, "msg_link_chat_link");
            int iO22 = gp0.o(cursorO2, "msg_link_out_chat_id");
            int iO23 = gp0.o(cursorO2, "msg_link_out_msg_id");
            int iO24 = gp0.o(cursorO2, "type");
            int iO25 = gp0.o(cursorO2, "chat_id");
            int iO26 = gp0.o(cursorO2, "ttl");
            int iO27 = gp0.o(cursorO2, "channel_views");
            int iO28 = gp0.o(cursorO2, "channel_forwards");
            int iO29 = gp0.o(cursorO2, "view_time");
            int iO30 = gp0.o(cursorO2, "zoom");
            int iO31 = gp0.o(cursorO2, "options");
            int iO32 = gp0.o(cursorO2, "live_until");
            int iO33 = gp0.o(cursorO2, "elements");
            int iO34 = gp0.o(cursorO2, "reactions");
            int iO35 = gp0.o(cursorO2, "delayed_attrs_time_to_fire");
            int iO36 = gp0.o(cursorO2, "delayed_attrs_notify_sender");
            int i11 = iO13;
            ArrayList arrayList = new ArrayList(cursorO2.getCount());
            while (cursorO2.moveToNext()) {
                long j6 = cursorO2.getLong(iO);
                long j7 = cursorO2.getLong(iO2);
                long j8 = cursorO2.getLong(iO3);
                long j9 = cursorO2.getLong(iO4);
                long j10 = cursorO2.getLong(iO5);
                long j11 = cursorO2.getLong(iO6);
                String string4 = cursorO2.isNull(iO7) ? null : cursorO2.getString(iO7);
                int i12 = cursorO2.getInt(iO8);
                cw8VarD2.a().getClass();
                bp8.b.getClass();
                bp8 bp8VarT = s59.t(i12);
                int i13 = cursorO2.getInt(iO9);
                cw8VarD2.a().getClass();
                ls8 ls8VarB = p29.b(i13);
                long j12 = cursorO2.getLong(iO10);
                String string5 = cursorO2.isNull(iO11) ? null : cursorO2.getString(iO11);
                if (cursorO2.isNull(iO12)) {
                    i = i11;
                    string = null;
                } else {
                    string = cursorO2.getString(iO12);
                    i = i11;
                }
                byte[] blob2 = cursorO2.isNull(i) ? null : cursorO2.getBlob(i);
                cw8VarD2.a().getClass();
                jj7 jj7VarB = fu7.b(blob2);
                int i14 = iO7;
                int i15 = iO14;
                int i16 = cursorO2.getInt(i15);
                iO14 = i15;
                int i17 = iO15;
                if (cursorO2.getInt(i17) != 0) {
                    iO15 = i17;
                    i2 = iO16;
                    z2 = true;
                } else {
                    iO15 = i17;
                    i2 = iO16;
                    z2 = false;
                }
                int i18 = cursorO2.getInt(i2);
                iO16 = i2;
                int i19 = iO17;
                long j13 = cursorO2.getLong(i19);
                iO17 = i19;
                int i20 = iO18;
                if (cursorO2.getInt(i20) != 0) {
                    iO18 = i20;
                    i3 = iO19;
                    z3 = true;
                } else {
                    iO18 = i20;
                    i3 = iO19;
                    z3 = false;
                }
                long j14 = cursorO2.getLong(i3);
                iO19 = i3;
                int i21 = iO20;
                if (cursorO2.isNull(i21)) {
                    iO20 = i21;
                    i4 = iO21;
                    string2 = null;
                } else {
                    string2 = cursorO2.getString(i21);
                    iO20 = i21;
                    i4 = iO21;
                }
                if (cursorO2.isNull(i4)) {
                    iO21 = i4;
                    i5 = iO22;
                    string3 = null;
                } else {
                    string3 = cursorO2.getString(i4);
                    iO21 = i4;
                    i5 = iO22;
                }
                long j15 = cursorO2.getLong(i5);
                iO22 = i5;
                int i22 = iO23;
                long j16 = cursorO2.getLong(i22);
                iO23 = i22;
                int i23 = iO24;
                int i24 = cursorO2.getInt(i23);
                cw8VarD2.a().getClass();
                int iA = us8.a(i24);
                iO24 = i23;
                int i25 = iO25;
                long j17 = cursorO2.getLong(i25);
                iO25 = i25;
                int i26 = iO26;
                int i27 = cursorO2.getInt(i26);
                iO26 = i26;
                int i28 = iO27;
                int i29 = cursorO2.getInt(i28);
                iO27 = i28;
                int i30 = iO28;
                int i31 = cursorO2.getInt(i30);
                iO28 = i30;
                int i32 = iO29;
                long j18 = cursorO2.getLong(i32);
                iO29 = i32;
                int i33 = iO30;
                int i34 = cursorO2.getInt(i33);
                iO30 = i33;
                int i35 = iO31;
                int i36 = cursorO2.getInt(i35);
                iO31 = i35;
                int i37 = iO32;
                long j19 = cursorO2.getLong(i37);
                iO32 = i37;
                int i38 = iO33;
                byte[] blob3 = cursorO2.isNull(i38) ? null : cursorO2.getBlob(i38);
                cw8VarD2.a().getClass();
                List listA = p29.a(blob3);
                iO33 = i38;
                int i39 = iO34;
                if (cursorO2.isNull(i39)) {
                    i6 = i39;
                    i7 = iO12;
                    blob = null;
                } else {
                    i6 = i39;
                    blob = cursorO2.getBlob(i39);
                    i7 = iO12;
                }
                yr8 yr8VarC = cw8VarD2.a().c(blob);
                int i40 = iO35;
                if (cursorO2.isNull(i40)) {
                    i8 = iO36;
                    lValueOf = null;
                } else {
                    lValueOf = Long.valueOf(cursorO2.getLong(i40));
                    i8 = iO36;
                }
                Integer numValueOf = cursorO2.isNull(i8) ? null : Integer.valueOf(cursorO2.getInt(i8));
                if (numValueOf == null) {
                    iO35 = i40;
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(numValueOf.intValue() != 0);
                    iO35 = i40;
                }
                arrayList.add(new jp8(j6, j7, j8, j9, j10, j11, string4, bp8VarT, ls8VarB, j12, string5, string, jj7VarB, i16, z2, i18, j13, z3, j14, string2, string3, j15, j16, iA, j17, i27, i29, i31, j18, i34, i36, j19, listA, yr8VarC, lValueOf, boolValueOf));
                iO36 = i8;
                iO12 = i7;
                iO7 = i14;
                iO34 = i6;
                i11 = i;
            }
            cursorO2.close();
            pecVar.m();
            jp8 jp8Var = (jp8) o23.X(arrayList);
            vo8 vo8VarB = jp8Var != null ? necVar.b(jp8Var) : null;
            udd.p("bd2", "obsLoadNetwork: requestMediaForward from before chunk end %s, message=%s", oyb.N(h62Var), vo8VarB);
            this.m = hb2Var.a(i22Var, vo8VarB, true, set);
            return new yc2(Collections.emptyList(), true, true, 100, 0, 0);
        } catch (Throwable th3) {
            th = th3;
            cursorO2.close();
            pecVar.m();
            throw th;
        }
    }

    public final void f(yc2 yc2Var) {
        udd.p("bd2", "onLoadNetwork, result = %s", yc2Var);
        boolean zIsEmpty = yc2Var.a.isEmpty();
        boolean z = yc2Var.b;
        if (!zIsEmpty) {
            boolean z2 = this.c;
            boolean z3 = (z && !z2) || (!z && z2);
            ArrayList arrayListA = a(yc2Var.a, z3);
            Set<ad2> set = this.o;
            if (set != null) {
                if (z3) {
                    for (ad2 ad2Var : set) {
                        if (ad2Var != null) {
                            ActAttachesView actAttachesView = (ActAttachesView) ad2Var;
                            udd.q("ru.ok.messages.media.attaches.ActAttachesView", "onLoadNextPage, count = " + arrayListA.size());
                            if (actAttachesView.j1.getVisibility() == 0 && actAttachesView.a1 != null) {
                                actAttachesView.a1.j(FrgChatMediaLoader.s1(arrayListA, ActAttachesView.D1), true);
                                actAttachesView.a1.d();
                                actAttachesView.q0();
                            }
                        }
                    }
                } else {
                    for (ad2 ad2Var2 : set) {
                        if (ad2Var2 != null) {
                            ActAttachesView actAttachesView2 = (ActAttachesView) ad2Var2;
                            udd.q("ru.ok.messages.media.attaches.ActAttachesView", "onLoadPrevPage, count = " + arrayListA.size());
                            if (actAttachesView2.j1.getVisibility() == 0 && actAttachesView2.a1 != null) {
                                actAttachesView2.a1.j(FrgChatMediaLoader.s1(arrayListA, ActAttachesView.D1), false);
                                actAttachesView2.a1.d();
                                actAttachesView2.q0();
                            }
                        }
                    }
                }
            }
        }
        this.l = yc2Var.c;
        c();
        if (this.l) {
            return;
        }
        int i = yc2Var.d;
        if (z) {
            if (i >= yc2Var.e) {
                f(e(false));
                return;
            } else {
                c();
                f(e(true));
                return;
            }
        }
        if (i < yc2Var.f) {
            c();
        } else {
            c();
            f(e(true));
        }
    }

    @a1e
    public void onEvent(ove oveVar) {
        int i = 1;
        if (oveVar.b == this.a) {
            Iterator it = this.d.iterator();
            while (it.hasNext()) {
                long j = ((xm8) it.next()).a.b;
                long j2 = oveVar.c;
                if (j == j2) {
                    udd.q("bd2", "onEvent: UpdateMessageEvent id = " + j2);
                    new mv9(1, new sq1(this, j2, i)).m(this.i).i(this.h).k(new pn1(new zx1(8, this), 2, z3d.k));
                    return;
                }
            }
        }
    }

    @a1e
    public void onEvent(final hc2 hc2Var) {
        boolean z = false;
        byte b = 0;
        boolean z2 = true;
        boolean z3 = true;
        long j = hc2Var.a;
        long j2 = this.m;
        lu7 lu7Var = z3d.k;
        qmc qmcVar = this.h;
        qmc qmcVar2 = this.i;
        long j3 = hc2Var.b;
        if (j == j2) {
            udd.q("bd2", "onEvent, loadNextPageRequestId");
            this.m = 0L;
            yhd yhdVarI = new mv9(1, new qh0(this, j3, z)).m(qmcVar2).i(qmcVar);
            final byte b2 = b == true ? 1 : 0;
            yhdVarI.k(new pn1(new of3(this) { // from class: wc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = this;
                }

                @Override // defpackage.of3
                public final void accept(Object obj) {
                    switch (b2) {
                        case 0:
                            bd2 bd2Var = this.b;
                            bd2Var.getClass();
                            hc2 hc2Var2 = hc2Var;
                            bd2Var.f(new yc2((List) obj, true, false, hc2Var2.c, hc2Var2.o, hc2Var2.X));
                            break;
                        default:
                            bd2 bd2Var2 = this.b;
                            bd2Var2.getClass();
                            hc2 hc2Var3 = hc2Var;
                            bd2Var2.f(new yc2((List) obj, false, false, hc2Var3.c, hc2Var3.o, hc2Var3.X));
                            break;
                    }
                }
            }, 2, lu7Var));
        }
        if (hc2Var.a == this.n) {
            udd.q("bd2", "onEvent, loadPrevPageRequestId");
            this.n = 0L;
            yhd yhdVarI2 = new mv9(1, new qh0(this, j3, z2)).m(qmcVar2).i(qmcVar);
            final boolean z4 = z3 ? 1 : 0;
            yhdVarI2.k(new pn1(new of3(this) { // from class: wc2
                public final /* synthetic */ bd2 b;

                {
                    this.b = this;
                }

                @Override // defpackage.of3
                public final void accept(Object obj) {
                    switch (z4) {
                        case 0:
                            bd2 bd2Var = this.b;
                            bd2Var.getClass();
                            hc2 hc2Var2 = hc2Var;
                            bd2Var.f(new yc2((List) obj, true, false, hc2Var2.c, hc2Var2.o, hc2Var2.X));
                            break;
                        default:
                            bd2 bd2Var2 = this.b;
                            bd2Var2.getClass();
                            hc2 hc2Var3 = hc2Var;
                            bd2Var2.f(new yc2((List) obj, false, false, hc2Var3.c, hc2Var3.o, hc2Var3.X));
                            break;
                    }
                }
            }, 2, lu7Var));
        }
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        if (jh0Var.a == this.m) {
            udd.n("bd2", "onEvent: chat media error in loading next page");
            this.m = 0L;
            b(true);
        }
        if (jh0Var.a == this.n) {
            udd.n("bd2", "onEvent: chat media error in loading prev page");
            this.n = 0L;
            b(true);
        }
    }

    @a1e
    public void onEvent(to7 to7Var) {
        udd.n("bd2", "onEvent: LoginEvent");
        b(true);
    }

    @a1e
    public void onEvent(nl4 nl4Var) {
        for (ad2 ad2Var : this.o) {
            if (ad2Var != null) {
                ActAttachesView actAttachesView = (ActAttachesView) ad2Var;
                udd.t("ru.ok.messages.media.attaches.ActAttachesView", "onDownloadError: messageId=$d", Long.valueOf(nl4Var.c));
                int i = cic.D;
                Handler handler = a06.h;
                a06.H(0, actAttachesView, actAttachesView.getString(i));
            }
        }
    }
}
