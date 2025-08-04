package defpackage;

/* loaded from: classes2.dex */
public final class wbb extends ncb {
    public final int a;
    public final v0a b;
    public final u0a c;
    public final s0a o;

    public wbb(int i) {
        v0a v0aVar = v0a.c;
        u0a u0aVar = u0a.a;
        s0a s0aVar = s0a.o;
        this.a = i;
        this.b = v0aVar;
        this.c = u0aVar;
        this.o = s0aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wbb)) {
            return false;
        }
        wbb wbbVar = (wbb) obj;
        return this.a == wbbVar.a && this.b == wbbVar.b && this.c == wbbVar.c && this.o == wbbVar.o;
    }

    @Override // defpackage.pg7
    public final long getItemId() {
        return 2;
    }

    public final int hashCode() {
        return this.o.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (Integer.hashCode(this.a) * 31)) * 31)) * 31);
    }

    @Override // defpackage.pg7
    public final int l() {
        return 2;
    }

    public final String toString() {
        return "MainButtonAction(title=" + this.a + ", size=" + this.b + ", mode=" + this.c + ", appearance=" + this.o + ")";
    }
}
