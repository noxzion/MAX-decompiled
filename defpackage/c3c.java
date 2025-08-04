package defpackage;

/* loaded from: classes2.dex */
public final class c3c implements g3c {
    public final z2c a;
    public final boolean b;

    public c3c(z2c z2cVar, boolean z) {
        this.a = z2cVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c3c)) {
            return false;
        }
        c3c c3cVar = (c3c) obj;
        return this.a == c3cVar.a && this.b == c3cVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "OnTyping(type=" + this.a + ", isTyping=" + this.b + ")";
    }
}
