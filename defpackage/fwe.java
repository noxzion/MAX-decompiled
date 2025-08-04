package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class fwe {
    public final String a;
    public final long b;
    public final int c;
    public final String d;

    public fwe(af8 af8Var) {
        this.a = (String) af8Var.c;
        this.b = af8Var.a;
        this.c = af8Var.b;
        this.d = (String) af8Var.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || fwe.class != obj.getClass()) {
            return false;
        }
        fwe fweVar = (fwe) obj;
        if (this.b != fweVar.b) {
            return false;
        }
        String str = fweVar.a;
        String str2 = this.a;
        if (str2 == null ? str == null : str2.equals(str)) {
            return Objects.equals(this.d, fweVar.d) && this.c == fweVar.c;
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str != null ? str.hashCode() : 0;
        long j = this.b;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        int i2 = this.c;
        int iT = (i + (i2 != 0 ? hr1.t(i2) : 0)) * 31;
        String str2 = this.d;
        return iT + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "UploadData{path='" + this.a + "'attachLocalId='" + this.d + "', lastModified=" + this.b + ", uploadType=" + sxe.s(this.c) + '}';
    }
}
