package defpackage;

import android.app.Application;
import android.content.Context;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class uz0 extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ uz0(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                return new doc(w4Var.d(bt3.class), w4Var.d(ro1.class), w4Var.d(vx0.class), w4Var.d(iq1.class));
            case 1:
                return new fdc(w4Var.d(Context.class), w4Var.d(xzc.class));
            case 2:
                return new cq1(w4Var.d(Context.class), w4Var.d(o7a.class), w4Var.d(o54.class), w4Var.d(pae.class), w4Var.d(h91.class));
            case 3:
                return new xp1(w4Var.d(cq1.class), w4Var.d(h91.class), w4Var.d(kdf.class));
            case 4:
                return new nnc(w4Var.d(bt3.class));
            case 5:
                return new km1(w4Var.d(pae.class), w4Var.d(ap3.class), w4Var.d(f03.class), w4Var.d(r59.class));
            case 6:
                w4Var.d(Context.class);
                return new v75(w4Var.d(ro1.class), w4Var.d(pae.class), w4Var.d(ye1.class), w4Var.d(l81.class), w4Var.d(so1.class));
            case 7:
                return new m81(w4Var.d(Context.class), w4Var.d(vp1.class));
            case 8:
                return new a61(w4Var.d(so1.class), w4Var.d(fdc.class));
            case 9:
                return new kx0(w4Var.d(so1.class), w4Var.d(qna.class), w4Var.d(iq1.class));
            case 10:
                return new h91(w4Var.d(Application.class));
            case 11:
                z11 z11Var = z11.a;
                so1 so1VarC = z11Var.c();
                bh1 bh1Var = bh1.a;
                return new w71(so1VarC, (g85) bh1Var.getAccessor().c(g85.class), (qz0) z11Var.getAccessor().c(qz0.class), z11Var.b(), bh1Var.getAccessor().d(ye1.class), bh1Var.getAccessor().d(a61.class));
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new fr7();
            case 13:
                return new k4a(w4Var.d(g15.class), w4Var.d(to8.class), w4Var.d(xzc.class));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new wa2(w4Var);
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new eq2((f03) w4Var.c(f03.class));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                Context context = (Context) w4Var.c(Context.class);
                r7e r7eVarD = w4Var.d(w6a.class);
                w4Var.d(go2.class);
                r7e r7eVarD2 = w4Var.d(iv6.class);
                r7e r7eVarD3 = w4Var.d(wz.class);
                r7e r7eVarD4 = w4Var.d(dhe.class);
                w4Var.d(q0a.class);
                r7e r7eVarD5 = w4Var.d(zf3.class);
                w4Var.d(bv2.class);
                return new ma2(context, r7eVarD, r7eVarD2, r7eVarD3, r7eVarD4, r7eVarD5, (pae) w4Var.c(pae.class), w4Var.d(pv3.class), new jq2(w4Var, 1));
            case LangUtils.HASH_SEED /* 17 */:
                return (ho2) w4Var.c(ma2.class);
            case 18:
                return (jte) w4Var.c(ma2.class);
            case 19:
                return new mq2(w4Var);
            case 20:
                return new c5a((v72) w4Var.c(v72.class), (pae) w4Var.c(pae.class), (tr2) w4Var.c(tr2.class), (tt0) w4Var.c(tt0.class));
            case 21:
                return new lhd(0, ((n3a) ((pae) y93.i.getValue())).e());
            case 22:
                return new n64(((n3a) ((pae) y93.i.getValue())).a());
            case 23:
                return (x4a) y93.f.getValue();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return (mbe) y93.g.getValue();
            case 25:
                return (pae) y93.i.getValue();
            case 26:
                return new smc(0);
            case 27:
                return new xmc((qmc) ((nbe) ((mbe) y93.g.getValue())).d.getValue());
            case 28:
                mbe mbeVar = (mbe) y93.g.getValue();
                mbeVar.getClass();
                return new vmc(((nbe) mbeVar).a());
            default:
                return new b27(((n3a) ((pae) y93.i.getValue())).b());
        }
    }
}
