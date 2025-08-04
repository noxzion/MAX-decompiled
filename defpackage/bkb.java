package defpackage;

import java.util.Arrays;
import java.util.List;

/* loaded from: classes.dex */
public final class bkb extends vje {
    public static final bkb g;
    public static final Object h;
    public final ws6 e;
    public final akb f;

    static {
        po5 po5Var = ws6.b;
        g = new bkb(e8c.X, null);
        h = new Object();
    }

    public bkb(ws6 ws6Var, akb akbVar) {
        this.e = ws6Var;
        this.f = akbVar;
    }

    @Override // defpackage.vje
    public final int b(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.vje
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bkb)) {
            return false;
        }
        bkb bkbVar = (bkb) obj;
        return am7.j(this.e, bkbVar.e) && am7.j(this.f, bkbVar.f);
    }

    @Override // defpackage.vje
    public final qje g(int i, qje qjeVar, boolean z) {
        akb akbVarV = v(i);
        Long lValueOf = Long.valueOf(akbVarV.b);
        long jS = oze.S(akbVarV.c);
        qjeVar.getClass();
        qjeVar.j(lValueOf, null, i, jS, 0L, w8.g, false);
        return qjeVar;
    }

    @Override // defpackage.vje
    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.e, this.f});
    }

    @Override // defpackage.vje
    public final int i() {
        return p();
    }

    @Override // defpackage.vje
    public final Object m(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // defpackage.vje
    public final tje n(int i, tje tjeVar, long j) {
        akb akbVarV = v(i);
        tjeVar.b(h, akbVarV.a, null, -9223372036854775807L, -9223372036854775807L, -9223372036854775807L, true, false, null, 0L, oze.S(akbVarV.c), i, i, 0L);
        return tjeVar;
    }

    @Override // defpackage.vje
    public final int p() {
        return this.e.size() + (this.f == null ? 0 : 1);
    }

    public final boolean r(l68 l68Var) {
        akb akbVar = this.f;
        if (akbVar != null && l68Var.equals(akbVar.a)) {
            return true;
        }
        int i = 0;
        while (true) {
            ws6 ws6Var = this.e;
            if (i >= ws6Var.size()) {
                return false;
            }
            if (l68Var.equals(((akb) ws6Var.get(i)).a)) {
                return true;
            }
            i++;
        }
    }

    public final bkb s(int i, l68 l68Var, long j) {
        ws6 ws6Var = this.e;
        int size = ws6Var.size();
        akb akbVar = this.f;
        oyb.d(i < size || (i == ws6Var.size() && akbVar != null));
        if (i == ws6Var.size()) {
            return new bkb(ws6Var, new akb(l68Var, -1L, j));
        }
        long j2 = ((akb) ws6Var.get(i)).b;
        ts6 ts6Var = new ts6();
        ts6Var.f(ws6Var.subList(0, i));
        ts6Var.d(new akb(l68Var, j2, j));
        ts6Var.f(ws6Var.subList(i + 1, ws6Var.size()));
        return new bkb(ts6Var.j(), akbVar);
    }

    public final bkb t(int i, List list) {
        ts6 ts6Var = new ts6(4);
        ws6 ws6Var = this.e;
        ts6Var.e(ws6Var.subList(0, i));
        for (int i2 = 0; i2 < list.size(); i2++) {
            ts6Var.a(new akb((l68) list.get(i2), -1L, -9223372036854775807L));
        }
        ts6Var.e(ws6Var.subList(i, ws6Var.size()));
        return new bkb(ts6Var.j(), this.f);
    }

    public final long u(int i) {
        if (i >= 0) {
            ws6 ws6Var = this.e;
            if (i < ws6Var.size()) {
                return ((akb) ws6Var.get(i)).b;
            }
        }
        return -1L;
    }

    public final akb v(int i) {
        akb akbVar;
        ws6 ws6Var = this.e;
        return (i != ws6Var.size() || (akbVar = this.f) == null) ? (akb) ws6Var.get(i) : akbVar;
    }
}
