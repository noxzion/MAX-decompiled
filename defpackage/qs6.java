package defpackage;

import java.util.Arrays;

/* loaded from: classes2.dex */
public final class qs6 extends n1 implements uze {
    public final byte a;
    public final byte[] b;

    public qs6(byte b, byte[] bArr) {
        this.a = b;
        this.b = bArr;
    }

    @Override // defpackage.uze
    public final String a() {
        StringBuilder sb = new StringBuilder("[");
        sb.append(Byte.toString(this.a));
        sb.append(",\"");
        for (byte b : this.b) {
            sb.append(Integer.toString(b, 16));
        }
        sb.append("\"]");
        return sb.toString();
    }

    @Override // defpackage.uze
    public final int e() {
        return 9;
    }

    @Override // defpackage.uze
    public final boolean equals(Object obj) {
        if (obj == this) {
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
        if (iE != 9) {
            return false;
        }
        qs6 qs6VarN = uzeVar.n();
        return this.a == qs6VarN.a && Arrays.equals(this.b, qs6VarN.b);
    }

    public final int hashCode() {
        int i = this.a + 31;
        for (byte b : this.b) {
            i = (i * 31) + b;
        }
        return i;
    }

    @Override // defpackage.n1, defpackage.uze
    public final qs6 n() {
        return this;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        sb.append(Byte.toString(this.a));
        sb.append(",0x");
        for (byte b : this.b) {
            sb.append(Integer.toString(b, 16));
        }
        sb.append(")");
        return sb.toString();
    }

    @Override // defpackage.n1
    /* renamed from: u */
    public final qs6 n() {
        return this;
    }
}
