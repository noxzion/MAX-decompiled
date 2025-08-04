package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* loaded from: classes.dex */
public final class fd4 implements jld {
    public jld a;
    public final ed4 b;

    public fd4(ed4 ed4Var) {
        this.b = ed4Var;
    }

    @Override // defpackage.jld
    public final boolean a(SSLSocket sSLSocket) {
        return this.b.a(sSLSocket);
    }

    @Override // defpackage.jld
    public final boolean b() {
        return true;
    }

    @Override // defpackage.jld
    public final String c(SSLSocket sSLSocket) {
        jld jldVarE = e(sSLSocket);
        if (jldVarE != null) {
            return jldVarE.c(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.jld
    public final void d(SSLSocket sSLSocket, String str, List list) {
        jld jldVarE = e(sSLSocket);
        if (jldVarE != null) {
            jldVarE.d(sSLSocket, str, list);
        }
    }

    public final synchronized jld e(SSLSocket sSLSocket) {
        try {
            if (this.a == null && this.b.a(sSLSocket)) {
                this.a = this.b.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.a;
    }
}
