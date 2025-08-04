package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import java.util.Map;

/* loaded from: classes.dex */
public final class d0g extends hzf {
    public final ms6 b;
    public final vde c;
    public final hk9 d;

    public d0g(int i, ms6 ms6Var, vde vdeVar, hk9 hk9Var) {
        super(i);
        this.c = vdeVar;
        this.b = ms6Var;
        this.d = hk9Var;
        if (i == 2 && ms6Var.a) {
            throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
        }
    }

    @Override // defpackage.j0g
    public final void a(Status status) {
        this.d.getClass();
        this.c.c(e07.s(status));
    }

    @Override // defpackage.j0g
    public final void b(RuntimeException runtimeException) {
        this.c.c(runtimeException);
    }

    @Override // defpackage.j0g
    public final void c(dzf dzfVar) throws DeadObjectException {
        vde vdeVar = this.c;
        try {
            this.b.g(dzfVar.d, vdeVar);
        } catch (DeadObjectException e) {
            throw e;
        } catch (RemoteException e2) {
            a(j0g.e(e2));
        } catch (RuntimeException e3) {
            vdeVar.c(e3);
        }
    }

    @Override // defpackage.j0g
    public final void d(d4b d4bVar, boolean z) {
        Boolean boolValueOf = Boolean.valueOf(z);
        Map map = (Map) d4bVar.c;
        vde vdeVar = this.c;
        map.put(vdeVar, boolValueOf);
        vdeVar.a.i(new j1c(d4bVar, vdeVar, false, 14));
    }

    @Override // defpackage.hzf
    public final boolean f(dzf dzfVar) {
        return this.b.a;
    }

    @Override // defpackage.hzf
    public final ib5[] g(dzf dzfVar) {
        return (ib5[]) this.b.c;
    }
}
