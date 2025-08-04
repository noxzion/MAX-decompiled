package defpackage;

import java.io.Serializable;

/* loaded from: classes2.dex */
public final class ks8 implements Serializable {
    public final int a;
    public final int b;

    public ks8(int i, int i2) {
        this.a = i;
        this.b = i2;
    }

    public static ks8 a(ws8 ws8Var) {
        int iK = jjd.K(ws8Var);
        if (iK == 0) {
            return null;
        }
        int iV0 = 0;
        int iV02 = 0;
        for (int i = 0; i < iK; i++) {
            String strZ0 = ws8Var.z0();
            strZ0.getClass();
            if (strZ0.equals("views")) {
                iV0 = ws8Var.v0();
            } else if (strZ0.equals("forwards")) {
                iV02 = ws8Var.v0();
            } else {
                ws8Var.z();
            }
        }
        return new ks8(iV0, iV02);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("{views=");
        sb.append(this.a);
        sb.append(", forwards=");
        return wn6.j(sb, this.b, "}");
    }
}
