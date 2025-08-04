package defpackage;

import android.net.Uri;

/* loaded from: classes2.dex */
public final class uj6 extends jj0 {
    public final String j;
    public final int k;
    public final int l;

    public uj6(String str, String str2, long j, long j2, long j3, boolean z, xx xxVar, boolean z2, int i, int i2, int i3, int i4) {
        super(i, i2, j2, j, j3, xxVar, str, z, z2);
        this.j = str2;
        this.k = i3;
        this.l = i4;
    }

    @Override // defpackage.jj0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || uj6.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        uj6 uj6Var = (uj6) obj;
        if (this.k == uj6Var.k && this.l == uj6Var.l) {
            return this.j.equals(uj6Var.j);
        }
        return false;
    }

    @Override // defpackage.u2f
    public final int getHeight() {
        return this.l;
    }

    @Override // defpackage.u2f
    public final int getWidth() {
        return this.k;
    }

    @Override // defpackage.jj0
    public final int hashCode() {
        return ((me4.d(super.hashCode() * 31, 31, this.j) + this.k) * 31) + this.l;
    }

    @Override // defpackage.u2f
    public final int j() {
        return 2;
    }

    @Override // defpackage.u2f
    public final Uri l() {
        return Uri.parse(this.j);
    }
}
