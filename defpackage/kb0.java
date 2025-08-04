package defpackage;

/* loaded from: classes.dex */
public final class kb0 {
    public final String a;
    public final int b;
    public final g90 c;

    public kb0(String str, int i, g90 g90Var) {
        this.a = str;
        this.b = i;
        this.c = g90Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof kb0)) {
            return false;
        }
        kb0 kb0Var = (kb0) obj;
        if (this.a.equals(kb0Var.a) && this.b == kb0Var.b) {
            g90 g90Var = kb0Var.c;
            g90 g90Var2 = this.c;
            if (g90Var2 == null) {
                if (g90Var == null) {
                    return true;
                }
            } else if (g90Var2.equals(g90Var)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b) * 1000003;
        g90 g90Var = this.c;
        return (g90Var == null ? 0 : g90Var.hashCode()) ^ iHashCode;
    }

    public final String toString() {
        return "VideoMimeInfo{mimeType=" + this.a + ", profile=" + this.b + ", compatibleVideoProfile=" + this.c + "}";
    }
}
