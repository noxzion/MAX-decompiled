package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* loaded from: classes.dex */
public final class ce3 implements ed4 {
    @Override // defpackage.ed4
    public final boolean a(SSLSocket sSLSocket) {
        boolean z = be3.d;
        return zd3.b() && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.ed4
    public final jld b(SSLSocket sSLSocket) {
        return new de3();
    }
}
