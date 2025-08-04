package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class y22 extends taf {
    public final l05 A0;
    public final t97 X;
    public final t97 Y;
    public final t97 Z;
    public final long b;
    public final t97 c;
    public final t97 o;
    public final t97 w0;
    public final stf x0;
    public qod y0;
    public final ArrayList z0;

    public y22(long j) {
        i6b i6bVar = i6b.a;
        t97 t97VarC = i6bVar.c();
        t97 t97VarE = i6bVar.e();
        t97 t97VarF = i6bVar.f();
        t97 t97VarO = ez3.O(3, new p22(3));
        t97 t97VarG = i6bVar.g();
        t97 t97VarD = i6bVar.d();
        this.b = j;
        this.c = t97VarC;
        this.o = t97VarE;
        this.X = t97VarF;
        this.Y = t97VarO;
        this.Z = t97VarG;
        this.w0 = t97VarD;
        this.x0 = new stf(5);
        this.z0 = new ArrayList();
        this.A0 = new l05(0);
    }

    public final i22 q() {
        return (i22) ((aw2) ((bv2) this.c.getValue())).m(this.b).a.getValue();
    }

    public final void r() {
        ArrayList arrayList = this.z0;
        List listS0 = o23.s0(arrayList);
        arrayList.clear();
        qod qodVar = this.y0;
        if ((qodVar == null || !qodVar.isActive()) && !listS0.isEmpty()) {
            this.y0 = taf.n(this, ((n3a) ((pae) this.X.getValue())).b().plus(sk9.a), null, new x22(this, listS0, null), 2);
        }
    }
}
