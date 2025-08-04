package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class cbd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ flb Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cbd(flb flbVar, Continuation continuation) {
        super(2, continuation);
        this.Y = flbVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        cbd cbdVar = (cbd) n((wad) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        cbdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        cbd cbdVar = new cbd(this.Y, continuation);
        cbdVar.X = obj;
        return cbdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wad wadVar = (wad) this.X;
        flb flbVar = this.Y;
        if (wadVar == null) {
            flbVar.setVisibility(8);
        } else {
            flbVar.setVisibility(0);
            CharSequence charSequenceA = wadVar.a.a(flbVar.getContext());
            if (charSequenceA == null) {
                throw new IllegalArgumentException("Required value was null.".toString());
            }
            flbVar.setTitle(charSequenceA);
            mge mgeVar = wadVar.b;
            flbVar.setBody(mgeVar != null ? mgeVar.a(flbVar.getContext()) : null);
            flbVar.a(wadVar.c, null);
            flbVar.setCounter(wadVar.d);
        }
        return jue.a;
    }
}
