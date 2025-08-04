package defpackage;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class ubb extends taf {
    public static final /* synthetic */ k77[] H0;
    public final AtomicLong A0;
    public final AtomicLong B0;
    public final AtomicBoolean C0;
    public final grd D0;
    public final t0c E0;
    public final l05 F0;
    public final l05 G0;
    public final t97 X;
    public final hcd Y;
    public final t97 Z;
    public final long b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final t97 x0;
    public final pab y0;
    public final e3 z0;

    static {
        hc9 hc9Var = new hc9(ubb.class, "getChatLinkJob", "getGetChatLinkJob()Lkotlinx/coroutines/Job;");
        m7c.a.getClass();
        H0 = new k77[]{hc9Var};
    }

    public ubb(long j, t97 t97Var, t97 t97Var2, t97 t97Var3, t97 t97Var4, t97 t97Var5, t97 t97Var6, t97 t97Var7) {
        int i = 5;
        int i2 = 2;
        this.b = j;
        this.c = t97Var2;
        this.o = t97Var3;
        this.X = t97Var4;
        hcd hcdVarB = icd.b(0, 0, 0, 7);
        this.Y = hcdVarB;
        this.Z = t97Var;
        this.w0 = t97Var6;
        this.x0 = t97Var7;
        pab pabVar = (pab) i6b.a.getAccessor().c(pab.class);
        this.y0 = pabVar;
        q02 q02VarQ = ez3.Q(new ik5(hcdVarB, i2), new qbb(((ng0) t97Var5.getValue()).b, this, 1));
        this.z0 = hwf.t();
        this.A0 = new AtomicLong();
        this.B0 = new AtomicLong(-9223372036854775807L);
        this.C0 = new AtomicBoolean(false);
        grd grdVarA = hrd.a(hw4.a);
        this.D0 = grdVarA;
        this.E0 = new t0c(grdVarA);
        this.F0 = new l05(0);
        this.G0 = new l05(0);
        ez3.N(ez3.J(new qbb(new ck5(new djc(new tbb(new ik5(((aw2) ((bv2) t97Var2.getValue())).m(j), i2), null, this)), new jbb(this, null), i), this, 0), ((n3a) ((pae) t97Var3.getValue())).a()), this.a);
        ez3.N(ez3.J(new ck5(q02VarQ, new kbb(2, this, ubb.class, "handleApiError", "handleApiError(Lone/me/profile/screens/invite/CreateLinkErrors;)V", 4, 0), i), ((n3a) ((pae) t97Var3.getValue())).a()), this.a);
        ez3.N(new ck5(new s0c(pabVar.b), new lbb(this, null), i), this.a);
    }

    @Override // defpackage.taf
    public final void p() {
        pab pabVar = this.y0;
        pabVar.a.f(pabVar);
        k77[] k77VarArr = H0;
        k77 k77Var = k77VarArr[0];
        e3 e3Var = this.z0;
        g37 g37Var = (g37) e3Var.T0(this, k77Var);
        if (g37Var != null) {
            g37Var.cancel(null);
        }
        e3Var.o1(this, k77VarArr[0], null);
    }

    public final void q(i22 i22Var) {
        mge hgeVar;
        lg7 lg7VarC = hwf.c();
        lg7VarC.add(new xbb(i22Var.b.r0 == 2 ? l8a.e1 : i22Var.H() ? l8a.R0 : l8a.P0, null, 6));
        o62 o62Var = i22Var.b;
        String str = o62Var.I;
        if (str == null) {
            str = "";
        }
        String str2 = str;
        lg7VarC.add(new ccb(new p92(i22Var.f(fj0.c, ej0.a), o62Var.a, i22Var.p(), str2, !this.C0.get() && str2.length() == 0, i22Var.W(), d8.v(i22Var.d(((lqc) ((f03) this.x0.getValue())).s()), 128))));
        lg7VarC.add(new xbb(l8a.S0, nte.o, 2));
        int i = j8a.P;
        o7d o7dVar = new o7d(i, 0, new hge(l8a.a), null, null, Integer.valueOf(phc.X1), null, null, null, 0, null, 2008);
        String strS = s();
        lg7VarC.add(new jcb(i, o7dVar, !(strS == null || strS.length() == 0), 536879104));
        int i2 = j8a.O;
        o7d o7dVar2 = new o7d(i2, 0, new hge(l8a.f1), null, null, Integer.valueOf(phc.Z1), null, null, null, 0, null, 2008);
        String strS2 = s();
        lg7VarC.add(new jcb(i2, o7dVar2, !(strS2 == null || strS2.length() == 0), -2147475456));
        if (i22Var.H() && i22Var.a0()) {
            kb5 kb5Var = (kb5) ((jb5) this.w0.getValue());
            kb5Var.getClass();
            if (kb5Var.m(PmsKey.f31editchattypescreenenabled, false)) {
                int i3 = o62Var.r0;
                int i4 = i3 == 0 ? -1 : mbb.$EnumSwitchMapping$0[hr1.t(i3)];
                if (i4 == -1) {
                    hgeVar = mge.a;
                } else if (i4 == 1) {
                    hgeVar = new hge(l8a.n);
                } else {
                    if (i4 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    hgeVar = new hge(l8a.m);
                }
                int i5 = j8a.M;
                lg7VarC.add(new jcb(i5, new o7d(i5, 0, new hge(l8a.Z0), null, null, Integer.valueOf(phc.f2), new x6d(hgeVar, null), null, null, 0, null, 1944), true, 8192));
            }
        }
        this.D0.setValue(hwf.a(lg7VarC));
    }

    public final i22 r() {
        return (i22) ((aw2) ((bv2) this.c.getValue())).m(this.b).a.getValue();
    }

    public final String s() {
        o62 o62Var;
        String str;
        i22 i22VarR = r();
        if (i22VarR == null || (o62Var = i22VarR.b) == null || (str = o62Var.I) == null || str.length() == 0) {
            return null;
        }
        return str;
    }
}
