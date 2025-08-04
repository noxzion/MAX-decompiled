package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes.dex */
public final class id extends kxa {
    public static final boolean d = oa2.E();
    public final ArrayList c;

    public id() {
        ArrayList arrayListX = cs.X(new jld[]{oa2.E() ? new jd() : null, new fd4(fe.f), new fd4(de3.a), new fd4(lq0.a)});
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListX.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((jld) next).b()) {
                arrayList.add(next);
            }
        }
        this.c = arrayList;
    }

    @Override // defpackage.kxa
    public final n06 b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        kd kdVar = x509TrustManagerExtensions != null ? new kd(x509TrustManager, x509TrustManagerExtensions) : null;
        return kdVar != null ? kdVar : super.b(x509TrustManager);
    }

    @Override // defpackage.kxa
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object next;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((jld) next).a(sSLSocket)) {
                    break;
                }
            }
        }
        jld jldVar = (jld) next;
        if (jldVar != null) {
            jldVar.d(sSLSocket, str, list);
        }
    }

    @Override // defpackage.kxa
    public final String f(SSLSocket sSLSocket) {
        Object next;
        Iterator it = this.c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((jld) next).a(sSLSocket)) {
                break;
            }
        }
        jld jldVar = (jld) next;
        if (jldVar != null) {
            return jldVar.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.kxa
    public final boolean h(String str) {
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
