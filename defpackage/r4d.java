package defpackage;

import android.graphics.RectF;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r4d extends l5e implements i26 {
    public final /* synthetic */ RectF X;
    public final /* synthetic */ v4d Y;
    public final /* synthetic */ String Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r4d(RectF rectF, v4d v4dVar, String str, Continuation continuation) {
        super(2, continuation);
        this.X = rectF;
        this.Y = v4dVar;
        this.Z = str;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        r4d r4dVar = (r4d) n((ou3) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        r4dVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new r4d(this.X, this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        d10 d10VarG = xs7.g(this.X);
        v4d v4dVar = this.Y;
        v4dVar.I0.set(((gy9) ((pk) v4dVar.y0.getValue())).G(this.Z, d10VarG));
        taf.o(v4dVar.B0, new t8d(new hge(zaa.q), new Integer(phc.m)));
        return jue.a;
    }
}
