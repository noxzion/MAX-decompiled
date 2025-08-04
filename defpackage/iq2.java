package defpackage;

import java.util.List;
import me.leolin.shortcutbadger.impl.NewHtcHomeBadger;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.errors.TamErrorException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class iq2 extends ol implements qce, tna {
    public final int X;
    public final long Y;
    public final long o;

    public iq2(int i, long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = i;
        this.Y = j3;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws Throwable {
        nq2 nq2Var = (nq2) lbeVar;
        fn6 fn6Var = udd.e;
        if (fn6Var != null && fn6Var.c()) {
            fn6Var.d(tn7.X, "ChatsListApiTask", "onSuccess " + nq2Var, null);
        }
        try {
            q().n(nq2Var.c);
        } catch (TamErrorException unused) {
        }
        fn6 fn6Var2 = udd.e;
        if (fn6Var2 != null && fn6Var2.c()) {
            fn6Var2.d(tn7.X, "ChatsListApiTask", "chats.storeChatsFromServer", null);
        }
        t52 t52VarM = m();
        List list = nq2Var.c;
        t52VarM.getClass();
        pl plVar = this.c;
        ((lqc) ((f03) (plVar != null ? plVar : null).e.getValue())).k("app.last.chat.marker", Long.valueOf(nq2Var.o));
        if (nq2Var.o > 0) {
            pk pkVarJ = j();
            long j = nq2Var.o;
            long j2 = this.Y;
            yzc yzcVar = ((j2b) r()).b;
            yzcVar.getClass();
            gy9 gy9Var = (gy9) pkVarJ;
            sce.d(gy9Var.A(), new iq2((int) yzcVar.o(PmsKey.f21chatspagesize, 50), ((j2b) gy9Var.z()).a.n(), j, j2), false, 0, 12);
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatsList chatsList = new Tasks.ChatsList();
        chatsList.requestId = this.a;
        chatsList.marker = this.o;
        chatsList.count = this.X;
        chatsList.chatsSync = this.Y;
        return gr8.toByteArray(chatsList);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.x0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 3);
        pn2Var.n(this.o, "marker");
        pn2Var.g(this.X, NewHtcHomeBadger.COUNT);
        return pn2Var;
    }

    @Override // defpackage.ol
    public final String toString() {
        StringBuilder sb = new StringBuilder("ChatsListApiTask(id = ");
        sb.append(this.a);
        sb.append(", marker=");
        sb.append(this.o);
        sb.append(", count=");
        sb.append(this.X);
        sb.append(", chatsSync=");
        return wn6.k(sb, this.Y, ")");
    }
}
