package defpackage;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class me3 {
    public int b;
    public boolean c;
    public final ff3 d;
    public final int e;
    public me3 f;
    public nld i;
    public HashSet a = null;
    public int g = 0;
    public int h = Integer.MIN_VALUE;

    public me3(ff3 ff3Var, int i) {
        this.d = ff3Var;
        this.e = i;
    }

    public final void a(me3 me3Var, int i) {
        b(me3Var, i, Integer.MIN_VALUE, false);
    }

    public final boolean b(me3 me3Var, int i, int i2, boolean z) {
        if (me3Var == null) {
            j();
            return true;
        }
        if (!z && !i(me3Var)) {
            return false;
        }
        this.f = me3Var;
        if (me3Var.a == null) {
            me3Var.a = new HashSet();
        }
        HashSet hashSet = this.f.a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        this.g = i;
        this.h = i2;
        return true;
    }

    public final void c(int i, krf krfVar, ArrayList arrayList) {
        HashSet hashSet = this.a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                r1g.i(((me3) it.next()).d, i, arrayList, krfVar);
            }
        }
    }

    public final int d() {
        if (this.c) {
            return this.b;
        }
        return 0;
    }

    public final int e() {
        me3 me3Var;
        if (this.d.g0 == 8) {
            return 0;
        }
        int i = this.h;
        return (i == Integer.MIN_VALUE || (me3Var = this.f) == null || me3Var.d.g0 != 8) ? this.g : i;
    }

    public final me3 f() {
        int i = this.e;
        int iT = hr1.t(i);
        ff3 ff3Var = this.d;
        switch (iT) {
            case 0:
            case 5:
            case 6:
            case 7:
            case 8:
                return null;
            case 1:
                return ff3Var.K;
            case 2:
                return ff3Var.L;
            case 3:
                return ff3Var.I;
            case 4:
                return ff3Var.J;
            default:
                throw new AssertionError(th2.o(i));
        }
    }

    public final boolean g() {
        HashSet hashSet = this.a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((me3) it.next()).f().h()) {
                return true;
            }
        }
        return false;
    }

    public final boolean h() {
        return this.f != null;
    }

    public final boolean i(me3 me3Var) {
        if (me3Var == null) {
            return false;
        }
        int i = this.e;
        ff3 ff3Var = me3Var.d;
        int i2 = me3Var.e;
        if (i2 == i) {
            return i != 6 || (ff3Var.E && this.d.E);
        }
        switch (hr1.t(i)) {
            case 0:
            case 7:
            case 8:
                return false;
            case 1:
            case 3:
                boolean z = i2 == 2 || i2 == 4;
                if (ff3Var instanceof bd6) {
                    return z || i2 == 8;
                }
                return z;
            case 2:
            case 4:
                boolean z2 = i2 == 3 || i2 == 5;
                if (ff3Var instanceof bd6) {
                    return z2 || i2 == 9;
                }
                return z2;
            case 5:
                return (i2 == 2 || i2 == 4) ? false : true;
            case 6:
                return (i2 == 6 || i2 == 8 || i2 == 9) ? false : true;
            default:
                throw new AssertionError(th2.o(i));
        }
    }

    public final void j() {
        HashSet hashSet;
        me3 me3Var = this.f;
        if (me3Var != null && (hashSet = me3Var.a) != null) {
            hashSet.remove(this);
            if (this.f.a.size() == 0) {
                this.f.a = null;
            }
        }
        this.a = null;
        this.f = null;
        this.g = 0;
        this.h = Integer.MIN_VALUE;
        this.c = false;
        this.b = 0;
    }

    public final void k() {
        nld nldVar = this.i;
        if (nldVar == null) {
            this.i = new nld(1);
        } else {
            nldVar.c();
        }
    }

    public final void l(int i) {
        this.b = i;
        this.c = true;
    }

    public final String toString() {
        return this.d.h0 + ":" + th2.o(this.e);
    }
}
