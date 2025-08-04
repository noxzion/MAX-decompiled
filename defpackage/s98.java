package defpackage;

import android.content.Context;
import android.os.PowerManager;
import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes2.dex */
public final class s98 implements ya9 {
    public final g15 X;
    public final j2b Y;
    public final h30 Z;
    public final HashMap a = new HashMap();
    public final HashMap b = new HashMap();
    public final HashSet c = new HashSet();
    public final Context o;
    public final ed3 w0;
    public final oa7 x0;
    public final jwa y0;
    public final f35 z0;

    public s98(Context context, g15 g15Var, j2b j2bVar, nb9 nb9Var, h30 h30Var, ed3 ed3Var, oa7 oa7Var, tf4 tf4Var, tg tgVar, to8 to8Var, l8f l8fVar, mbe mbeVar, r10 r10Var, fp fpVar, tt0 tt0Var, t52 t52Var, f35 f35Var) {
        this.o = context;
        this.X = g15Var;
        this.Y = j2bVar;
        this.Z = h30Var;
        this.w0 = ed3Var;
        this.x0 = oa7Var;
        this.z0 = f35Var;
        this.y0 = new jwa(context, oa7Var, tf4Var, j2bVar, tgVar, to8Var, l8fVar, mbeVar, new mn(20, new hy5(21, this)), r10Var, (swa) fpVar.n.getValue(), tt0Var, t52Var, g15Var);
        synchronized (nb9Var.o) {
            nb9Var.o.add(this);
        }
    }

    @Override // defpackage.ya9
    public final void a(long j, m68 m68Var) {
    }

    @Override // defpackage.ya9
    public final void b(long j, m68 m68Var) {
    }

    @Override // defpackage.ya9
    public final void c(long j, m68 m68Var, long j2, m68 m68Var2) {
    }

    @Override // defpackage.ya9
    public final void d(long j, m68 m68Var) {
    }

    @Override // defpackage.ya9
    public final void e(long j, m68 m68Var, long j2) {
    }

    @Override // defpackage.ya9
    public final void f(long j, m68 m68Var) {
    }

