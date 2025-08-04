package defpackage;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public final class j22 implements Serializable {
    public final int A0;
    public final long B0;
    public final int C0;
    public final String D0;
    public final List E0;
    public final int F0;
    public final nj2 G0;
    public final String H0;
    public final x3a I0;
    public final int J0;
    public final zc6 K0;
    public final ym8 L0;
    public final boolean M0;
    public final boolean N0;
    public final boolean O0;
    public final long P0;
    public final Map Q0;
    public final y2f R0;
    public final lp0 S0;
    public final long T0;
    public final Map U0;
    public final long V0;
    public final boolean W0;
    public final long X;
    public final long X0;
    public final String Y;
    public final String Y0;
    public final String Z;
    public final long Z0;
    public final long a;
    public final long a1;
    public final String b;
    public final int b1;
    public final long c;
    public final int c1;
    public final Map o;
    public final String w0;
    public final ym8 x0;
    public final long y0;
    public final long z0;

    public j22(h22 h22Var) {
        this.a = h22Var.a;
        this.b1 = h22Var.N;
        this.b = h22Var.b;
        this.c = h22Var.c;
        this.o = h22Var.d;
        this.X = h22Var.e;
        this.Y = h22Var.f;
        this.Z = h22Var.g;
        this.w0 = h22Var.h;
        this.x0 = h22Var.i;
        this.y0 = h22Var.j;
        this.z0 = h22Var.k;
        this.A0 = h22Var.l;
        this.B0 = h22Var.m;
        this.C0 = h22Var.r;
        this.D0 = h22Var.s;
        this.E0 = h22Var.t;
        this.F0 = h22Var.u;
        this.G0 = h22Var.v;
        this.c1 = h22Var.O;
        this.H0 = h22Var.n;
        this.I0 = h22Var.o;
        this.J0 = h22Var.p;
        this.K0 = h22Var.q;
        this.L0 = h22Var.w;
        this.M0 = h22Var.x;
        this.N0 = h22Var.y;
        this.O0 = h22Var.z;
        this.P0 = h22Var.A;
        this.Q0 = h22Var.B;
        this.R0 = h22Var.C;
        this.S0 = new lp0(h22Var.D, h22Var.E);
        this.T0 = h22Var.F;
        this.U0 = h22Var.G;
        this.V0 = h22Var.H;
        this.W0 = h22Var.I;
        this.X0 = h22Var.J;
        this.Y0 = h22Var.K;
        this.Z0 = h22Var.L;
        this.a1 = h22Var.M;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:186:0x02b9  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:627:0x06b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:6:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.j22 a(defpackage.ws8 r28) {
        /*
            Method dump skipped, instructions count: 2742
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.j22.a(ws8):j22");
    }

    public final String toString() {
        int iR = ete.R(this.o);
        int iP = ete.p(this.E0);
        StringBuilder sb = new StringBuilder("{id=");
        sb.append(this.a);
        sb.append(", type=");
        sb.append(th2.p(this.b1));
        sb.append(", status='");
        sb.append(this.b);
        sb.append("', owner=");
        sb.append(this.c);
        sb.append(", participants=");
        sb.append(iR);
        sb.append(", created=");
        sb.append(this.X);
        sb.append(", lastMessage=");
        sb.append(this.x0);
        sb.append(", cid=");
        sb.append(this.y0);
        sb.append(", lastEventTime=");
        sb.append(this.z0);
        sb.append(", newMessages=");
        sb.append(this.A0);
        sb.append(", participantsCount=");
        th2.l(sb, this.C0, ", admins=", iP, ", chatOptions=");
        sb.append(this.G0);
        sb.append(", botsInfo=");
        sb.append(this.S0);
        sb.append(", getLastMentionMessageId=");
        sb.append(this.V0);
        sb.append(", lastReactedMessageId=");
        sb.append(this.X0);
        sb.append(", lastReaction=");
        sb.append(this.Y0);
        sb.append(", markedAsUnread=");
        sb.append(this.W0);
        sb.append(", lastFireDelayedErrorTime=");
        sb.append(this.a1);
        sb.append(", lastDelayedUpdateTime=");
        return wn6.k(sb, this.Z0, "}");
    }
}
