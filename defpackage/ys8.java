package defpackage;

import java.util.Objects;

/* loaded from: classes2.dex */
public final class ys8 {
    public final dr8 a;
    public final String b;
    public final long c;
    public final int d;
    public final f3f e;
    public final String f;

    public ys8(xs8 xs8Var) {
        this.a = xs8Var.a;
        this.b = xs8Var.b;
        this.c = xs8Var.c;
        this.d = xs8Var.d;
        this.e = xs8Var.e;
        this.f = xs8Var.f;
    }

    public final xs8 a() {
        xs8 xs8Var = new xs8();
        xs8Var.a = this.a;
        xs8Var.b = this.b;
        xs8Var.f = this.f;
        xs8Var.c = this.c;
        xs8Var.d = this.d;
        xs8Var.e = this.e;
        return xs8Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || ys8.class != obj.getClass()) {
            return false;
        }
        ys8 ys8Var = (ys8) obj;
        if (this.c != ys8Var.c) {
            return false;
        }
        dr8 dr8Var = ys8Var.a;
        dr8 dr8Var2 = this.a;
        if (dr8Var2 == null ? dr8Var != null : !dr8Var2.equals(dr8Var)) {
            return false;
        }
        String str = ys8Var.b;
        String str2 = this.b;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        if (this.d != ys8Var.d || !Objects.equals(this.f, ys8Var.f)) {
            return false;
        }
        f3f f3fVar = ys8Var.e;
        f3f f3fVar2 = this.e;
        return f3fVar2 != null ? f3fVar2.equals(f3fVar) : f3fVar == null;
    }

    public final int hashCode() {
        dr8 dr8Var = this.a;
        int iHashCode = (dr8Var != null ? dr8Var.hashCode() : 0) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.c;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        int i2 = this.d;
        int iT = (i + (i2 != 0 ? hr1.t(i2) : 0)) * 31;
        f3f f3fVar = this.e;
        int iHashCode3 = (iT + (f3fVar != null ? f3fVar.hashCode() : 0)) * 31;
        String str2 = this.f;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "MessageUpload{messageMediaUploadKey=" + this.a + ", path='" + this.b + "', attachLocalId='" + this.f + "', lastModified=" + this.c + ", uploadType=" + sxe.s(this.d) + ", videoConvertOptions=" + this.e + '}';
    }
}
