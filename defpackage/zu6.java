package defpackage;

import android.database.Cursor;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class zu6 extends l5e implements i26 {
    public final /* synthetic */ n46 X;
    public final /* synthetic */ bv6 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zu6(n46 n46Var, bv6 bv6Var, Continuation continuation) {
        super(2, continuation);
        this.X = n46Var;
        this.Y = bv6Var;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((zu6) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new zu6(this.X, this.Y, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        int count;
        wx3.H(obj);
        k46 k46Var = k46.a;
        n46 n46Var = this.X;
        if (hhd.f(n46Var, k46Var)) {
            return new Integer(-1);
        }
        int i = 0;
        for (h46 h46Var : n46Var.d()) {
            Cursor cursorQuery = this.Y.o.query(h46Var.i(), new String[]{h46Var.f()}, n46Var.e(h46Var), n46Var.a(h46Var), null);
            if (cursorQuery != null) {
                try {
                    count = cursorQuery.getCount();
                    urd.l(cursorQuery, null);
                } finally {
                }
            } else {
                count = 0;
            }
            i += count;
        }
        return new Integer(i);
    }
}
