package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public final class nxb {
    public final long a;
    public final long b;
    public final String c;
    public int d;

    public nxb(long j, String str, long j2) {
        this.c = str == null ? "" : str;
        this.a = j;
        this.b = j2;
    }

    public final nxb a(nxb nxbVar, String str) {
        long j;
        String strI = pa2.I(str, this.c);
        if (nxbVar == null || !strI.equals(pa2.I(str, nxbVar.c))) {
            return null;
        }
        long j2 = this.b;
        long j3 = nxbVar.b;
        if (j2 != -1) {
            long j4 = this.a;
            j = j2;
            if (j4 + j2 == nxbVar.a) {
                return new nxb(j4, strI, j3 != -1 ? j + j3 : -1L);
            }
        } else {
            j = j2;
        }
        if (j3 != -1) {
            long j5 = nxbVar.a;
            if (j5 + j3 == this.a) {
                return new nxb(j5, strI, j != -1 ? j3 + j : -1L);
            }
        }
        return null;
    }

    public final Uri b(String str) {
        return pa2.J(str, this.c);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || nxb.class != obj.getClass()) {
            return false;
        }
        nxb nxbVar = (nxb) obj;
        return this.a == nxbVar.a && this.b == nxbVar.b && this.c.equals(nxbVar.c);
    }

    public final int hashCode() {
        if (this.d == 0) {
            this.d = this.c.hashCode() + ((((527 + ((int) this.a)) * 31) + ((int) this.b)) * 31);
        }
        return this.d;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RangedUri(referenceUri=");
        sb.append(this.c);
        sb.append(", start=");
        sb.append(this.a);
        sb.append(", length=");
        return wn6.k(sb, this.b, ")");
    }
}
