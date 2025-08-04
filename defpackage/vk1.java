package defpackage;

/* loaded from: classes.dex */
public final class vk1 extends ete {
    public final long c;
    public final boolean d;

    public vk1(long j, boolean z) {
        this.c = j;
        this.d = z;
    }

    @Override // defpackage.ete
    public final boolean P() {
        return this.d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk1)) {
            return false;
        }
        vk1 vk1Var = (vk1) obj;
        return this.c == vk1Var.c && this.d == vk1Var.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + (Long.hashCode(this.c) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("User(userId=");
        sb.append(this.c);
        sb.append(", isVideo=");
        return hr1.j(sb, this.d, ")");
    }
}
