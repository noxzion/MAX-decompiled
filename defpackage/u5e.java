package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class u5e extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ h6e Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5e(h6e h6eVar, Continuation continuation) {
        super(2, continuation);
        this.Z = h6eVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((u5e) n((wve) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        u5e u5eVar = new u5e(this.Z, continuation);
        u5eVar.Y = obj;
        return u5eVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object objY;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            wve wveVar = (wve) this.Y;
            if (wveVar.a()) {
                String str = this.Z.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "No need for uploading due it already finished", null);
                }
                return new tj5(3, wveVar);
            }
            String str2 = this.Z.b;
            fn6 fn6Var2 = udd.e;
            if (fn6Var2 != null && fn6Var2.c()) {
                fn6Var2.d(tn7.X, str2, "Requested upload to server", null);
            }
            h6e h6eVar = this.Z;
            this.X = 1;
            h6eVar.getClass();
            objY = ez3.y(new ck5(ez3.H(new ck5(new d6e(new ck5(new d6e(new d6e(new tj5(3, wveVar), h6eVar, 0), h6eVar, 1), new tg9(2, h6eVar, h6e.class, "putInRepository", "putInRepository(Lone/me/sdk/transfer/domain/Upload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 14), 5), h6eVar, 2), new tg9(2, h6eVar, h6e.class, "putInRepository", "putInRepository(Lone/me/sdk/transfer/domain/Upload;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, 15), 5), new kbb(2, h6eVar, h6e.class, "uploadFile", "uploadFile(Lone/me/sdk/transfer/domain/Upload;)Lkotlinx/coroutines/flow/Flow;", 4, 19)), new g6e(h6eVar, null), 5), new vg0(27));
            if (objY == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objY = obj;
        }
        return (pj5) objY;
    }
}
