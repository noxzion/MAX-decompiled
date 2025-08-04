package defpackage;

import kotlin.coroutines.Continuation;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes.dex */
public final class wd2 extends l5e implements m26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Throwable Y;
    public /* synthetic */ long Z;
    public final /* synthetic */ Object w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ wd2(Object obj, Continuation continuation, int i) {
        super(4, continuation);
        this.X = i;
        this.w0 = obj;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        Throwable th = (Throwable) obj2;
        Number number = (Number) obj3;
        switch (this.X) {
            case 0:
                long jLongValue = number.longValue();
                wd2 wd2Var = new wd2((zd2) this.w0, (Continuation) obj4, 0);
                wd2Var.Y = th;
                wd2Var.Z = jLongValue;
                return wd2Var.o(jue.a);
            default:
                long jLongValue2 = number.longValue();
                wd2 wd2Var2 = new wd2((c4f) this.w0, (Continuation) obj4, 1);
                wd2Var2.Y = th;
                wd2Var2.Z = jLongValue2;
                return wd2Var2.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        boolean z2;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                Throwable th = this.Y;
                long j = this.Z;
                boolean z3 = th instanceof TamErrorException;
                zd2 zd2Var = (zd2) this.w0;
                if (z3 && iu7.F(((TamErrorException) th).a.b) && j <= 2) {
                    udd.s((String) zd2Var.e, "request failed with " + th + ". Retrying", null);
                    z = true;
                } else {
                    udd.s((String) zd2Var.e, "request failed with " + th + ". Couldn't recover", null);
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                wx3.H(obj);
                Throwable th2 = this.Y;
                long j2 = this.Z;
                boolean z4 = th2 instanceof TamErrorException;
                c4f c4fVar = (c4f) this.w0;
                if (z4 && iu7.F(((TamErrorException) th2).a.b) && j2 <= 2) {
                    udd.s(c4fVar.g, "Fetch video. Request failed with " + th2 + ". Retrying", null);
                    z2 = true;
                } else {
                    udd.s(c4fVar.g, "Fetch video. Request failed with " + th2 + ". Couldn't recover", null);
                    z2 = false;
                }
                return Boolean.valueOf(z2);
        }
    }
}
