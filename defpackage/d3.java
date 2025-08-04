package defpackage;

import java.util.Random;

/* loaded from: classes.dex */
public abstract class d3 extends kxb {
    @Override // defpackage.kxb
    public final int a(int i) {
        return (k().nextInt() >>> (32 - i)) & ((-i) >> 31);
    }

    @Override // defpackage.kxb
    public final boolean b() {
        return k().nextBoolean();
    }

    @Override // defpackage.kxb
    public final byte[] c(byte[] bArr) {
        k().nextBytes(bArr);
        return bArr;
    }

    @Override // defpackage.kxb
    public final double d() {
        return k().nextDouble();
    }

    @Override // defpackage.kxb
    public final float e() {
        return k().nextFloat();
    }

    @Override // defpackage.kxb
    public final int f() {
        return k().nextInt();
    }

    @Override // defpackage.kxb
    public final int g(int i) {
        return k().nextInt(i);
    }

    @Override // defpackage.kxb
    public final long h() {
        return k().nextLong();
    }

    public abstract Random k();
}
