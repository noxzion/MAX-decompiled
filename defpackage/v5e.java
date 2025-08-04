package defpackage;

import kotlin.coroutines.Continuation;
import one.me.sdk.transfer.exceptions.HttpUrlExpiredException;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class v5e extends l5e implements m26 {
    public final /* synthetic */ int X;
    public /* synthetic */ Throwable Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v5e(Object obj, Continuation continuation, int i) {
        super(4, continuation);
        this.X = i;
        this.Z = obj;
    }

    @Override // defpackage.m26
    public final Object h(Object obj, Object obj2, Object obj3, Object obj4) {
        int i = this.X;
        Throwable th = (Throwable) obj2;
        ((Number) obj3).longValue();
        Continuation continuation = (Continuation) obj4;
        switch (i) {
            case 0:
                v5e v5eVar = new v5e((h6e) this.Z, continuation, 0);
                v5eVar.Y = th;
                return v5eVar.o(jue.a);
            default:
                v5e v5eVar2 = new v5e((n6e) this.Z, continuation, 1);
                v5eVar2.Y = th;
                return v5eVar2.o(jue.a);
        }
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        boolean z;
        switch (this.X) {
            case 0:
                wx3.H(obj);
                if (this.Y instanceof HttpUrlExpiredException) {
                    String str = ((h6e) this.Z).b;
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.Z, str, "Got error about expired URL, retry upload", null);
                    }
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                wx3.H(obj);
                Throwable th = this.Y;
                ((n6e) this.Z).getClass();
                return Boolean.valueOf((th instanceof TamErrorException) && "invalid.token".equals(((TamErrorException) th).a.b));
        }
    }
}
