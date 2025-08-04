package defpackage;

/* loaded from: classes.dex */
public final class cq5 extends dq5 {
    public final CharSequence a;
    public final String b;
    public final boolean c;

    public cq5(CharSequence charSequence, String str, boolean z) {
        this.a = charSequence;
        this.b = str;
        this.c = z;
    }

    public static cq5 b(cq5 cq5Var, CharSequence charSequence, boolean z, int i) {
        if ((i & 1) != 0) {
            charSequence = cq5Var.a;
        }
        String str = cq5Var.b;
        cq5Var.getClass();
        return new cq5(charSequence, str, z);
    }

    @Override // defpackage.dq5
    public final CharSequence a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof cq5)) {
            return false;
        }
        cq5 cq5Var = (cq5) obj;
        return hhd.f(this.a, cq5Var.a) && hhd.f(this.b, cq5Var.b) && this.c == cq5Var.c;
    }

    public final int hashCode() {
        CharSequence charSequence = this.a;
        return Boolean.hashCode(this.c) + me4.d((charSequence == null ? 0 : charSequence.hashCode()) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Edit(name=");
        sb.append((Object) this.a);
        sb.append(", folderId=");
        sb.append(this.b);
        sb.append(", canSave=");
        return hr1.j(sb, this.c, ")");
    }

    public /* synthetic */ cq5(String str, CharSequence charSequence, int i) {
        this((i & 1) != 0 ? null : charSequence, str, false);
    }
}
