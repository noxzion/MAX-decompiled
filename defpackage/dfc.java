package defpackage;

import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes.dex */
public final class dfc extends yh7 {
    public final aec l;
    public final nu7 m;
    public final Callable o;
    public final wu3 p;
    public final boolean n = true;
    public final AtomicBoolean q = new AtomicBoolean(true);
    public final AtomicBoolean r = new AtomicBoolean(false);
    public final AtomicBoolean s = new AtomicBoolean(false);
    public final cfc t = new cfc(this, 0);
    public final cfc u = new cfc(this, 1);

    public dfc(aec aecVar, nu7 nu7Var, auf aufVar, String[] strArr) {
        this.l = aecVar;
        this.m = nu7Var;
        this.o = aufVar;
        this.p = new wu3(strArr, this, 1);
    }

    @Override // defpackage.yh7
    public final void g() {
        Executor executor;
        ((Set) this.m.b).add(this);
        Executor executor2 = null;
        boolean z = this.n;
        aec aecVar = this.l;
        if (!z ? (executor = aecVar.b) != null : (executor = aecVar.c) != null) {
            executor2 = executor;
        }
        executor2.execute(this.t);
    }

    @Override // defpackage.yh7
    public final void h() {
        ((Set) this.m.b).remove(this);
    }
}
