package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class mxb {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public mxb(long j, String str, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final mxb a(mxb mxbVar, String str) {
        long j;
        String strD = mt0.D(str, this.c);
        if (mxbVar == null || !strD.equals(mt0.D(str, mxbVar.c))) {
            return null;
        }
        long j2 = this.b;
        long j3 = mxbVar.b;
        if (j2 != -1) {
            long j4 = this.a;
            j = j2;
            if (j4 + j2 == mxbVar.a) {
                return new mxb(j4, strD, j3 != -1 ? j + j3 : -1L);
            }
        } else {
            j = j2;
        }
        if (j3 != -1) {
            long j5 = mxbVar.a;
            if (j5 + j3 == this.a) {
                return new mxb(j5, strD, j != -1 ? j3 + j : -1L);
            }
        }
        return null;
    }

    public final Uri b(String str) {
        return mt0.E(str, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || mxb.class != obj.getClass()) {
            return false;
        }
        mxb mxbVar = (mxb) obj;
        return this.a == mxbVar.a && this.b == mxbVar.b && this.c.equals(mxbVar.c);
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        }
        return this.d;
    }

    public final String toString() {
        String str = this.c;
        StringBuilder sb = new StringBuilder(me4.e(81, str));
        sb.append("RangedUri(referenceUri=");
        sb.append(str);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return wn6.k(sb, this.b, ")");
    }
}
