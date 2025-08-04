package defpackage;

/* loaded from: classes2.dex */
public final class ufd implements vfd {
    public final pfd a;

    public ufd(pfd pfdVar) {
        this.a = pfdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ufd) && hhd.f(this.a, ((ufd) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Replace(command=" + this.a + ")";
    }
}
