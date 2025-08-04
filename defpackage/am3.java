package defpackage;

/* loaded from: classes2.dex */
public final class am3 {
    public static final /* synthetic */ int e = 0;
    public final long a;
    public final long b;
    public final dm7 c;
    public final String d;

    static {
        dm7 dm7Var = dm7.Z;
        tx txVar = new tx(dm7Var);
        if (((dm7) txVar.X) == null) {
            txVar.X = dm7Var;
        }
        new am3(txVar);
    }

    public am3(tx txVar) {
        this.a = txVar.b;
        this.b = txVar.c;
        this.c = (dm7) txVar.X;
        this.d = (String) txVar.o;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || am3.class != obj.getClass()) {
            return false;
        }
        am3 am3Var = (am3) obj;
        if (this.a != am3Var.a || this.b != am3Var.b) {
            return false;
        }
        dm7 dm7Var = am3Var.c;
        dm7 dm7Var2 = this.c;
        if (dm7Var2 == null ? dm7Var != null : !dm7Var2.equals(dm7Var)) {
            return false;
        }
        String str = am3Var.d;
        String str2 = this.d;
        return str2 != null ? str2.equals(str) : str == null;
    }

    public final int hashCode() {
        long j = this.a;
        long j2 = this.b;
        int i = ((((int) (j ^ (j >>> 32))) * 31) + ((int) ((j2 >>> 32) ^ j2))) * 31;
        dm7 dm7Var = this.c;
        int iHashCode = (i + (dm7Var != null ? dm7Var.hashCode() : 0)) * 31;
        String str = this.d;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContactLocation{contactServerId=");
        sb.append(this.a);
        sb.append(", time=");
        sb.append(ez3.T(Long.valueOf(this.b)));
        sb.append(", location=");
        sb.append(this.c);
        sb.append(", deviceId='");
        return wn6.l(sb, this.d, "'}");
    }
}
