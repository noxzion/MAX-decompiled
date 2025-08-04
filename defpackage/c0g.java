package defpackage;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;

/* loaded from: classes.dex */
public final class c0g extends hzf {
    public final vde b;
    public final /* synthetic */ int c;
    public final Object d;

    public c0g(int i, vde vdeVar) {
        super(i);
        this.b = vdeVar;
    }

    private final /* bridge */ /* synthetic */ void i(d4b d4bVar, boolean z) {
    }

    private final /* bridge */ /* synthetic */ void j(d4b d4bVar, boolean z) {
    }

    @Override // defpackage.j0g
    public final void a(Status status) {
        this.b.c(new ApiException(status));
    }

    @Override // defpackage.j0g
    public final void b(RuntimeException runtimeException) {
        this.b.c(runtimeException);
    }

    @Override // defpackage.j0g
    public final void c(dzf dzfVar) throws DeadObjectException {
        try {
            h(dzfVar);
        } catch (DeadObjectException e) {
            a(j0g.e(e));
            throw e;
        } catch (RemoteException e2) {
            a(j0g.e(e2));
        } catch (RuntimeException e3) {
            this.b.c(e3);
        }
    }

    @Override // defpackage.j0g
    public final /* bridge */ /* synthetic */ void d(d4b d4bVar, boolean z) {
        int i = this.c;
    }

    @Override // defpackage.hzf
    public final boolean f(dzf dzfVar) {
        switch (this.c) {
            case 0:
                ((pzf) this.d).a.getClass();
                break;
            default:
                pzf pzfVar = (pzf) dzfVar.h.get((ih7) this.d);
                if (pzfVar != null) {
                    pzfVar.a.getClass();
                    break;
                }
                break;
        }
        return true;
    }

    @Override // defpackage.hzf
    public final ib5[] g(dzf dzfVar) {
        switch (this.c) {
            case 0:
                ((pzf) this.d).a.getClass();
                break;
            default:
                pzf pzfVar = (pzf) dzfVar.h.get((ih7) this.d);
                if (pzfVar != null) {
                    pzfVar.a.getClass();
                    break;
                }
                break;
        }
        return null;
    }

    public final void h(dzf dzfVar) {
        switch (this.c) {
            case 0:
                v4b v4bVar = ((pzf) this.d).a;
                ((n8c) ((i6g) v4bVar.c).a).accept(dzfVar.d, this.b);
                ih7 ih7Var = (ih7) ((lt4) ((pzf) this.d).a.b).c;
                if (ih7Var != null) {
                    dzfVar.h.put(ih7Var, (pzf) this.d);
                    break;
                }
                break;
            default:
                pzf pzfVar = (pzf) dzfVar.h.remove((ih7) this.d);
                vde vdeVar = this.b;
                if (pzfVar == null) {
                    vdeVar.d(Boolean.FALSE);
                    break;
                } else {
                    ((n8c) ((i6g) pzfVar.b.a).c).accept(dzfVar.d, vdeVar);
                    lt4 lt4Var = (lt4) pzfVar.a.b;
                    lt4Var.b = null;
                    lt4Var.c = null;
                    break;
                }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c0g(ih7 ih7Var, vde vdeVar) {
        this(4, vdeVar);
        this.c = 1;
        this.d = ih7Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public c0g(pzf pzfVar, vde vdeVar) {
        this(3, vdeVar);
        this.c = 0;
        this.d = pzfVar;
    }
}
