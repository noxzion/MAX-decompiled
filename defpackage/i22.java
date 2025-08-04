package defpackage;

import android.net.Uri;
import android.util.TypedValue;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class i22 implements Comparable {
    public volatile CharSequence B0;
    public volatile ryb C0;
    public volatile String D0;
    public final t1a E0;
    public final go2 F0;
    public final xm8 X;
    public final long Y;
    public final long a;
    public final o62 b;
    public final xm8 c;
    public final xm8 o;
    public volatile String w0;
    public volatile CharSequence x0;
    public volatile CharSequence y0;
    public volatile CharSequence z0;
    public final ArrayList Z = new ArrayList();
    public final AtomicReference A0 = new AtomicReference(null);
    public yia G0 = null;

    public i22(t1a t1aVar, go2 go2Var, long j, long j2, o62 o62Var, xm8 xm8Var, xm8 xm8Var2, xm8 xm8Var3) {
        this.E0 = t1aVar;
        this.F0 = go2Var;
        this.a = j;
        this.Y = j2;
        this.b = o62Var;
        this.c = xm8Var;
        this.o = xm8Var2;
        this.X = xm8Var3;
    }

    public final boolean A() {
        o62 o62Var = this.b;
        return o62Var != null && o62Var.c == m62.a;
    }

    public final boolean B() {
        return A() && b0();
    }

    public final boolean C(long j) {
        return this.b.R.containsKey(Long.valueOf(j));
    }

    public final boolean D() {
        j62 j62Var;
        o62 o62Var = this.b;
        return (o62Var == null || (j62Var = o62Var.K) == null || !j62Var.c) ? false : true;
    }

    public final boolean E() {
        boolean z;
        synchronized (this.Z) {
            try {
                z = false;
                if (J() && !this.Z.isEmpty() && ((tf3) this.Z.get(0)).s()) {
                    z = true;
                }
            } finally {
            }
        }
        return z;
    }

    public final boolean F() {
        tf3 tf3VarK = k();
        return J() && tf3VarK != null && tf3VarK.t();
    }

    public final boolean G() {
        return this.b.b == n62.c;
    }

    public final boolean H() {
        return this.b.b == n62.b;
    }

    public final boolean I() {
        return this.b.c == m62.Y;
    }

    public final boolean J() {
        return this.b.b == n62.a;
    }

    public final boolean K() {
        return this.b.a().e != 0;
    }

    public final boolean L(f03 f03Var, ip ipVar) {
        if (S(f03Var)) {
            return true;
        }
        qpc qpcVar = (qpc) ipVar;
        return (J() ? qpcVar.o() : qpcVar.n()) == 1;
    }

    public final boolean M() {
        d62 d62Var;
        boolean zB = B();
        o62 o62Var = this.b;
        return ((zB && !G()) ? (!a0() && ((d62Var = o62Var.H) == null || d62Var.f)) ? d8.v(d(this.Y), 64) : true : false) && o62Var.c() > 0;
    }

    public final boolean N() {
        return this.b.b == n62.o;
    }

    public final boolean O() {
        o62 o62Var = this.b;
        return o62Var != null && o62Var.c == m62.Z;
    }

    public final boolean P() {
        return H() && X() && A() && !b0();
    }

    public final boolean Q() {
        return !J() && this.b.c == m62.b;
    }

    public final boolean R(jb5 jb5Var) {
        if (this.b.J.b(64)) {
            return false;
        }
        if (!J()) {
            return G() ? ((kb5) jb5Var).s() ? w() : v() : A() && b0();
        }
        if (F()) {
            return !d0();
        }
        if (k() == null) {
            return false;
        }
        return !r3.s();
    }

    public final boolean S(f03 f03Var) {
        o62 o62Var = this.b;
        return o62Var.a().a == -1 || o62Var.a().a > ((lqc) f03Var).m();
    }

    public final boolean T() {
        if (F()) {
            o62 o62Var = this.b;
            if (o62Var.e0.b || this.c == null || o62Var.a == 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean U() {
        return this.b.H.c;
    }

    public final boolean V(long j) {
        return j == this.b.d && A();
    }

    public final boolean W() {
        return this.b.r0 == 2;
    }

    public final boolean X() {
        return this.b.r0 == 1;
    }

    public final boolean Y() {
        return A() && C(this.Y);
    }

    public final boolean Z() {
        return Y() || this.b.e.containsKey(Long.valueOf(this.Y));
    }

    public final boolean a() {
        d62 d62Var;
        if (J() || !B()) {
            return false;
        }
        o62 o62Var = this.b;
        if (o62Var.J.b(2)) {
            return false;
        }
        if (a0()) {
            return true;
        }
        boolean zS = s();
        if (G() || (d62Var = o62Var.H) == null || d62Var.b) {
            return zS;
        }
        return true;
    }

    public final boolean a0() {
        return this.Y == this.b.d && A();
    }

    public final boolean b() {
        if (a0()) {
            if (G()) {
                return true;
            }
            o62 o62Var = this.b;
            if ((!r1g.p(o62Var.I)) || o62Var.c() > 1) {
                return true;
            }
        }
        return false;
    }

    public final boolean b0() {
        return this.b.e.containsKey(Long.valueOf(this.Y)) || D();
    }

    public final Long c(long j) {
        if (A() && C(j)) {
            return Long.valueOf(((x52) this.b.R.get(Long.valueOf(j))).c);
        }
        return null;
    }

    public final boolean c0() {
        boolean z = this.b.H.h;
        if (z) {
            return true;
        }
        tf3 tf3VarK = k();
        return tf3VarK != null ? tf3VarK.v() : z;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return pfa.f(((i22) obj).n(), n());
    }

    public final int d(long j) {
        if (!A()) {
            return 0;
        }
        o62 o62Var = this.b;
        if (j == o62Var.d) {
            return 2047;
        }
        if (o62Var.R.containsKey(Long.valueOf(j))) {
            return ((x52) o62Var.R.get(Long.valueOf(j))).b;
        }
        return 0;
    }

    public final boolean d0() {
        return this.b.e0.b;
    }

    public final long e() {
        o62 o62Var = this.b;
        if (o62Var.f(this.Y)) {
            return 0L;
        }
        tf3 tf3VarK = k();
        return tf3VarK != null ? tf3VarK.n() : o62Var.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean e0() {
        /*
            r10 = this;
            r0 = 0
            o62 r1 = r10.b
            if (r1 == 0) goto L89
            n62 r2 = defpackage.n62.c
            long r3 = r10.Y
            m62 r10 = defpackage.m62.Y
            m62 r5 = r1.c
            n62 r6 = r1.b
            r7 = 1
            java.util.Map r8 = r1.e
            if (r6 != r2) goto L3a
            boolean r2 = r1.d()
            if (r2 != 0) goto L88
            if (r5 != r10) goto L89
            boolean r10 = r1.d()
            if (r10 == 0) goto L2f
            java.lang.Long r10 = java.lang.Long.valueOf(r3)
            java.util.Map r1 = r1.R
            boolean r10 = r1.containsKey(r10)
            if (r10 == 0) goto L2f
            goto L88
        L2f:
            java.lang.Long r10 = java.lang.Long.valueOf(r3)
            boolean r10 = r8.containsKey(r10)
            if (r10 == 0) goto L89
            goto L88
        L3a:
            boolean r2 = r1.e()
            if (r2 == 0) goto L48
            boolean r2 = r1.d()
            if (r2 == 0) goto L48
            r2 = r7
            goto L49
        L48:
            r2 = r0
        L49:
            boolean r6 = r1.e()
            if (r6 != 0) goto L72
            if (r5 != r10) goto L72
            java.lang.Long r10 = java.lang.Long.valueOf(r3)
            boolean r10 = r8.containsKey(r10)
            if (r10 != 0) goto L63
            j62 r10 = r1.K
            if (r10 == 0) goto L72
            boolean r10 = r10.c
            if (r10 == 0) goto L72
        L63:
            long r8 = r1.d
            int r10 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r10 != 0) goto L70
            boolean r10 = r1.d()
            if (r10 == 0) goto L70
            goto L72
        L70:
            r10 = r7
            goto L73
        L72:
            r10 = r0
        L73:
            if (r2 != 0) goto L88
            boolean r2 = r1.d()
            if (r2 != 0) goto L88
            boolean r1 = r1.e()
            if (r1 != 0) goto L86
            m62 r1 = defpackage.m62.b
            if (r5 != r1) goto L86
            goto L88
        L86:
            if (r10 == 0) goto L89
        L88:
            r0 = r7
        L89:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i22.e0():boolean");
    }

    public final String f(fj0 fj0Var, ej0 ej0Var) {
        o62 o62Var = this.b;
        t1a t1aVar = this.E0;
        if (t1aVar != null) {
            String str = o62Var.f(((aqc) t1aVar.a.getValue()).a()) ? (String) t1aVar.b.getValue() : null;
            if (str != null) {
                return str;
            }
        }
        tf3 tf3VarK = k();
        if (tf3VarK == null) {
            return o62Var.b(fj0Var, ej0Var);
        }
        Uri uriX = at7.x(vx3.t(tf3VarK.a.c.c, fj0Var, ej0Var));
        if (uriX == null) {
            return null;
        }
        return uriX.toString();
    }

    public final boolean f0() {
        xm8 xm8Var = this.c;
        return xm8Var != null && xm8Var.a.v() && xm8Var.a.f().a == s00.o && xm8Var.a.f().b == this.Y;
    }

    public final List g() {
        String strB;
        o62 o62Var = this.b;
        t1a t1aVar = this.E0;
        if (t1aVar != null) {
            List list = o62Var.f(((aqc) t1aVar.a.getValue()).a()) ? (List) t1aVar.c.getValue() : null;
            if (list != null) {
                return list;
            }
        }
        tf3 tf3VarK = k();
        if (tf3VarK != null) {
            return tf3VarK.r();
        }
        String str = o62Var.h;
        yia yiaVar = this.G0;
        if (yiaVar == null || !xs7.m(yiaVar.a, str)) {
            fj0 fj0Var = fj0.b;
            fj0 fj0Var2 = fj0.o;
            lg7 lg7VarC = hwf.c();
            Iterator it = new nv7(ij0.a).iterator();
            while (true) {
                ListIterator listIterator = ((zcc) it).b;
                if (!listIterator.hasPrevious()) {
                    break;
                }
                fj0 fj0Var3 = (fj0) listIterator.previous();
                if (fj0Var3.compareTo(fj0Var) >= 0 && fj0Var3.compareTo(fj0Var2) <= 0 && (strB = o62Var.b(fj0Var3, ej0.a)) != null) {
                    lg7VarC.add(strB);
                }
            }
            lg7 lg7VarA = hwf.a(lg7VarC);
            this.G0 = new yia(str, lg7VarA.isEmpty() ? null : lg7VarA);
        }
        return (List) this.G0.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void g0() throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 574
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.i22.g0():void");
    }

    public final long h(long j, md4 md4Var) {
        h62 h62VarY = oyb.y(j, this.b.n.d(md4Var));
        if (h62VarY != null) {
            long j2 = h62VarY.a;
            long j3 = h62VarY.b;
            if (j2 != j3) {
                return j3;
            }
        }
        return 0L;
    }

    public final void h0() {
        if (this.y0 != null) {
            return;
        }
        if (this.b.f(this.Y)) {
            this.y0 = p();
            return;
        }
        go2 go2Var = this.F0;
        String strP = p();
        nj4 nj4Var = go2Var.b;
        w6a w6aVar = (w6a) nj4Var.get();
        w6a w6aVar2 = (w6a) nj4Var.get();
        w6aVar2.getClass();
        this.y0 = w6aVar.j.b((int) (dh4.d(((j2b) w6aVar2.i).c.g.getFloat("app.extra.text.size.sp", 0.0f)) + a24.X(TypedValue.applyDimension(2, 16, dh4.c().getDisplayMetrics()))), strP);
    }

    public final ArrayList i() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.Z) {
            arrayList.addAll(this.Z);
        }
        return arrayList;
    }

    public final void i0() {
        if (this.B0 != null) {
            return;
        }
        t1a t1aVar = this.E0;
        if (t1aVar != null) {
            if (this.b.f(((aqc) t1aVar.a.getValue()).a())) {
                this.B0 = "";
                return;
            }
        }
        tf3 tf3VarK = k();
        if (tf3VarK != null) {
            this.B0 = tf3VarK.m();
            return;
        }
        go2 go2Var = this.F0;
        String strP = p();
        nj4 nj4Var = go2Var.b;
        w6a w6aVar = (w6a) nj4Var.get();
        Pattern pattern = t5a.a;
        this.B0 = w6aVar.j.e(t5a.a(strP, (w6a) nj4Var.get()));
    }

    public final String j() {
        if (J() && k() != null) {
            return k().a.c.o;
        }
        if (H() || G()) {
            return this.b.E;
        }
        return null;
    }

    public final void j0() {
        String string;
        go2 go2Var = this.F0;
        long j = this.Y;
        boolean zF = this.b.f(((aqc) go2Var.g.get()).a());
        nj4 nj4Var = go2Var.b;
        if (zF) {
            string = ((w6a) nj4Var.get()).a.getString(avb.saved_messages);
        } else {
            String strTrim = null;
            if (J()) {
                tf3 tf3VarK = k();
                if (tf3VarK != null) {
                    strTrim = tf3VarK.d();
                }
            } else {
                o62 o62Var = this.b;
                if (r1g.p(o62Var.g)) {
                    ArrayList arrayListI = i();
                    if (!G() && !arrayListI.isEmpty()) {
                        StringBuilder sb = new StringBuilder();
                        Iterator it = arrayListI.iterator();
                        while (it.hasNext()) {
                            tf3 tf3Var = (tf3) it.next();
                            if (!tf3Var.w() && j != tf3Var.n()) {
                                sb.append(tf3Var.d().trim());
                                sb.append(", ");
                            }
                        }
                        if (sb.length() > 0) {
                            sb.delete(sb.length() - 2, sb.length());
                        }
                        strTrim = sb.toString().trim();
                    } else if (G()) {
                        strTrim = "";
                    }
                } else {
                    strTrim = o62Var.g;
                }
            }
            string = strTrim == null ? ((w6a) nj4Var.get()).a.getString(avb.tt_chat_participants_empty__title) : strTrim;
        }
        this.w0 = string;
    }

    public final tf3 k() {
        synchronized (this.Z) {
            try {
                if (!J() || this.Z.isEmpty()) {
                    return null;
                }
                return (tf3) this.Z.get(0);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean k0() {
        return this.b.e0.a || F();
    }

    public final long l() {
        xm8 xm8Var = this.c;
        if (xm8Var != null) {
            return xm8Var.a.k();
        }
        return 0L;
    }

    public final void l0(di3 di3Var) {
        di3Var.b();
        synchronized (this.Z) {
            try {
                this.Z.clear();
                Iterator it = this.b.e.keySet().iterator();
                while (it.hasNext()) {
                    tf3 tf3VarI = di3Var.i(((Long) it.next()).longValue(), true);
                    long jN = tf3VarI.n();
                    long j = this.Y;
                    if (jN != j || this.b.f(j)) {
                        this.Z.add(tf3VarI);
                    }
                }
                j0();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.y0 = null;
        this.z0 = null;
        this.B0 = null;
        this.A0.set(null);
    }

    public final long m() {
        boolean zG = G();
        xm8 xm8Var = this.c;
        if (zG && I()) {
            if (xm8Var != null) {
                return xm8Var.a.o;
            }
            return 0L;
        }
        o62 o62Var = this.b;
        Map map = o62Var.e;
        long j = this.Y;
        Long l = (Long) map.get(Long.valueOf(j));
        if (l != null && l.longValue() != 0) {
            return l.longValue();
        }
        if (xm8Var == null) {
            return 0L;
        }
        if (!b0() || xm8Var.a.Y == j || ((G() && !Z()) || D())) {
            return xm8Var.a.o;
        }
        long j2 = xm8Var.a.o;
        long j3 = o62Var.P;
        return j2 <= j3 ? j2 - 1 : j3;
    }

    public final long n() {
        return pfa.n(l(), this.b);
    }

    public final CharSequence o() {
        this.x0 = this.F0.a(this);
        return this.x0;
    }

    public final String p() {
        if (this.w0 == null) {
            j0();
        }
        return this.w0;
    }

    public final boolean q() {
        if (B()) {
            return a0() || d8.v(d(this.Y), 4);
        }
        return false;
    }

    public final boolean r() {
        d62 d62Var;
        o62 o62Var = this.b;
        if (o62Var.J.b(1) || !B()) {
            return false;
        }
        if (a0()) {
            return true;
        }
        boolean zV = d8.v(d(this.Y), 2);
        if (G() || (d62Var = o62Var.H) == null || d62Var.d) {
            return zV;
        }
        return true;
    }

    public final boolean s() {
        if (B()) {
            return a0() || d8.v(d(this.Y), 8);
        }
        return false;
    }

    public final boolean t() {
        xm8 xm8Var = this.o;
        return (xm8Var == null || xm8Var.a.z0 == ls8.DELETED || m() >= xm8Var.a.o) ? false : true;
    }

    public final String toString() {
        return "Chat{id=" + this.a + ",data=" + this.b + '}';
    }

    public final boolean u() {
        d62 d62Var;
        if (J() || N()) {
            return false;
        }
        o62 o62Var = this.b;
        if (o62Var.J.b(16) || !B() || o62Var.J.b(16)) {
            return false;
        }
        if (a0()) {
            return true;
        }
        boolean zV = d8.v(d(this.Y), 16);
        if (G() || (d62Var = o62Var.H) == null || !d62Var.e) {
            return zV;
        }
        return true;
    }

    public final boolean v() {
        return a0() || d8.v(d(this.Y), 1);
    }

    public final boolean w() {
        return a0() || d8.v(d(this.Y), 256);
    }

    public final boolean x() {
        if (!B() || G()) {
            return false;
        }
        d62 d62Var = this.b.H;
        if (d62Var == null || !d62Var.i) {
            return d8.v(d(this.Y), 128);
        }
        return true;
    }

    public final boolean y() {
        return t() && this.o.a.p(this.Y);
    }

    public final boolean z() {
        sq8 sq8Var;
        xm8 xm8Var;
        tf3 tf3Var;
        if (!y()) {
            if (t()) {
                xm8 xm8Var2 = this.o;
                long j = xm8Var2.a.Y;
                long j2 = this.Y;
                if (j == j2 || (sq8Var = xm8Var2.c) == null || (xm8Var = sq8Var.c) == null || (tf3Var = xm8Var.b) == null || tf3Var.n() != j2) {
                }
            }
            return false;
        }
        return true;
    }
}
