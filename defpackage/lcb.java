package defpackage;

/* loaded from: classes2.dex */
public final class lcb extends mcb {
    public final CharSequence a;

    public lcb(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof lcb) && hhd.f(this.a, ((lcb) obj).a);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 16;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 16;
    }

    public final String toString() {
        return "Phone(text=" + ((Object) this.a) + ")";
    }
}
