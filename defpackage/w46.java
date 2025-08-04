package defpackage;

/* loaded from: classes2.dex */
public final class w46 implements x46 {
    public final qwc a;

    public w46(qwc qwcVar) {
        this.a = qwcVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof w46) && hhd.f(this.a, ((w46) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "RemoveMediaItem(item=" + this.a + ")";
    }
}
