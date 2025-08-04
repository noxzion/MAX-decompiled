package defpackage;

import kotlin.NoWhenBranchMatchedException;
import ru.ok.tamtam.nano.Tasks;

/* loaded from: classes2.dex */
public final class t65 extends c0d implements tna {
    public static final /* synthetic */ int w0 = 0;
    public final long X;
    public final long Y;
    public final String Z;
    public final long b;
    public final String c;
    public final String o;

    public t65(long j, String str, String str2, long j2, long j3, String str3) {
        this.b = j;
        this.c = str;
        this.o = str2;
        this.X = j2;
        this.Y = j3;
        this.Z = str3;
    }

    @Override // defpackage.tna
    public final int e() {
        long j = this.X;
        if (j <= 0) {
            return 1;
        }
        vo8 vo8VarQ = n().q(j);
        if (vo8VarQ != null) {
            return vo8VarQ.z0 == ls8.DELETED ? 3 : 1;
        }
        return 3;
    }

    @Override // defpackage.tna
    public final void f() {
        r().d(this.b);
        i22 i22VarB = b().B(this.Y);
        long j = this.X;
        if (i22VarB != null) {
            d0d d0dVar = this.a;
            if (d0dVar == null) {
                d0dVar = null;
            }
            eha ehaVar = (eha) d0dVar.p.getValue();
            long j2 = i22VarB.b.a;
            ehaVar.getClass();
            eha.b(j2, j);
        }
        vo8 vo8VarQ = n().q(j);
        if (vo8VarQ != null) {
            if (vo8VarQ.z0 != ls8.DELETED) {
                n().x(vo8VarQ, bp8.w0);
                t().c(new ove(vo8VarQ.x0, vo8VarQ.b, 0));
                o1d.y(u());
                return;
            }
        }
        udd.q("t65", "onMaxFailCount: Message was deleted");
    }

    @Override // defpackage.tna
    public final byte[] g() {
        Tasks.ExternalVideoSend externalVideoSend = new Tasks.ExternalVideoSend();
        externalVideoSend.requestId = this.b;
        externalVideoSend.externalUrl = this.c;
        externalVideoSend.attachLocalId = this.o;
        externalVideoSend.messageId = this.X;
        externalVideoSend.chatId = this.Y;
        externalVideoSend.stickerId = this.Z;
        return gr8.toByteArray(externalVideoSend);
    }

    @Override // defpackage.tna
    public final long getId() {
        return this.b;
    }

    @Override // defpackage.tna
    public final una getType() {
        return una.U0;
    }

    @Override // defpackage.tna
    public final int h() {
        return 5;
    }

    @Override // defpackage.c0d
    public final void x() {
        d0d d0dVar = this.a;
        if (d0dVar == null) {
            d0dVar = null;
        }
        uc5 uc5Var = (uc5) d0dVar.b.getValue();
        uc5Var.getClass();
        int iOrdinal = ((qc5) xs7.M(bw4.a, new tc5(uc5Var, this.b, this.c, this.o, this.X, this.Y, this.Z, null))).ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3 || iOrdinal == 4) {
            return;
        }
        if (iOrdinal != 5) {
            throw new NoWhenBranchMatchedException();
        }
        f();
    }
}
