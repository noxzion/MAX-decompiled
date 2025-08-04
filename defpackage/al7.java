package defpackage;

import android.content.Context;
import android.net.Uri;
import android.os.PowerManager;
import android.util.SparseArray;
import android.view.Surface;
import com.google.android.exoplayer2.source.dash.DashMediaSource$Factory;
import com.google.android.exoplayer2.source.hls.HlsMediaSource$Factory;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* loaded from: classes2.dex */
public final class al7 implements q98 {
    public final t98 a;
    public final n35 b;
    public final s98 c;
    public final Context d;
    public p98 e;
    public u2f f;
    public o98 g;
    public float h;
    public boolean i;
    public boolean j;
    public PowerManager k;
    public PowerManager.WakeLock l;

    public al7(t98 t98Var, n35 n35Var, s98 s98Var, Context context, float f, boolean z, boolean z2) {
        this.a = t98Var;
        this.b = n35Var;
        this.c = s98Var;
        this.d = context;
        this.h = f;
        this.i = z;
        this.j = z2;
    }

    public final void a() {
        t98 t98Var = t98.a;
        t98 t98Var2 = this.a;
        if (t98Var2 == t98Var || t98Var2 == t98.b || !k()) {
            return;
        }
        if (this.l == null) {
            if (this.k == null) {
                this.k = (PowerManager) this.d.getSystemService("power");
            }
            PowerManager powerManager = this.k;
            Locale locale = Locale.ENGLISH;
            this.l = powerManager.newWakeLock(536870922, "tamtam:media_player_controller_" + t98Var2);
        }
        if (this.l.isHeld()) {
            return;
        }
        try {
            this.l.acquire();
            udd.p("al7", "New wake lock acquire %s", t98Var2);
        } catch (Exception unused) {
        }
    }

    public final String b(String str) {
        Locale locale = Locale.ENGLISH;
        StringBuilder sbN = me4.n(str, "-");
        sbN.append(this.a);
        return sbN.toString();
    }

    public final long c() {
        long jM;
        if (this.f == null) {
            return 0L;
        }
        n35 n35Var = this.b;
        if (n35Var.Z == null) {
            return 0L;
        }
        tgd tgdVar = n35Var.a;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.s2();
        if (m45Var.n()) {
            txa txaVar = m45Var.o1;
            jM = txaVar.k.equals(txaVar.b) ? mze.M(m45Var.o1.q) : m45Var.c();
        } else {
            m45Var.s2();
            if (m45Var.o1.a.q()) {
                jM = m45Var.q1;
            } else {
                txa txaVar2 = m45Var.o1;
                if (txaVar2.k.d != txaVar2.b.d) {
                    jM = mze.M(txaVar2.a.n(m45Var.p0(), (sje) m45Var.b, 0L).C0);
                } else {
                    long j = txaVar2.q;
                    if (m45Var.o1.k.a()) {
                        txa txaVar3 = m45Var.o1;
                        pje pjeVarH = txaVar3.a.h(txaVar3.k.a, m45Var.D0);
                        long j2 = pjeVarH.Z.a(m45Var.o1.k.b).a;
                        j = j2 == Long.MIN_VALUE ? pjeVarH.o : j2;
                    }
                    txa txaVar4 = m45Var.o1;
                    uje ujeVar = txaVar4.a;
                    Object obj = txaVar4.k.a;
                    pje pjeVar = m45Var.D0;
                    ujeVar.h(obj, pjeVar);
                    jM = mze.M(j + pjeVar.X);
                }
            }
        }
        return jM - n35Var.Z.m();
    }

    public final ooe d() {
        int iIntValue;
        u2f u2fVar = this.f;
        ooe ooeVar = ooe.y0;
        if (u2fVar == null) {
            return ooeVar;
        }
        kv2 kv2Var = this.b.b;
        ac4 ac4Var = (ac4) kv2Var.a;
        bu7 bu7Var = ac4Var.c;
        if (bu7Var == null || (iIntValue = ((Integer) kv2Var.k(bu7Var).second).intValue()) < 0) {
            return ooeVar;
        }
        pb4 pb4VarA = ((mb4) ac4Var.e.get()).a(iIntValue, bu7Var.c[iIntValue]);
        if (pb4VarA != null) {
            for (ooe ooeVar2 : kv2Var.j().b) {
                if (ooeVar2.w0 == pb4VarA.a) {
                    if (ooeVar2.x0 == pb4VarA.b[0]) {
                        return ooeVar2;
                    }
                }
            }
        }
        tgd tgdVar = (tgd) kv2Var.b;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.s2();
        f55[] f55VarArr = (f55[]) m45Var.o1.i.X;
        int length = f55VarArr.length;
        for (int i = 0; i < length; i++) {
            vu5 vu5VarJ = null;
            if (i < length) {
                f55 f55Var = f55VarArr[i];
                if (f55Var instanceof f55) {
                    vu5VarJ = f55Var.j();
                }
            }
            if (vu5VarJ != null && b49.g(vu5VarJ.A0) == 1) {
                Iterator it = ((List) kv2Var.o).iterator();
                while (it.hasNext()) {
                    for (ooe ooeVar3 : ((poe) it.next()).b) {
                        if (kv2.e(ooeVar3, vu5VarJ)) {
                            return ooeVar3;
                        }
                    }
                }
            }
        }
        return ooeVar;
    }

