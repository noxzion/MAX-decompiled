package defpackage;

import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class k57 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ String Y;
    public final /* synthetic */ String Z;
    public final /* synthetic */ b0d w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k57(String str, String str2, b0d b0dVar, Continuation continuation) {
        super(2, continuation);
        this.Y = str;
        this.Z = str2;
        this.w0 = b0dVar;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((k57) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new k57(this.Y, this.Z, this.w0, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        Object next;
        pu3 pu3Var = pu3.a;
        int i = this.X;
        if (i == 0) {
            wx3.H(obj);
            StringBuilder sb = new StringBuilder("Process js event: ");
            String str = this.Y;
            sb.append(str);
            sb.append(", data = ");
            String str2 = this.Z;
            sb.append(str2);
            udd.H("JsBridge", sb.toString(), null);
            Iterator it = ((List) this.w0.o).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (((q57) next).c().contains(str)) {
                    break;
                }
            }
            q57 q57Var = (q57) next;
            if (q57Var != null) {
                this.X = 1;
                if (q57Var.a(str, str2, this) == pu3Var) {
                    return pu3Var;
                }
            } else {
                udd.s("JsBridge", "Unhandled method " + str + " in JsBridge", null);
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jue.a;
    }
}
