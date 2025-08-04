package defpackage;

import java.util.HashSet;
import java.util.List;
import ru.ok.tamtam.errors.TamErrorException;

/* loaded from: classes2.dex */
public final class m92 extends ol implements qce {
    public final List X;
    public final /* synthetic */ int o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m92(int i, long j, List list) {
        super(j);
        this.o = i;
        this.X = list;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) throws Throwable {
        switch (this.o) {
            case 0:
                n92 n92Var = (n92) lbeVar;
                try {
                    q().m(n92Var);
                } catch (TamErrorException unused) {
                    String name = m92.class.getName();
                    fn6 fn6Var = udd.e;
                    if (fn6Var != null && fn6Var.c()) {
                        fn6Var.d(tn7.w0, name, "fail to get missed contacts for CHAT_INFO", null);
                    }
                }
                m().c0(n92Var.c);
                tt0 tt0VarL = l();
                long j = this.a;
                List list = this.X;
                o92 o92Var = new o92(j);
                new HashSet(list);
                tt0VarL.c(o92Var);
                break;
            default:
                k().h(((q3d) lbeVar).c, k().e());
                l().c(new r3d(this.a));
                break;
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        switch (this.o) {
            case 0:
                l().c(new jh0(this.a, uaeVar));
                break;
            default:
                l().c(new jh0(this.a, uaeVar));
                break;
        }
    }

    @Override // defpackage.ol
    public final ibe i() {
        switch (this.o) {
            case 0:
                dt dtVar = new dt((dfa) null, 21);
                dtVar.h("chatIds", this.X);
                return dtVar;
            default:
                bm9 bm9Var = new bm9((dfa) null, 8);
                List list = this.X;
                if (list != null && !list.isEmpty()) {
                    bm9Var.h("pushTokens", list);
                }
                return bm9Var;
        }
    }
}
