package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;
import ru.ok.tamtam.android.prefs.PmsKey;

/* loaded from: classes.dex */
public final class zm2 extends l5e implements i26 {
    public final /* synthetic */ jv5 A0;
    public int X;
    public final /* synthetic */ nn2 Y;
    public final /* synthetic */ long Z;
    public final /* synthetic */ CharSequence w0;
    public final /* synthetic */ List x0;
    public final /* synthetic */ boolean y0;
    public final /* synthetic */ Long z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zm2(nn2 nn2Var, long j, CharSequence charSequence, List list, boolean z, Long l, jv5 jv5Var, Continuation continuation) {
        super(2, continuation);
        this.Y = nn2Var;
        this.Z = j;
        this.w0 = charSequence;
        this.x0 = list;
        this.y0 = z;
        this.z0 = l;
        this.A0 = jv5Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zm2) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zm2(this.Y, this.Z, this.w0, this.x0, this.y0, this.z0, this.A0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int size;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        nn2 nn2Var = this.Y;
        if (i == 0) {
            wx3.H(obj);
            qxc qxcVar = (qxc) nn2Var.F0.getValue();
            this.X = 1;
            if (qxcVar.a(this.Z, this.w0, this.x0, this.y0, this.z0, this.A0, this) == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                wx3.H(obj);
                taf.o(nn2Var.c1, (yl2) obj);
                return jue.a;
            }
            wx3.H(obj);
        }
        nn2Var.s();
        boolean z = this.y0;
        List list = this.x0;
        if (z) {
            size = list.size();
        } else {
            vqc vqcVar = (vqc) ((xzc) nn2Var.A0.getValue());
            vqcVar.getClass();
            int iO = (int) vqcVar.o(PmsKey.f57maxattachcount, 12);
            size = (list.size() / iO) + (list.size() % iO == 0 ? 0 : 1);
        }
        int i2 = size;
        et0 et0Var = (et0) nn2Var.G0.getValue();
        this.X = 2;
        obj = yl2.d.a(this.Z, i2, et0Var, this.A0, false, this);
        if (obj == pu3Var) {
            return pu3Var;
        }
        taf.o(nn2Var.c1, (yl2) obj);
        return jue.a;
    }
}
