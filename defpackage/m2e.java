package defpackage;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class m2e extends l5e implements i26 {
    public int X;
    public final /* synthetic */ yha Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ int w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2e(yha yhaVar, String str, int i, Continuation continuation) {
        super(2, continuation);
        this.Y = yhaVar;
        this.Z = str;
        this.w0 = i;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((m2e) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new m2e(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws Throwable {
        Integer num;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        yha yhaVar = this.Y;
        if (i == 0) {
            wx3.H(obj);
            List list = (List) yhaVar.w0;
            String str = (String) yhaVar.X;
            String str2 = this.Z;
            boolean zF = hhd.f(str2, str);
            int i2 = this.w0;
            if (zF && (num = (Integer) yhaVar.Y) != null && num.intValue() == i2 && list != null) {
                return list;
            }
            this.X = 1;
            jp3 jp3Var = (jp3) yhaVar.o;
            obj = xs7.U(((n3a) jp3Var.b).a(), new hp3(jp3Var, str2, i2, null), this);
            if (obj == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        yhaVar.w0 = (List) obj;
        return obj;
    }
}
