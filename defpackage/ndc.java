package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final /* synthetic */ class ndc implements u16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ udc b;
    public final /* synthetic */ String c;

    public /* synthetic */ ndc(udc udcVar, String str, int i) {
        this.a = i;
        this.b = udcVar;
        this.c = str;
    }

    @Override // defpackage.u16
    public final Object invoke(Object obj) {
        Continuation continuation = (Continuation) obj;
        switch (this.a) {
            case 0:
                udc udcVar = this.b;
                udcVar.getClass();
                return udc.b(udcVar, this.c, continuation);
            default:
                udc udcVar2 = this.b;
                udcVar2.getClass();
                return udc.a(udcVar2, this.c, continuation);
        }
    }
}
