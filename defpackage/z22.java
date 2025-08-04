package defpackage;

/* loaded from: classes2.dex */
public final class z22 {
    public final long a;
    public final String b;

    public z22(long j, String str) {
        this.a = j;
        this.b = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z22)) {
            return false;
        }
        z22 z22Var = (z22) obj;
        return this.a == z22Var.a && hhd.f(this.b, z22Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatAndFolderCrossRef(chatId=");
        sb.append(this.a);
        sb.append(", folderId=");
        return wn6.l(sb, this.b, ")");
    }
}
