package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.internal.ContextScope;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes2.dex */
public final class m66 extends taf {
    public static final /* synthetic */ int V0 = 0;
    public final grd A0;
    public final w56 B0;
    public j56 C0;
    public final grd D0;
    public final grd E0;
    public final grd F0;
    public final t0c G0;
    public final us0 H0;
    public final j02 I0;
    public final pwc J0;
    public boolean K0;
    public g37 L0;
    public qod M0;
    public final t97 N0;
    public final o56 O0;
    public qod P0;
    public final p56 Q0;
    public final d66 R0;
    public final grd S0;
    public final r7e T0;
    public final l05 U0;
    public final gl7 X;
    public final f56 Y;
    public final t97 Z;
    public final q46 b;
    public final Context c;
    public final ku3 o;
    public final t97 w0;
    public final t97 x0;
    public final grd y0;
    public final grd z0;

    /* JADX WARN: Type inference failed for: r13v7, types: [java.lang.Object, o56] */
    /* JADX WARN: Type inference failed for: r14v5, types: [java.lang.Object, p56] */
    public m66(q46 q46Var, Context context, qj qjVar, wk7 wk7Var, gl7 gl7Var, t97 t97Var, t97 t97Var2, f56 f56Var) {
        int i = 1;
        int i2 = 5;
        int i3 = 0;
        t97 t97Var3 = mqc.m;
        t97 t97Var4 = mqc.l;
        this.b = q46Var;
        this.c = context;
        this.o = qjVar;
        this.X = gl7Var;
        this.Y = f56Var;
        this.Z = t97Var4;
        this.w0 = t97Var;
        this.x0 = t97Var2;
        hw4 hw4Var = hw4.a;
        this.y0 = hrd.a(hw4Var);
        Boolean bool = Boolean.FALSE;
        this.z0 = hrd.a(bool);
        grd grdVarA = hrd.a(hw4Var);
        this.A0 = grdVarA;
        this.B0 = new w56(grdVarA, this, 2);
        this.C0 = hhd.a(context);
        grd grdVarA2 = hrd.a(bool);
        this.D0 = grdVarA2;
        this.E0 = grdVarA2;
        grd grdVarA3 = hrd.a(null);
        this.F0 = grdVarA3;
        this.G0 = new t0c(grdVarA3);
        us0 us0VarA = xs7.a(-2, 0, 6);
        this.H0 = us0VarA;
        this.I0 = ez3.V(us0VarA);
        pwc pwcVar = wk7Var.f;
        this.J0 = pwcVar;
        this.N0 = t97Var3;
        ?? r13 = new mwc() { // from class: o56
            @Override // defpackage.mwc
            public final void s1(rwc rwcVar) {
                m66 m66Var = this.a;
                taf.n(m66Var, ((n3a) m66Var.s()).e().plus(m66Var.o), null, new e66(m66Var, rwcVar, null), 2);
            }
        };
        this.O0 = r13;
        ?? r14 = new nwc() { // from class: p56
            @Override // defpackage.nwc
            public final void B1(Set set) {
                m66 m66Var = this.a;
                m66Var.z0.m(null, Boolean.valueOf(set.size() >= 100));
                udd.q("m66", "onSelectedMediasChangeListener(), selectedCount " + set.size());
                if (!set.isEmpty()) {
                    qod qodVar = m66Var.P0;
                    if (qodVar != null) {
                        qodVar.cancel((CancellationException) null);
                    }
                    m66Var.P0 = taf.n(m66Var, m66Var.o, null, new g66(m66Var, set, null), 2);
                } else {
                    m66.r(m66Var, false, 1);
                }
                ArrayList arrayListT = pfa.t(m66Var.J0);
                f56 f56Var2 = m66Var.Y;
                f56Var2.getClass();
                taf.o(f56Var2.c, new z46(arrayListT));
            }
        };
        this.Q0 = r14;
        d66 d66Var = new d66(this);
        this.R0 = d66Var;
        this.S0 = hrd.a(null);
        r7e r7eVar = new r7e(new gz3(16, this));
        this.T0 = r7eVar;
        l05 l05Var = new l05(0);
        this.U0 = l05Var;
        bv6 bv6Var = (bv6) gl7Var;
        g37 g37Var = bv6Var.C0;
        if (g37Var == null || !g37Var.isCompleted()) {
            bv6Var.f();
        }
        udd.q("m66", "init");
        pj5 pj5VarJ = ez3.J(new ck5(new w56(q46Var.b ? bv6Var.Z : bv6Var.y0, this, i3), new y56(this, null), i2), ((n3a) s()).e());
        ContextScope contextScope = this.a;
        ez3.N(pj5VarJ, n1g.M(contextScope, qjVar));
        ez3.N(ez3.J(new ck5(new w56(bv6Var.A0, this, i), new z56(this, null), i2), ((n3a) s()).a()), n1g.M(contextScope, qjVar));
        if (q46Var.c) {
            pwcVar.c.add(r14);
            pwcVar.e.add(d66Var);
            pwcVar.f.add(r13);
            pwcVar.m.add((q56) r7eVar.getValue());
        }
        int i4 = zp4.o;
        ez3.N(new ck5(n1g.Z(l05Var, mt0.Q(300L, eq4.MILLISECONDS)), new a66(this, null), i2), n1g.M(contextScope, qjVar));
    }

