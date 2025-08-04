package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.net.MalformedURLException;
import java.net.URL;

/* loaded from: classes.dex */
public final class lx1 implements qre {
    public final mod a;
    public final ConnectivityManager b;
    public final Context c;
    public final URL d;
    public final eye e;
    public final eye f;
    public final int g;

    public lx1(Context context, eye eyeVar, eye eyeVar2) {
        x57 x57Var = new x57();
        gf6.b.i(x57Var);
        x57Var.d = true;
        this.a = new mod(19, x57Var);
        this.c = context;
        this.b = (ConnectivityManager) context.getSystemService("connectivity");
        this.d = b(zu0.c);
        this.e = eyeVar2;
        this.f = eyeVar;
        this.g = 130000;
    }

    public static URL b(String str) {
        try {
            return new URL(str);
        } catch (MalformedURLException e) {
            throw new IllegalArgumentException(rf0.h("Invalid url: ", str), e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0107  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final defpackage.i90 a(defpackage.i90 r7) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lx1.a(i90):i90");
    }
}
