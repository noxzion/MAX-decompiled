package defpackage;

import java.util.Collections;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class d5e extends ol implements qce, tna {
    public final long X;
    public final boolean Y;
    public final long o;

    public d5e(long j, long j2, boolean z, long j3) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = z;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        t().d(this.a);
        t52 t52VarM = m();
        t52VarM.getClass();
        cz0 cz0Var = new cz0(false, 1);
        long j = this.o;
        t52VarM.h(j, false, cz0Var);
        l().c(new mw2(Collections.singletonList(Long.valueOf(j)), false, false, null, null, 124));
        l().c(new lp3(Collections.singletonList(Long.valueOf(this.X))));
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.SuspendBot suspendBot = new Tasks.SuspendBot();
        suspendBot.requestId = this.a;
        suspendBot.chatId = this.o;
        suspendBot.botId = this.X;
        suspendBot.suspend = this.Y;
        return gr8.toByteArray(suspendBot);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.Q0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        bm9 bm9Var = new bm9((dfa) null, 12);
        bm9Var.n(this.X, "botId");
        bm9Var.d("value", this.Y);
        return bm9Var;
    }
}
