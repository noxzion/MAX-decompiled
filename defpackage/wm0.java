package defpackage;

import android.net.Uri;

/* loaded from: classes.dex */
public interface wm0 {
    ch7 c(Uri uri);

    default ch7 h(z78 z78Var) {
        byte[] bArr = z78Var.k;
        if (bArr != null) {
            return n(bArr);
        }
        Uri uri = z78Var.m;
        if (uri != null) {
            return c(uri);
        }
        return null;
    }

    ch7 n(byte[] bArr);
}
