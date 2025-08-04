package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes.dex */
public final class xzf extends j0g {
    public final n4g b;

    public xzf(n4g n4gVar) {
        super(1);
        this.b = n4gVar;
    }

    @Override // defpackage.j0g
    public final void a(Status status) {
        try {
            this.b.d0(status);
        } catch (IllegalStateException unused) {
        }
    }

    @Override // defpackage.j0g
    public final void b(RuntimeException runtimeException) {
        try {
            this.b.d0(new Status(10, me4.i(runtimeException.getClass().getSimpleName(), ": ", runtimeException.getLocalizedMessage()), null, null));
        } catch (IllegalStateException unused) {
        }
    }

    @Override // defpackage.j0g
    public final void c(dzf dzfVar) throws DeadObjectException {
        try {
            n4g n4gVar = this.b;
            ok okVar = dzfVar.d;
            n4gVar.getClass();
            try {
                n4gVar.c0(okVar);
            } catch (DeadObjectException e) {
                n4gVar.d0(new Status(8, e.getLocalizedMessage(), null, null));
                throw e;
            } catch (RemoteException e2) {
                n4gVar.d0(new Status(8, e2.getLocalizedMessage(), null, null));
            }
        } catch (RuntimeException e3) {
            b(e3);
        }
    }

    @Override // defpackage.j0g
    public final void d(d4b d4bVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) d4bVar.b;
        n4g n4gVar = this.b;
        map.put(n4gVar, boolValueOf);
        n4gVar.X(new yyf(d4bVar, n4gVar));
    }
}
