package defpackage;

import java.util.List;

/* loaded from: classes.dex */
public final class ouc extends muc {
    public final List j;

    public ouc(nxb nxbVar, long j, long j2, long j3, long j4, List list, long j5, List list2, long j6, long j7) {
        super(nxbVar, j, j2, j3, j4, list, j5, j6, j7);
        this.j = list2;
    }

    @Override // defpackage.muc
    public final long e(long j) {
        return this.j.size();
    }

    @Override // defpackage.muc
    public final nxb i(long j, kac kacVar) {
        return (nxb) this.j.get((int) (j - this.d));
    }

    @Override // defpackage.muc
    public final boolean j() {
        return true;
    }
}
