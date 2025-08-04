package defpackage;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class cb2 implements og6 {
    public final /* synthetic */ b62 b;
    public final /* synthetic */ i22 c;
    public final /* synthetic */ j60 d;

    public cb2(b62 b62Var, i22 i22Var, j60 j60Var) {
        this.b = b62Var;
        this.c = i22Var;
        this.d = j60Var;
    }

    @Override // defpackage.og6
    public final long g() {
        return this.b.c;
    }

    @Override // defpackage.og6
    public final long h() {
        long j = this.b.d;
        if (j != 0) {
            return j;
        }
        long j2 = this.c.b.j;
        long j3 = this.d.b;
        return j2 == j3 ? j3 : j;
    }

    @Override // defpackage.og6
    public final List i() {
        ArrayList arrayList = new ArrayList(this.b.e);
        arrayList.addAll(this.c.b.n.d(md4.REGULAR));
        oyb.K(arrayList);
        j60 j60Var = this.d;
        if (((h62) oyb.x(j60Var.c, arrayList).b) == null) {
            long j = j60Var.c;
            arrayList.add(new h62(j, j));
        }
        return arrayList;
    }
}
