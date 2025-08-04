package defpackage;

/* loaded from: classes2.dex */
public final class ipc {
    public final long a;
    public final long b;
    public final ryb c;

    public ipc(long j, long j2, ryb rybVar) {
        this.a = j;
        this.b = j2;
        this.c = rybVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ipc)) {
            return false;
        }
        ipc ipcVar = (ipc) obj;
        return this.a == ipcVar.a && this.b == ipcVar.b && hhd.f(this.c, ipcVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + sxe.m(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return "ReactionInfo(messageServerId=" + this.a + ", messageTime=" + this.b + ", reaction=" + ((Object) this.c) + ")";
    }
}
