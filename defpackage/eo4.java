package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class eo4 {
    public final int a;
    public final re8 b;
    public final CopyOnWriteArrayList c;

    public eo4() {
        this(new CopyOnWriteArrayList(), 0, null);
    }

    public final void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            co4 co4Var = (co4) it.next();
            mze.H(co4Var.a, new ao4(this, co4Var.b, 3));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            co4 co4Var = (co4) it.next();
            mze.H(co4Var.a, new ao4(this, co4Var.b, 1));
        }
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            co4 co4Var = (co4) it.next();
            mze.H(co4Var.a, new ao4(this, co4Var.b, 2));
        }
    }

    public final void d(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            co4 co4Var = (co4) it.next();
            mze.H(co4Var.a, new wg1(this, co4Var.b, i, 8));
        }
    }

    public final void e(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            co4 co4Var = (co4) it.next();
            mze.H(co4Var.a, new g5(this, co4Var.b, exc, 22));
        }
    }

    public final void f() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            co4 co4Var = (co4) it.next();
            mze.H(co4Var.a, new ao4(this, co4Var.b, 0));
        }
    }

    public eo4(CopyOnWriteArrayList copyOnWriteArrayList, int i, re8 re8Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = re8Var;
    }
}
