package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes2.dex */
public final class ab2 implements og6 {
    public final /* synthetic */ b62 b;
    public final /* synthetic */ b0d c;

    public ab2(b0d b0dVar, b62 b62Var) {
        this.c = b0dVar;
        this.b = b62Var;
    }

    @Override // defpackage.og6
    public final long g() {
        return this.b.c;
    }

    @Override // defpackage.og6
    public final long h() {
        long j = this.b.d;
        if (j == 0) {
            b0d b0dVar = this.c;
            long j2 = ((i22) b0dVar.b).b.j;
            long j3 = ((vo8) b0dVar.c).b;
            if (j2 == j3) {
                return j3;
            }
        }
        return j;
    }

    @Override // defpackage.og6
    public final List i() {
        ArrayList arrayList = new ArrayList(this.b.e);
        b0d b0dVar = this.c;
        arrayList.addAll(((i22) b0dVar.b).b.n.d(md4.REGULAR));
        oyb.K(arrayList);
        vo8 vo8Var = (vo8) b0dVar.c;
        if (((h62) oyb.x(vo8Var.o, arrayList).b) == null) {
            long j = vo8Var.o;
            arrayList.add(new h62(j, j));
        }
        return new ArrayList(arrayList);
    }
}
