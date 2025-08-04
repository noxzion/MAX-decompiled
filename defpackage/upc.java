package defpackage;

import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.chats.a;
import ru.ok.tamtam.login.b;
import ru.ok.tamtam.logout.c;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class upc extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ upc(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                bd bdVar = (bd) w4Var.c(bd.class);
                return new kbd(bdVar, (tt0) w4Var.c(tt0.class), new lk9(), (g15) w4Var.c(g15.class), (luf) w4Var.c(luf.class));
            case 1:
                return new i2c((t52) w4Var.c(t52.class), (di3) w4Var.c(di3.class), ((nbe) ((mbe) w4Var.c(mbe.class))).a());
            case 2:
                return new n86(w4Var.d(pk.class), w4Var.d(xzc.class), (aqc) w4Var.c(aqc.class));
            case 3:
                return new sxc(w4Var.d(pk.class), w4Var.d(xzc.class), w4Var.d(bs8.class), w4Var.d(g15.class), w4Var.d(zr8.class));
            case 4:
                Object obj = z3d.m;
                return new rv1(gt0.p(new iqc(w4Var, 5)), gt0.p(new iqc(w4Var, 6)), gt0.p(new iqc(w4Var, 7)), gt0.p(new iqc(w4Var, 4)));
            case 5:
                return new oo3((g15) w4Var.c(g15.class), (tt0) w4Var.c(tt0.class), ((nbe) ((mbe) w4Var.c(mbe.class))).b(), ((nbe) ((mbe) w4Var.c(mbe.class))).a(), (di3) w4Var.c(di3.class), (kn3) w4Var.c(kn3.class), (gsc) w4Var.c(gsc.class));
            case 6:
                return new rp1((pk) w4Var.c(pk.class), (to8) w4Var.c(to8.class), (t52) w4Var.c(t52.class), ((nbe) ((mbe) w4Var.c(mbe.class))).b(), (bf5) w4Var.c(bf5.class), (tt0) w4Var.c(tt0.class), (g2b) w4Var.c(g2b.class), (x4a) w4Var.c(x4a.class), (sk7) w4Var.c(sk7.class), (rp8) w4Var.c(rp8.class));
            case 7:
                return new luf(w4Var.d(jee.class), w4Var.d(g15.class), w4Var.d(x4a.class), w4Var.d(qbe.class), w4Var.d(ed3.class), w4Var.d(d0d.class), w4Var.d(pl.class));
            case 8:
                return new g02(0);
            case 9:
                qmc qmcVarB = ((nbe) ((mbe) w4Var.c(mbe.class))).b();
                mbe mbeVar = (mbe) w4Var.c(mbe.class);
                mbeVar.getClass();
                return new zc2(qmcVarB, ((nbe) mbeVar).a(), ((nbe) ((mbe) w4Var.c(mbe.class))).a(), (tt0) w4Var.c(tt0.class), (t52) w4Var.c(t52.class), (to8) w4Var.c(to8.class), (hb2) w4Var.c(hb2.class), (n1b) w4Var.c(n1b.class), (rp8) w4Var.c(rp8.class));
            case 10:
                return new th8((xzc) w4Var.c(xzc.class));
            case 11:
                ((nbe) ((mbe) w4Var.c(mbe.class))).a();
                return new om3();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new btd((pk) w4Var.c(pk.class), (zsd) w4Var.c(zsd.class), ((nbe) ((mbe) w4Var.c(mbe.class))).a(), (lce) w4Var.c(lce.class));
            case 13:
                return new gt3(w4Var.d(ip.class), w4Var.d(j3f.class), w4Var.d(u98.class));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new sk7(w4Var.d(to8.class), w4Var.d(rp8.class));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                g2b g2bVar = (g2b) w4Var.c(g2b.class);
                Object obj2 = z3d.m;
                return new g4b(g2bVar, gt0.p(new iqc(w4Var, 8)), gt0.p(new iqc(w4Var, 9)));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new i92((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case LangUtils.HASH_SEED /* 17 */:
                return new td7((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case 18:
                return new rx3();
            case 19:
                return new u92((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case 20:
                return new p97((pae) w4Var.c(pae.class), (g15) w4Var.c(g15.class));
            case 21:
                return b.a((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case 22:
                return c.a((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case 23:
                return a.a((tt0) w4Var.c(tt0.class), (pae) w4Var.c(pae.class));
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new n76(w4Var.d(ap3.class), w4Var.d(r59.class), w4Var.d(pae.class));
            case 25:
                return new gz((pae) w4Var.c(pae.class));
            case 26:
                return new hz3((c9a) w4Var.c(c9a.class), (g15) w4Var.c(g15.class), (zpc) w4Var.c(zpc.class), (f03) w4Var.c(f03.class), w4Var.d(zr8.class), (pk) w4Var.c(pk.class), (pae) w4Var.c(pae.class), (rj) w4Var.c(rj.class), w4Var.d(aqc.class));
            case 27:
                return (a04) w4Var.c(hz3.class);
            case 28:
                return zpc.a;
            default:
                return bqc.a;
        }
    }
}
