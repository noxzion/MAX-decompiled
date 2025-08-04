package defpackage;

import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import org.apache.http.HttpHost;

/* loaded from: classes.dex */
public final class ca {
    public final sm6 a;
    public final List b;
    public final List c;
    public final lu7 d;
    public final SocketFactory e;
    public final SSLSocketFactory f;
    public final HostnameVerifier g;
    public final iy1 h;
    public final y76 i;
    public final Proxy j;
    public final ProxySelector k;

    public ca(String str, int i, lu7 lu7Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, iy1 iy1Var, y76 y76Var, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        this.d = lu7Var;
        this.e = socketFactory;
        this.f = sSLSocketFactory;
        this.g = hostnameVerifier;
        this.h = iy1Var;
        this.i = y76Var;
        this.j = proxy;
        this.k = proxySelector;
        u93 u93Var = new u93();
        u93Var.m(sSLSocketFactory != null ? "https" : HttpHost.DEFAULT_SCHEME_NAME);
        u93Var.h(str);
        u93Var.k(i);
        this.a = u93Var.b();
        this.b = nze.w(list);
        this.c = nze.w(list2);
    }

    public final boolean a(ca caVar) {
        return hhd.f(this.d, caVar.d) && hhd.f(this.i, caVar.i) && hhd.f(this.b, caVar.b) && hhd.f(this.c, caVar.c) && hhd.f(this.k, caVar.k) && hhd.f(this.j, caVar.j) && hhd.f(this.f, caVar.f) && hhd.f(this.g, caVar.g) && hhd.f(this.h, caVar.h) && this.a.f == caVar.a.f;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof ca) {
            ca caVar = (ca) obj;
            if (hhd.f(this.a, caVar.a) && a(caVar)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.h) + ((Objects.hashCode(this.g) + ((Objects.hashCode(this.f) + ((Objects.hashCode(this.j) + ((this.k.hashCode() + c3d.f(this.c, c3d.f(this.b, (this.i.hashCode() + ((this.d.hashCode() + me4.d(527, 31, this.a.i)) * 31)) * 31, 31), 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("Address{");
        sm6 sm6Var = this.a;
        sb.append(sm6Var.e);
        sb.append(':');
        sb.append(sm6Var.f);
        sb.append(", ");
        Proxy proxy = this.j;
        if (proxy != null) {
            str = "proxy=" + proxy;
        } else {
            str = "proxySelector=" + this.k;
        }
        return wn6.l(sb, str, "}");
    }
}
