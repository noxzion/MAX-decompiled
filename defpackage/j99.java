package defpackage;

import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class j99 extends ol implements qce, tna {
    public final long X;
    public final String o;

    public j99(long j, String str, long j2) {
        super(j);
        this.o = str;
        this.X = j2;
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        k99 k99Var = (k99) lbeVar;
        long j = this.X;
        if (j == -1) {
            if (k99Var.c.isEmpty()) {
                return;
            }
            l().c(new nm3(this.a, k99Var.c));
            return;
        }
        vo8 vo8VarQ = p().q(j);
        boolean zIsEmpty = k99Var.c.isEmpty();
        ls8 ls8Var = ls8.ACTIVE;
        String str = this.o;
        if (zIsEmpty || vo8VarQ == null) {
            ((hz3) p().a).c.d().m(new eve(j, null, 0));
            if (vo8VarQ != null) {
                String str2 = vo8VarQ.w0;
                if (!hhd.f(str2, str) && str2 != null && str != null && !h0e.R(str2, str, false)) {
                    p().z(this.X, me4.i(str2, "\n", str), null, m(), ls8Var);
                }
            }
        } else {
            zy zyVar = k99Var.c;
            pl plVar = this.c;
            if (plVar == null) {
                plVar = null;
            }
            p().w(vo8VarQ, fu7.g(zyVar, (zpc) plVar.E.getValue()));
            if (hhd.f(vo8VarQ.w0, str)) {
                p().z(this.X, null, null, m(), ls8Var);
            }
        }
        pl plVar2 = this.c;
        o1d.y((luf) (plVar2 != null ? plVar2 : null).g.getValue());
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
        ((hz3) p().a).c.d().m(new eve(this.X, null, 0));
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgSharePreview msgSharePreview = new Tasks.MsgSharePreview();
        msgSharePreview.requestId = this.a;
        msgSharePreview.text = this.o;
        msgSharePreview.messageId = this.X;
        return gr8.toByteArray(msgSharePreview);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.H0;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 29);
        pn2Var.s("text", this.o);
        return pn2Var;
    }
}
