package defpackage;

/* loaded from: classes.dex */
public final class wgb {
    public final int a;
    public final boolean b;

    public wgb(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || wgb.class != obj.getClass()) {
            return false;
        }
        wgb wgbVar = (wgb) obj;
        return this.a == wgbVar.a && this.b == wgbVar.b;
    }

    public final int hashCode() {
        return (this.a * 31) + (this.b ? 1 : 0);
    }
}
