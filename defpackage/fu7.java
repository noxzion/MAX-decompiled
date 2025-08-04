package defpackage;

import com.google.protobuf.nano.InvalidProtocolBufferNanoException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import ru.ok.tamtam.nano.ProtoException;
import ru.ok.tamtam.nano.Protos;
import ru.ok.tamtam.nano.b;

/* loaded from: classes2.dex */
public abstract class fu7 {
    public static final /* synthetic */ int a = 0;

    public static o10 a(byte[] bArr) throws ProtoException {
        if (bArr != null && bArr.length > 0) {
            try {
                byte[] bArr2 = b.a;
                try {
                    return b.c(Protos.Attaches.Attach.parseFrom(bArr));
                } catch (InvalidProtocolBufferNanoException e) {
                    throw new ProtoException(e);
                }
            } catch (ProtoException unused) {
            }
        }
        return null;
    }

    public static jj7 b(byte[] bArr) throws ProtoException {
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        try {
            byte[] bArr2 = b.a;
            try {
                return b.e(Protos.Attaches.parseFrom(bArr));
            } catch (InvalidProtocolBufferNanoException e) {
                throw new ProtoException(e);
            }
        } catch (ProtoException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static int c(jj7 jj7Var) {
        if (jj7Var == null) {
            return 0;
        }
        if (jj7Var.v() != 1) {
            return jj7Var.v() > 1 ? 4 : 0;
        }
        o10 o10VarU = jj7Var.u(0);
        switch (o10VarU.a.ordinal()) {
            case 1:
            case 8:
            case 10:
            case 11:
                break;
            case 2:
                break;
            case 3:
                if (o10VarU.d.b == 2) {
                }
                break;
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 9:
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                break;
            default:
                udd.s("fu7", "new attach type " + jj7Var.u(0).a + " in calcMediaType method. developer, please add mapping logic for it", null);
                break;
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01d2  */
    /* JADX WARN: Type inference failed for: r2v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.fy d(defpackage.o10 r50) {
        /*
            Method dump skipped, instructions count: 718
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu7.d(o10):fy");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.o10 e(defpackage.fy r9, defpackage.zpc r10, long r11, long r13) {
        /*
            Method dump skipped, instructions count: 1538
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu7.e(fy, zpc, long, long):o10");
    }

    public static zy f(jj7 jj7Var) {
        int i;
        int i2;
        xt0 xt0Var;
        if (jj7Var == null) {
            return null;
        }
        zy zyVar = new zy();
        Iterator it = ((List) jj7Var.a).iterator();
        while (it.hasNext()) {
            fy fyVarD = d((o10) it.next());
            if (fyVarD != null) {
                zyVar.add(fyVarD);
            }
        }
        vw6 vw6Var = (vw6) jj7Var.b;
        if (vw6Var != null) {
            f71 f71Var = new f71();
            ArrayList arrayList = new ArrayList();
            for (fu0 fu0Var : vw6Var.a) {
                ArrayList arrayList2 = new ArrayList();
                arrayList.add(arrayList2);
                Iterator<E> it2 = fu0Var.iterator();
                while (it2.hasNext()) {
                    yt0 yt0Var = (yt0) it2.next();
                    String str = yt0Var.b.a;
                    xt0[] xt0VarArr = xt0.c;
                    int length = xt0VarArr.length;
                    int i3 = 0;
                    while (true) {
                        if (i3 >= length) {
                            xt0Var = xt0.UNKNOWN;
                            break;
                        }
                        xt0Var = xt0VarArr[i3];
                        if (xt0Var.a.equalsIgnoreCase(str)) {
                            break;
                        }
                        i3++;
                    }
                    wt0 wt0Var = wt0.UNKNOWN;
                    int iT = hr1.t(yt0Var.c);
                    if (iT == 0) {
                        wt0Var = wt0.DEFAULT;
                    } else if (iT == 1) {
                        wt0Var = wt0.POSITIVE;
                    } else if (iT == 2) {
                        wt0Var = wt0.NEGATIVE;
                    }
                    wf wfVar = new wf();
                    wfVar.c = xt0Var;
                    wfVar.X = wt0Var;
                    wfVar.o = yt0Var.a;
                    wfVar.Y = yt0Var.o;
                    wfVar.Z = yt0Var.X;
                    wfVar.a = yt0Var.Y;
                    wfVar.b = yt0Var.Z;
                    arrayList2.add(new zt0(wfVar));
                }
            }
            f71Var.a = arrayList;
            zyVar.add(new ww6(new s77(f71Var), vw6Var.b, false, false));
        }
        v9c v9cVar = (v9c) jj7Var.c;
        if (v9cVar != null) {
            ArrayList arrayList3 = new ArrayList();
            for (u9c u9cVar : v9cVar.a) {
                ArrayList arrayList4 = new ArrayList();
                arrayList3.add(arrayList4);
                Iterator<E> it3 = u9cVar.iterator();
                while (it3.hasNext()) {
                    s9c s9cVar = (s9c) it3.next();
                    String strE = m4b.e(s9cVar.a);
                    int[] iArrW = hr1.w(5);
                    int length2 = iArrW.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length2) {
                            i = 0;
                            break;
                        }
                        i = iArrW[i4];
                        if (m4b.f(i).equals(strE)) {
                            break;
                        }
                        i4++;
                    }
                    int i5 = i == 0 ? 5 : i;
                    int iT2 = hr1.t(s9cVar.b);
                    if (iT2 == 0) {
                        i2 = 1;
                    } else if (iT2 != 1) {
                        i2 = iT2 != 2 ? 4 : 3;
                    } else {
                        i2 = 2;
                    }
                    arrayList4.add(new t9c(i5, i2, s9cVar.c, x(s9cVar.d), null));
                }
            }
            zyVar.add(new x9c(v9cVar.b, new w9c(arrayList3), false, false));
        }
        return zyVar;
    }

    public static jj7 g(zy zyVar, zpc zpcVar) {
        return h(zyVar, zpcVar, 0L, 0L, null);
    }

    public static jj7 h(zy zyVar, zpc zpcVar, long j, long j2, qf3 qf3Var) {
        int i;
        int i2;
        long j3;
        int i3;
        hu0 hu0Var;
        p10 p10Var = new p10();
        if (zyVar == null) {
            return p10Var.c();
        }
        Iterator<E> it = zyVar.iterator();
        while (it.hasNext()) {
            fy fyVar = (fy) it.next();
            int iOrdinal = fyVar.a.ordinal();
            if (iOrdinal == 12) {
                ww6 ww6Var = (ww6) fyVar;
                int i4 = vw6.c;
                uw6 uw6Var = new uw6();
                List<List> list = (List) ww6Var.o.a;
                ArrayList arrayList = new ArrayList();
                for (List<zt0> list2 : list) {
                    fu0 fu0Var = new fu0();
                    arrayList.add(fu0Var);
                    for (zt0 zt0Var : list2) {
                        String str = zt0Var.a.a;
                        hu0[] hu0VarArr = hu0.y0;
                        int length = hu0VarArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length) {
                                i3 = 1;
                                hu0Var = hu0.UNKNOWN;
                                break;
                            }
                            hu0 hu0Var2 = hu0VarArr[i5];
                            if (hu0Var2.a.equalsIgnoreCase(str)) {
                                hu0Var = hu0Var2;
                                i3 = 1;
                                break;
                            }
                            i5++;
                        }
                        int iOrdinal2 = zt0Var.c.ordinal();
                        vt0 vt0Var = new vt0(zt0Var.b, hu0Var, iOrdinal2 != 0 ? iOrdinal2 != i3 ? iOrdinal2 != 2 ? 4 : 3 : 2 : i3);
                        vt0Var.d = zt0Var.o;
                        vt0Var.e = zt0Var.X;
                        vt0Var.f = zt0Var.Y;
                        vt0Var.h = zt0Var.Z;
                        fu0Var.add(new yt0(vt0Var));
                    }
                }
                uw6Var.a = arrayList;
                uw6Var.b = ww6Var.X;
                p10Var.b = new vw6(uw6Var);
            } else if (iOrdinal != 14) {
                p10Var.a(e(fyVar, zpcVar, j, j2));
            } else {
                x9c x9cVar = (x9c) fyVar;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                for (List<t9c> list3 : x9cVar.X.a) {
                    u9c u9cVar = new u9c();
                    arrayList2.add(u9cVar);
                    for (t9c t9cVar : list3) {
                        String strF = m4b.f(t9cVar.a);
                        int[] iArrW = hr1.w(5);
                        int length2 = iArrW.length;
                        int i6 = 0;
                        while (true) {
                            if (i6 >= length2) {
                                i = 1;
                                i2 = 0;
                                break;
                            }
                            i2 = iArrW[i6];
                            if (m4b.e(i2).equals(strF)) {
                                i = 1;
                                break;
                            }
                            i6++;
                        }
                        int i7 = i2 == 0 ? 5 : i2;
                        int iT = hr1.t(t9cVar.b);
                        int i8 = iT != 0 ? iT != i ? iT != 2 ? 4 : 3 : 2 : 1;
                        fpa fpaVar = t9cVar.o;
                        a10 a10Var = fpaVar != null ? w(fpaVar, null).b : null;
                        xga xgaVar = t9cVar.X;
                        if (xgaVar != null) {
                            arrayList3.add(xgaVar);
                            j3 = xgaVar.a;
                        } else {
                            j3 = -1;
                        }
                        u9cVar.add(new s9c(i7, i8, t9cVar.c, a10Var, j3));
                    }
                }
                if (qf3Var != null) {
                    qf3Var.accept(arrayList3);
                }
                p10Var.c = new v9c(arrayList2, x9cVar.o);
            }
        }
        return p10Var.c();
    }

    public static f62 i(tn2 tn2Var, f62 f62Var) {
        f62 f62Var2 = f62.h;
        e62 e62Var = new e62();
        e62Var.a = tn2Var.b;
        Long l = tn2Var.c;
        if (l != null) {
            e62Var.e = l.longValue();
        }
        ArrayList arrayList = new ArrayList();
        List list = tn2Var.a;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iOrdinal = ((mj2) it.next()).ordinal();
                if (iOrdinal == 0) {
                    arrayList.add(c62.a);
                } else if (iOrdinal == 1) {
                    arrayList.add(c62.b);
                } else if (iOrdinal == 2) {
                    arrayList.add(c62.c);
                }
            }
        }
        if (e62Var.b == null) {
            e62Var.b = new ArrayList();
        }
        e62Var.b.addAll(arrayList);
        e62Var.c = f62Var.c;
        e62Var.d = f62Var.d;
        e62Var.f = f62Var.f;
        e62Var.g = f62Var.g;
        return e62Var.b();
    }

    public static ArrayList j(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            km3 km3Var = (km3) it.next();
            String str = km3Var.a;
            int iOrdinal = km3Var.b.ordinal();
            arrayList.add(new ii3(str, iOrdinal != 0 ? iOrdinal != 2 ? iOrdinal != 3 ? null : hi3.o : hi3.c : hi3.a, km3Var.c));
        }
        return arrayList;
    }

    public static ArrayList k(List list) {
        ArrayList arrayList = new ArrayList();
        if (ek8.J(list)) {
            return arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            e2c e2cVar = (e2c) it.next();
            if (e2cVar.b == d2c.o) {
                String str = e2cVar.c;
                if (r1g.q(str)) {
                    arrayList.add(new vu4(str));
                }
            }
            if (e2cVar.b == d2c.X) {
                long j = e2cVar.a;
                if (j != 0) {
                    arrayList.add(new oi(j));
                }
            }
        }
        return arrayList;
    }

    public static l2b l(m2b m2bVar) {
        if (m2bVar == null) {
            return l2b.c;
        }
        int iT = hr1.t(m2bVar.a);
        return new l2b(iT != 1 ? iT != 2 ? iT != 3 ? iT != 4 ? 0 : 40 : 30 : 20 : 10, m2bVar.b);
    }

    public static m2b m(l2b l2bVar) {
        int i = l2bVar.a;
        return new m2b(i != 10 ? i != 20 ? i != 30 ? i != 40 ? 1 : 5 : 4 : 3 : 2, l2bVar.b);
    }

    public static HashMap n(Map map) {
        HashMap map2 = new HashMap();
        for (Map.Entry entry : map.entrySet()) {
            map2.put((Long) entry.getKey(), l((m2b) entry.getValue()));
        }
        return map2;
    }

    public static ArrayList o(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            c62 c62Var = (c62) it.next();
            if (c62Var == c62.a) {
                arrayList.add(mj2.SOUND);
            } else if (c62Var == c62.b) {
                arrayList.add(mj2.VIBRATION);
            } else if (c62Var == c62.c) {
                arrayList.add(mj2.LED);
            }
        }
        return arrayList;
    }

    public static ArrayList p(List list, zpc zpcVar) {
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            g2c g2cVar = (g2c) it.next();
            int iT = hr1.t(g2cVar.a);
            long j = g2cVar.b;
            if (iT == 1) {
                arrayList.add(new utd(g2cVar.c, j));
            } else if (iT != 2) {
                Locale locale = Locale.ENGLISH;
                udd.s("fu7", "Unknown RecentItem " + g2cVar, null);
            } else {
                arrayList.add(new c96(w(g2cVar.d, zpcVar).b, j));
            }
        }
        return arrayList;
    }

    public static ls8 q(ms8 ms8Var) {
        int iOrdinal;
        ls8 ls8Var = ls8.ACTIVE;
        return (ms8Var == null || (iOrdinal = ms8Var.ordinal()) == 0) ? ls8Var : iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? ls8Var : ls8.DELAYED_FIRE_ERROR : ls8.DELETED : ls8.EDITED;
    }

    public static osd r(psd psdVar) {
        h10 h10Var = new h10();
        h10Var.a = psdVar.a;
        h10Var.b = psdVar.b;
        h10Var.c = psdVar.c;
        h10Var.d = psdVar.d;
        h10Var.e = psdVar.e;
        h10Var.f = psdVar.f;
        h10Var.g = psdVar.g;
        h10Var.h = psdVar.h;
        h10Var.i = psdVar.i;
        int iT = hr1.t(psdVar.j);
        int i = 3;
        h10Var.j = iT != 1 ? iT != 2 ? iT != 3 ? 1 : 4 : 3 : 2;
        h10Var.k = psdVar.k;
        h10Var.l = psdVar.l;
        h10Var.m = psdVar.m;
        int iT2 = hr1.t(psdVar.n);
        if (iT2 == 1) {
            i = 2;
        } else if (iT2 != 2) {
            i = 1;
        }
        h10Var.n = i;
        h10Var.o = psdVar.o;
        return h10Var.b();
    }

    public static i10 s(osd osdVar) {
        h10 h10Var = new h10();
        h10Var.a = osdVar.a;
        h10Var.d = osdVar.o;
        h10Var.b = osdVar.b;
        h10Var.c = osdVar.c;
        h10Var.f = osdVar.Y;
        h10Var.g = osdVar.Z;
        h10Var.i = osdVar.x0;
        h10Var.h = osdVar.w0;
        h10Var.e = osdVar.X;
        int iT = hr1.t(osdVar.y0);
        int i = 3;
        h10Var.j = iT != 1 ? iT != 2 ? iT != 3 ? 1 : 4 : 3 : 2;
        h10Var.k = osdVar.z0;
        h10Var.l = osdVar.A0;
        h10Var.m = osdVar.B0;
        int iT2 = hr1.t(osdVar.C0);
        if (iT2 == 1) {
            i = 2;
        } else if (iT2 != 2) {
            i = 1;
        }
        h10Var.n = i;
        h10Var.o = osdVar.D0;
        return h10Var.a();
    }

    public static uj3 t(tf3 tf3Var) {
        ln3 ln3Var;
        ln3 ln3Var2;
        int i;
        long jN = tf3Var.n();
        oi3 oi3Var = tf3Var.a;
        ni3 ni3Var = oi3Var.c;
        long j = ni3Var.g;
        String str = ni3Var.c;
        String str2 = ni3Var.d;
        ArrayList arrayList = new ArrayList();
        for (ii3 ii3Var : ni3Var.f) {
            String str3 = ii3Var.a;
            int iOrdinal = ii3Var.c.ordinal();
            jm3 jm3Var = jm3.c;
            jm3 jm3Var2 = iOrdinal != 0 ? iOrdinal != 2 ? iOrdinal != 3 ? null : jm3Var : jm3.b : jm3.a;
            if (jm3Var2 != null) {
                jm3Var = jm3Var2;
            }
            arrayList.add(new km3(str3, jm3Var, ii3Var.b));
        }
        ni3 ni3Var2 = oi3Var.c;
        long j2 = ni3Var2.e;
        li3 li3Var = oi3Var.c.i;
        if (li3Var == null) {
            ln3Var2 = null;
        } else {
            int iOrdinal2 = li3Var.ordinal();
            if (iOrdinal2 == 0) {
                ln3Var = ln3.BLOCKED;
            } else {
                if (iOrdinal2 != 1) {
                    throw new IllegalArgumentException("No such value for " + li3Var + " in ContactStatus");
                }
                ln3Var = ln3.REMOVED;
            }
            ln3Var2 = ln3Var;
        }
        int i2 = oi3Var.c.l;
        int iT = hr1.t(i2);
        if (iT == 0) {
            i = 1;
        } else if (iT == 1) {
            i = 2;
        } else {
            if (iT != 2) {
                StringBuilder sb = new StringBuilder("No such value for ");
                sb.append(i2 != 1 ? i2 != 2 ? i2 != 3 ? "null" : "FEMALE" : "MALE" : "UNKNOWN");
                sb.append(" in ContactInfo.Gender");
                throw new IllegalArgumentException(sb.toString());
            }
            i = 3;
        }
        List list = ni3Var2.n;
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iOrdinal3 = ((ki3) it.next()).ordinal();
            if (iOrdinal3 == 0) {
                arrayList2.add(tj3.OFFICIAL);
            } else if (iOrdinal3 == 1) {
                arrayList2.add(tj3.BOT);
            } else if (iOrdinal3 == 2) {
                arrayList2.add(tj3.SERVICE_ACCOUNT);
            } else if (iOrdinal3 == 3) {
                arrayList2.add(tj3.HAS_WEBAPP);
            }
        }
        String str4 = ni3Var2.o;
        ji3 ji3Var = ni3Var2.u;
        return new uj3(jN, j, str, str2, arrayList, j2, ni3Var2.h, ln3Var2, i, arrayList2, str4, ni3Var2.p, ni3Var2.q, ji3Var == null ? null : new s77(ji3Var.a), ni3Var2.v);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList u(java.util.List r12) {
        /*
            r0 = 0
            if (r12 != 0) goto L4
            return r0
        L4:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r12 = r12.iterator()
        Ld:
            boolean r2 = r12.hasNext()
            if (r2 == 0) goto L66
            java.lang.Object r2 = r12.next()
            dp8 r2 = (defpackage.dp8) r2
            if (r2 != 0) goto L1c
            goto Ld
        L1c:
            hp8 r3 = r2.c
            int r3 = r3.ordinal()
            switch(r3) {
                case 1: goto L45;
                case 2: goto L42;
                case 3: goto L3f;
                case 4: goto L3c;
                case 5: goto L39;
                case 6: goto L36;
                case 7: goto L33;
                case 8: goto L30;
                case 9: goto L2d;
                case 10: goto L2a;
                case 11: goto L26;
                default: goto L25;
            }
        L25:
            goto Ld
        L26:
            ep8 r3 = defpackage.ep8.z0
        L28:
            r8 = r3
            goto L48
        L2a:
            ep8 r3 = defpackage.ep8.w0
            goto L28
        L2d:
            ep8 r3 = defpackage.ep8.y0
            goto L28
        L30:
            ep8 r3 = defpackage.ep8.x0
            goto L28
        L33:
            ep8 r3 = defpackage.ep8.Z
            goto L28
        L36:
            ep8 r3 = defpackage.ep8.Y
            goto L28
        L39:
            ep8 r3 = defpackage.ep8.X
            goto L28
        L3c:
            ep8 r3 = defpackage.ep8.o
            goto L28
        L3f:
            ep8 r3 = defpackage.ep8.c
            goto L28
        L42:
            ep8 r3 = defpackage.ep8.b
            goto L28
        L45:
            ep8 r3 = defpackage.ep8.a
            goto L28
        L48:
            fp8 r3 = new fp8
            java.util.Map r4 = r2.Y
            if (r4 != 0) goto L50
            r11 = r0
            goto L56
        L50:
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>(r4)
            r11 = r5
        L56:
            short r9 = r2.o
            short r10 = r2.X
            long r5 = r2.a
            java.lang.String r7 = r2.b
            r4 = r3
            r4.<init>(r5, r7, r8, r9, r10, r11)
            r1.add(r3)
            goto Ld
        L66:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu7.u(java.util.List):java.util.ArrayList");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0093  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.ArrayList v(java.util.List r11) {
        /*
            if (r11 != 0) goto L4
            r11 = 0
            return r11
        L4:
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r11 = r11.iterator()
        Ld:
            boolean r1 = r11.hasNext()
            if (r1 == 0) goto La5
            java.lang.Object r1 = r11.next()
            fp8 r1 = (defpackage.fp8) r1
            ep8 r2 = r1.c
            int r2 = r2.ordinal()
            switch(r2) {
                case 0: goto L42;
                case 1: goto L3f;
                case 2: goto L3c;
                case 3: goto L39;
                case 4: goto L36;
                case 5: goto L33;
                case 6: goto L30;
                case 7: goto L2d;
                case 8: goto L2a;
                case 9: goto L27;
                case 10: goto L23;
                default: goto L22;
            }
        L22:
            goto Ld
        L23:
            hp8 r2 = defpackage.hp8.A0
        L25:
            r7 = r2
            goto L45
        L27:
            hp8 r2 = defpackage.hp8.y0
            goto L25
        L2a:
            hp8 r2 = defpackage.hp8.x0
            goto L25
        L2d:
            hp8 r2 = defpackage.hp8.z0
            goto L25
        L30:
            hp8 r2 = defpackage.hp8.w0
            goto L25
        L33:
            hp8 r2 = defpackage.hp8.Z
            goto L25
        L36:
            hp8 r2 = defpackage.hp8.Y
            goto L25
        L39:
            hp8 r2 = defpackage.hp8.X
            goto L25
        L3c:
            hp8 r2 = defpackage.hp8.o
            goto L25
        L3f:
            hp8 r2 = defpackage.hp8.c
            goto L25
        L42:
            hp8 r2 = defpackage.hp8.b
            goto L25
        L45:
            dp8 r2 = new dp8
            int r3 = r1.d
            short r8 = (short) r3
            int r3 = r1.e
            short r9 = (short) r3
            java.util.Map r3 = r1.f
            if (r3 == 0) goto L93
            int r4 = r3.size()
            if (r4 != 0) goto L58
            goto L93
        L58:
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            java.util.Set r3 = r3.entrySet()
            java.util.Iterator r3 = r3.iterator()
        L65:
            boolean r5 = r3.hasNext()
            if (r5 == 0) goto L91
            java.lang.Object r5 = r3.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r6 = r5.getValue()
            boolean r6 = r6 instanceof java.io.Serializable
            if (r6 == 0) goto L89
            java.lang.Object r6 = r5.getKey()
            java.lang.String r6 = (java.lang.String) r6
            java.lang.Object r5 = r5.getValue()
            java.io.Serializable r5 = (java.io.Serializable) r5
            r4.put(r6, r5)
            goto L65
        L89:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "attribute must be Serializable"
            r11.<init>(r0)
            throw r11
        L91:
            r10 = r4
            goto L98
        L93:
            java.util.Map r3 = java.util.Collections.emptyMap()
            r10 = r3
        L98:
            long r4 = r1.a
            java.lang.String r6 = r1.b
            r3 = r2
            r3.<init>(r4, r6, r7, r8, r9, r10)
            r0.add(r2)
            goto Ld
        La5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fu7.v(java.util.List):java.util.ArrayList");
    }

    public static o10 w(fpa fpaVar, zpc zpcVar) {
        a10 a10Var = a10.A0;
        z00 z00Var = new z00();
        String str = fpaVar.o;
        if (str != null) {
            z00Var.a = str;
        }
        String str2 = fpaVar.X;
        if (str2 != null) {
            z00Var.b = str2;
        }
        Integer num = fpaVar.Y;
        if (num != null) {
            z00Var.c = num.intValue();
        }
        Integer num2 = fpaVar.Z;
        if (num2 != null) {
            z00Var.d = num2.intValue();
        }
        z00Var.e = fpaVar.w0;
        byte[] bArr = fpaVar.x0;
        if (bArr != null && bArr.length > 0) {
            try {
                zpcVar.getClass();
                z00Var.f = bArr;
            } catch (Throwable unused) {
                z00Var.f = bArr;
            }
        }
        Long l = fpaVar.A0;
        if (l != null) {
            z00Var.h = l.longValue();
        }
        String str3 = fpaVar.z0;
        if (str3 != null) {
            z00Var.i = str3;
        }
        String str4 = fpaVar.y0;
        if (str4 != null) {
            z00Var.g = str4;
        }
        z00Var.k = fpaVar.B0;
        a10 a10VarA = z00Var.a();
        int i = o10.z;
        m00 m00Var = new m00();
        m00Var.l = UUID.randomUUID().toString();
        m00Var.a = j10.c;
        m00Var.n = fpaVar.b;
        m00Var.y = fpaVar.c;
        m00Var.b = a10VarA;
        return m00Var.a();
    }

    public static fpa x(a10 a10Var) {
        if (a10Var == null) {
            return null;
        }
        String str = !r1g.p(a10Var.a) ? a10Var.a : null;
        String str2 = a10Var.b;
        String str3 = !r1g.p(str2) ? str2 : null;
        int i = a10Var.c;
        Integer numValueOf = i > 0 ? Integer.valueOf(i) : null;
        int i2 = a10Var.o;
        Integer numValueOf2 = i2 > 0 ? Integer.valueOf(i2) : null;
        byte[] bArr = a10Var.Y;
        byte[] bArr2 = (bArr == null || bArr.length <= 0) ? null : bArr;
        String str4 = a10Var.x0;
        String str5 = !r1g.p(str4) ? str4 : null;
        String str6 = a10Var.Z;
        String str7 = !r1g.p(str6) ? str6 : null;
        String str8 = a10Var.z0;
        return new fpa(str, str3, numValueOf, numValueOf2, a10Var.X, bArr2, Long.valueOf(a10Var.w0), str5, str7, false, false, !r1g.p(str8) ? str8 : null);
    }
}
