package defpackage;

import android.app.Application;
import android.content.Context;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class cl extends wcc {
    public final /* synthetic */ int b;

    public /* synthetic */ cl(int i) {
        this.b = i;
    }

    @Override // defpackage.wcc
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                return new ng0((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case 1:
                return new sya((pae) w4Var.c(pae.class), (va9) w4Var.c(va9.class), (v40) w4Var.c(v40.class));
            case 2:
                return new lz((pae) w4Var.c(pae.class), (gz) w4Var.c(gz.class), (Application) w4Var.c(Application.class));
            case 3:
                return new v70(w4Var.d(ed3.class), w4Var.d(g2b.class), (sma) w4Var.c(sma.class));
            case 4:
                return new b6f(w4Var.d(yya.class));
            case 5:
                return new u5f(w4Var.d(nve.class), w4Var.d(b6f.class), w4Var.d(b29.class), w4Var.d(pk.class), w4Var.d(c4f.class), w4Var.d(pae.class));
            case 6:
                return new v40((Context) w4Var.c(Context.class), (va9) w4Var.c(va9.class), (mib) w4Var.c(mib.class));
            case 7:
                return new kp3();
            case 8:
                return new wn3();
            case 9:
                return new p54();
            case 10:
                return new qf0((Application) w4Var.c(Application.class), (tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case 11:
                return new eq9();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                so1 so1Var = (so1) w4Var.c(so1.class);
                dq4 dq4Var = (dq4) w4Var.c(dq4.class);
                aka akaVar = (aka) w4Var.c(aka.class);
                d11 d11Var = (d11) w4Var.c(d11.class);
                qz0 qz0Var = (qz0) w4Var.c(qz0.class);
                mib mibVar = (mib) w4Var.c(mib.class);
                n11 n11Var = (n11) w4Var.c(n11.class);
                nnc nncVar = (nnc) w4Var.c(nnc.class);
                return new po1(so1Var, qz0Var, dq4Var, akaVar, d11Var, n11Var, (eq1) w4Var.c(eq1.class), nncVar, (boc) w4Var.c(boc.class), mibVar, (ro1) w4Var.c(ro1.class), (vx0) w4Var.c(vx0.class), w4Var.d(iq1.class), (ed3) w4Var.c(ed3.class));
            case 13:
                return new xk1((Context) w4Var.c(Context.class));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new gw8(w4Var.d(b29.class), w4Var.d(rp8.class), w4Var.d(pae.class));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new l47(w4Var.d(pk.class), w4Var.d(bv2.class), w4Var.d(tt0.class), w4Var.d(f03.class));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new yi8((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case LangUtils.HASH_SEED /* 17 */:
                return new pk8((ap3) w4Var.c(ap3.class), (bv2) w4Var.c(bv2.class), (yi8) w4Var.c(yi8.class), (pae) w4Var.c(pae.class), w4Var.d(kn3.class), w4Var.d(gsc.class), new r7e(new jq2(w4Var, 0)));
            case 18:
                return (dk8) w4Var.c(pk8.class);
            case 19:
                return (dl8) w4Var.c(pk8.class);
            case 20:
                return new ni8(w4Var.d(ap3.class));
            case 21:
                return new p76(w4Var.d(xzc.class));
            case 22:
                return er5.c;
            case 23:
                return new ua6((Context) w4Var.c(Context.class));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new wa6();
            case 25:
                return new eb6((Context) w4Var.c(Context.class), (pae) w4Var.c(pae.class));
            case 26:
                return new et0(w4Var.d(b29.class));
            case 27:
                return (va9) w4Var.c(nb9.class);
            case 28:
                return new j86();
            default:
                return new pb5(w4Var.d(rf4.class), w4Var.d(zy9.class), w4Var.d(ap3.class), w4Var.d(f03.class), w4Var.d(xzc.class), w4Var.d(Context.class));
        }
    }
}
