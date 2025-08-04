package defpackage;

/* loaded from: classes.dex */
public final class bg1 {
    public final za6 a;
    public final za6 b;
    public final za6 c;
    public final za6 d;
    public final za6 e;
    public final za6 f;

    public bg1(int i, int i2, int i3, int i4, int i5, int i6) {
        za6 za6Var = new za6(Integer.valueOf(i));
        za6 za6Var2 = new za6(Integer.valueOf(i2));
        za6 za6Var3 = new za6(Integer.valueOf(i3));
        za6 za6Var4 = new za6(Integer.valueOf(i4));
        za6 za6Var5 = new za6(Integer.valueOf(i5));
        za6 za6Var6 = new za6(Integer.valueOf(i6));
        this.a = za6Var;
        this.b = za6Var2;
        this.c = za6Var3;
        this.d = za6Var4;
        this.e = za6Var5;
        this.f = za6Var6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bg1)) {
            return false;
        }
        bg1 bg1Var = (bg1) obj;
        return hhd.f(this.a, bg1Var.a) && hhd.f(this.b, bg1Var.b) && hhd.f(this.c, bg1Var.c) && hhd.f(this.d, bg1Var.d) && hhd.f(this.e, bg1Var.e) && hhd.f(this.f, bg1Var.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "SoundConfig(end=" + this.a + ", ringtone=" + this.b + ", beep=" + this.c + ", connecting=" + this.d + ", connected=" + this.e + ", busy=" + this.f + ")";
    }
}
