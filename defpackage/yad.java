package defpackage;

import java.util.List;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class yad extends l5e implements i26 {
    public Object X;
    public int Y;
    public final /* synthetic */ zad Z;
    public final /* synthetic */ CharSequence w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yad(zad zadVar, CharSequence charSequence, Continuation continuation) {
        super(2, continuation);
        this.Z = zadVar;
        this.w0 = charSequence;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((yad) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new yad(this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        List list;
        pu3 pu3Var = pu3.a;
        int i = this.Y;
        CharSequence charSequence = this.w0;
        zad zadVar = this.Z;
        if (i == 0) {
            wx3.H(obj);
            List listA = ((m86) zadVar.f.getValue()).a(null, charSequence);
            this.X = listA;
            this.Y = 1;
            Object objF = zadVar.c.F(this);
            if (objF == pu3Var) {
                return pu3Var;
            }
            obj = objF;
            list = listA;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            list = (List) this.X;
            wx3.H(obj);
        }
        kbd kbdVar = (kbd) zadVar.e.getValue();
        List listS0 = o23.s0((Set) obj);
        if (charSequence == null) {
            charSequence = "";
        }
        kbdVar.b(zadVar.a, listS0, charSequence.toString(), list);
        return jue.a;
    }
}
