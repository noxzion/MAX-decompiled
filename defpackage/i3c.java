package defpackage;

import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class i3c extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ y3c Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i3c(y3c y3cVar, Continuation continuation) {
        super(2, continuation);
        this.Y = y3cVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        i3c i3cVar = (i3c) n((p3c) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        i3cVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        i3c i3cVar = new i3c(this.Y, continuation);
        i3cVar.X = obj;
        return i3cVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object value;
        grd grdVar;
        Object value2;
        grd grdVar2;
        Object value3;
        wx3.H(obj);
        p3c p3cVar = (p3c) this.X;
        y3c y3cVar = this.Y;
        h3c h3cVar = y3cVar.c;
        boolean z = (p3cVar instanceof n3c) || (p3cVar instanceof m3c);
        grd grdVar3 = h3cVar.o;
        do {
            value = grdVar3.getValue();
            ((Boolean) value).getClass();
        } while (!grdVar3.b(value, Boolean.valueOf(z)));
        boolean zW = y3cVar.w();
        do {
            grdVar = h3cVar.Y;
            value2 = grdVar.getValue();
            ((Boolean) value2).getClass();
        } while (!grdVar.b(value2, Boolean.valueOf(zW)));
        if (y3cVar.b == z2c.a) {
            boolean z2 = !(p3cVar instanceof o3c);
            do {
                grdVar2 = h3cVar.Z;
                value3 = grdVar2.getValue();
                ((Boolean) value3).getClass();
            } while (!grdVar2.b(value3, Boolean.valueOf(z2)));
        }
        return jue.a;
    }
}
