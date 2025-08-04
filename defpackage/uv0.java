package defpackage;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes2.dex */
public final class uv0 {
    public static final LinkedHashSet l;
    public final ed5 a;
    public final h30 b;
    public final luf c;
    public final hvf d;
    public final of3 e;
    public final qmc f;
    public final qmc g;
    public final tv0 h;
    public final AtomicBoolean i = new AtomicBoolean();
    public volatile uu9 j;
    public volatile sv0 k;

    static {
        LinkedList linkedList = new LinkedList(Arrays.asList(xv0.values()));
        linkedList.remove(xv0.a);
        l = new LinkedHashSet(linkedList);
    }

    public uv0(ed5 ed5Var, h30 h30Var, hvf hvfVar, luf lufVar, qmc qmcVar, qmc qmcVar2, of3 of3Var, tv0 tv0Var) {
        this.a = ed5Var;
        this.b = h30Var;
        this.c = lufVar;
        this.h = tv0Var;
        this.d = hvfVar;
        this.e = of3Var;
        this.f = qmcVar;
        this.g = qmcVar2;
    }

    public final void a(c97 c97Var) {
        try {
            this.e.accept(c97Var);
        } catch (Throwable th) {
            udd.s("uv0", "updateData: failed to accept disposable", th);
        }
    }

    public final void b() {
        nu9 nu9VarN = c().r(this.f).n(this.g);
        c97 c97Var = new c97(new qv0(this, 0), new ak0(6), z3d.i);
        nu9VarN.a(c97Var);
        a(c97Var);
    }

    public final synchronized ms9 c() {
        if (this.j != null) {
            return this.j;
        }
        ms9 ms9VarN = new mhd(new mv9(2, new m5(2, this)), new qv0(this, 6), 2).n();
        qv0 qv0Var = new qv0(this, 7);
        gf6 gf6Var = z3d.j;
        this.j = new uu9(new ru9(new ts9(new kt9(ms9VarN, gf6Var, qv0Var, z3d.i), gf6Var, new f5(3, this), 2)));
        return this.j;
    }
}
