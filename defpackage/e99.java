package defpackage;

import java.util.HashMap;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class e99 extends ol implements qce, tna {
    public final String X;
    public final long Y;
    public final long Z;
    public final String o;
    public final eu0 w0;
    public final hu0 x0;

    public e99(long j, String str, String str2, long j2, long j3, eu0 eu0Var, hu0 hu0Var) {
        super(j);
        this.o = str;
        this.X = str2;
        this.Y = j2;
        this.Z = j3;
        this.w0 = eu0Var;
        this.x0 = hu0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0106  */
    @Override // defpackage.qce
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(defpackage.lbe r27) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.e99.c(lbe):void");
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        if (iu7.F(uaeVar.b)) {
            u(true);
            return;
        }
        f();
        u(false);
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        vo8 vo8VarQ = plVar.d().q(this.Z);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED) {
                pl plVar2 = this.c;
                (plVar2 != null ? plVar2 : null).b().c(new v78(uaeVar));
                return;
            }
        }
        f();
    }

    @Override // defpackage.tna
    public final int e() {
        return 1;
    }

    @Override // defpackage.tna
    public final void f() {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        plVar.e().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.MsgSendCallback msgSendCallback = new Tasks.MsgSendCallback();
        msgSendCallback.requestId = this.a;
        msgSendCallback.callbackId = this.o;
        msgSendCallback.payload = this.X;
        msgSendCallback.timestamp = this.Y;
        msgSendCallback.messageId = this.Z;
        msgSendCallback.buttonType = this.x0.a;
        Tasks.MsgSendCallback.ButtonPosition buttonPosition = new Tasks.MsgSendCallback.ButtonPosition();
        eu0 eu0Var = this.w0;
        buttonPosition.row = eu0Var.a;
        buttonPosition.column = eu0Var.b;
        msgSendCallback.buttonPosition = buttonPosition;
        return gr8.toByteArray(msgSendCallback);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.P0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        Long lValueOf = Long.valueOf(this.Y);
        String str = this.x0.a;
        pn2 pn2Var = new pn2((dfa) null, 27);
        pn2Var.s("callbackId", this.o);
        pn2Var.s(ApiProtocol.PARAM_PAYLOAD, this.X);
        ((HashMap) pn2Var.b).put("timestamp", lValueOf);
        if (str != null) {
            pn2Var.s("type", str);
        }
        return pn2Var;
    }

    public final void u(final boolean z) {
        pl plVar = this.c;
        if (plVar == null) {
            plVar = null;
        }
        vo8 vo8VarQ = plVar.d().q(this.Z);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED) {
                pl plVar2 = this.c;
                if (plVar2 == null) {
                    plVar2 = null;
                }
                to8 to8VarD = plVar2.d();
                eu0 eu0Var = this.w0;
                final int i = eu0Var.a;
                to8VarD.getClass();
                final String str = this.o;
                final int i2 = eu0Var.b;
                ((hz3) to8VarD.a).c.n(vo8VarQ.b, new hy5(28, new of3() { // from class: po8
                    @Override // defpackage.of3
                    public final void accept(Object obj) {
                        urd.J((uw6) obj, str, i, i2, z);
                    }
                }));
                pl plVar3 = this.c;
                (plVar3 != null ? plVar3 : null).b().c(new ove(vo8VarQ.x0, vo8VarQ.b, 0));
                return;
            }
        }
        f();
    }
}
