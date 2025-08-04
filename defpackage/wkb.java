package defpackage;

import android.net.Uri;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class wkb extends l5e implements i26 {
    public int X;
    public final /* synthetic */ ykb Y;
    public final /* synthetic */ byte[] Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wkb(ykb ykbVar, byte[] bArr, Continuation continuation) {
        super(2, continuation);
        this.Y = ykbVar;
        this.Z = bArr;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((wkb) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new wkb(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Object objU;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        ykb ykbVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            v2b v2bVar = ykbVar.b;
            this.X = 1;
            v2bVar.getClass();
            objU = xs7.U(sk9.a.plus((ju3) v2bVar.c), new jkc(v2bVar, this.Z, null), this);
            if (objU == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
            objU = obj;
        }
        Uri uri = (Uri) objU;
        jue jueVar = jue.a;
        if (uri == null) {
            return jueVar;
        }
        tk7 tk7Var = new tk7(1, uri.hashCode(), uri.toString(), uri.toString(), 0, 0L, "image/jpeg", 0L, null);
        taf.o(ykbVar.A0, new mkb(tk7Var, ykbVar.o.f.r(tk7Var)));
        ykbVar.x0.m(null, hkb.a);
        return jueVar;
    }
}
