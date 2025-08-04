package defpackage;

/* loaded from: classes.dex */
public final class zf2 {
    public final boolean a;
    public final boolean b;

    public zf2(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zf2)) {
            return false;
        }
        zf2 zf2Var = (zf2) obj;
        return this.a == zf2Var.a && this.b == zf2Var.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "LoadingState(hasPrev=" + this.a + ", hasNext=" + this.b + ")";
    }
}
