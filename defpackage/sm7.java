package defpackage;

import java.util.Arrays;
import java.util.Locale;
import ru.ok.android.externcalls.sdk.api.ApiProtocol;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class sm7 extends ol implements tna, qce {
    public final long X;
    public final String Y;
    public final long o;

    public sm7(long j, long j2, long j3) {
        super(j);
        this.o = j2;
        this.X = j3;
        this.Y = sm7.class.getName();
    }

    @Override // defpackage.qce
    public final void c(lbe lbeVar) {
        tm7 tm7Var = (tm7) lbeVar;
        i22 i22VarY = m().y(this.o);
        if (i22VarY != null) {
            to8 to8VarP = p();
            ym8 ym8Var = tm7Var.c;
            long jF = to8VarP.f(i22VarY.a, ((j2b) r()).a.s(), ym8Var);
            if (jF != 0) {
                l().c(new ove(i22VarY.a, jF, 0));
            } else {
                udd.s(this.Y, String.format(Locale.ENGLISH, "Can't insert message: response = %s", Arrays.copyOf(new Object[]{tm7Var}, 1)), null);
            }
        }
    }

    @Override // defpackage.qce
    public final void d(uae uaeVar) {
        l().c(new jh0(this.a, uaeVar));
        if (iu7.F(uaeVar.b)) {
            return;
        }
        f();
    }

    @Override // defpackage.tna
    public final int e() {
        vo8 vo8VarJ;
        StringBuilder sb = new StringBuilder("onPreExecute: serverChatId = ");
        long j = this.o;
        sb.append(j);
        sb.append(", serverMessageId = ");
        long j2 = this.X;
        sb.append(j2);
        udd.q(this.Y, sb.toString());
        i22 i22VarY = m().y(j);
        if (i22VarY != null && (vo8VarJ = p().j(i22VarY.a, j2)) != null) {
            if (vo8VarJ.z0 != ls8.DELETED) {
                return 1;
            }
        }
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        udd.s(this.Y, "onMaxFailCount", null);
        t().d(this.a);
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.LocationStop locationStop = new Tasks.LocationStop();
        locationStop.requestId = this.a;
        locationStop.chatId = this.o;
        locationStop.messageId = this.X;
        return gr8.toByteArray(locationStop);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.a;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.V0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 1000000;
    }

    @Override // defpackage.ol
    public final ibe i() {
        pn2 pn2Var = new pn2((dfa) null, 16);
        pn2Var.n(this.o, ApiProtocol.PARAM_CHAT_ID);
        pn2Var.n(this.X, "messageId");
        return pn2Var;
    }
}
