package defpackage;

/* loaded from: classes.dex */
public final class kuc {
    public final byte[] a;
    public int b;
    public int c;
    public boolean d;
    public final boolean e;
    public kuc f;
    public kuc g;

    public kuc() {
        this.a = new byte[8192];
        this.e = true;
        this.d = false;
    }

    public final kuc a() {
        kuc kucVar = this.f;
        kuc kucVar2 = kucVar != this ? kucVar : null;
        kuc kucVar3 = this.g;
        kucVar3.f = kucVar;
        this.f.g = kucVar3;
        this.f = null;
        this.g = null;
        return kucVar2;
    }

    public final void b(kuc kucVar) {
        kucVar.g = this;
        kucVar.f = this.f;
        this.f.g = kucVar;
        this.f = kucVar;
    }

    public final kuc c() {
        this.d = true;
        return new kuc(this.a, this.b, this.c, true, false);
    }

    public final void d(kuc kucVar, int i) {
        if (!kucVar.e) {
            throw new IllegalStateException("only owner can write".toString());
        }
        int i2 = kucVar.c;
        int i3 = i2 + i;
        byte[] bArr = kucVar.a;
        if (i3 > 8192) {
            if (kucVar.d) {
                throw new IllegalArgumentException();
            }
            int i4 = kucVar.b;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            cs.S(bArr, i4, bArr, i2);
            kucVar.c -= kucVar.b;
            kucVar.b = 0;
        }
        int i5 = kucVar.c;
        int i6 = this.b;
        System.arraycopy(this.a, i6, bArr, i5, (i6 + i) - i6);
        kucVar.c += i;
        this.b += i;
    }

    public kuc(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.a = bArr;
        this.b = i;
        this.c = i2;
        this.d = z;
        this.e = z2;
    }
}
