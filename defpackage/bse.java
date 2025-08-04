package defpackage;

import java.util.Collections;

/* loaded from: classes2.dex */
public final class bse extends y79 {
    public final long k;
    public final long l;

    public bse(String str, int i, int i2, int i3, long j, long j2, boolean z) {
        super(0L, j2 - j, Collections.singletonList(new w79(i, str, i2, i3)), z);
        this.k = j;
        this.l = j2;
    }

    @Override // defpackage.y79, defpackage.jj0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || bse.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        bse bseVar = (bse) obj;
        return this.k == bseVar.k && this.l == bseVar.l;
    }

    @Override // defpackage.y79, defpackage.jj0
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        long j = this.k;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.l;
        return i + ((int) (j2 ^ (j2 >>> 32)));
    }

    @Override // defpackage.jj0, defpackage.u2f
    public final long k() {
        return this.l;
    }

    @Override // defpackage.jj0, defpackage.u2f
    public final long m() {
        return this.k;
    }
}
