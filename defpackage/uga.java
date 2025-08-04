package defpackage;

/* loaded from: classes2.dex */
public final class uga extends taf {
    public static final /* synthetic */ k77[] w0;
    public final grd X;
    public final t0c Y;
    public final e3 Z;
    public final t97 b;
    public final t97 c;
    public final t97 o;

    static {
        hc9 hc9Var = new hc9(uga.class, "changePushNewUserJob", "getChangePushNewUserJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        w0 = new k77[]{hc9Var};
    }

    public uga() {
        mq9 mq9Var = mq9.a;
        r7e r7eVarD = mq9Var.getAccessor().d(ip.class);
        r7e r7eVarD2 = mq9Var.getAccessor().d(pk.class);
        r7e r7eVarD3 = mq9Var.getAccessor().d(pae.class);
        this.b = r7eVarD2;
        this.c = r7eVarD;
        this.o = r7eVarD3;
        grd grdVarA = hrd.a(hw4.a);
        this.X = grdVarA;
        this.Y = new t0c(grdVarA);
        this.Z = hwf.t();
        grdVarA.setValue(q());
    }

    public final lg7 q() {
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(new o7d(q7a.q, 0, new hge(r7a.m), null, null, null, new z6d(((kp) ((ip) this.c.getValue())).g.getBoolean("app.notification.show.new.users", true), true), null, null, 0, null, 1976));
        return hwf.a(lg7VarC);
    }

    public final void r(long j) {
        if (j == q7a.q) {
            this.Z.o1(this, w0[0], xs7.D(this.a, ((n3a) ((pae) this.o.getValue())).b(), ru3.b, new tga(this, null)));
        }
    }
}
