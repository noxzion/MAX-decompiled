package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class ptd extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ ttd Y;
    public final /* synthetic */ Long Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ptd(ttd ttdVar, Long l, Continuation continuation) {
        super(2, continuation);
        this.Y = ttdVar;
        this.Z = l;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        ptd ptdVar = (ptd) n((wia) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        ptdVar.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        ptd ptdVar = new ptd(this.Y, this.Z, continuation);
        ptdVar.X = obj;
        return ptdVar;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        wia wiaVar = (wia) this.X;
        xtd xtdVar = (xtd) wiaVar.a;
        Boolean bool = (Boolean) wiaVar.b;
        ttd ttdVar = this.Y;
        grd grdVar = ttdVar.F0;
        boolean zBooleanValue = bool.booleanValue();
        String str = xtdVar.b;
        if (str == null) {
            str = "";
        }
        lge lgeVar = new lge(str);
        List list = xtdVar.h;
        ArrayList arrayList = new ArrayList(q23.H(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(ttdVar.r((osd) it.next(), false, this.Z));
        }
        grdVar.m(null, new hud(xtdVar.a, lgeVar, xtdVar.c, null, arrayList, zBooleanValue ? 2 : 4, false, false, 200));
        return jue.a;
    }
}
