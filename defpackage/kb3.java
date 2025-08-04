package defpackage;

import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class kb3 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ rb3 Y;
    public final /* synthetic */ t97 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb3(rb3 rb3Var, t97 t97Var, Continuation continuation) {
        super(2, continuation);
        this.Y = rb3Var;
        this.Z = t97Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        kb3 kb3Var = (kb3) n((nkd) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        kb3Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        kb3 kb3Var = new kb3(this.Y, this.Z, continuation);
        kb3Var.X = obj;
        return kb3Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object kccVar;
        wx3.H(obj);
        nkd nkdVar = (nkd) this.X;
        if (nkdVar instanceof lkd) {
            try {
                String str = this.Y.X;
                StringBuilder sb = new StringBuilder();
                int length = str.length();
                for (int i = 0; i < length; i++) {
                    char cCharAt = str.charAt(i);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                }
                String string = sb.toString();
                int length2 = string.length() - 3;
                if (length2 < 3) {
                    length2 = 3;
                }
                kccVar = "+" + h0e.m0(string, 3, length2, p0e.O(length2 - 3, "*")).toString();
            } catch (Throwable th) {
                kccVar = new kcc(th);
            }
            Object obj2 = this.Y.X;
            if (kccVar instanceof kcc) {
                kccVar = obj2;
            }
            String str2 = (String) kccVar;
            lkd lkdVar = (lkd) nkdVar;
            so7 so7Var = lkdVar.a;
            if (so7Var instanceof no7) {
                ((pv3) this.Z.getValue()).a(null, new vo7(c3d.i("Code: '", this.Y.G0, "', Phone: '", str2, "'"), lkdVar.a.b));
            } else if (so7Var instanceof oo7) {
                ((pv3) this.Z.getValue()).a(null, new vo7(str2, 0));
            } else if (so7Var instanceof po7) {
                ((pv3) this.Z.getValue()).a(null, new vo7(str2, 1));
            } else if (!(so7Var instanceof ro7)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.Y.G0 = null;
        return jue.a;
    }
}
