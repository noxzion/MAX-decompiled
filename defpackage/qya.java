package defpackage;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class qya extends l5e implements i26 {
    public Long X;
    public int Y;
    public final /* synthetic */ sya Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qya(sya syaVar, Continuation continuation) {
        super(2, continuation);
        this.Z = syaVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((qya) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new qya(this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Long l;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        jue jueVar = jue.a;
        sya syaVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            ua9 ua9VarN = ((nb9) syaVar.a).n();
            if (ua9VarN == null) {
                return jueVar;
            }
            Object obj2 = ua9VarN.c.get("MediaMetadata.Extra.MESSAGE_ID");
            Long l2 = obj2 instanceof Long ? (Long) obj2 : null;
            o20 o20Var = qr4.b;
            grd grdVar = syaVar.e;
            if (l2 == null) {
                grdVar.m(null, new x40(null, 0.0f, o20Var));
                return jueVar;
            }
            AtomicReference atomicReference = syaVar.h;
            long jLongValue = l2.longValue();
            va9 va9Var = syaVar.a;
            atomicReference.set(new bt0(jLongValue, ((nb9) va9Var).y));
            if (!((nb9) va9Var).y) {
                if (!va9Var.b()) {
                    nb9 nb9Var = (nb9) va9Var;
                    if (nb9Var.x) {
                        o20Var = om3.a;
                    } else {
                        boolean z = nb9Var.w;
                        m54 m54Var = m54.b;
                        if (z || nb9Var.v != 1) {
                            o20Var = m54Var;
                        }
                    }
                }
                grdVar.m(null, new x40(l2, ((Number) ((nb9) va9Var).H.a.getValue()).floatValue(), o20Var));
                return jueVar;
            }
            this.X = l2;
            this.Y = 1;
            if (ek8.q(300L, this) == pu3Var) {
                return pu3Var;
            }
            l = l2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            l = this.X;
            wx3.H(obj);
        }
        if (((bt0) syaVar.h.get()).b) {
            long j = ((bt0) syaVar.h.get()).a;
            if (l != null && j == l.longValue()) {
                syaVar.e.m(null, new x40(l, ((Number) ((nb9) syaVar.a).H.a.getValue()).floatValue(), zl3.a));
            }
        }
        return jueVar;
    }
}
