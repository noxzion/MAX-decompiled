package defpackage;

import java.text.CollationKey;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes2.dex */
public final class tf3 implements Comparable {
    public CollationKey X;
    public final boolean Y;
    public final w6a Z;
    public final oi3 a;
    public CharSequence b;
    public CharSequence c;
    public String o;
    public yia w0 = null;

    public tf3(oi3 oi3Var, boolean z, w6a w6aVar) {
        this.a = oi3Var;
        this.Y = z;
        this.Z = w6aVar;
    }

    public static tf3 a(long j, long j2, w6a w6aVar) {
        gi3 gi3Var = new gi3();
        gi3Var.a = j;
        gi3Var.f = Collections.singletonList(ii3.e);
        gi3Var.s = j2;
        gi3Var.k = mi3.b;
        gi3Var.j = 2;
        return new tf3(new oi3(0L, gi3Var.a()), false, w6aVar);
    }

    public static tf3 b(long j, long j2, w6a w6aVar) {
        gi3 gi3Var = new gi3();
        gi3Var.a = j;
        gi3Var.f = Collections.singletonList(ii3.e);
        gi3Var.s = j2;
        gi3Var.k = mi3.b;
        return new tf3(new oi3(0L, gi3Var.a()), false, w6aVar);
    }

    public final boolean c() {
        oi3 oi3Var = this.a;
        return oi3Var.b != 0 && oi3Var.c.k == mi3.a;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return d().toLowerCase().compareTo(((tf3) obj).d().toLowerCase());
    }

    public final String d() {
        String strA = null;
        if (this.Y) {
            ii3 ii3VarH = h();
            String strA2 = ii3VarH != null ? ii3VarH.a() : null;
            if (r1g.q(strA2)) {
                return strA2;
            }
        }
        oi3 oi3Var = this.a;
        int i = oi3Var.c.j;
        w6a w6aVar = this.Z;
        if (i == 2) {
            return w6aVar.a.getString(avb.tt_unbind_ok_deleted_user);
        }
        if (i == 1) {
            return w6aVar.a.getString(avb.tt_blocked_user);
        }
        if (w()) {
            n();
            return w6aVar.a.getString(whc.t);
        }
        for (ii3 ii3Var : oi3Var.c.f) {
            if (!ii3Var.equals(ii3.e)) {
                strA = ii3Var.a();
                if (r1g.q(strA)) {
                    return strA;
                }
            }
        }
        if (!r1g.p(strA)) {
            return strA;
        }
        n();
        return w6aVar.a.getString(whc.t);
    }

    public final String e() {
        ii3 ii3VarH;
        if (this.Y && (ii3VarH = h()) != null) {
            String str = ii3VarH.a;
            if (r1g.q(str)) {
                return str;
            }
        }
        ni3 ni3Var = this.a.c;
        int i = ni3Var.j;
        w6a w6aVar = this.Z;
        if (i == 2) {
            return w6aVar.a.getString(avb.tt_unbind_ok_deleted_user);
        }
        if (i == 1) {
            return w6aVar.a.getString(avb.tt_blocked_user);
        }
        List list = ni3Var.f;
        if (!list.isEmpty()) {
            return ((ii3) list.get(0)).a;
        }
        n();
        return w6aVar.a.getString(whc.t);
    }

    public final String f() {
        ii3 ii3VarH;
        if (this.Y && (ii3VarH = h()) != null) {
            String str = ii3VarH.b;
            if (r1g.q(str)) {
                return str;
            }
        }
        ni3 ni3Var = this.a.c;
        int i = ni3Var.j;
        if (i == 2 || i == 1) {
            return null;
        }
        List list = ni3Var.f;
        if (list.isEmpty()) {
            return null;
        }
        return ((ii3) list.get(0)).b;
    }

    public final String g() {
        return this.a.c.p;
    }