    @Override // defpackage.ya9
    public final void g(long j, m68 m68Var) {
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001d  */
    @Override // defpackage.ya9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(long r1, defpackage.m68 r3) {
        /*
            r0 = this;
            java.util.HashMap r1 = r0.b
            t98 r2 = defpackage.t98.c
            java.lang.Object r2 = r1.get(r2)
            q98 r2 = (defpackage.q98) r2
            if (r2 == 0) goto L22
            boolean r0 = r0.p()
            if (r0 == 0) goto L1d
            r0 = r2
            al7 r0 = (defpackage.al7) r0
            boolean r3 = r0.i
            if (r3 == 0) goto L1d
            r0.u()
            goto L22
        L1d:
            al7 r2 = (defpackage.al7) r2
            r2.m()
        L22:
            t98 r0 = defpackage.t98.o
            java.lang.Object r0 = r1.get(r0)
            q98 r0 = (defpackage.q98) r0
            if (r0 == 0) goto L31
            al7 r0 = (defpackage.al7) r0
            r0.m()
        L31:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s98.h(long, m68):void");
    }

    @Override // defpackage.ya9
    public final void i(long j, m68 m68Var) {
    }

    @Override // defpackage.ya9
    public final void j(long j, m68 m68Var) {
    }

    public final void k(q98 q98Var) {
        if (this.c.contains(q98Var)) {
            throw new IllegalStateException("mediaPlayerController binded to lifecycleOwner -> you can't change lifecycle manually.");
        }
        l((al7) q98Var);
    }

    public final void l(al7 al7Var) {
        p98 p98Var;
        udd.p("s98", "attachInternal %s", al7Var.a);
        HashMap map = this.b;
        t98 t98Var = al7Var.a;
        al7 al7Var2 = (al7) map.get(t98Var);
        if (al7Var2 != null && al7Var2 != al7Var && (p98Var = al7Var2.e) != null) {
            p98Var.W0();
        }
        map.put(t98Var, al7Var);
    }

    public final al7 m(t98 t98Var, z40 z40Var) {
        HashMap map = this.b;
        al7 al7Var = (al7) map.get(t98Var);
        if (al7Var != null) {
            p98 p98Var = al7Var.e;
            if (p98Var != null) {
                p98Var.W0();
            }
            al7Var.g = null;
        }
        HashMap map2 = this.a;
        n35 n35Var = (n35) map2.get(t98Var);
        if (n35Var == null) {
            n35Var = new n35(this.o, this.X, this.z0, this.x0, this.Y.a);
            map2.put(t98Var, n35Var);
        }
        al7 al7Var2 = new al7(t98Var, n35Var, this, this.o, z40Var.a ? 1.0f : 0.0f, z40Var.b, z40Var.c);
        map.put(t98Var, al7Var2);
        return al7Var2;
    }

    public final void n(q98 q98Var) {
        if (this.c.contains(q98Var)) {
            throw new IllegalStateException("mediaPlayerController binded to lifecycleOwner -> you can't change lifecycle manually.");
        }
        al7 al7Var = (al7) q98Var;
        udd.p("s98", "detachInternal %s", al7Var.a);
        p98 p98Var = al7Var.e;
        if (p98Var != null) {
            p98Var.W0();
        }
    }

    public final void o(q98 q98Var) {
        q98 q98Var2;
        fd9 fd9Var;
        al7 al7Var = (al7) q98Var;
        t98 t98Var = al7Var.a;
        t98 t98Var2 = t98.c;
        if (t98Var == t98Var2) {
            boolean zK = al7Var.k();
            jwa jwaVar = this.y0;
            if (zK) {
                fd9 fd9Var2 = jwaVar.F0;
                if (fd9Var2 != null) {
                    fd9Var2.pause();
                }
            } else {
                u2f u2fVar = jwaVar.F0 == null ? null : ((al7) ((q98) jwaVar.y0.get())).f;
                u2f u2fVar2 = al7Var.f;
                if (u2fVar != null && u2fVar2 != null && r1g.c(u2fVar.l().toString(), u2fVar2.l().toString()) && (fd9Var = jwaVar.F0) != null) {
                    fd9Var.pause();
                }
            }
        } else if (t98Var == t98.o && (q98Var2 = (q98) this.b.get(t98Var2)) != null) {
            u2f u2fVar3 = al7Var.f;
            al7 al7Var2 = (al7) q98Var2;
            u2f u2fVar4 = al7Var2.f;
            if ((u2fVar3 == null || u2fVar4 == null || !r1g.c(u2fVar3.l().toString(), u2fVar4.l().toString())) && p() && al7Var2.i) {
                al7Var2.u();
            } else {
                al7Var2.m();
            }
        }
        if (al7Var.k()) {
            h30 h30Var = this.Z;
            h30Var.getClass();
            udd.q("h30", "pause");
            nb9 nb9Var = h30Var.c;
            if (nb9Var.x) {
                nb9Var.q();
            }
            r7e r7eVar = h30Var.y0;
            if (r7eVar.a()) {
                h30.o((PowerManager.WakeLock) r7eVar.getValue(), 0);
            }
        }
    }

    public final boolean p() {
        ed3 ed3Var = this.w0;
        boolean zG = ed3Var.g();
        wd3 wd3VarB = ed3Var.b();
        j2b j2bVar = this.Y;
        int i = j2bVar.c.g.getInt("app.video.auto.play", 1);
        if (i != -1) {
            return i != 0 ? wd3VarB == wd3.c : wd3VarB == wd3.c || j2bVar.c.m() || !zG;
        }
        return false;
    }

    public final void r(q98 q98Var) {
        if (this.c.contains(q98Var)) {
            throw new IllegalStateException("mediaPlayerController binded to lifecycleOwner -> you can't change lifecycle manually.");
        }
        s((al7) q98Var);
    }

    public final void s(al7 al7Var) {
        udd.p("s98", "releaseInternal %s", al7Var.a);
        this.c.remove(al7Var);
        u2f u2fVar = al7Var.f;
        t98 t98Var = al7Var.a;
        if (u2fVar != null && al7Var.g != null) {
            udd.p("al7", "Release %s", t98Var);
            al7Var.g = null;
            p98 p98Var = al7Var.e;
            if (p98Var != null) {
                p98Var.W0();
            }
            n35 n35Var = al7Var.b;
            n35Var.D();
            n35.u();
            udd.q("n35", "Clear");
            tgd tgdVar = n35Var.a;
            tgdVar.Z1();
            m45 m45Var = tgdVar.c;
            m45Var.s2();
            m45Var.m2(null);
            m45Var.i2(0, 0);
            n35Var.Y = null;
            n35Var.Z = null;
            n35Var.w0 = 0.0f;
            n35Var.x0 = null;
            n35Var.y0 = 0;
            n35Var.z0 = 0;
            n35Var.A0 = 0;
            n35Var.B0 = false;
            al7Var.o();
        }
        HashMap map = this.b;
        q98 q98Var = (q98) map.get(t98Var);
        if (q98Var == al7Var) {
            map.remove(((al7) q98Var).a);
        }
    }
}
