package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class fyd extends l5e implements o26 {
    public /* synthetic */ List X;
    public /* synthetic */ List Y;
    public /* synthetic */ List Z;
    public /* synthetic */ ted w0;

    @Override // defpackage.o26
    public final Object m(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        fyd fydVar = new fyd(5, (Continuation) obj5);
        fydVar.X = (List) obj;
        fydVar.Y = (List) obj2;
        fydVar.Z = (List) obj3;
        fydVar.w0 = (ted) obj4;
        return fydVar.o(jue.a);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        wx3.H(obj);
        List list = this.X;
        List list2 = this.Y;
        List list3 = this.Z;
        ted tedVar = this.w0;
        txd txdVar = new txd();
        txdVar.a = list;
        txdVar.b = list2;
        txdVar.c = list3;
        txdVar.d = tedVar;
        return txdVar;
    }
}
