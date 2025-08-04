package defpackage;

import android.app.Application;
import android.content.Context;
import one.me.common.drawable.SavedMessagesIconDrawable;
import org.apache.http.util.LangUtils;
import org.webrtc.PeerConnectionFactory;
import ru.ok.messages.a;
import ru.ok.tamtam.nano.Protos;

/* loaded from: classes.dex */
public final class vz9 extends whd {
    public final /* synthetic */ int b;

    public /* synthetic */ vz9(int i) {
        this.b = i;
    }

    @Override // defpackage.whd
    public final Object b(w4 w4Var) {
        switch (this.b) {
            case 0:
                return new ydd((Context) w4Var.c(Context.class), w4Var.d(zy9.class), w4Var.d(bv2.class), w4Var.d(ku3.class), w4Var.d(f03.class), w4Var.d(pae.class), w4Var.d(al.class), w4Var.d(zm9.class));
            case 1:
                return new zm9((Context) w4Var.c(Context.class), w4Var.d(fr6.class));
            case 2:
                return new ue0((Context) w4Var.c(Context.class), (bv2) w4Var.c(bv2.class), (xg0) w4Var.c(xg0.class), (pae) w4Var.c(pae.class), (ku3) w4Var.c(ku3.class));
            case 3:
                return new td3((pae) w4Var.c(pae.class), (f3d) w4Var.c(f3d.class));
            case 4:
                return ((Application) w4Var.c(Application.class)).getResources();
            case 5:
                return new ab7((tt0) w4Var.c(tt0.class), (iv6) w4Var.c(iv6.class), w4Var.d(ho2.class), (pae) w4Var.c(pae.class));
            case 6:
                return new h0a(w4Var);
            case 7:
                return new dcc(w4Var.d(luf.class), w4Var.d(zs8.class), (pae) w4Var.c(pae.class), (ku3) w4Var.c(ku3.class));
            case 8:
                return new a5(((Context) w4Var.c(Context.class)).getString(ysb.account_auth_type));
            case 9:
                a aVar = (a) w4Var.c(a.class);
                di9 di9Var = new di9();
                di9Var.a = Math.min(100, 50);
                di9Var.d = ((x4a) w4Var.c(x4a.class)).b();
                di9Var.b = ((x4a) w4Var.c(x4a.class)).a();
                di9Var.c = aVar;
                return new sa3(di9Var);
            case 10:
                return new a4a(w4Var.d(zy9.class));
            case 11:
                return (f34) w4Var.c(a4a.class);
            case Protos.Attaches.Attach.PRESENT /* 12 */:
                w4Var.d(pv3.class);
                y3a y3aVar = new y3a(w4Var.d(jb5.class));
                e3 e3Var = new e3();
                e3Var.a = w4Var.d(pv3.class);
                y3aVar.e = e3Var;
                return y3aVar;
            case 13:
                return new qna((Context) w4Var.c(Context.class), (x0f) w4Var.c(x0f.class));
            case Protos.Attaches.Attach.LOCATION /* 14 */:
                return new dna((Application) w4Var.c(Application.class));
            case Protos.Attaches.Attach.DAILY_MEDIA /* 15 */:
                return new c4f((Context) w4Var.c(Context.class), w4Var.d(bd.class), (f03) w4Var.c(f03.class), (pk) w4Var.c(pk.class), (bf5) w4Var.c(bf5.class), (x2f) w4Var.c(x2f.class), (pae) w4Var.c(pae.class));
            case PeerConnectionFactory.Options.ADAPTER_TYPE_LOOPBACK /* 16 */:
                return new rza((Application) w4Var.c(Application.class), (g15) w4Var.c(g15.class), (g35) w4Var.c(g35.class), w4Var.d(f03.class), (gza) w4Var.c(gza.class));
            case LangUtils.HASH_SEED /* 17 */:
                return new eid((Application) w4Var.c(Application.class), (g15) w4Var.c(g15.class), (g35) w4Var.c(g35.class), w4Var.d(f03.class), (gza) w4Var.c(gza.class));
            case 18:
                return new g35((Context) w4Var.c(Context.class), w4Var.d(av0.class));
            case 19:
                mg5 mg5Var = (mg5) ((bf5) w4Var.c(bf5.class));
                mg5Var.getClass();
                return new mgd(mg5.g(mg5Var.b(), "videoCache"), new ca7(104857600L), null, true);
            case 20:
                return new x2f();
            case 21:
                return new gza((xzc) w4Var.c(xzc.class));
            case 22:
                return (lqc) w4Var.c(i03.class);
            case 23:
                return (f03) w4Var.c(i03.class);
            case SavedMessagesIconDrawable.NORMAL_ICON_SIZE /* 24 */:
                return new f70((Context) w4Var.c(Context.class), "auth.prefs", (we5) w4Var.c(we5.class));
            case 25:
                return new j2b((i03) w4Var.c(i03.class), (yzc) w4Var.c(yzc.class), (kp) w4Var.c(kp.class), (f70) w4Var.c(f70.class), (kb5) w4Var.c(kb5.class));
            case 26:
                return (g2b) w4Var.c(j2b.class);
            case 27:
                return new kp((Context) w4Var.c(Context.class), (we5) w4Var.c(we5.class));
            case 28:
                return (qpc) w4Var.c(kp.class);
            default:
                return (ip) w4Var.c(kp.class);
        }
    }
}
