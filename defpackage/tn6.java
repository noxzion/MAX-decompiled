package defpackage;

/* loaded from: classes.dex */
public final class tn6 {
    public final Object a;
    public int b;
    public final boolean c;
    public final hs0 d;
    public byte[] e;
    public char[] f;
    public char[] g;
    public char[] h;

    public tn6(hs0 hs0Var, Object obj, boolean z) {
        this.d = hs0Var;
        this.a = obj;
        this.c = z;
    }

    public final void a(byte[] bArr) {
        if (bArr != null) {
            byte[] bArr2 = this.e;
            if (bArr != bArr2 && bArr.length < bArr2.length) {
                throw new IllegalArgumentException("Trying to release buffer smaller than original");
            }
            this.e = null;
            this.d.a.set(0, bArr);
        }
    }
}
