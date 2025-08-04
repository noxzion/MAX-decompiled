package defpackage;

import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class ee implements ed4 {
    public final String a;

    public ee(String str) {
        this.a = str;
    }

    public static ee c(yze yzeVar) {
        String str;
        yzeVar.I(2);
        int iV = yzeVar.v();
        int i = iV >> 1;
        int iV2 = ((yzeVar.v() >> 3) & 31) | ((iV & 1) << 5);
        if (i == 4 || i == 5 || i == 7) {
            str = "dvhe";
        } else if (i == 8) {
            str = "hev1";
        } else {
            if (i != 9) {
                return null;
            }
            str = "avc3";
        }
        String str2 = iV2 < 10 ? ".0" : ".";
        StringBuilder sb = new StringBuilder(str2.length() + str.length() + 24);
        sb.append(str);
        sb.append(".0");
        sb.append(i);
        sb.append(str2);
        sb.append(iV2);
        return new ee(sb.toString());
    }

    @Override // defpackage.ed4
    public boolean a(SSLSocket sSLSocket) {
        return p0e.Q(sSLSocket.getClass().getName(), this.a + '.', false);
    }

    @Override // defpackage.ed4
    public jld b(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> superclass = cls;
        while (!superclass.getSimpleName().equals("OpenSSLSocketImpl")) {
            superclass = superclass.getSuperclass();
            if (superclass == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new fe(superclass);
    }

    public ee() {
        this.a = "com.google.android.gms.org.conscrypt";
    }
}
