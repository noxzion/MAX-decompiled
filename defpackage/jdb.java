package defpackage;

import java.util.HashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class jdb extends taf {
    public static final /* synthetic */ k77[] F0;
    public final s0c A0;
    public final l05 B0;
    public final AtomicLong C0;
    public final grd D0;
    public i47 E0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final long b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final hcd x0;
    public final e3 y0;
    public final hcd z0;

    static {
        hc9 hc9Var = new hc9(jdb.class, "updateOptionsJob", "getUpdateOptionsJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        F0 = new k77[]{hc9Var};
    }

    public jdb(long j, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        int i = 2;
        this.b = j;
        this.c = t97Var;
        this.o = t97Var2;
        this.X = t97Var3;
        this.Y = t97Var6;
        this.Z = t97Var5;
        this.w0 = t97Var7;
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.x0 = hcdVarB;
        q02 q02VarQ = ez3.Q(new edb(((ng0) t97Var4.getValue()).b, this, 1), new ik5(hcdVarB, i));
        this.y0 = hwf.t();
        hcd hcdVarA = icd.a(1, 1, 2);
        this.z0 = hcdVarA;
        this.A0 = new s0c(hcdVarA);
        this.B0 = new l05(0);
        this.C0 = new AtomicLong(-9223372036854775807L);
        this.D0 = hrd.a(new vcb(false, false, false, false, false));
        h37 h37VarA = lp.a();
        h37VarA.H();
        this.E0 = h37VarA;
        ez3.N(ez3.J(new djc(new hdb(new edb(new ik5(((aw2) ((bv2) t97Var.getValue())).m(j), i), this, 0), null, this)), ((n3a) ((pae) t97Var2.getValue())).a()), this.a);
        ez3.N(ez3.J(new ck5(q02VarQ, new zcb(this, null), 5), ((n3a) ((pae) t97Var2.getValue())).a()), this.a);
    }

    public static final Object q(jdb jdbVar, vcb vcbVar, Continuation continuation) {
        jdbVar.getClass();
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(new xsc(new hge(i8a.E1), null, 0, 14));
        int i = f8a.n0;
        lg7VarC.add(new b7(i, new o7d(i, 0, new hge(i8a.C1), null, null, new Integer(phc.r0), new z6d(vcbVar.a, true), null, null, 0, null, 1944), 536871936));
        int i2 = f8a.l0;
        hge hgeVar = new hge(i8a.A1);
        Integer num = new Integer(phc.b);
        boolean z = vcbVar.b;
        lg7VarC.add(new b7(i2, new o7d(i2, 0, hgeVar, null, null, num, new z6d(z, true), null, null, 0, null, 1944), 1073742848));
        int i3 = f8a.o0;
        lg7VarC.add(new b7(i3, new o7d(i3, 0, new hge(i8a.D1), null, null, new Integer(phc.D1), new z6d(vcbVar.c, true), null, null, 0, null, 1944), 1073742848));
        t97 t97Var = jdbVar.w0;
        if (((kb5) ((jb5) t97Var.getValue())).q()) {
            kb5 kb5Var = (kb5) ((jb5) t97Var.getValue());
            kb5Var.getClass();
            if (kb5Var.m(PmsKey.gcmpe, false)) {
                int i4 = f8a.m0;
                lg7VarC.add(new b7(i4, new o7d(i4, 0, new hge(i8a.B1), null, null, new Integer(phc.A1), new z6d(vcbVar.d, true), null, null, 0, null, 1944), 1073742848));
            }
        }
        if (((kb5) ((jb5) t97Var.getValue())).o()) {
            int i5 = f8a.p0;
            lg7VarC.add(new b7(i5, new o7d(i5, 0, new hge(i8a.F1), null, null, new Integer(phc.e1), new z6d(vcbVar.e, z), null, null, 0, null, 1944), 1073742848));
        }
        Object obj = lg7VarC.get(p23.A(lg7VarC));
        b7 b7Var = obj instanceof b7 ? (b7) obj : null;
        if (b7Var != null) {
            lg7VarC.set(p23.A(lg7VarC), new b7(b7Var.a, b7Var.b, -2147482624));
        }
        Object objA = jdbVar.z0.a(hwf.a(lg7VarC), continuation);
        return objA == pu3.a ? objA : jue.a;
    }

    public static final vcb r(jdb jdbVar, i22 i22Var) {
        jdbVar.getClass();
        d62 d62Var = i22Var.b.H;
        return new vcb(!d62Var.b, !d62Var.d, d62Var.e, !d62Var.f, d62Var.i);
    }

    public final void s(HashMap map) {
        qod qodVarD = xs7.D(this.a, ((n3a) ((pae) this.o.getValue())).b(), ru3.b, new idb(this, map, null));
        this.y0.o1(this, F0[0], qodVarD);
    }
}
