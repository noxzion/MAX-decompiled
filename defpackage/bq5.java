package defpackage;

/* loaded from: classes.dex */
public final class bq5 extends dq5 {
    public final CharSequence a;
    public final boolean b;

    public bq5(CharSequence charSequence, boolean z) {
        this.a = charSequence;
        this.b = z;
    }

    @Override // defpackage.dq5
    public final CharSequence a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bq5)) {
            return false;
        }
        bq5 bq5Var = (bq5) obj;
        return hhd.f(this.a, bq5Var.a) && this.b == bq5Var.b;
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        return Boolean.hashCode(this.b) + ((charSequence == null ? 0 : charSequence.hashCode()) * 31);
    }

    public final String toString() {
        return "Creation(name=" + ((Object) this.a) + ", isCreateButtonEnabled=" + this.b + ")";
    }

    public /* synthetic */ bq5() {
        this(null, false);
    }
}
