package defpackage;

/* loaded from: classes2.dex */
public final class o29 extends taf {
    public final l05 X;
    public final ip b;
    public final grd c;
    public final t0c o;

    public o29(ip ipVar) {
        this.b = ipVar;
        grd grdVarA = hrd.a(hw4.a);
        this.c = grdVarA;
        this.o = new t0c(grdVarA);
        this.X = new l05(0);
        q();
    }

    public final void q() {
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(new o7d(Long.MAX_VALUE, 0, new hge(j7a.a), null, null, null, new z6d(((kp) this.b).g.getBoolean("app.messages.send.by.enter", false), true), null, null, 0, null, 1976));
        lg7VarC.add(new o7d(9223372036854775806L, 0, new hge(j7a.b), null, null, null, w6d.a, null, null, 0, null, 1976));
        lg7 lg7VarA = hwf.a(lg7VarC);
        this.c.setValue(lg7VarA);
        String name = o29.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, wn6.h(lg7VarA.getSize(), "process sections. finish, size:"), null);
        }
    }
}
