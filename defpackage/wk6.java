package defpackage;

import java.io.IOException;
import java.net.SocketTimeoutException;

/* loaded from: classes.dex */
public final class wk6 extends rde {
    public final /* synthetic */ int e = 1;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk6(String str, long j, k1c k1cVar) {
        super(str, true);
        this.f = j;
        this.g = k1cVar;
    }

    @Override // defpackage.rde
    public final long a() throws IOException {
        gl6 gl6Var;
        boolean z;
        ppf ppfVar;
        switch (this.e) {
            case 0:
                synchronized (((gl6) this.g)) {
                    gl6Var = (gl6) this.g;
                    long j = gl6Var.C0;
                    long j2 = gl6Var.B0;
                    if (j < j2) {
                        z = true;
                    } else {
                        gl6Var.B0 = j2 + 1;
                        z = false;
                    }
                }
                if (z) {
                    gl6Var.a(2, 2, null);
                    return -1L;
                }
                try {
                    gl6Var.N0.n(1, 0, false);
                } catch (IOException e) {
                    gl6Var.a(2, 2, e);
                }
                return this.f;
            default:
                k1c k1cVar = (k1c) this.g;
                synchronized (k1cVar) {
                    try {
                        if (!k1cVar.o && (ppfVar = k1cVar.e) != null) {
                            int i = k1cVar.q ? k1cVar.p : -1;
                            k1cVar.p++;
                            k1cVar.q = true;
                            if (i != -1) {
                                StringBuilder sb = new StringBuilder("sent ping but didn't receive pong within ");
                                sb.append(k1cVar.u);
                                sb.append("ms (after ");
                                k1cVar.c(new SocketTimeoutException(wn6.j(sb, i - 1, " successful ping/pongs)")));
                            } else {
                                try {
                                    ppfVar.a(9, uu0.o);
                                } catch (IOException e2) {
                                    k1cVar.c(e2);
                                }
                            }
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return this.f;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wk6(String str, gl6 gl6Var, long j) {
        super(str, true);
        this.g = gl6Var;
        this.f = j;
    }
}
