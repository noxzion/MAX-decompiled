package defpackage;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.tamtam.android.db.room.OneMeRoomDatabase;
import ru.ok.tamtam.android.prefs.PmsKey;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class jq2 implements s16 {
    public final /* synthetic */ int a;
    public final /* synthetic */ w4 b;

    public /* synthetic */ jq2(w4 w4Var, int i) {
        this.a = i;
        this.b = w4Var;
    }

    @Override // defpackage.s16
    public final Object invoke() {
        w4 w4Var = this.b;
        switch (this.a) {
            case 0:
                return new mta(w4Var.d(f03.class), w4Var.d(q2b.class), w4Var.d(o2b.class));
            case 1:
                return Long.valueOf(((lqc) ((f03) w4Var.c(f03.class))).s());
            case 2:
                return (kfc) w4Var.c(kfc.class);
            case 3:
                return ((nbe) ((mbe) w4Var.c(mbe.class))).a();
            case 4:
                return new ma7(w4Var);
            case 5:
                return ((nbe) ((mbe) w4Var.c(mbe.class))).a();
            case 6:
                return ((nbe) ((mbe) w4Var.c(mbe.class))).a();
            case 7:
                gv0 gv0Var = new gv0();
                gv0Var.a = (av0) w4Var.c(mgd.class);
                gv0Var.d = new f64((Context) w4Var.c(Context.class), (nz3) w4Var.c(h84.class));
                gv0Var.c = true;
                gv0Var.e = 2;
                return gv0Var;
            case 8:
                return ((gyb) w4Var.c(gyb.class)).a;
            case 9:
                return ((dm6) w4Var.c(dm6.class)).a;
            case 10:
                return ((x4a) w4Var.c(x4a.class)).b();
            case 11:
                x4a x4aVar = (x4a) w4Var.c(x4a.class);
                k77[] k77VarArr = x4a.p;
                return x4aVar.h(x4aVar.e(1, "rlottie", 1, 5), "rlottie");
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                return Boolean.valueOf(((vf4) w4Var.c(vf4.class)).compareTo(vf4.X) >= 0);
            case 13:
                vqc vqcVar = (vqc) ((xzc) w4Var.c(xzc.class));
                Integer num = (Integer) ((jk0) vqcVar.i.getValue()).A();
                return t14.a(num != null ? num.intValue() : (int) vqcVar.o(PmsKey.f24debugmode, 0));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new s15(((n3a) ((pae) w4Var.c(pae.class))).d().e(1, "file-logging", 1, 5));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                x4a x4aVar2 = (x4a) w4Var.c(x4a.class);
                x4aVar2.getClass();
                k77 k77Var = x4a.p[4];
                return x4aVar2.d(x4aVar2.j);
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                mbe mbeVar = (mbe) w4Var.c(mbe.class);
                mbeVar.getClass();
                return ((nbe) mbeVar).a();
            case LangUtils.HASH_SEED /* 17 */:
                return ((nbe) ((mbe) w4Var.c(mbe.class))).b();
            case 18:
                return (ScheduledExecutorService) ((x4a) w4Var.c(x4a.class)).l.getValue();
            case 19:
                return new ypc(w4Var);
            case 20:
                return ((nbe) ((mbe) w4Var.c(mbe.class))).a();
            case 21:
                return ((lqc) ((f03) w4Var.c(f03.class))).u();
            case 22:
                ((rf4) w4Var.c(rf4.class)).e();
                return fy9.a;
            case 23:
                return ((nbe) ((mbe) w4Var.c(mbe.class))).b();
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return Long.valueOf(((lqc) ((f03) w4Var.c(f03.class))).s());
            case 25:
                return ((x4a) w4Var.c(x4a.class)).b();
            case 26:
                return new dqc(w4Var);
            case 27:
                return ((OneMeRoomDatabase) ((c9a) w4Var.c(c9a.class)).m()).W();
            case 28:
                return Long.valueOf(((lqc) ((f03) w4Var.c(f03.class))).s());
            default:
                return ((nbe) ((mbe) w4Var.c(mbe.class))).a();
        }
    }
}
