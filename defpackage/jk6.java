package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class jk6 extends l5e implements i26 {
    public final /* synthetic */ String X;
    public final /* synthetic */ kk6 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jk6(String str, kk6 kk6Var, Continuation continuation) {
        super(2, continuation);
        this.X = str;
        this.Y = kk6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((jk6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new jk6(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        String str = this.X;
        boolean zQ = p0e.Q(str, "Custom", false);
        jue jueVar = jue.a;
        kk6 kk6Var = this.Y;
        if (zQ) {
            taf.o(kk6Var.x0, new gk6(kk6Var.Y.getString("Custom", "")));
            return jueVar;
        }
        boolean zD = ((zy9) kk6Var.X.getValue()).d();
        j2b j2bVar = (j2b) kk6Var.q();
        j2bVar.a.b();
        j2bVar.b.b();
        j2bVar.c.b();
        j2bVar.d.b();
        j2bVar.e.b();
        ((j2b) kk6Var.q()).a.l("server.host", str);
        ((j2b) kk6Var.q()).a.l("server.port", "443");
        kk6Var.w0.setValue(kk6Var.r());
        l05 l05Var = kk6Var.x0;
        if (zD) {
            taf.o(l05Var, hk6.a);
            ez2 ez2Var = kk6Var.b;
            String str2 = (String) ez2Var.b;
            udd.q(str2, "execute");
            ((tt0) ((t97) ez2Var.c).getValue()).d(new dz2(ez2Var));
            try {
                ((zy9) ((t97) ez2Var.o).getValue()).g(true);
            } catch (Throwable th) {
                udd.s(str2, "resetCache: failed", th);
            }
        }
        taf.o(l05Var, fk6.a);
        return jueVar;
    }
}
