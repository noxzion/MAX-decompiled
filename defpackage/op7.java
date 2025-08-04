package defpackage;

/* loaded from: classes2.dex */
public final class op7 implements q8b {
    public static final op7 a = new op7();

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof op7);
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 512) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 512;
    }

    public final int hashCode() {
        return -95268716;
    }

    @Override // defpackage.pg7
    public final int l() {
        return 512;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "LogoutItem";
    }
}
