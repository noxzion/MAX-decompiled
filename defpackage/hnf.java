package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class hnf {
    public final byte[] a;
    public final String b;
    public final String c;

    public hnf(String str, String str2, byte[] bArr) {
        this.a = bArr;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hnf)) {
            return false;
        }
        hnf hnfVar = (hnf) obj;
        return hhd.f(this.a, hnfVar.a) && hhd.f(this.b, hnfVar.b) && hhd.f(this.c, hnfVar.c);
    }

    public final int hashCode() {
        byte[] bArr = this.a;
        int iHashCode = (bArr == null ? 0 : Arrays.hashCode(bArr)) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbM = hr1.m("WebAppShareFileInfo(file=", Arrays.toString(this.a), ", fileName=");
        sbM.append(this.b);
        sbM.append(", fileMimeType=");
        return wn6.l(sbM, this.c, ")");
    }
}
