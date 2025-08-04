package defpackage;

import android.view.View;
import java.util.Collection;
import kotlinx.coroutines.internal.OnUndeliveredElementKt;
import one.me.folders.list.FoldersListScreen;

/* loaded from: classes.dex */
public final /* synthetic */ class ps0 extends x26 implements k26 {
    public final /* synthetic */ int a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ps0(int i, Object obj, Class cls, String str, String str2, int i2, int i3) {
        super(i, i2, cls, obj, str, str2);
        this.a = i3;
    }

    @Override // defpackage.k26
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Collection collectionA;
        jue jueVar = jue.a;
        switch (this.a) {
            case 0:
                OnUndeliveredElementKt.callUndeliveredElement(((us0) this.receiver).b, obj2, (hu3) obj3);
                break;
            case 1:
                Object obj4 = ((m12) obj2).a;
                hu3 hu3Var = (hu3) obj3;
                u16 u16Var = ((us0) this.receiver).b;
                if (obj4 instanceof l12) {
                    obj4 = null;
                }
                OnUndeliveredElementKt.callUndeliveredElement(u16Var, obj4, hu3Var);
                break;
            default:
                xye xyeVar = (xye) obj2;
                ((Number) obj3).intValue();
                FoldersListScreen foldersListScreen = (FoldersListScreen) this.receiver;
                k77[] k77VarArr = FoldersListScreen.Z;
                foldersListScreen.l0().x0 = xyeVar;
                mq3 mq3VarJ = pfa.a(1).j((View) obj);
                foldersListScreen.l0().getClass();
                ep5 ep5Var = xyeVar.a;
                if (ep5Var == null) {
                    collectionA = hw4.a;
                } else {
                    lg7 lg7VarC = hwf.c();
                    lg7VarC.add(new pq3(d5a.j, new hge(f5a.n), Integer.valueOf(l9a.g), (Integer) null, 20));
                    if (!ep5Var.G0.contains(fr5.c)) {
                        int i = d5a.k;
                        hge hgeVar = new hge(f5a.o);
                        int i2 = phc.x;
                        lg7VarC.add(new pq3(i, hgeVar, Integer.valueOf(j9a.J), Integer.valueOf(i2), Integer.valueOf(j9a.F)));
                    }
                    collectionA = hwf.a(lg7VarC);
                }
                mq3VarJ.e(collectionA).b().build().q(foldersListScreen);
                break;
        }
        return jueVar;
    }
}
