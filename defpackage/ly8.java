package defpackage;

import android.database.Cursor;
import kotlin.coroutines.Continuation;
import one.me.messages.list.loader.MessageModel;

/* loaded from: classes2.dex */
public final class ly8 extends l5e implements i26 {
    public int X;
    public final /* synthetic */ zz8 Y;
    public final /* synthetic */ MessageModel Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ly8(zz8 zz8Var, MessageModel messageModel, Continuation continuation) {
        super(2, continuation);
        this.Y = zz8Var;
        this.Z = messageModel;
    }

    @Override // defpackage.i26
    public final Object invoke(Object obj, Object obj2) {
        return ((ly8) n((ou3) obj, (Continuation) obj2)).o(jue.a);
    }

    @Override // defpackage.bh0
    public final Continuation n(Object obj, Continuation continuation) {
        return new ly8(this.Y, this.Z, continuation);
    }

    @Override // defpackage.bh0
    public final Object o(Object obj) {
        pu3 pu3Var;
        Number num;
        pu3 pu3Var2 = pu3.a;
        int i = this.X;
        jue jueVar = jue.a;
        if (i == 0) {
            wx3.H(obj);
            i22 i22Var = (i22) this.Y.r1.a.getValue();
            if (i22Var == null) {
                return jueVar;
            }
            mu7 mu7Var = this.Y.X;
            MessageModel messageModel = this.Z;
            this.X = 1;
            mu7Var.getClass();
            if (messageModel.c > i22Var.m()) {
                String str = (String) mu7Var.b;
                fn6 fn6Var = udd.e;
                if (fn6Var != null && fn6Var.c()) {
                    fn6Var.d(tn7.X, str, "Marking as read message=".concat(messageModel.m()), null);
                }
                long j = messageModel.c;
                o62 o62Var = i22Var.b;
                int i2 = o62Var.m;
                long j2 = o62Var.a;
                m0c m0cVar = (m0c) ((t97) mu7Var.c).getValue();
                Long l = new Long(messageModel.b);
                if (l.longValue() == 0) {
                    l = null;
                }
                m0c.e(m0cVar, j2, j, l != null ? l.longValue() : -1L, false, false, false, 64);
                md4 md4Var = md4.REGULAR;
                h62 h62Var = (h62) oyb.x(j, i22Var.b.n.d(md4Var)).b;
                xm8 xm8Var = i22Var.c;
                if (hhd.f(h62Var, xm8Var != null ? (h62) oyb.x(xm8Var.getC(), i22Var.b.n.d(md4Var)).b : null)) {
                    if (xm8Var != null) {
                        pu3Var = pu3Var2;
                        if (messageModel.a != xm8Var.a.b) {
                        }
                        num = new Long(jA);
                    } else {
                        pu3Var = pu3Var2;
                    }
                    jA = ((to8) ((t97) mu7Var.e).getValue()).a(mu7Var.a, j);
                    num = new Long(jA);
                } else {
                    pu3Var = pu3Var2;
                    to8 to8Var = (to8) ((t97) mu7Var.e).getValue();
                    long j3 = mu7Var.a;
                    long jM = i22Var.m() + 1;
                    to8Var.getClass();
                    udd.p("to8", "countMessagesFromTo chatId = %d, timeFrom = %d, timeTo = %d", Long.valueOf(j3), Long.valueOf(jM), Long.valueOf(j));
                    cw8 cw8VarD = ((hz3) to8Var.a).c.d();
                    cw8VarD.getClass();
                    pec pecVarA = pec.a(5, "SELECT COUNT(*) FROM messages WHERE chat_id = ? AND time >= ? AND time <= ? AND inserted_from_msg_link = ? AND status <> ?");
                    pecVarA.j(1, j3);
                    pecVarA.j(2, jM);
                    pecVarA.j(3, j);
                    us8.n(pecVarA, 4, 0, cw8VarD);
                    pecVarA.j(5, 10);
                    aec aecVar = cw8VarD.a;
                    aecVar.b();
                    Cursor cursorO = aecVar.o(pecVarA, null);
                    try {
                        long j4 = cursorO.moveToFirst() ? cursorO.getLong(0) : 0L;
                        cursorO.close();
                        pecVarA.m();
                        int i3 = i2 - ((int) j4);
                        num = new Integer(i3 >= 0 ? i3 : 0);
                    } catch (Throwable th) {
                        cursorO.close();
                        pecVarA.m();
                        throw th;
                    }
                }
                ((aw2) ((bv2) ((t97) mu7Var.d).getValue())).l().n0(num.intValue(), mu7Var.a);
                if (xm8Var == null || messageModel.a != xm8Var.a.b || i2 == 0) {
                    ((p7a) ((t97) mu7Var.f).getValue()).f(j2);
                } else {
                    ((p7a) ((t97) mu7Var.f).getValue()).a(j2);
                }
            } else {
                pu3Var = pu3Var2;
                String str2 = (String) mu7Var.b;
                fn6 fn6Var2 = udd.e;
                if (fn6Var2 != null && fn6Var2.c()) {
                    fn6Var2.d(tn7.X, str2, wn6.i("Message message=", messageModel.m(), " is already read"), null);
                }
            }
            if (jueVar == pu3Var) {
                return pu3Var;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            wx3.H(obj);
        }
        return jueVar;
    }
}