    public final long e() {
        if (this.f == null) {
            return 0L;
        }
        n35 n35Var = this.b;
        if (n35Var.Z == null) {
            return 0L;
        }
        return n35Var.a.k() - n35Var.Z.m();
    }

    public final long f() {
        if (this.f == null) {
            return 0L;
        }
        return this.b.v();
    }

    public final int g() {
        if (this.f == null) {
            return 0;
        }
        n35 n35Var = this.b;
        if (n35Var.Z == null) {
            return 0;
        }
        return n35Var.z0;
    }

    public final int h() {
        if (this.f == null) {
            return 0;
        }
        return this.b.A0;
    }

    public final int i() {
        if (this.f == null) {
            return 0;
        }
        n35 n35Var = this.b;
        if (n35Var.Z == null) {
            return 0;
        }
        return n35Var.y0;
    }

    public final boolean j() {
        if (this.f == null) {
            return false;
        }
        return this.b.a();
    }

    public final boolean k() {
        return this.h == 1.0f;
    }

    public final void l() {
        this.c.o(this);
        p98 p98Var = this.e;
        if (p98Var != null) {
            p98Var.i();
        }
        a();
    }

    public final void m() {
        if (this.f == null) {
            return;
        }
        udd.p("al7", "Pause %s", this.a);
        this.j = false;
        this.b.pause();
    }

    public final void n() {
        if (this.f == null) {
            return;
        }
        udd.p("al7", "Play %s", this.a);
        this.j = true;
        this.b.play();
    }

    public final void o() {
        PowerManager.WakeLock wakeLock = this.l;
        if (wakeLock != null && wakeLock.isHeld()) {
            this.l.release();
            udd.p("al7", "Release wake lock %s", this.a);
        }
    }

    public final void p(long j) {
        if (this.f == null) {
            return;
        }
        n35 n35Var = this.b;
        n35Var.getClass();
        n35.u();
        if (n35Var.Z == null) {
            return;
        }
        tgd tgdVar = n35Var.a;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        if (m45Var.c() != 0) {
            tgdVar.Z1();
            if (j > m45Var.c() - n35Var.Z.m()) {
                return;
            }
        }
        tgdVar.r(tgdVar.p0(), n35Var.Z.m() + j);
    }

