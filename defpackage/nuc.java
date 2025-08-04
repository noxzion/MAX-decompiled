package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class nuc extends luc {
    public final List j;

    public nuc(mxb mxbVar, long j, long j2, long j3, long j4, List list, long j5, List list2, long j6, long j7) {
        super(mxbVar, j, j2, j3, j4, list, j5, j6, j7);
        this.j = list2;
    }

    @Override // defpackage.luc
    public final long e(long j) {
        return this.j.size();
    }

    @Override // defpackage.luc
    public final mxb i(long j, jac jacVar) {
        return (mxb) this.j.get((int) (j - this.d));
    }

    @Override // defpackage.luc
    public final boolean j() {
        return true;
    }
}
