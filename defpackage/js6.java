package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class js6 extends m1 implements is6 {
    @Override // defpackage.uze
    public final int e() {
        return 6;
    }

    @Override // defpackage.uze
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uze)) {
            return false;
        }
        uze uzeVar = (uze) obj;
        int iE = ((n1) uzeVar).e();
        if (iE == 0) {
            throw null;
        }
        if (iE != 6) {
            return false;
        }
        boolean z = uzeVar instanceof js6;
        byte[] bArr = this.a;
        if (z) {
            return Arrays.equals(bArr, ((js6) uzeVar).a);
        }
        byte[] bArr2 = ((m1) uzeVar.o()).a;
        return Arrays.equals(bArr, Arrays.copyOf(bArr2, bArr2.length));
    }

    public final int hashCode() {
        return Arrays.hashCode(this.a);
    }

    @Override // defpackage.n1, defpackage.uze
    public final is6 o() {
        return this;
    }

    @Override // defpackage.n1
    /* renamed from: s */
    public final is6 o() {
        return this;
    }
}
