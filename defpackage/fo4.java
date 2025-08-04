package defpackage;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes.dex */
public final class fo4 {
    public final int a;
    public final se8 b;
    public final CopyOnWriteArrayList c;

    public fo4(CopyOnWriteArrayList copyOnWriteArrayList, int i, se8 se8Var) {
        this.c = copyOnWriteArrayList;
        this.a = i;
        this.b = se8Var;
    }

    public final void a() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            do4 do4Var = (do4) it.next();
            oze.W(do4Var.a, new bo4(this, do4Var.b, 3));
        }
    }

    public final void b() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            do4 do4Var = (do4) it.next();
            oze.W(do4Var.a, new bo4(this, do4Var.b, 1));
        }
    }

    public final void c() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            do4 do4Var = (do4) it.next();
            oze.W(do4Var.a, new bo4(this, do4Var.b, 2));
        }
    }

    public final void d(int i) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            do4 do4Var = (do4) it.next();
            oze.W(do4Var.a, new wg1(this, do4Var.b, i, 7));
        }
    }

    public final void e(Exception exc) {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            do4 do4Var = (do4) it.next();
            oze.W(do4Var.a, new g5(this, do4Var.b, exc, 23));
        }
    }

    public final void f() {
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            do4 do4Var = (do4) it.next();
            oze.W(do4Var.a, new bo4(this, do4Var.b, 0));
        }
    }
}
