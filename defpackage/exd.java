package defpackage;

import java.util.concurrent.Callable;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class exd extends l5e implements i26 {
    public int X;
    public final /* synthetic */ gxd Y;
    public final /* synthetic */ Long Z;
    public final /* synthetic */ Long w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public exd(gxd gxdVar, Long l, Long l2, Continuation continuation) {
        super(2, continuation);
        this.Y = gxdVar;
        this.Z = l;
        this.w0 = l2;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((exd) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new exd(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            k77[] k77VarArr = gxd.F0;
            l95 l95Var = (l95) this.Y.o.getValue();
            Long l = this.Z;
            final long jLongValue = l.longValue();
            Long l2 = this.w0;
            final long jLongValue2 = l2.longValue();
            l95Var.getClass();
            udd.p("l95", "setFavoriteStickerSetMoved: stickerSetId=%d, targetPositionStickerId=%d", l, l2);
            w63 w63Var = new w63(l95Var.b(), 2, new i95(jLongValue, jLongValue2, 0));
            final w95 w95Var = (w95) l95Var.Y.getValue();
            w95Var.getClass();
            j73 j73VarF = new w63(w63Var, 0, new w63(new jhd(new q3e() { // from class: t95
                @Override // defpackage.q3e
                public final Object get() {
                    final w95 w95Var2 = w95Var;
                    w95Var2.getClass();
                    final long j = jLongValue;
                    final long j2 = jLongValue2;
                    return w95Var2.a(new Callable() { // from class: v95
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            gy9 gy9Var = (gy9) w95Var2.a;
                            return Long.valueOf(sce.d(gy9Var.A(), new ot(((j2b) gy9Var.z()).a.n(), 5, j, j2, -1), false, 0, 12));
                        }
                    });
                }
            }, 0).h(new mb1(13, qt.class)), 2, new g95(15)).k(w95Var.d)).g(new g95(3)).f(new j6() { // from class: j95
                @Override // defpackage.j6
                public final void run() {
                    udd.p("l95", "setFavoriteStickerSetMoved: success move stickerSetId=%d, to position of stickerSetId=%d", Long.valueOf(jLongValue), Long.valueOf(jLongValue2));
                }
            });
            this.X = 1;
            if (e07.c(j73VarF, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