    public static final Object q(m66 m66Var, List list, Continuation continuation) {
        return xs7.U(((n3a) m66Var.s()).e(), new k66(m66Var, list, null), continuation);
    }

    public static void r(m66 m66Var, boolean z, int i) {
        if ((i & 1) != 0) {
            z = false;
        }
        boolean z2 = (i & 2) != 0;
        m66Var.getClass();
        udd.q("m66", "clearSelections()");
        if (z2) {
            pwc pwcVar = m66Var.J0;
            pwcVar.a.clear();
            pwcVar.n();
            pwcVar.b.clear();
            if (((kp) pwcVar.h).g.getBoolean("app.send.media.as.collage", true)) {
                pwcVar.l = 3;
            } else {
                pwcVar.l = 1;
            }
        }
        taf.n(m66Var, ((n3a) m66Var.s()).e().plus(m66Var.o), null, new r56(m66Var, z, null), 2);
        hw4 hw4Var = hw4.a;
        f56 f56Var = m66Var.Y;
        f56Var.getClass();
        taf.o(f56Var.c, new z46(hw4Var));
    }

    @Override // defpackage.taf
    public final void p() {
        udd.q("m66", "onCleared()");
        pwc pwcVar = this.J0;
        pwcVar.e.remove(this.R0);
        pwcVar.f.remove(this.O0);
        pwcVar.c.remove(this.Q0);
        pwcVar.m.remove((q56) this.T0.getValue());
        ConcurrentHashMap concurrentHashMap = ((bv6) this.X).E0;
        for (n46 n46Var : concurrentHashMap.keySet()) {
            if (n46Var instanceof i46) {
                concurrentHashMap.put(n46Var, hw4.a);
            }
        }
    }

    public final pae s() {
        return (pae) this.Z.getValue();
    }

    public final int t(yk7 yk7Var) {
        return this.J0.g(kjd.N(yk7Var));
    }

    public final int u(yk7 yk7Var, boolean z) {
        udd.q("m66", "onItemSelect: " + yk7Var);
        this.K0 = true;
        tk7 tk7VarN = kjd.N(yk7Var);
        pwc pwcVar = this.J0;
        int iG = pwcVar.g(tk7VarN);
        if (iG == 0 && ((Boolean) this.z0.getValue()).booleanValue()) {
            return 0;
        }
        vqc vqcVar = (vqc) ((xzc) this.x0.getValue());
        vqcVar.getClass();
        int iO = (int) vqcVar.o(PmsKey.f57maxattachcount, 12);
        f56 f56Var = this.Y;
        if (((Boolean) f56Var.b.invoke()).booleanValue() && iG == 0 && pwcVar.b() >= iO) {
            taf.o(f56Var.c, new b56(iO));
            return 0;
        }
        if (z) {
            pwcVar.r(tk7VarN);
        }
        taf.n(this, ((n3a) s()).e().plus(this.o), null, new c66(this, null), 2);
        this.K0 = false;
        return pwcVar.g(kjd.N(yk7Var));
    }
}
