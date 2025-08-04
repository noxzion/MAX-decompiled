package defpackage;

/* loaded from: classes2.dex */
public final class vdb extends t81 {
    public final long b;
    public final r6b c;

    public vdb(long j, r6b r6bVar) {
        super(11);
        this.b = j;
        this.c = r6bVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vdb)) {
            return false;
        }
        vdb vdbVar = (vdb) obj;
        return this.b == vdbVar.b && this.c == vdbVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (Long.hashCode(this.b) * 31);
    }

    public final String toString() {
        return "OpenChat(chatId=" + this.b + ", type=" + this.c + ")";
    }
}
