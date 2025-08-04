package defpackage;

/* loaded from: classes.dex */
public final class v90 {
    public final nc7 a;
    public final w80 b;

    public v90(nc7 nc7Var, w80 w80Var) {
        if (nc7Var == null) {
            throw new NullPointerException("Null lifecycleOwner");
        }
        this.a = nc7Var;
        if (w80Var == null) {
            throw new NullPointerException("Null cameraId");
        }
        this.b = w80Var;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v90)) {
            return false;
        }
        v90 v90Var = (v90) obj;
        return this.a.equals(v90Var.a) && this.b.equals(v90Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() ^ ((this.a.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "Key{lifecycleOwner=" + this.a + ", cameraId=" + this.b + "}";
    }
}
