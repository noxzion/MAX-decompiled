package defpackage;

/* loaded from: classes.dex */
public final class re5 {
    public final l90 a;
    public final l90 b;

    public re5(l90 l90Var) {
        this.a = l90Var;
        this.b = l90Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof re5)) {
            return false;
        }
        return this.b.equals(((re5) obj).b);
    }

    public final int hashCode() {
        return this.b.hashCode();
    }

    public final String toString() {
        return this.b.toString().replaceFirst("FileOutputOptionsInternal", "FileOutputOptions");
    }
}
