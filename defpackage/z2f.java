package defpackage;

/* loaded from: classes2.dex */
public final class z2f {
    public final a3f a;
    public final boolean b;
    public final String c;
    public final String d;

    public z2f(e06 e06Var) {
        this.a = (a3f) e06Var.b;
        this.b = e06Var.a;
        this.c = (String) e06Var.c;
        this.d = (String) e06Var.o;
    }

    public final e06 a() {
        e06 e06Var = new e06();
        e06Var.b = this.a;
        e06Var.a = this.b;
        e06Var.c = this.c;
        e06Var.o = this.d;
        return e06Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || z2f.class != obj.getClass()) {
            return false;
        }
        z2f z2fVar = (z2f) obj;
        if (this.b != z2fVar.b) {
            return false;
        }
        a3f a3fVar = z2fVar.a;
        a3f a3fVar2 = this.a;
        if (a3fVar2 == null ? a3fVar != null : !a3fVar2.equals(a3fVar)) {
            return false;
        }
        String str = z2fVar.c;
        String str2 = this.c;
        if (str2 == null ? str != null : !str2.equals(str)) {
            return false;
        }
        String str3 = z2fVar.d;
        String str4 = this.d;
        return str4 != null ? str4.equals(str3) : str3 == null;
    }

    public final int hashCode() {
        a3f a3fVar = this.a;
        int iHashCode = (((a3fVar != null ? a3fVar.hashCode() : 0) * 31) + (this.b ? 1 : 0)) * 31;
        String str = this.c;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.d;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("VideoConversion{videoConversionData=");
        sb.append(this.a);
        sb.append(", finished=");
        sb.append(this.b);
        sb.append(", preparedPath='");
        sb.append(this.c);
        sb.append("', resultPath='");
        return wn6.l(sb, this.d, "'}");
    }
}
