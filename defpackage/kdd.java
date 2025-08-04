package defpackage;

/* loaded from: classes2.dex */
public final class kdd implements q8b {
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kdd)) {
            return false;
        }
        ((kdd) obj).getClass();
        return true;
    }

    @Override // defpackage.pg7
    public final boolean g(pg7 pg7Var) {
        return ((long) 8) == pg7Var.getItemId();
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 8;
    }

    public final int hashCode() {
        return Integer.hashCode(536870920);
    }

    @Override // defpackage.pg7
    public final int l() {
        return 536870920;
    }

    @Override // defpackage.pg7
    public final boolean t(Object obj) {
        return equals((pg7) obj);
    }

    public final String toString() {
        return "ShortLinkHeaderItem(viewType=536870920)";
    }
}
