package defpackage;

/* loaded from: classes2.dex */
public final class bcb extends mcb {
    public final CharSequence a;

    public bcb(CharSequence charSequence) {
        this.a = charSequence;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof bcb) && hhd.f(this.a, ((bcb) obj).a);
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 8;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.pg7
    /* renamed from: l */
    public final int getL0() {
        return 8;
    }

    public final String toString() {
        return "ChatDescription(text=" + ((Object) this.a) + ")";
    }
}
