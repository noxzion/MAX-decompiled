package defpackage;

import java.util.Objects;
import java.util.concurrent.TimeUnit;
import one.me.sdk.transfer.exceptions.HttpErrorException;
import one.me.sdk.transfer.exceptions.HttpUrlExpiredException;

/* loaded from: classes2.dex */
public final /* synthetic */ class ice implements j26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ lce b;
    public final /* synthetic */ int c;

    public /* synthetic */ ice(lce lceVar) {
        this.a = 4;
        this.b = lceVar;
        this.c = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.j26
    /* renamed from: apply */
    public final Object mo45apply(Object obj) {
        int i = 0;
        int i2 = 2;
        int i3 = 3;
        switch (this.a) {
            case 0:
                an5 an5Var = (an5) obj;
                lce lceVar = this.b;
                lceVar.getClass();
                ice iceVar = new ice(lceVar, this.c, 1);
                an5Var.getClass();
                int i4 = an5.a;
                fja.D(i4, "maxConcurrency");
                fja.D(i4, "bufferSize");
                if (!(an5Var instanceof dlc)) {
                    return new nn5(an5Var, iceVar, i4, i4);
                }
                Object obj2 = ((dlc) an5Var).get();
                return obj2 == null ? jn5.b : new do5(obj2, iceVar);
            case 1:
                Throwable th = (Throwable) obj;
                lce lceVar2 = this.b;
                lceVar2.getClass();
                if (lce.d(th) && !lce.a(((h3d) ((f3d) lceVar2.a.getValue())).h)) {
                    udd.q("lce", "retryWhenCommonError: no connection, await for connection available");
                    return new yn5(new kn5(i2, new kt9(lceVar2.b(), new kce(i), z3d.j, z3d.i)));
                }
                if (!lce.c(th)) {
                    int i5 = an5.a;
                    Objects.requireNonNull(th, "throwable is null");
                    return new kn5(i, new b36(th));
                }
                long j = this.c;
                TimeUnit timeUnit = TimeUnit.SECONDS;
                int i6 = an5.a;
                qmc qmcVarA = cnc.a();
                Objects.requireNonNull(timeUnit, "unit is null");
                Objects.requireNonNull(qmcVarA, "scheduler is null");
                return new mo5(Math.max(0L, j), timeUnit, qmcVarA);
            case 2:
                lce lceVar3 = this.b;
                lceVar3.getClass();
                return ((ms9) obj).h(new ice(lceVar3, this.c, i3));
            case 3:
                Throwable th2 = (Throwable) obj;
                lce lceVar4 = this.b;
                lceVar4.getClass();
                if (lce.d(th2) && !lce.a(((h3d) ((f3d) lceVar4.a.getValue())).h)) {
                    udd.q("lce", "retryWhenCommonErrorObs: no connection, await for connection available");
                    return new kt9(lceVar4.b(), new kce(i2), z3d.j, z3d.i);
                }
                if (!lce.c(th2)) {
                    return ms9.g(th2);
                }
                udd.o("lce", "retryWhenCommonErrorObs: common error", th2);
                return ms9.u(this.c, TimeUnit.SECONDS, cnc.a());
            default:
                Throwable th3 = (Throwable) obj;
                if (!(th3 instanceof HttpErrorException)) {
                    return ms9.g(th3);
                }
                if (th3 instanceof HttpUrlExpiredException) {
                    udd.s("nce", "retryWhenTamHttpError: skipped retry on TamHttpUrlExpiredException", null);
                    return ms9.g(th3);
                }
                HttpErrorException httpErrorException = (HttpErrorException) th3;
                if (pa2.v(httpErrorException.a)) {
                    udd.s("nce", "retryWhenTamHttpError: critical upload error=" + httpErrorException, null);
                    return ms9.g(th3);
                }
                lce lceVar5 = this.b;
                if (lce.a(((h3d) ((f3d) lceVar5.a.getValue())).h)) {
                    udd.s("nce", "retryWhenTamHttpError: http error", httpErrorException);
                    return ms9.u(this.c, TimeUnit.SECONDS, cnc.a());
                }
                udd.q("nce", "retryWhenTamHttpError: no connection, await for connection available");
                return new kt9(lceVar5.b(), new kce(i3), z3d.j, z3d.i);
        }
    }

    public /* synthetic */ ice(lce lceVar, int i, int i2) {
        this.a = i2;
        this.b = lceVar;
        this.c = i;
    }
}
