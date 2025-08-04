package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class di2 extends taf {
    public final int A0;
    public final l05 B0;
    public final pj5 C0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final long b;
    public final boolean c;
    public final t97 o;
    public final stf w0;
    public qod x0;
    public final ArrayList y0;
    public final AtomicBoolean z0;

    public di2(int i, long j, boolean z) {
        int i2 = 2;
        z = (i & 2) != 0 ? false : z;
        i6b i6bVar = i6b.a;
        t97 t97VarC = i6bVar.c();
        t97 t97VarE = i6bVar.e();
        t97 t97VarF = i6bVar.f();
        t97 t97VarO = ez3.O(3, new p22(22));
        this.b = j;
        this.c = z;
        this.o = t97VarC;
        this.X = t97VarE;
        this.Y = t97VarF;
        this.Z = t97VarO;
        this.w0 = new stf(5);
        this.y0 = new ArrayList();
        this.z0 = new AtomicBoolean(false);
        i22 i22VarQ = q();
        if (i22VarQ != null && i22VarQ.G()) {
            i2 = 1;
        }
        this.A0 = i2;
        this.B0 = new l05(0);
        this.C0 = ez3.z(new yh2(ez3.J(new ik5(((aw2) ((bv2) ((r7e) t97VarC).getValue())).m(j), 2), ((n3a) ((pae) ((r7e) t97VarF).getValue())).b()), this, 1));
    }

    public static boolean t(i22 i22Var) {
        boolean z = !r1g.p(i22Var.b.I);
        boolean z2 = i22Var.r() || i22Var.x();
        if (i22Var.a0()) {
            return true;
        }
        return z && z2;
    }

    public final i22 q() {
        return (i22) ((aw2) ((bv2) this.o.getValue())).m(this.b).a.getValue();
    }

    public final lg7 r() {
        i22 i22VarQ = q();
        stf stfVar = this.w0;
        stfVar.getClass();
        lg7 lg7VarC = hwf.c();
        if (i22VarQ != null && i22VarQ.r()) {
            if (!this.c) {
                lg7VarC.add((pq3) ((t97) stfVar.a).getValue());
            }
            if (i22VarQ.G()) {
                lg7VarC.add((pq3) ((t97) stfVar.c).getValue());
            } else {
                lg7VarC.add((pq3) ((t97) stfVar.b).getValue());
            }
        }
        return hwf.a(lg7VarC);
    }

    public final pj5 s() {
        return ez3.z(ez3.J(new yh2(new ik5(((aw2) ((bv2) this.o.getValue())).m(this.b), 2), this, 0), ((n3a) ((pae) this.Y.getValue())).b()));
    }

    public final void u(List list, boolean z) {
        dge dgeVar;
        this.z0.set(z);
        ArrayList arrayList = this.y0;
        arrayList.clear();
        arrayList.addAll(list);
        int iT = hr1.t(this.A0);
        if (iT == 0) {
            dgeVar = new dge(k8a.c, list.size());
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            dgeVar = new dge(k8a.d, list.size());
        }
        taf.o(this.B0, new qcb(dgeVar));
    }

    public final void v() {
        dge dgeVar;
        this.z0.set(false);
        ArrayList arrayList = this.y0;
        arrayList.clear();
        int iT = hr1.t(this.A0);
        if (iT == 0) {
            dgeVar = new dge(k8a.e, arrayList.size());
        } else {
            if (iT != 1) {
                throw new NoWhenBranchMatchedException();
            }
            dgeVar = new dge(k8a.f, arrayList.size());
        }
        taf.o(this.B0, new rcb(dgeVar));
    }

    public final void w() {
        ArrayList arrayList = this.y0;
        List listS0 = o23.s0(arrayList);
        arrayList.clear();
        qod qodVar = this.x0;
        if ((qodVar == null || !qodVar.isActive()) && !listS0.isEmpty()) {
            this.x0 = taf.n(this, ((n3a) ((pae) this.Y.getValue())).b().plus(sk9.a), null, new ci2(this, listS0, null), 2);
        }
    }
}
