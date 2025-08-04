package defpackage;

import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class u52 extends ol implements qce, tna {
    public final int X;
    public final long Y;
    public final long Z;
    public final long o;
    public final String w0;

    public u52(long j, long j2, int i, long j3, String str, long j4) {
        super(j);
        this.o = j2;
        this.X = i;
        this.Y = j3;
        this.Z = j4;
        this.w0 = str == null ? "" : str;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        j22 j22Var = ((v52) lbeVar).c;
        if (j22Var == null) {
            return;
        }
        m().c0(Collections.singletonList(j22Var));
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
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        y8c y8cVar = (y8c) plVar.L.getValue();
        t52 t52Var = (t52) y8cVar.a.getValue();
        t52Var.getClass();
        long j = this.o;
        tic.a(new l52(t52Var, j, 0), t52Var.z, null, new ak0(20), null);
        ConcurrentHashMap concurrentHashMap = ((m0c) y8cVar.b.getValue()).i;
        tic.b((xi4) concurrentHashMap.get(0L));
        concurrentHashMap.remove(0L);
        l().c(new mw2(Collections.singletonList(Long.valueOf(j)), true, false, null, null, 124));
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ChatCreate chatCreate = new Tasks.ChatCreate();
        chatCreate.requestId = this.a;
        int i = this.X;
        if (i != 0) {
            chatCreate.chatType = th2.c(i);
        }
        chatCreate.chatId = this.o;
        chatCreate.groupId = this.Y;
        chatCreate.startPayload = this.w0;
        chatCreate.cid = this.Z;
        return gr8.toByteArray(chatCreate);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.G0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        dt dtVar = new dt((dfa) null, 17);
        int i = this.X;
        if (i != 0 && i != 1) {
            dtVar.s("chatType", th2.c(i));
        }
        long j = this.Y;
        if (j != 0) {
            dtVar.n(j, "groupId");
        }
        String str = this.w0;
        if (!r1g.p(str)) {
            dtVar.s("startPayload", str);
        }
        long j2 = this.Z;
        if (j2 != 0) {
            dtVar.n(j2, "cid");
        }
        return dtVar;
    }
}