    public final ii3 h() {
        Object next;
        hi3 hi3Var = hi3.c;
        List list = this.a.c.f;
        if (list == null) {
            next = null;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                next = it.next();
                try {
                    if (((ii3) next).c == hi3Var) {
                        break;
                    }
                } catch (Throwable th) {
                    throw new RuntimeException(th);
                }
            }
            next = null;
        }
        ii3 ii3Var = (ii3) next;
        if (ii3Var == null || r1g.p(ii3Var.a().trim())) {
            return null;
        }
        return ii3Var;
    }

    public final List i() {
        return this.a.c.f;
    }

    public final String j() {
        String strC = ehe.c(this.a.c.p);
        return !r1g.p(strC) ? strC : "";
    }

    public final int k() {
        return this.a.c.j;
    }

    public final CharSequence l(w6a w6aVar) {
        if (this.c == null) {
            this.c = w6aVar.j.b(0, this.a.c.o);
        }
        return this.c;
    }

    public final CharSequence m() {
        if (this.o == null) {
            Pattern pattern = t5a.a;
            this.o = t5a.b(e(), f());
        }
        return this.o;
    }

    public final long n() {
        return this.a.c.a;
    }

    public final long o() {
        return this.a.c.h;
    }

    public final String p(fj0 fj0Var) {
        if (!(!w())) {
            return null;
        }
        String strT = vx3.t(this.a.c.c, fj0Var, ej0.a);
        if (r1g.p(strT)) {
            return null;
        }
        return strT;
    }

    public final String q(String str, fj0 fj0Var) {
        if (!(!w())) {
            return null;
        }
        boolean z = this.Y;
        String str2 = z ? str : null;
        if (!r1g.p(str2)) {
            return str2;
        }
        oi3 oi3Var = this.a;
        String strT = vx3.t(oi3Var.c.c, fj0Var, ej0.a);
        if (!r1g.p(strT)) {
            return strT;
        }
        if (!w()) {
            if (z) {
                return str;
            }
            ni3 ni3Var = oi3Var.c;
            if (!r1g.p(ni3Var.b)) {
                return ni3Var.b;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List r() {
        /*
            r7 = this;
            yia r0 = r7.w0
            oi3 r1 = r7.a
            if (r0 == 0) goto L12
            ni3 r2 = r1.c
            java.lang.String r2 = r2.c
            java.lang.Object r0 = r0.a
            boolean r0 = defpackage.xs7.m(r0, r2)
            if (r0 != 0) goto L62
        L12:
            fj0 r0 = defpackage.fj0.b
            fj0 r2 = defpackage.fj0.o
            lg7 r3 = defpackage.hwf.c()
            pz4 r4 = defpackage.ij0.a
            nv7 r5 = new nv7
            r5.<init>(r4)
            java.util.Iterator r4 = r5.iterator()
        L25:
            r5 = r4
            zcc r5 = (defpackage.zcc) r5
            java.util.ListIterator r5 = r5.b
            boolean r6 = r5.hasPrevious()
            if (r6 == 0) goto L4c
            java.lang.Object r5 = r5.previous()
            fj0 r5 = (defpackage.fj0) r5
            int r6 = r5.compareTo(r0)
            if (r6 < 0) goto L25
            int r6 = r5.compareTo(r2)
            if (r6 > 0) goto L25
            java.lang.String r5 = r7.p(r5)
            if (r5 == 0) goto L25
            r3.add(r5)
            goto L25
        L4c:
            lg7 r0 = defpackage.hwf.a(r3)
            ni3 r1 = r1.c
            java.lang.String r1 = r1.c
            boolean r2 = r0.isEmpty()
            if (r2 == 0) goto L5b
            r0 = 0
        L5b:
            yia r2 = new yia
            r2.<init>(r1, r0)
            r7.w0 = r2
        L62:
            yia r7 = r7.w0
            java.lang.Object r7 = r7.b
            java.util.List r7 = (java.util.List) r7
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf3.r():java.util.List");
    }

    public final boolean s() {
        return this.a.c.i == li3.a;
    }

    public final boolean t() {
        return this.a.c.n.contains(ki3.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Contact{id=");
        oi3 oi3Var = this.a;
        sb.append(oi3Var.b);
        sb.append(", data=");
        sb.append(oi3Var.c);
        sb.append('}');
        return sb.toString();
    }

    public final boolean u() {
        return this.a.c.n.contains(ki3.a);
    }

    public final boolean v() {
        return this.a.c.n.contains(ki3.c);
    }

    public final boolean w() {
        return k() == 0 && this.a.c.a();
    }
}
