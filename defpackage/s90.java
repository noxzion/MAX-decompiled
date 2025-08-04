package defpackage;

/* loaded from: classes.dex */
public final class s90 {
    public final String a;
    public final String b;
    public final String c;
    public final gb0 d;
    public final int e;

    public s90(String str, String str2, String str3, gb0 gb0Var, int i) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = gb0Var;
        this.e = i;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s90)) {
            return false;
        }
        s90 s90Var = (s90) obj;
        String str = this.a;
        if (str != null ? str.equals(s90Var.a) : s90Var.a == null) {
            String str2 = this.b;
            if (str2 != null ? str2.equals(s90Var.b) : s90Var.b == null) {
                String str3 = this.c;
                if (str3 != null ? str3.equals(s90Var.c) : s90Var.c == null) {
                    gb0 gb0Var = this.d;
                    if (gb0Var != null ? gb0Var.equals(s90Var.d) : s90Var.d == null) {
                        int i = this.e;
                        if (i == 0) {
                            if (s90Var.e == 0) {
                                return true;
                            }
                        } else if (hr1.c(i, s90Var.e)) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = ((str == null ? 0 : str.hashCode()) ^ 1000003) * 1000003;
        String str2 = this.b;
        int iHashCode2 = (iHashCode ^ (str2 == null ? 0 : str2.hashCode())) * 1000003;
        String str3 = this.c;
        int iHashCode3 = (iHashCode2 ^ (str3 == null ? 0 : str3.hashCode())) * 1000003;
        gb0 gb0Var = this.d;
        int iHashCode4 = (iHashCode3 ^ (gb0Var == null ? 0 : gb0Var.hashCode())) * 1000003;
        int i = this.e;
        return iHashCode4 ^ (i != 0 ? hr1.t(i) : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("InstallationResponse{uri=");
        sb.append(this.a);
        sb.append(", fid=");
        sb.append(this.b);
        sb.append(", refreshToken=");
        sb.append(this.c);
        sb.append(", authToken=");
        sb.append(this.d);
        sb.append(", responseCode=");
        int i = this.e;
        sb.append(i != 1 ? i != 2 ? "null" : "BAD_CONFIG" : "OK");
        sb.append("}");
        return sb.toString();
    }
}
