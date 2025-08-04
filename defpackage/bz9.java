package defpackage;

import android.net.Uri;
import kotlin.NoWhenBranchMatchedException;

/* loaded from: classes2.dex */
public final class bz9 {
    public static final vb0 a = new vb0();
    public static final wb0 b = new wb0();

    public static ii0 a(gz9 gz9Var) {
        if (gz9Var instanceof dz9) {
            return a;
        }
        if (gz9Var instanceof fz9) {
            return b;
        }
        if (gz9Var.equals(ez9.a)) {
            return null;
        }
        throw new NoWhenBranchMatchedException();
    }

    public static tr6 b(String str, gz9 gz9Var, int i) {
        if ((i & 2) != 0) {
            gz9Var = dz9.a;
        }
        Uri uriD = ez3.d(str);
        if (uriD == null) {
            uriD = Uri.EMPTY;
        }
        ur6 ur6VarD = ur6.d(uriD);
        ur6VarD.g = rr6.b;
        ur6VarD.l = a(gz9Var);
        ur6VarD.k = u3b.c;
        return ur6VarD.a();
    }
}