    public final void q(Surface surface) {
        udd.p("al7", "Set surface %s", this.a);
        n35 n35Var = this.b;
        n35Var.getClass();
        n35.u();
        udd.p("n35", "Set surface %s", surface);
        tgd tgdVar = n35Var.a;
        if (surface == null) {
            tgdVar.Z1();
            m45 m45Var = tgdVar.c;
            m45Var.s2();
            m45Var.m2(null);
            m45Var.i2(0, 0);
            return;
        }
        tgdVar.Z1();
        m45 m45Var2 = tgdVar.c;
        m45Var2.s2();
        m45Var2.m2(surface);
        m45Var2.i2(-1, -1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v12, types: [nu7] */
    /* JADX WARN: Type inference failed for: r10v8, types: [otf] */
    public final void r(u2f u2fVar, o98 o98Var) {
        yh0 chbVar;
        p98 p98Var;
        al7 al7Var;
        p98 p98Var2;
        int i = 23;
        int i2 = 1;
        udd.p("al7", "Set video content %s", this.a);
        this.f = u2fVar;
        o98 o98Var2 = this.g;
        if (o98Var2 != null && o98Var2 != o98Var) {
            o98Var2.c1();
        }
        this.g = o98Var;
        n35 n35Var = this.b;
        n35Var.getClass();
        n35.u();
        n35Var.Y = this;
        n35Var.g(((jj0) this.f).g ? 0.0f : this.h);
        boolean z = this.i;
        n35.u();
        tgd tgdVar = n35Var.a;
        tgdVar.Z1();
        m45 m45Var = tgdVar.c;
        m45Var.s2();
        if (m45Var.R0 != z) {
            m45Var.R0 = z ? 1 : 0;
            g8e g8eVar = m45Var.A0.w0;
            g8eVar.getClass();
            e8e e8eVarB = g8e.b();
            e8eVarB.a = g8eVar.a.obtainMessage(11, z ? 1 : 0, 0);
            e8eVarB.b();
            x34 x34Var = new x34(z ? 1 : 0, i2);
            oz2 oz2Var = m45Var.B0;
            oz2Var.l(8, x34Var);
            m45Var.o2();
            oz2Var.h();
        }
        u2f u2fVar2 = this.f;
        boolean z2 = this.j;
        n35.u();
        u2f u2fVar3 = n35Var.Z;
        tgd tgdVar2 = n35Var.a;
        if (u2fVar3 != null && u2fVar3.equals(u2fVar2)) {
            tgdVar2.Z1();
            m45 m45Var2 = tgdVar2.c;
            m45Var2.s2();
            if (m45Var2.o1.e != 1) {
                tgd tgdVar3 = n35Var.a;
                tgdVar3.Z1();
                m45 m45Var3 = tgdVar3.c;
                m45Var3.s2();
                if (m45Var3.o1.e == 4) {
                    udd.q("n35", "Video ended. Seek to start");
                    n35Var.A();
                }
                tgdVar2.Z1();
                m45 m45Var4 = tgdVar2.c;
                m45Var4.s2();
                if (m45Var4.o1.e == 3 && (al7Var = n35Var.Y) != null && (p98Var2 = al7Var.e) != null) {
                    p98Var2.j1();
                }
                tgdVar2.Y(z2);
                if (z2) {
                    al7 al7Var2 = n35Var.Y;
                    if (al7Var2 != null) {
                        al7Var2.l();
                    }
                    n35Var.w();
                    return;
                }
                return;
            }
        }
        udd.q("n35", "Prepare new video content");
        n35Var.y0 = 0;
        n35Var.z0 = 0;
        n35Var.A0 = 0;
        n35Var.B0 = false;
        al7 al7Var3 = n35Var.Y;
        if (al7Var3 != null && (p98Var = al7Var3.e) != null) {
            p98Var.y0();
        }
        n35Var.Z = u2fVar2;
        n35Var.w0 = u2fVar2.getWidth() / u2fVar2.getHeight();
        u2f u2fVar4 = n35Var.Z;
        kv2 kv2Var = n35Var.b;
        kv2Var.c = u2fVar4;
        kv2Var.o = Collections.emptyList();
        ac4 ac4Var = (ac4) kv2Var.a;
        ob4 ob4VarB = ac4Var.b();
        SparseArray sparseArray = ob4VarB.M;
        if (sparseArray.size() != 0) {
            sparseArray.clear();
        }
        ac4Var.h(ob4VarB);
        kv2Var.l();
        u2f u2fVar5 = n35Var.Z;
        Uri uriL = u2fVar5.l();
        mz3 mz3VarA = n35Var.o.a(uriL, !((jj0) u2fVar5).c);
        if (u2fVar5 instanceof xy3) {
            DashMediaSource$Factory dashMediaSource$Factory = new DashMediaSource$Factory(mz3VarA);
            j68 j68VarA = j68.a(uriL);
            c68 c68Var = j68VarA.b;
            c68Var.getClass();
            hy3 hy3Var = new hy3();
            List list = c68Var.c;
            chbVar = new ty3(j68VarA, dashMediaSource$Factory.b, !list.isEmpty() ? new nu7(hy3Var, list) : hy3Var, dashMediaSource$Factory.a, dashMediaSource$Factory.d, dashMediaSource$Factory.c.L(j68VarA), dashMediaSource$Factory.e, dashMediaSource$Factory.f);
        } else if (u2fVar5 instanceof uj6) {
            HlsMediaSource$Factory hlsMediaSource$Factory = new HlsMediaSource$Factory(mz3VarA);
            j68 j68VarA2 = j68.a(uriL);
            c68 c68Var2 = j68VarA2.b;
            c68Var2.getClass();
            jk9 otfVar = hlsMediaSource$Factory.c;
            List list2 = c68Var2.c;
            if (!list2.isEmpty()) {
                otfVar = new otf(otfVar, list2);
            }
            gf6 gf6Var = hlsMediaSource$Factory.b;
            mo4 mo4VarL = hlsMediaSource$Factory.f.L(j68VarA2);
            hlsMediaSource$Factory.d.getClass();
            lk9 lk9Var = hlsMediaSource$Factory.g;
            chbVar = new oi6(j68VarA2, hlsMediaSource$Factory.a, gf6Var, hlsMediaSource$Factory.e, mo4VarL, lk9Var, new f84(hlsMediaSource$Factory.a, lk9Var, otfVar), hlsMediaSource$Factory.j, hlsMediaSource$Factory.h, hlsMediaSource$Factory.i);
        } else if (u2fVar5 instanceof y79) {
            y79 y79Var = (y79) u2fVar5;
            List list3 = y79Var.j;
            yh0[] yh0VarArr = new yh0[list3.size()];
            int i3 = 0;
            while (i3 < list3.size()) {
                w79 w79Var = (w79) list3.get(i3);
                ss8 ss8Var = new ss8(i, new s74());
                lk9 lk9Var2 = new lk9();
                j68 j68VarA3 = j68.a(Uri.parse(w79Var.a));
                j68VarA3.b.getClass();
                j68VarA3.b.getClass();
                j68VarA3.b.getClass();
                int i4 = i3;
                chb chbVar2 = new chb(j68VarA3, mz3VarA, ss8Var, mo4.a, lk9Var2);
                yh0VarArr[i4] = u2fVar5 instanceof bse ? new s03(chbVar2, TimeUnit.MILLISECONDS.toMicros(y79Var.k())) : chbVar2;
                i3 = i4 + 1;
            }
            chbVar = new um8(yh0VarArr);
        } else {
            ss8 ss8Var2 = new ss8(i, new s74());
            lk9 lk9Var3 = new lk9();
            j68 j68VarA4 = j68.a(uriL);
            j68VarA4.b.getClass();
            j68VarA4.b.getClass();
            j68VarA4.b.getClass();
            chbVar = new chb(j68VarA4, mz3VarA, ss8Var2, mo4.a, lk9Var3);
        }
        n35Var.x0 = chbVar;
        tgdVar2.Y(z2);
        u2f u2fVar6 = n35Var.Z;
        long jMax = Math.max(((jj0) u2fVar6).b, u2fVar6.m());
        boolean z3 = ((jj0) n35Var.Z).c;
        m45 m45Var5 = tgdVar2.c;
        if (z3 || jMax == 0) {
            yh0 yh0Var = n35Var.x0;
            tgdVar2.Z1();
            m45Var5.s2();
            List listSingletonList = Collections.singletonList(yh0Var);
            m45Var5.s2();
            m45Var5.s2();
            m45Var5.l2(listSingletonList, -1, -9223372036854775807L, true);
        } else {
            yh0 yh0Var2 = n35Var.x0;
            tgdVar2.Z1();
            m45Var5.s2();
            List listSingletonList2 = Collections.singletonList(yh0Var2);
            m45Var5.s2();
            m45Var5.l2(listSingletonList2, 0, jMax, false);
        }
        tgdVar2.Z1();
        m45Var5.s2();
        boolean zU = m45Var5.u();
        int iD = m45Var5.M0.d(2, zU);
        m45Var5.p2(iD, (!zU || iD == 1) ? 1 : 2, zU);
        txa txaVar = m45Var5.o1;
        if (txaVar.e == 1) {
            txa txaVarE = txaVar.e(null);
            txa txaVarF = txaVarE.f(txaVarE.a.q() ? 4 : 2);
            m45Var5.S0++;
            g8e g8eVar2 = m45Var5.A0.w0;
            g8eVar2.getClass();
            e8e e8eVarB2 = g8e.b();
            e8eVarB2.a = g8eVar2.a.obtainMessage(0);
            e8eVarB2.b();
            m45Var5.q2(txaVarF, 1, 1, false, false, 5, -9223372036854775807L, -1);
        }
        if (z2) {
            al7 al7Var4 = n35Var.Y;
            if (al7Var4 != null) {
                al7Var4.l();
            }
            n35Var.w();
        }
    }

    public final void s(float f) {
        u2f u2fVar = this.f;
        if (u2fVar == null || !((jj0) u2fVar).g) {
            this.h = f;
            this.b.g(f);
            if (k() && this.f != null && k()) {
                this.c.o(this);
            }
        }
    }

    public final void t() {
        if (this.f == null) {
            return;
        }
        udd.p("al7", "Stop %s", this.a);
        this.b.D();
    }

    public final void u() {
        s(0.0f);
    }
}
