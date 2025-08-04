package defpackage;

import java.util.Arrays;

/* loaded from: classes.dex */
public final class o4g extends j4g {
    public final byte[] e;

    public o4g(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.e = bArr;
    }

    @Override // defpackage.j4g
    public final byte[] L0() {
        return this.e;
    }
}
