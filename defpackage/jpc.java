package defpackage;

/* loaded from: classes2.dex */
public final class jpc {
    public static final jpc e = new jpc(0, false, false, null);
    public final int a;
    public final boolean b;
    public final boolean c;
    public final ipc d;

    public jpc(int i, boolean z, boolean z2, ipc ipcVar) {
        this.a = i;
        this.b = z;
        this.c = z2;
        this.d = ipcVar;
    }

    public static jpc a(jpc jpcVar, int i, boolean z, boolean z2, ipc ipcVar, int i2) {
        if ((i2 & 1) != 0) {
            i = jpcVar.a;
        }
        if ((i2 & 2) != 0) {
            z = jpcVar.b;
        }
        if ((i2 & 4) != 0) {
            z2 = jpcVar.c;
        }
        if ((i2 & 8) != 0) {
            ipcVar = jpcVar.d;
        }
        jpcVar.getClass();
        return new jpc(i, z, z2, ipcVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jpc)) {
            return false;
        }
        jpc jpcVar = (jpc) obj;
        return this.a == jpcVar.a && this.b == jpcVar.b && this.c == jpcVar.c && hhd.f(this.d, jpcVar.d);
    }

    public final int hashCode() {
        int iF = th2.f(th2.f(Integer.hashCode(this.a) * 31, 31, this.b), 31, this.c);
        ipc ipcVar = this.d;
        return iF + (ipcVar == null ? 0 : ipcVar.hashCode());
    }

    public final String toString() {
        return "ScrollState(unreadMessages=" + this.a + ", isUnreadButtonVisible=" + this.b + ", isMentionButtonVisible=" + this.c + ", lastReaction=" + this.d + ")";
    }
}
