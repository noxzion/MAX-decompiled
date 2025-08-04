package defpackage;

/* loaded from: classes.dex */
public final class i9c {
    public static final i9c b = new i9c(false);
    public final boolean a;

    public i9c(boolean z) {
        this.a = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && i9c.class == obj.getClass() && this.a == ((i9c) obj).a;
    }

    public final int hashCode() {
        return !this.a ? 1 : 0;
    }
}
