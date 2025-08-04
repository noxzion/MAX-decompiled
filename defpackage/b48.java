package defpackage;

import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final /* synthetic */ class b48 implements nf3, m48, nh7, lh7 {
    public final /* synthetic */ int a;
    public final /* synthetic */ o48 b;

    public /* synthetic */ b48(o48 o48Var, int i) {
        this.a = i;
        this.b = o48Var;
    }

    @Override // defpackage.nf3, defpackage.of3
    public void accept(Object obj) {
        p38 p38Var = (p38) obj;
        switch (this.a) {
            case 0:
                e8c e8cVar = this.b.p;
                p38Var.g();
                break;
            case LangUtils.HASH_SEED /* 17 */:
                r38 r38Var = this.b.a;
                p38Var.e();
                break;
            default:
                e8c e8cVar2 = this.b.p;
                p38Var.g();
                break;
        }
    }

    @Override // defpackage.nh7
    public void d(Object obj, wi5 wi5Var) {
        o48 o48Var = this.b;
        o48Var.getClass();
        ((hya) obj).Y(o48Var.a, new fya(wi5Var));
    }

    @Override // defpackage.m48
    public void f(nn6 nn6Var, int i) {
        switch (this.a) {
            case 1:
                nn6Var.C(this.b.c, i);
                break;
            case 2:
                nn6Var.S(this.b.c, i);
                break;
            case 3:
                nn6Var.V(this.b.c, i);
                break;
            case 4:
                nn6Var.v0(this.b.c, i);
                break;
            case 5:
                nn6Var.r0(this.b.c, i);
                break;
            case 6:
            default:
                nn6Var.a0(this.b.c, i);
                break;
            case 7:
                nn6Var.G(this.b.c, i);
                break;
            case 8:
                nn6Var.O(this.b.c, i);
                break;
            case 9:
                nn6Var.e(this.b.c, i);
                break;
            case 10:
                nn6Var.z(this.b.c, i);
                break;
            case 11:
                nn6Var.p(this.b.c, i);
                break;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                nn6Var.x0(this.b.c, i);
                break;
            case 13:
                nn6Var.Y(this.b.c, i);
                break;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                nn6Var.w(this.b.c, i);
                break;
        }
    }

    @Override // defpackage.lh7
    public void invoke(Object obj) {
        hya hyaVar = (hya) obj;
        switch (this.a) {
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                hyaVar.q0(this.b.t);
                break;
            default:
                hyaVar.q0(this.b.t);
                break;
        }
    }

    public /* synthetic */ b48(o48 o48Var, w1d w1dVar) {
        this.a = 17;
        this.b = o48Var;
    }
}
