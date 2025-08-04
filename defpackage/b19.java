package defpackage;

import kotlin.coroutines.Continuation;
import one.me.messages.list.ui.MessagesListWidget;
import one.me.sdk.lists.widgets.EndlessRecyclerView2;

/* loaded from: classes2.dex */
public final class b19 extends l5e implements i26 {
    public /* synthetic */ Object X;
    public final /* synthetic */ MessagesListWidget Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b19(Continuation continuation, MessagesListWidget messagesListWidget) {
        super(2, continuation);
        this.Y = messagesListWidget;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) throws NumberFormatException {
        b19 b19Var = (b19) n((yb9) obj, (Continuation) obj2);
        jue jueVar = jue.a;
        b19Var.o(jueVar);
        return jueVar;
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        b19 b19Var = new b19(continuation, this.Y);
        b19Var.X = obj;
        return b19Var;
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) throws NumberFormatException {
        long[] jArr;
        long[] jArr2;
        Object[] objArr;
        long[] jArr3;
        long[] jArr4;
        Object[] objArr2;
        int i;
        int i2 = 1;
        wx3.H(obj);
        yb9 yb9Var = (yb9) this.X;
        MessagesListWidget messagesListWidget = this.Y;
        k77[] k77VarArr = MessagesListWidget.b1;
        ij5 ij5Var = (ij5) messagesListWidget.F0.getValue();
        EndlessRecyclerView2 endlessRecyclerView2Q0 = this.Y.q0();
        if (!ij5Var.w0) {
            ij5Var.w0 = true;
            endlessRecyclerView2Q0.j(ij5Var);
            ij5Var.x0 = endlessRecyclerView2Q0;
        }
        ij5 ij5Var2 = (ij5) this.Y.F0.getValue();
        ij5Var2.getClass();
        long[] jArr5 = yb9Var.b;
        Object[] objArr3 = yb9Var.c;
        long[] jArr6 = yb9Var.a;
        int length = jArr6.length - 2;
        if (length >= 0) {
            int i3 = 0;
            while (true) {
                long j = jArr6[i3];
                if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j) < 128) {
                            int i7 = (i3 << 3) + i6;
                            jArr3 = jArr6;
                            long j2 = jArr5[i7];
                            er8 er8Var = (er8) objArr3[i7];
                            yb9 yb9Var2 = ij5Var2.c;
                            if (yb9Var2.c(j2) == null) {
                                az9 az9Var = new az9(ij5Var2.a);
                                jArr4 = jArr5;
                                objArr2 = objArr3;
                                long j3 = er8Var.a;
                                CharSequence charSequence = er8Var.c;
                                if (charSequence == null) {
                                    charSequence = "";
                                }
                                az9Var.b(new ub0(charSequence, j3));
                                int i8 = ij5Var2.X;
                                az9Var.setBounds(0, 0, i8, i8);
                                az9Var.c(er8Var.b);
                                az9Var.setCallback((hj5) ij5Var2.y0.getValue());
                                yb9Var2.f(j2, az9Var);
                            } else {
                                jArr4 = jArr5;
                                objArr2 = objArr3;
                            }
                            i = 8;
                        } else {
                            jArr3 = jArr6;
                            jArr4 = jArr5;
                            objArr2 = objArr3;
                            i = i4;
                        }
                        j >>= i;
                        i2 = 1;
                        i6++;
                        i4 = i;
                        jArr6 = jArr3;
                        jArr5 = jArr4;
                        objArr3 = objArr2;
                    }
                    jArr = jArr6;
                    jArr2 = jArr5;
                    objArr = objArr3;
                    if (i5 != i4) {
                        break;
                    }
                } else {
                    jArr = jArr6;
                    jArr2 = jArr5;
                    objArr = objArr3;
                }
                if (i3 == length) {
                    break;
                }
                i3 += i2;
                jArr6 = jArr;
                jArr5 = jArr2;
                objArr3 = objArr;
            }
        }
        String name = ij5.class.getName();
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, name, wn6.h(ij5Var2.c.e, "avatars.size = "), null);
        }
        this.Y.q0().Y();
        return jue.a;
    }
}
