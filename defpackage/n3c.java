package defpackage;

/* loaded from: classes2.dex */
public final class n3c implements p3c {
    public final boolean a;
    public final boolean b;

    public n3c(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n3c)) {
            return false;
        }
        n3c n3cVar = (n3c) obj;
        return this.a == n3cVar.a && this.b == n3cVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Recording(afterPause=" + this.a + ", isLocked=" + this.b + ")";
    }
}
