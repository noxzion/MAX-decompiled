package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i5d extends taf {
    public static final /* synthetic */ k77[] E0 = {new hc9(i5d.class, "loadVideoJob", "getLoadVideoJob()Lkotlinx/coroutines/Job;"), c3d.g(m7c.a, i5d.class, "loadAudioJob", "getLoadAudioJob()Lkotlinx/coroutines/Job;"), new hc9(i5d.class, "loadGifJob", "getLoadGifJob()Lkotlinx/coroutines/Job;"), new hc9(i5d.class, "loadPhotoJob", "getLoadPhotoJob()Lkotlinx/coroutines/Job;"), new hc9(i5d.class, "loadQualityVideoJob", "getLoadQualityVideoJob()Lkotlinx/coroutines/Job;"), new hc9(i5d.class, "loadRoamingJob", "getLoadRoamingJob()Lkotlinx/coroutines/Job;"), new hc9(i5d.class, "loadGifEnablingJob", "getLoadGifEnablingJob()Lkotlinx/coroutines/Job;"), new hc9(i5d.class, "loadAnimojiEnablingJob", "getLoadAnimojiEnablingJob()Lkotlinx/coroutines/Job;")};
    public final e3 A0;
    public final e3 B0;
    public final e3 C0;
    public final l05 D0;
    public final grd X;
    public final t0c Y;
    public final e3 Z;
    public final t97 b;
    public final t97 c;
    public final t97 o;
    public final e3 w0;
    public final e3 x0;
    public final e3 y0;
    public final e3 z0;

    public i5d(t97 t97Var, t97 t97Var2, t97 t97Var3) {
        this.b = t97Var;
        this.c = t97Var2;
        this.o = t97Var3;
        grd grdVarA = hrd.a(hw4.a);
        this.X = grdVarA;
        this.Y = new t0c(grdVarA);
        this.Z = hwf.t();
        this.w0 = hwf.t();
        this.x0 = hwf.t();
        this.y0 = hwf.t();
        this.z0 = hwf.t();
        this.A0 = hwf.t();
        this.B0 = hwf.t();
        this.C0 = hwf.t();
        this.D0 = new l05(0);
        taf.n(this, null, null, new y4d(this, null), 3);
    }

    public static final Object q(i5d i5dVar, Continuation continuation) throws Throwable {
        Object objU = xs7.U(((n3a) ((pae) i5dVar.b.getValue())).b(), new z4d(i5dVar, null), continuation);
        return objU == pu3.a ? objU : jue.a;
    }

    public static mge t(int i, boolean z) {
        hge hgeVar;
        if (i == -1) {
            hgeVar = z ? new hge(taa.b) : new hge(taa.c);
        } else if (i == 0) {
            hgeVar = new hge(taa.a);
        } else {
            if (i != 1) {
                return new lge("");
            }
            hgeVar = new hge(taa.g);
        }
        return hgeVar;
    }

    public final qpc r() {
        return (qpc) this.c.getValue();
    }

    public final void s(int i) {
        int i2 = saa.m;
        k77[] k77VarArr = E0;
        if (i == i2) {
            this.B0.o1(this, k77VarArr[6], taf.n(this, null, null, new b5d(this, !((kp) r()).g.getBoolean("app.media.autoplay.gif", true), null), 3));
            return;
        }
        if (i == saa.j) {
            this.C0.o1(this, k77VarArr[7], taf.n(this, null, null, new a5d(this, !((rj) this.o.getValue()).a(), null), 3));
            return;
        }
        if (i == saa.n) {
            this.A0.o1(this, k77VarArr[5], taf.n(this, null, null, new f5d(this, !r().m(), null), 3));
            return;
        }
        int i3 = saa.o;
        l05 l05Var = this.D0;
        if (i == i3) {
            taf.o(l05Var, l8d.e);
            return;
        }
        if (i == saa.s) {
            w(0);
            return;
        }
        if (i == saa.u) {
            w(1);
            return;
        }
        if (i == saa.t) {
            w(-1);
            return;
        }
        if (i == saa.l) {
            taf.o(l05Var, l8d.f);
            return;
        }
        if (i == saa.g) {
            v(0);
            return;
        }
        if (i == saa.i) {
            v(1);
            return;
        }
        if (i == saa.h) {
            v(-1);
            return;
        }
        if (i == saa.k) {
            taf.o(l05Var, l8d.g);
            return;
        }
        if (i == saa.a) {
            u(0);
            return;
        }
        if (i == saa.c) {
            u(1);
            return;
        }
        if (i == saa.b) {
            u(-1);
            return;
        }
        if (i == saa.p) {
            taf.o(l05Var, l8d.h);
            return;
        }
        if (i == saa.d) {
            x(0);
            return;
        }
        if (i == saa.f) {
            x(1);
            return;
        }
        if (i == saa.e) {
            x(-1);
            return;
        }
        if (i == saa.r) {
            taf.o(l05Var, l8d.i);
            return;
        }
        if (i == saa.v) {
            y(n2f.b);
            return;
        }
        if (i == saa.x) {
            y(n2f.c);
        } else if (i == saa.w) {
            y(n2f.o);
        } else if (i == saa.q) {
            taf.o(l05Var, j8d.b);
        }
    }

    public final void u(int i) {
        qod qodVarN = taf.n(this, null, null, new c5d(this, i, null), 3);
        this.w0.o1(this, E0[1], qodVarN);
    }

    public final void v(int i) {
        qod qodVarN = taf.n(this, null, null, new d5d(this, i, null), 3);
        this.x0.o1(this, E0[2], qodVarN);
    }

    public final void w(int i) {
        qod qodVarN = taf.n(this, null, null, new e5d(this, i, null), 3);
        this.y0.o1(this, E0[3], qodVarN);
    }

    public final void x(int i) {
        qod qodVarN = taf.n(this, null, null, new g5d(this, i, null), 3);
        this.Z.o1(this, E0[0], qodVarN);
    }

    public final void y(n2f n2fVar) {
        qod qodVarN = taf.n(this, null, null, new h5d(this, n2fVar, null), 3);
        this.z0.o1(this, E0[4], qodVarN);
    }
}
