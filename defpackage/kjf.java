package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kjf extends l5e implements i26 {
    public int X;
    public /* synthetic */ Object Y;
    public final /* synthetic */ sjf Z;
    public final /* synthetic */ pjf w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kjf(pjf pjfVar, sjf sjfVar, Continuation continuation) {
        super(2, continuation);
        this.Z = sjfVar;
        this.w0 = pjfVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((kjf) n((yif) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kjf kjfVar = new kjf(this.w0, this.Z, continuation);
        kjfVar.Y = obj;
        return kjfVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        String str;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        pjf pjfVar = this.w0;
        if (i == 0) {
            wx3.H(obj);
            yif yifVar = (yif) this.Y;
            y76 y76Var = fjf.a;
            vjf vjfVar = new vjf(this.Z.a, yifVar.a);
            us0 us0Var = pjfVar.f;
            r57 r57Var = pjfVar.a;
            r57Var.getClass();
            f57 f57Var = new f57("WebAppDownloadFile", r57Var.b(vjf.Companion.serializer(), vjfVar));
            this.Y = "WebAppDownloadFile";
            this.X = 1;
            if (us0Var.o(f57Var, this) == pu3Var) {
                return pu3Var;
            }
            str = "WebAppDownloadFile";
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str2 = (String) this.Y;
            wx3.H(obj);
            str = str2;
        }
        jff jffVar = pjfVar.g;
        if (jffVar != null) {
            tif.a((tif) pjfVar.b.getValue(), str, jffVar.a, jffVar.b, true, 0, null, null, 240);
        }
        return jue.a;
    }
}
