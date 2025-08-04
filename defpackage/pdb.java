package defpackage;

/* loaded from: classes2.dex */
public final class pdb extends t81 {
    public final long b;
    public final ch2 c;

    public pdb(long j, ch2 ch2Var) {
        super(11);
        this.b = j;
        this.c = ch2Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pdb)) {
            return false;
        }
        pdb pdbVar = (pdb) obj;
        return this.b == pdbVar.b && this.c == pdbVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "ChatMembers(chatId=" + this.b + ", type=" + this.c + ")";
    }
}
