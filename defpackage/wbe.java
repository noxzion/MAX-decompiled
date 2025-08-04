package defpackage;

import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class wbe implements qce {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ wbe(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        switch (this.a) {
            case 0:
                nhd nhdVar = (nhd) this.b;
                if (!((ihd) nhdVar).h()) {
                    ((ihd) nhdVar).a(lbeVar);
                    break;
                }
                break;
            default:
                yv1 yv1Var = (yv1) this.b;
                if (yv1Var.isActive()) {
                    yv1Var.resumeWith(lbeVar);
                    break;
                }
                break;
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        switch (this.a) {
            case 0:
                nhd nhdVar = (nhd) this.b;
                if (!((ihd) nhdVar).h()) {
                    ((ihd) nhdVar).onError(new TamErrorException(uaeVar));
                    break;
                }
                break;
            default:
                yv1 yv1Var = (yv1) this.b;
                if (yv1Var.isActive()) {
                    yv1Var.resumeWith(new kcc(new TamErrorException(uaeVar)));
                    break;
                }
                break;
        }
    }
}
