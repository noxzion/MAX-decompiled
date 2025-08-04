package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes.dex */
public final class qgc {
    public final ca a;
    public final Proxy b;
    public final InetSocketAddress c;

    public qgc(ca caVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        this.a = caVar;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof qgc) {
            qgc qgcVar = (qgc) obj;
            if (hhd.f(qgcVar.a, this.a) && hhd.f(qgcVar.b, this.b) && hhd.f(qgcVar.c, this.c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + ((this.a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        return "Route{" + this.c + '}';
    }
}
