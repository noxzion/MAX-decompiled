package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wge extends l5e implements i26 {
    public /* synthetic */ float X;
    public final /* synthetic */ yge Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wge(yge ygeVar, Continuation continuation) {
        super(2, continuation);
        this.Y = ygeVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        wge wgeVar = (wge) n(Float.valueOf(((Number) obj).floatValue()), (Continuation) obj2);
        jue jueVar = jue.a;
        wgeVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        wge wgeVar = new wge(this.Y, continuation);
        wgeVar.X = ((Number) obj).floatValue();
        return wgeVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        float f = this.X;
        yge ygeVar = this.Y;
        ygeVar.b.setTextSize(0, ygeVar.o + f);
        return jue.a;
    }
}
