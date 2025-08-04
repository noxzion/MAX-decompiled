package defpackage;

/* loaded from: classes2.dex */
public final class i5f {
    public final boolean a;
    public final boolean b;

    public i5f(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i5f)) {
            return false;
        }
        i5f i5fVar = (i5f) obj;
        return this.a == i5fVar.a && this.b == i5fVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "TorchState(isAvailable=" + this.a + ", isEnabled=" + this.b + ")";
    }
}
