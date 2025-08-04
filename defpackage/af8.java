package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class af8 {
    public long a;
    public int b;
    public Object c;
    public Serializable d;

    public af8() {
        this(new CopyOnWriteArrayList(), 0, null, 0L);
    }

    public long a(long j) {
        long jM = mze.M(j);
        if (jM == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return this.a + jM;
    }

    public void b(int i, vu5 vu5Var, int i2, Object obj, long j) {
        c(new i78(1, i, vu5Var, i2, obj, a(j), -9223372036854775807L));
    }

    public void c(i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ye8 ye8Var = (ye8) it.next();
            mze.H(ye8Var.a, new px4(this, ye8Var.b, i78Var, 17));
        }
    }

    public void d(xi7 xi7Var, int i, int i2, vu5 vu5Var, int i3, Object obj, long j, long j2) {
        e(xi7Var, new i78(i, i2, vu5Var, i3, obj, a(j), a(j2)));
    }

    public void e(xi7 xi7Var, i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ye8 ye8Var = (ye8) it.next();
            mze.H(ye8Var.a, new ve8(this, ye8Var.b, xi7Var, i78Var, 2));
        }
    }

    public void f(xi7 xi7Var, int i, int i2, vu5 vu5Var, int i3, Object obj, long j, long j2) {
        g(xi7Var, new i78(i, i2, vu5Var, i3, obj, a(j), a(j2)));
    }

    public void g(xi7 xi7Var, i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ye8 ye8Var = (ye8) it.next();
            mze.H(ye8Var.a, new ve8(this, ye8Var.b, xi7Var, i78Var, 1));
        }
    }

    public void h(xi7 xi7Var, int i, int i2, vu5 vu5Var, int i3, Object obj, long j, long j2, IOException iOException, boolean z) {
        j(xi7Var, new i78(i, i2, vu5Var, i3, obj, a(j), a(j2)), iOException, z);
    }

    public void i(xi7 xi7Var, int i, IOException iOException, boolean z) {
        h(xi7Var, i, -1, null, 0, null, -9223372036854775807L, -9223372036854775807L, iOException, z);
    }

    public void j(xi7 xi7Var, i78 i78Var, IOException iOException, boolean z) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ye8 ye8Var = (ye8) it.next();
            mze.H(ye8Var.a, new xe8(this, ye8Var.b, xi7Var, i78Var, iOException, z, 0));
        }
    }

    public void k(xi7 xi7Var, int i, int i2, vu5 vu5Var, int i3, Object obj, long j, long j2) {
        l(xi7Var, new i78(i, i2, vu5Var, i3, obj, a(j), a(j2)));
    }

    public void l(xi7 xi7Var, i78 i78Var) {
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ye8 ye8Var = (ye8) it.next();
            mze.H(ye8Var.a, new ve8(this, ye8Var.b, xi7Var, i78Var, 0));
        }
    }

    public void m(i78 i78Var) {
        re8 re8Var = (re8) this.c;
        re8Var.getClass();
        Iterator it = ((CopyOnWriteArrayList) this.d).iterator();
        while (it.hasNext()) {
            ye8 ye8Var = (ye8) it.next();
            mze.H(ye8Var.a, new wc3(this, ye8Var.b, re8Var, i78Var, 12));
        }
    }

    public af8(CopyOnWriteArrayList copyOnWriteArrayList, int i, re8 re8Var, long j) {
        this.d = copyOnWriteArrayList;
        this.b = i;
        this.c = re8Var;
        this.a = j;
    }
}
