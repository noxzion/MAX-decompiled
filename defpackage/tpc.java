package defpackage;

import android.content.Context;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes2.dex */
public final class tpc extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ tpc(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        int i = 2;
        int i2 = 1;
        switch (this.b) {
            case 0:
                return ((OneMeRoomDatabase) w4Var.c(OneMeRoomDatabase.class)).I();
            case 1:
                return new fj2(w4Var.d(yj7.class), w4Var.d(ab5.class), w4Var.d(eb5.class), w4Var.d(g2b.class), w4Var.d(bv2.class), w4Var.d(rf4.class), w4Var.d(h7a.class));
            case 2:
                return new yj7((Context) w4Var.c(Context.class), (g2b) w4Var.c(g2b.class), w4Var.d(t52.class), w4Var.d(di3.class), w4Var.d(to8.class), w4Var.d(h7a.class), w4Var.d(tp9.class), w4Var.d(qp9.class), w4Var.d(dq9.class), w4Var.d(hb2.class));
            case 3:
                return new sce((qbe) w4Var.c(qbe.class));
            case 4:
                return new ab5((Context) w4Var.c(Context.class), (g2b) w4Var.c(g2b.class), w4Var.d(hb2.class), w4Var.d(xp9.class), w4Var.d(eb5.class), w4Var.d(dq9.class), w4Var.d(t52.class), w4Var.d(di3.class), w4Var.d(h7a.class), w4Var.d(tp9.class), w4Var.d(to8.class), w4Var.d(w6a.class), w4Var.d(dhe.class), (pae) w4Var.c(pae.class));
            case 5:
                return new tp9((Context) w4Var.c(Context.class), (qp9) w4Var.c(qp9.class));
            case 6:
                w6a w6aVar = (w6a) w4Var.c(w6a.class);
                Object obj = z3d.m;
                return new qp9(w6aVar, gt0.p(new gqc(w4Var, 25)), gt0.p(new gqc(w4Var, 26)), gt0.p(new gqc(w4Var, 27)));
            case 7:
                return new od((Context) w4Var.c(Context.class), new r7e(new jq2(w4Var, 21)));
            case 8:
                return new zf3(w4Var.d(ap3.class), w4Var.d(f03.class));
            case 9:
                r7e r7eVarD = w4Var.d(zf3.class);
                w4Var.d(g2b.class);
                return new dhe(r7eVarD);
            case 10:
                return new xq6(w4Var.d(bf5.class), w4Var.d(pae.class));
            case 11:
                w4Var.d(m0c.class);
                w4Var.d(bs8.class);
                return new lu7();
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return new l86(w4Var.d(pk.class), w4Var.d(zr8.class));
            case 13:
                w4Var.d(x4a.class);
                w4Var.d(to8.class);
                w4Var.d(rp8.class);
                w4Var.d(jc5.class);
                w4Var.d(bf5.class);
                return new s40();
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new zs7();
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                ((nbe) ((mbe) w4Var.c(mbe.class))).b();
                return new xhd();
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return hi7.a;
            case LangUtils.HASH_SEED /* 17 */:
                return new vs7((t52) w4Var.c(t52.class), (di3) w4Var.c(di3.class), (gsc) w4Var.c(gsc.class), (kn3) w4Var.c(kn3.class), ((nbe) ((mbe) w4Var.c(mbe.class))).a(), ((nbe) ((mbe) w4Var.c(mbe.class))).b(), (qbe) w4Var.c(qbe.class), (tt0) w4Var.c(tt0.class), (lce) w4Var.c(lce.class), false, (g15) w4Var.c(g15.class), (xzc) w4Var.c(xzc.class));
            case 18:
                new vs7((t52) w4Var.c(t52.class), (di3) w4Var.c(di3.class), (gsc) w4Var.c(gsc.class), (kn3) w4Var.c(kn3.class), ((nbe) ((mbe) w4Var.c(mbe.class))).a(), ((nbe) ((mbe) w4Var.c(mbe.class))).b(), (qbe) w4Var.c(qbe.class), (tt0) w4Var.c(tt0.class), (lce) w4Var.c(lce.class), true, (g15) w4Var.c(g15.class), (xzc) w4Var.c(xzc.class));
                return new ns7(0);
            case 19:
                return new s59();
            case 20:
                return (ae5) ((pbe) w4Var.c(pbe.class)).i.getValue();
            case 21:
                j74 j74Var = (j74) w4Var.c(j74.class);
                ((nbe) ((mbe) w4Var.c(mbe.class))).a();
                return new e74(j74Var);
            case 22:
                gt0.p(new hqc(w4Var, 8));
                gt0.p(new hqc(w4Var, 17));
                gt0.p(new hqc(w4Var, 18));
                gt0.p(new gqc(w4Var, 28));
                gt0.p(new gqc(w4Var, 29));
                gt0.p(new hqc(w4Var, 0));
                gt0.p(new hqc(w4Var, i2));
                gt0.p(new hqc(w4Var, i));
                gt0.p(new hqc(w4Var, 3));
                gt0.p(new hqc(w4Var, 4));
                gt0.p(new hqc(w4Var, 5));
                gt0.p(new hqc(w4Var, 6));
                gt0.p(new hqc(w4Var, 7));
                gt0.p(new hqc(w4Var, 9));
                gt0.p(new hqc(w4Var, 10));
                gt0.p(new hqc(w4Var, 11));
                gt0.p(new hqc(w4Var, 12));
                gt0.p(new hqc(w4Var, 13));
                gt0.p(new hqc(w4Var, 14));
                gt0.p(new hqc(w4Var, 15));
                gt0.p(new hqc(w4Var, 16));
                return new dr9(0);
            case 23:
                Object obj2 = z3d.m;
                gt0.p(new hqc(w4Var, 19));
                gt0.p(new hqc(w4Var, 20));
                return new z8c();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                Context context = (Context) w4Var.c(Context.class);
                gt0.p(new hqc(w4Var, 22));
                return new wd5(context, gt0.p(new hqc(w4Var, 23)), gt0.p(new hqc(w4Var, 24)), gt0.p(new hqc(w4Var, 21)));
            case 25:
                return (tt0) w4Var.c(zs7.class);
            case 26:
                return new gy9(w4Var.d(sce.class), w4Var.d(g2b.class), w4Var.d(zy9.class), w4Var.d(luf.class), new r7e(new jq2(w4Var, 22)));
            case 27:
                ewe eweVar = (ewe) w4Var.c(ewe.class);
                btd btdVar = (btd) w4Var.c(btd.class);
                mbe mbeVar = (mbe) w4Var.c(mbe.class);
                mbeVar.getClass();
                qmc qmcVarA = ((nbe) mbeVar).a();
                Object obj3 = z3d.m;
                return new hxe(eweVar, btdVar, qmcVarA, gt0.p(new hqc(w4Var, 25)));
            case 28:
                Object obj4 = z3d.m;
                return new ry(gt0.p(new iqc(w4Var, i2)), gt0.p(new iqc(w4Var, i)), gt0.p(new iqc(w4Var, 3)), gt0.p(new hqc(w4Var, 26)), gt0.p(new hqc(w4Var, 27)), gt0.p(new hqc(w4Var, 28)), gt0.p(new hqc(w4Var, 29)), gt0.p(new iqc(w4Var, 0)));
            default:
                return new v86(w4Var.d(pk.class), w4Var.d(xzc.class), w4Var.d(di3.class), w4Var.d(q2b.class), w4Var.d(m07.class), w4Var.d(tt0.class));
        }
    }
}
