package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final /* synthetic */ class hr2 implements rj5, u26 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ hr2(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    @Override // defpackage.rj5
    public final Object a(Object obj, Continuation continuation) {
        switch (this.a) {
            case 0:
                Object objA = ((rj5) this.b).a((hq2) obj, continuation);
                if (objA != pu3.a) {
                    break;
                }
                break;
            default:
                Object objO = ((a5b) ((d5b) this.b)).a.o((wve) obj, continuation);
                if (objO != pu3.a) {
                    break;
                }
                break;
        }
        return jue.a;
    }

    public final boolean equals(Object obj) {
        switch (this.a) {
            case 0:
                if ((obj instanceof rj5) && (obj instanceof u26)) {
                    break;
                }
                break;
            default:
                if ((obj instanceof rj5) && (obj instanceof u26)) {
                    break;
                }
                break;
        }
        return hhd.f(getFunctionDelegate(), ((u26) obj).getFunctionDelegate());
    }

    @Override // defpackage.u26
    public final n26 getFunctionDelegate() {
        switch (this.a) {
            case 0:
                return new x26(2, 0, rj5.class, (rj5) this.b, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
            default:
                return new x26(2, 0, d5b.class, (d5b) this.b, "send", "send(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;");
        }
    }

    public final int hashCode() {
        switch (this.a) {
        }
        return getFunctionDelegate().hashCode();
    }
}
