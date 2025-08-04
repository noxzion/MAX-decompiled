package defpackage;

/* loaded from: classes2.dex */
public final class o3c implements p3c {
    public final boolean a;
    public final boolean b;

    public /* synthetic */ o3c(int i, boolean z, boolean z2) {
        this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o3c)) {
            return false;
        }
        o3c o3cVar = (o3c) obj;
        return this.a == o3cVar.a && this.b == o3cVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Boolean.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Stop(wasLocked=" + this.a + ", afterSwipe=" + this.b + ")";
    }

    public o3c(boolean z, boolean z2) {
        this.a = z;
        this.b = z2;
    }
}
