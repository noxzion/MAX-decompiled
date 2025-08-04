package defpackage;

import android.content.Context;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class h2b extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ h2b(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                return new yzc((Context) w4Var.c(Context.class), (we5) w4Var.c(we5.class));
            case 1:
                return (vqc) w4Var.c(yzc.class);
            case 2:
                return (xzc) w4Var.c(yzc.class);
            case 3:
                return new kb5((Context) w4Var.c(Context.class), (we5) w4Var.c(we5.class), (vqc) w4Var.c(vqc.class));
            case 4:
                return (sqc) w4Var.c(kb5.class);
            case 5:
                return (jb5) w4Var.c(kb5.class);
            case 6:
                return ((hz3) ((a04) w4Var.c(a04.class))).c;
            case 7:
                return ((hz3) ((a04) w4Var.c(a04.class))).b;
            case 8:
                return ((hz3) ((a04) w4Var.c(a04.class))).h;
            case 9:
                return ((hz3) ((a04) w4Var.c(a04.class))).g;
            case 10:
                return ((hz3) ((a04) w4Var.c(a04.class))).j;
            case 11:
                return ((hz3) ((a04) w4Var.c(a04.class))).k;
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return ((hz3) ((a04) w4Var.c(a04.class))).l;
            case 13:
                return ((hz3) ((a04) w4Var.c(a04.class))).i;
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return ((hz3) ((a04) w4Var.c(a04.class))).m;
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return ((hz3) ((a04) w4Var.c(a04.class))).n;
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new h3d(w4Var.d(ed3.class), (g15) w4Var.c(g15.class), w4Var.d(rf4.class));
            case LangUtils.HASH_SEED /* 17 */:
                return ((hz3) ((a04) w4Var.c(a04.class))).p;
            case 18:
                return ((hz3) ((a04) w4Var.c(a04.class))).q;
            case 19:
                return ((hz3) ((a04) w4Var.c(a04.class))).r;
            case 20:
                return ((hz3) ((a04) w4Var.c(a04.class))).s;
            case 21:
                return ((hz3) ((a04) w4Var.c(a04.class))).t;
            case 22:
                return ((hz3) ((a04) w4Var.c(a04.class))).o;
            case 23:
                return ((hz3) ((a04) w4Var.c(a04.class))).u;
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new rj(w4Var.d(xzc.class), w4Var.d(ip.class), w4Var.d(n1b.class), w4Var.d(bv2.class), w4Var.d(ho2.class), w4Var.d(xg0.class), (rf4) w4Var.c(rf4.class), (pae) w4Var.c(pae.class));
            case 25:
                return new m07(w4Var.d(t52.class), w4Var.d(di3.class), w4Var.d(n1b.class), w4Var.d(p7a.class));
            case 26:
                return new lce(w4Var.d(f3d.class));
            case 27:
                return (kd3) w4Var.c(h3d.class);
            case 28:
                pk pkVar = (pk) w4Var.c(pk.class);
                lce lceVar = (lce) w4Var.c(lce.class);
                qmc qmcVarA = ((nbe) ((mbe) w4Var.c(mbe.class))).a();
                mbe mbeVar = (mbe) w4Var.c(mbe.class);
                mbeVar.getClass();
                qmc qmcVarA2 = ((nbe) mbeVar).a();
                tt0 tt0Var = (tt0) w4Var.c(tt0.class);
                return new aa5(pkVar, lceVar, qmcVarA, qmcVarA2, tt0Var, (jee) w4Var.c(jee.class));
            default:
                pk pkVar2 = (pk) w4Var.c(pk.class);
                lce lceVar2 = (lce) w4Var.c(lce.class);
                qmc qmcVarA3 = ((nbe) ((mbe) w4Var.c(mbe.class))).a();
                mbe mbeVar2 = (mbe) w4Var.c(mbe.class);
                mbeVar2.getClass();
                qmc qmcVarA4 = ((nbe) mbeVar2).a();
                tt0 tt0Var2 = (tt0) w4Var.c(tt0.class);
                return new w95(pkVar2, lceVar2, qmcVarA3, qmcVarA4, tt0Var2, (jee) w4Var.c(jee.class));
        }
    }
}
