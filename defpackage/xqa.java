package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xqa extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ flb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xqa(flb flbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = flbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        xqa xqaVar = (xqa) n((sra) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        xqaVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        xqa xqaVar = new xqa(this.Y, continuation);
        xqaVar.X = obj;
        return xqaVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        sra sraVar = (sra) this.X;
        flb flbVar = this.Y;
        if (sraVar == null) {
            flbVar.setVisibility(8);
        } else {
            flbVar.setVisibility(0);
            CharSequence charSequenceA = sraVar.a.a(flbVar.getContext());
            if (charSequenceA == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            flbVar.setTitle(charSequenceA);
            mge mgeVar = sraVar.b;
            flbVar.setBody(mgeVar != null ? mgeVar.a(flbVar.getContext()) : null);
            flbVar.a(sraVar.c, sraVar.e);
            flbVar.setCounter(sraVar.d);
        }
        return jue.a;
    }
}
