package defpackage;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.fragment.app.a;
import java.util.Collections;
import java.util.Objects;
import ru.ok.messages.media.attaches.fragments.FrgAttachVideo;
import ru.ok.messages.views.fragments.base.FrgBase;

/* loaded from: classes2.dex */
public final class ad5 {
    public final Context a;
    public final kae b;
    public final FrgBase c;
    public Object d;
    public final bd e;
    public final luf f;
    public final mg5 g;
    public long h;
    public long i;
    public String j;
    public boolean k;
    public int l;
    public boolean m;
    public pn1 n;
    public final c97 o;
    public final to8 p;

    public ad5(bd bdVar, luf lufVar, mg5 mg5Var, Context context, FrgBase frgBase, ms9 ms9Var, to8 to8Var) {
        this.a = context;
        this.c = frgBase;
        ((o2a) vl.b()).p().getClass();
        this.b = oae.b();
        new og0(848);
        this.e = bdVar;
        this.f = lufVar;
        this.g = mg5Var;
        this.p = to8Var;
        g95 g95Var = new g95(28);
        ms9Var.getClass();
        c97 c97Var = new c97(new xc5(this, 1), z3d.k, z3d.i);
        Objects.requireNonNull(c97Var, "observer is null");
        try {
            ms9Var.a(new st9(c97Var, g95Var, 0));
            this.o = c97Var;
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            ek8.a0(th);
            xs7.F(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    public final boolean a() {
        return this.d != null;
    }

    public final void b(xm8 xm8Var, o10 o10Var, a aVar, boolean z, boolean z2, int i) {
        if (xm8Var.a.w()) {
            this.j = null;
            this.k = false;
            this.m = false;
            this.l = 0;
            this.h = 0L;
            if (z2 && ete.L(o10Var) && !o10Var.n.c()) {
                c(xm8Var, o10Var, true);
                return;
            }
            boolean zE = o10Var.n.e();
            to8 to8Var = this.p;
            vo8 vo8Var = xm8Var.a;
            v00 v00Var = o10Var.j;
            String str = o10Var.q;
            if (!zE) {
                g10 g10Var = o10Var.n;
                if (!g10Var.a() && !g10Var.b()) {
                    if (g10Var.c()) {
                        c(xm8Var, o10Var, z2);
                        return;
                    }
                    if (g10Var.d()) {
                        if (v00Var.a != 0) {
                            to8Var.u(vo8Var, str, g10.b);
                            return;
                        }
                        long j = vo8Var.x0;
                        xhd xhdVar = md4.o;
                        this.f.a(new j0d(j, Collections.singletonList(Long.valueOf(vo8Var.b)), null, true, vo8Var.Y0));
                        return;
                    }
                    return;
                }
            }
            this.e.f("ACTION_FILE_DOWNLOAD");
            this.k = z;
            this.j = str;
            this.m = z2;
            this.l = i;
            if (!urd.j(this.a, urd.v())) {
                urd.I(aVar, urd.v(), 167);
                return;
            }
            to8Var.u(vo8Var, str, g10.X);
            pk pkVarC = ((nqc) this.b).c();
            long j2 = v00Var.a;
            long j3 = vo8Var.b;
            this.h = ((gy9) pkVarC).x(v00Var.c, o10Var.q, j2, j3);
        }
    }

    public final void c(final xm8 xm8Var, final o10 o10Var, final boolean z) {
        j6 j6Var = new j6() { // from class: zc5
            @Override // defpackage.j6
            public final void run() {
                ad5 ad5Var = this.a;
                if (ad5Var.a()) {
                    mg5 mg5Var = ad5Var.g;
                    o10 o10Var2 = o10Var;
                    mg5Var.h(o10Var2).getAbsolutePath();
                    boolean z2 = z;
                    FrgBase frgBase = ad5Var.c;
                    if (z2 && frgBase != null && (ete.J(o10Var2) || ete.L(o10Var2))) {
                        return;
                    }
                    xie.z(ad5Var.a, xm8Var, o10Var2, ((nqc) ad5Var.b).n(), ((o2a) ((k93) frgBase.t1.b)).h());
                }
            }
        };
        yc5 yc5Var = new yc5(1);
        mbe mbeVarT = ((nqc) this.b).t();
        mbeVarT.getClass();
        tic.a(j6Var, ((nbe) mbeVarT).a(), null, yc5Var, null);
    }

    public final void d(String str, boolean z) {
        if (str != null && str.equals(this.j) && a() && ((FrgAttachVideo) this.d).s1 && this.c.h1() != null) {
            mv9 mv9VarG = dhd.g(Collections.singletonList(((FrgAttachVideo) this.d).G1));
            nqc nqcVar = (nqc) this.b;
            yhd yhdVarM = mv9VarG.m(((nbe) nqcVar.t()).b());
            mbe mbeVarT = nqcVar.t();
            mbeVarT.getClass();
            yhd yhdVarI = new phd(yhdVarM.i(((nbe) mbeVarT).a()), new e44(this, 11, str), 0).i(((nbe) nqcVar.t()).b());
            pn1 pn1Var = new pn1(new qa5(this, str, z, 1), 2, new yc5(2));
            yhdVarI.k(pn1Var);
            this.n = pn1Var;
        }
    }

    @a1e
    @SuppressLint({"CheckResult"})
    public void onEvent(ove oveVar) {
        int i = 0;
        if (oveVar.c != this.i) {
            return;
        }
        StringBuilder sb = new StringBuilder("UpdateMessageEvent: messageId = ");
        long j = oveVar.c;
        sb.append(j);
        udd.q("ad5", sb.toString());
        nqc nqcVar = (nqc) this.b;
        sk7 sk7VarM = nqcVar.m();
        sk7VarM.getClass();
        nx7 nx7Var = new nx7(new jx7(sk7.b(sk7VarM, j, false, 26), 0, new xc5(this, 3)), new g95(29), 1);
        mbe mbeVarT = nqcVar.t();
        mbeVarT.getClass();
        nx7Var.h(((nbe) mbeVarT).a()).f(((nbe) nqcVar.t()).b()).a(new bx7(new xc5(this, i), new yc5(0), z3d.i));
    }

    @a1e
    public void onEvent(jh0 jh0Var) {
        int i;
        if (this.h == jh0Var.a) {
            String str = jh0Var.b.b;
            int i2 = che.a;
            if ("file.not.found".equals(str)) {
                i = cic.d0;
            } else {
                i = cic.c0;
            }
            Context context = this.a;
            a06.H(0, context, context.getString(i));
            if (a()) {
                ((FrgAttachVideo) this.d).getClass();
            }
        }
    }

    @a1e
    public void onEvent(bk4 bk4Var) {
        if (bk4Var.X == this.i) {
            if (a()) {
                FrgAttachVideo frgAttachVideo = (FrgAttachVideo) this.d;
                if (!frgAttachVideo.s1) {
                    wx3.C(frgAttachVideo.w1, bk4Var, true);
                    return;
                }
                if (this.i == 0) {
                    return;
                }
                nqc nqcVar = (nqc) this.b;
                sk7 sk7VarM = nqcVar.m();
                long j = this.i;
                sk7VarM.getClass();
                mv9 mv9VarB = sk7.b(sk7VarM, j, false, 26);
                mbe mbeVarT = nqcVar.t();
                mbeVarT.getClass();
                new nx7(new jx7(mv9VarB.m(((nbe) mbeVarT).a()), 0, new yc5(3)), new yc5(4), 1).f(((nbe) nqcVar.t()).b()).a(new bx7(new xc5(this, 2), new yc5(5), z3d.i));
                this.i = 0L;
                return;
            }
            return;
        }
        d(bk4Var.o, false);
    }

    @a1e
    public void onEvent(dk4 dk4Var) {
        if (dk4Var.o == this.i && a()) {
            FrgAttachVideo frgAttachVideo = (FrgAttachVideo) this.d;
            if (frgAttachVideo.s1) {
                this.i = 0L;
                frgAttachVideo.k1();
            } else {
                wx3.C(frgAttachVideo.w1, dk4Var, true);
            }
        }
    }
}
